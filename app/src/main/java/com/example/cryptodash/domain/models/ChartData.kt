package com.example.cryptodash.domain.models

data class ChartData(val value: Float, val timestamp: String)


fun generateSampleData(): List<ChartData> {
    val random = kotlin.random.Random(42)
    var baseValue = 100000f
    val dataPoints = mutableListOf<ChartData>()

    repeat(50) { index ->
        val change = (random.nextFloat() - 0.5f) * 10000f
        baseValue += change
        baseValue = baseValue.coerceAtLeast(50000f).coerceAtMost(200000f)

        dataPoints.add(
            ChartData(
                value = baseValue,
                timestamp = if (index == 49) "24 March" else "${index + 1} Mar"
            )
        )
    }

    return dataPoints
}
