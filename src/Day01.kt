import java.util.PriorityQueue

fun main() {

    fun solve(input: List<Int>, k: Int, order: Order): Long {
        val frequencies = mutableMapOf<Int, Int>()
        for (num in input) {
            frequencies[num] = (frequencies[num] ?: 0) + 1
        }

        val comparator: Comparator<Map.Entry<Int, Int>> = when (order) {
            Order.LARGEST -> compareByDescending { it.value }
            Order.SMALLEST -> compareBy { it.value }
        }

        val heap = PriorityQueue(k + 1, comparator)

        for (entry in frequencies) {
            heap.offer(entry)
            if (heap.size > k) {
                heap.poll()
            }
        }

        var result = 1L
        while (heap.isNotEmpty()) {
            result *= heap.poll().key
        }

        return result
    }

    fun part1(input: List<String>): Long {
        val ids = input.mapNotNull { it.toIntOrNull() }
        return solve(ids, 3, Order.SMALLEST)
    }

    fun part2(input: List<String>): Long {
        val ids = input.mapNotNull { it.toIntOrNull() }
        return solve(ids, 3, Order.LARGEST)
    }

    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276L)
    check(part2(testInput) == 193050L)

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}

enum class Order {
    SMALLEST, LARGEST
}