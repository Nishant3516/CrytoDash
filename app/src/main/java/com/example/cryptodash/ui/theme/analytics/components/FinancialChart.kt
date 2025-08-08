package com.example.cryptodash.ui.theme.analytics.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cryptodash.domain.models.ChartData
import com.example.cryptodash.domain.models.generateSampleData


@Composable
fun FinancialChart(
    modifier: Modifier = Modifier,
    data: List<ChartData>,
    selectedPeriod: String = "6m",
    onPeriodSelected: (String) -> Unit = {}
) {
    val periods = listOf("1h", "8h", "1d", "1w", "1m", "6m", "1y")
    var selectedIndex by remember { mutableIntStateOf(-1) }
    val animationProgress = remember { Animatable(0f) }

    LaunchedEffect(data) {
        animationProgress.animateTo(1f, animationSpec = tween(1000))
    }

    Column(
        modifier = modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            periods.forEach { period ->
                PeriodChip(period = period,
                    isSelected = period == selectedPeriod,
                    onClick = { onPeriodSelected(period) })
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        ) {
            Canvas(modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        val index = ((offset.x / size.width) * data.size).toInt()
                            .coerceIn(0, data.lastIndex)
                        selectedIndex = if (selectedIndex == index) -1 else index
                    }
                }) {
                if (data.isNotEmpty()) {
                    drawChart(data, animationProgress.value, selectedIndex)
                }
            }

            if (selectedIndex >= 0 && selectedIndex < data.size) {
                val selectedData = data[selectedIndex]
                val chartWidth = with(LocalDensity.current) {
                    (300.dp - 32.dp).toPx()
                }
                val stepX = chartWidth / (data.size - 1).coerceAtLeast(1)
                val xPosition = selectedIndex * stepX

                FloatingValueDialog(value = "₹ ${String.format("%,d", selectedData.value.toInt())}",
                    date = selectedData.timestamp,
                    xPosition = with(LocalDensity.current) { xPosition.toDp() })
            }
        }
    }
}


fun DrawScope.drawChart(
    data: List<ChartData>, animationProgress: Float, selectedIndex: Int
) {
    if (data.isEmpty()) return

    val minValue = data.minOf { it.value }
    val maxValue = data.maxOf { it.value }
    val valueRange = maxValue - minValue

    val chartWidth = size.width
    val chartHeight = size.height - 60.dp.toPx()
    val stepX = chartWidth / (data.size - 1).coerceAtLeast(1)

    val barInterval = maxOf(1, data.size / 10)
    val barWidth = stepX * 3f
    for (i in data.indices step barInterval) {
        val x = i * stepX
        val normalizedValue = if (valueRange > 0) {
            (data[i].value - minValue) / valueRange
        } else 0.5f
        val barHeight = normalizedValue * chartHeight * 0.8f
        val barTop = chartHeight - barHeight - chartHeight * 0.1f

        drawRect(
            color = Color(0xFF2A2A2A),
            topLeft = Offset(x - barWidth / 2, barTop),
            size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
        )
    }

    val points = data.mapIndexed { index, dataPoint ->
        val x = index * stepX
        val normalizedValue = if (valueRange > 0) {
            (dataPoint.value - minValue) / valueRange
        } else 0.5f
        val y = chartHeight - (normalizedValue * chartHeight * 0.8f) - chartHeight * 0.1f
        Offset(x, y)
    }

    val animatedPoints = points.take((points.size * animationProgress).toInt().coerceAtLeast(1))

    if (animatedPoints.size < 2) return

    val path = Path().apply {
        moveTo(animatedPoints.first().x, animatedPoints.first().y)

        for (i in 1 until animatedPoints.size) {
            val prev = animatedPoints[i - 1]
            val current = animatedPoints[i]
            val next = if (i < animatedPoints.size - 1) animatedPoints[i + 1] else current

            val tension = 0.4f

            val controlPoint1X = prev.x + (current.x - prev.x) * tension
            val controlPoint1Y = prev.y + (current.y - prev.y) * tension

            val controlPoint2X = current.x - (next.x - prev.x) * tension * 0.5f
            val controlPoint2Y = current.y - (next.y - prev.y) * tension * 0.5f

            cubicTo(
                controlPoint1X, controlPoint1Y, controlPoint2X, controlPoint2Y, current.x, current.y
            )
        }
    }

    drawPath(
        path = path, color = Color(0xFF00FF88), style = Stroke(
            width = 1.5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round
        )
    )

    if (selectedIndex >= 0 && selectedIndex < animatedPoints.size) {
        val selectedPoint = points[selectedIndex]

        drawLine(
            color = Color(0xFF808080),
            start = Offset(selectedPoint.x, 0f),
            end = Offset(selectedPoint.x, chartHeight),
            strokeWidth = 1.dp.toPx()
        )

        drawCircle(
            color = Color(0xFF00FF88),
            radius = 4.dp.toPx(),
            center = selectedPoint,
            style = Stroke(width = 1.5.dp.toPx())
        )

        drawCircle(
            color = Color.White, radius = 2.dp.toPx(), center = selectedPoint
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FinancialChartPreview() {
    val sampleData = generateSampleData()
    var selectedPeriod by remember { mutableStateOf("6m") }

    MaterialTheme {
        FinancialChart(modifier = Modifier.fillMaxWidth(),
            data = sampleData,
            selectedPeriod = selectedPeriod,
            onPeriodSelected = { selectedPeriod = it })
    }
}
