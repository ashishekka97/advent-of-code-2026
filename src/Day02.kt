fun main() {

    val waypoints = listOf('r', 'o', 'y', 'g', 'b', 'v')
    val waypointMap = waypoints.mapIndexed { index, ch -> ch to index }.toMap()

    fun part1(input: String): Int {
        var current = 0
        var distance = 0

        for (c in input) {
            val next = waypointMap[c]!!
            distance += (next - current - 1).mod(waypoints.size) + 1
            current = next
        }

        return distance
    }

    fun part2(input: String): Int {
        val frequencyMap = mutableMapOf<Int, Int>()
        for (c in input) {
            val key = waypointMap[c]!!
            frequencyMap[key] = frequencyMap.getOrDefault(key, 0).plus(1)
        }

        var totalDistance = 0
        var current = 0
        while (frequencyMap.isNotEmpty()) {
            var distance = waypoints.size
            var nextTarget = (current + distance) % waypoints.size

            while (!frequencyMap.containsKey(nextTarget)) {
                distance--
                nextTarget = (current + distance) % waypoints.size
            }

            current = nextTarget

            if (frequencyMap[nextTarget]!! > 1) {
                frequencyMap[nextTarget] = frequencyMap[nextTarget]!!.minus(1)
            } else {
                frequencyMap.remove(nextTarget)
            }
            totalDistance += distance
        }

        return totalDistance
    }

    check(part1("obbvb") == 16)
    check(part2("rybryb") == 32)

    readInput("Day02_test").forEach {
        part2(it).println()
    }

    println("Results:")

    readInput("Day02").forEach {
        part1(it).println()
        part2(it).println()
    }
}
