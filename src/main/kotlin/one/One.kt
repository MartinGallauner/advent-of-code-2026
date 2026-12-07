package com.martingallauner.one

fun mostCommonProduct(input: List<Int>): Int {
    val mostCommon = mostCommon(input)
    return mostCommon[0] * mostCommon[1] * mostCommon[2]
}

fun mostCommon(List: List<Int>): List<Int> {
    var hits = mutableMapOf<Int, Int>()
    for (item in List) {
        hits[item] = (hits[item] ?: 0) + 1
    }

    val results = hits.entries.sortedByDescending { it.value }

    return results.subList(0,3).map { it.key }

}

