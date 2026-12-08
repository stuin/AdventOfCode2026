package Event6_AOC2026

import java.io.File

fun main(args: Array<String>) {
    val reader = File(args[0])
    val lines = reader.readLines().map { it.toInt() }

    val unique = lines.toSet()
    val frequency = unique.map { Pair(it, lines.count { i -> it == i }) }.sortedByDescending { it.second }

    println(frequency[0])
    println(frequency[1])
    println(frequency[2])

    println(frequency[0].first * frequency[1].first * frequency[2].first)

    //Part 2
    val frequency2 = frequency.reversed()

    println(frequency2[0])
    println(frequency2[1])
    println(frequency2[2])

    println(frequency2[0].first * frequency2[1].first * frequency2[2].first)
}