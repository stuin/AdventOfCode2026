package Event6_AOC2026

import java.io.File

fun main(args: Array<String>) {
    val reader = File(args[0])
    val lines = reader.readLines()

    var count = 0

    fun check(x: Int,y : Int) = y >= 0 && y < lines.size && x >= 0 && x <= lines[y].length && lines[y][x] == '#'

    for(y in lines.indices) {
        for(x in lines[y].indices) {
            if(lines[y][x] == '#') {
                var i = 1
                while(y+i < lines.size && x+i < lines[y].length) {
                    if(check(x + i,y) && check(x,y + i) && check(x + i,y + i))
                        count++

                    for(j in 1 until lines.size-y) {
                        if(check(x + i, y + j) && check(x - j, y + i) && check(x + i - j,y + i + j))
                            count++
                    }

                    i++
                }
            }
        }
    }
    println(count)
}