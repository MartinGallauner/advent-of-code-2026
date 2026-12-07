package com.martingallauner.one

fun mostCommonProduct(List: List<Int>): Int {
    return List[0] * List[1] * List[2]
}

fun mostCommon(List: List<Int>): List<Int> {
    var hits = mutableMapOf<Int, Int>()
    for (item in List) {
        hits[item] = (hits[item] ?: 0) + 1
    }

    val results = hits.entries.sortedByDescending { it.value }

    return results.subList(0,3).map { it.key }

}

