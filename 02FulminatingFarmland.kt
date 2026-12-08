package Event6_AOC2026

import java.io.File

fun main(args: Array<String>) {
    val reader = File(args[0])
    val line = reader.readLines()[0]

    //Part 2: Sort letters by key
    val order = "rvbgyo"
    val line2 = line.toList().sortedWith { first,second -> order.indexOf(first) - order.indexOf(second) }
    println(line2)

    //Part 1
    val pattern = "roygbv"
    println("0 r")

    var distance = 0
    for(c in line2) {
        val i = pattern.indexOf(c)
        val d = distance
        distance += 1
        distance += i - (distance % 6)
        if(distance <= d)
            distance += 6

        print("$distance ${distance - d} ")
        println(pattern[distance % 6])
    }


}