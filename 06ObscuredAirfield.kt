package Event6_AOC2026

import java.io.File
import kotlin.math.max
import kotlin.math.sqrt

fun main(args: Array<String>) {
    val reader = File(args[0])
    val lines = reader.readLines()

    //Convert input to list of pairs, duplicated for first and second
    val instructions = lines.flatMap { line ->
        val s = line.split("-")
        val p = s[1].split(",").map { Pair(s[0].toInt(), it.toInt()) }
        p + p.map { Pair(it.second, it.first) }
        //p
    }

    //println(instructions)

    //Find last light and size
    val last = max(instructions.maxOf { it.first }, instructions.maxOf { it.second })
    println(last)

    val lights = 1..last
    println(lights.last())

    val layers = sqrt(lights.last().toDouble()).toInt()/2
    println(layers)

    //List of connections to each light
    val connections = lights.map { light -> instructions.filter { it.first == light }.map { it.second} }
    println(connections)
    println(connections.size)

    //Count each lights connections to separate edges
    var counts = connections.map { if(it.size == 4) 0 else it.size - 1 }
    println(counts)

    //Count how far from edge
    for(l in 0 until layers) {
        counts = counts.mapIndexed { index,count -> if(count > 0) count else {
            val c = connections[index].map { counts[it-1] }.filter { it > 0 }
            if(c.isNotEmpty()) c.min()+1 else 0
        } }
        //println(counts)
    }
    println(counts)

    val m = counts.max()
    println(m)
    println(counts.indexOf(m) + 1)

    //Part 2 needs full grid
}