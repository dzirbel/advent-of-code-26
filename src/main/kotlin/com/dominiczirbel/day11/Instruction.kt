package com.dominiczirbel.day11

data class Instruction(
    val add: Boolean, // if true, adding acc to amount; if false subtracting acc from amount
    val amount: Long,
    val condition: Condition?,
) {
    data class Condition(
        val greater: Boolean,
        val amount: Long,
    ) {
        val satisfyingRange: LongRange
            get() = if (greater) (amount + 1)..Long.MAX_VALUE else Long.MIN_VALUE..<amount

        val unsatisfyingRange: LongRange
            get() = if (greater) Long.MIN_VALUE..amount else amount..Long.MAX_VALUE

        fun check(acc: Long) = if (greater) acc > amount else acc < amount
    }

    fun evaluate(acc: Long): Long {
        if (condition != null && !condition.check(acc)) return acc
        return if (add) acc + amount else amount - acc
    }

    companion object {
        fun parse(line: String): Instruction {
            val words = line.split(' ')
            check(words[0] == "acc")
            check(words[1] == "=")

            val add: Boolean
            val amount: Long
            if (words[2] == "acc") {
                add = true
                check(words[3] == "+")
                amount = words[4].toLong()
            } else {
                add = false
                amount = words[2].toLong()
                check(words[3] == "-")
                check(words[4] == "acc")
            }

            val condition = if (words.size > 5) {
                check(words.size == 9)
                check(words[5] == "if")
                check(words[6] == "acc")
                val greater = when (words[7]) {
                    ">" -> true
                    "<" -> false
                    else -> throw IllegalArgumentException()
                }
                val amount = words[8].toLong()
                Condition(greater = greater, amount = amount)
            } else {
                null
            }

            return Instruction(add = add, amount = amount, condition = condition)
        }
    }
}
