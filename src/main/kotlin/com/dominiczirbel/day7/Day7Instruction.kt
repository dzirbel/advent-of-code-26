package com.dominiczirbel.day7

data class Day7Location(val x: Int, val y: Int) {
    operator fun plus(location: Day7Location) = Day7Location(x = x + location.x, y = y + location.y)
    operator fun minus(location: Day7Location) = Day7Location(x = x - location.x, y = y - location.y)
    operator fun times(scale: Int) = Day7Location(x = scale * x, y = scale * y)
    fun between(location: Day7Location) = Day7Location(x = (x + location.x) / 2, y = (y + location.y) / 2)
    override fun toString() = "$x,$y"
}

@JvmInline
value class Day7Id(val value: String) {
    init {
        check(value == value.uppercase())
    }
}

sealed interface Day7Instruction {
    val id: Day7Id

    data class Location(override val id: Day7Id, val location: Day7Location) : Day7Instruction
    data class Offset(override val id: Day7Id, val offset: Day7Location, val ref: Day7Id) : Day7Instruction
    data class Between(override val id: Day7Id, val ref1: Day7Id, val ref2: Day7Id) : Day7Instruction

    companion object {
        fun from(text: String): Day7Instruction {
            val words = text.split(' ')
            val id = Day7Id(words[0])
            check(words[1] == "is")

            if (words[2] == "at") {
                val (x, y) = words[3].split(',')
                return Location(id = id, location = Day7Location(x = x.toInt(), y = y.toInt()))
            }

            if (words[2] == "between") {
                val ref1 = Day7Id(words[3])
                check(words[4] == "and")
                val ref2 = Day7Id(words[5])
                return Between(id = id, ref1 = ref1, ref2 = ref2)
            }

            val (x, y) = words[2].split(',')
            check(words[3] == "from")
            val ref = Day7Id(words[4])
            return Offset(id = id, offset = Day7Location(x = x.toInt(), y = y.toInt()), ref = ref)
        }
    }
}
