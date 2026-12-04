enum class BatteryState(val percentage: Int)  {
    EMPTY(0),
    LOW(20),
    MEDIUM(50),
    HIGH(80),
    FULL(100)
}

data class Battery(val state: BatteryState)

fun main() {
    /*
    println("Battery Details:")
    val result = getBatteryDetails()
    result.forEach(::println)

    println("\nBattery High Levels:")
    val highLevels = getLevels(3)
    println(highLevels)

    println("\nBattery High Levels (enum version):")
    val highLevelsByState = getLevelsByState(BatteryState.HIGH)
    println(highLevelsByState)


    println("\nBatteries To Charge:")
    val batteriesToCharge = getBatteriesToCharge()
    println(batteriesToCharge)

    println("\nLow Battery Warnings:")
    val warnings = getLowBatteryWarnings()
    warnings.forEach(::println)
    */

    val batteries = randomBatteries(10)
    println("Original list:")
    println(batteries)

    println("\nSorted list:")
    println(sortBatteries(batteries))

    println("\nSorted list (no duplicates):")
    println(sortBatteriesWithDistinct(batteries))

}
fun randomBatteries(numberOfBatteries: Int): List<BatteryState> {
    return List(numberOfBatteries) {
        BatteryState.entries.random()
    }
}

fun sortBatteries(batteries: List<BatteryState>): List<BatteryState> {
    return batteries.sorted()
}

fun sortBatteriesWithDistinct(batteries: List<BatteryState>): List<BatteryState> {
    return sortBatteries(batteries).distinct()   //usar distinct para eliminar duplicados
}

private fun getLowBatteryWarnings(): List<String> {
    val warnings = BatteryState.entries
        .filterIndexed { _, state ->
            state.percentage < 60
        }
        .mapIndexed { index, state ->
            "Warning #$index: ${state.name} battery (${state.percentage}%)"
        }
    return warnings
}

private fun getBatteriesToCharge(): List<BatteryState> {
    val batteriesToCharge = BatteryState.entries.filterIndexed { index, state ->
        index % 2 == 1 && state.percentage < 30
    }
    return batteriesToCharge
}

private fun getLevels(level: Int): List<BatteryState> {
    val highLevels = BatteryState.entries.filterIndexed { index, _ ->
        index >= level
    }
    return highLevels
}

private fun getLevelsByState(level: BatteryState): List<BatteryState> {
    val highLevels = BatteryState.entries.filter {
        it >= level
    }
    return highLevels
}

private fun getBatteryDetails(): List<String> {
    val result = BatteryState.entries.mapIndexed { index, state ->
        "$index -> ${state.name} (${state.percentage}%)"
    }
    return result
}
