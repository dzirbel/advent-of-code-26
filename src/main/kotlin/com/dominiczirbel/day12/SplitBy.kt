package com.dominiczirbel.day12

// TODO make this an operator on Sequence?
fun <T> List<T>.splitBy(vararg values: T): Sequence<List<T>> {
    val list = this
    return sequence {
        var j = -1
        val split = mutableListOf<T>()

        for (i in list.indices) {
            if (list[i] == values[j + 1]) {
                j++
                if (j == values.lastIndex) {
                    if (split.isNotEmpty()) {
                        yield(split.toList())
                        split.clear()
                    }
                    j = -1
                }
            } else {
                if (j >= 0) {
                    split.addAll(values.take(j + 1))
                    j = -1
                }

                split += list[i]
            }
        }

        if (split.isNotEmpty()) yield(split.toList())
    }
}
