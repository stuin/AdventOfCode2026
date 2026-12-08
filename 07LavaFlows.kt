package Event6_AOC2026

import java.io.File

var lines = listOf<Pair<String,String>>()
val forceReverse = mutableSetOf<List<String>>()
val used = mutableSetOf<Pair<String, String>>()
val found = mutableMapOf<String, Pair<Int,Int>>()

fun locate(name: String, tabs: String) : Pair<Int,Int> {
    if(found.containsKey(name))
        return found.getOrDefault(name,Pair(0,0))

    val definitions = lines.filter { it.first == name }
    for(definition in definitions) {
        if(!used.contains(definition)) {
            used.add(definition)
            val def = definition.second.split(" ")
            val out = eval(def, name,tabs)
            if(out != Pair(0,0)) {
                found[name] = out
                return out
            }
        } else
            println("$tabs Skip $definition")
    }

    val reverse = lines.filter { it.second.contains(" $name")}
    for(reverseDef in reverse) {
        if(!used.contains(reverseDef)) {
            used.add(reverseDef)
            val out = reverseEval(reverseDef, name,tabs,listOf())
            if(out != Pair(0,0)) {
                found[name] = out
                return out
            }
        } else
            println("$tabs Skip $reverseDef")
    }

    println("ERROR locate")
    return Pair(0,0)
}

fun reverseEval(reverse: Pair<String, String>, name: String, tabs: String, forced: List<String>) : Pair<Int, Int> {
    println("$tabs Reverse $name: $reverse")
    val def = reverse.second.split(" ")
    if(def[1] == "from") {
        println()
        val from = locate(reverse.first,"$tabs  ")
        if(from == Pair(0,0))
            return Pair(0,0)
        val numbers = def[0].split(",")
        val distance = Pair(numbers[0].toInt(),numbers[1].toInt())
        val out = Pair(from.first + distance.first,from.second + distance.second)
        println("$tabs $name is $distance from $from at $out")
        return out
    } else if(def[0] == "between" && def[3] == name) {
        println()
        val first = locate(def[1],"$tabs  ")
        val second = locate(reverse.first,"$tabs  ")
        if(first == Pair(0,0) || second == Pair(0,0))
            return Pair(0,0)
        val distance = Pair((first.first - second.first) * 2, (first.second - second.second) * 2)
        val out = Pair(second.first + distance.first, second.second + distance.second)
        println("$tabs $name is past $first and $second at $out")
        return out
    } else if(def[0] == "between" && def[1] == name) {
        println()
        val first = locate(reverse.first,"$tabs  ")
        val second = locate(def[3],"$tabs  ")
        if(first == Pair(0,0) || second == Pair(0,0))
            return Pair(0,0)
        val distance = Pair((first.first - second.first) * 2, (first.second - second.second) * 2)
        val out = Pair(second.first + distance.first, second.second + distance.second)
        println("$tabs $name is past $first and $second at $out")
        return out
    }

    println("ERROR reverse $name")
    return Pair(0,0)
}

fun eval(def: List<String>, name: String,tabs: String) : Pair<Int, Int> {
    print("$tabs Locate $name: $def: ")

    if(def[0] == "at") {
        val numbers = def[1].split(",")
        val out = Pair(numbers[0].toInt(), numbers[1].toInt())
        println("$out")
        return out
    } else if(def[0] == "between") {
        println()
        val first = locate(def[1],"$tabs  ")
        val second = locate(def[3],"$tabs  ")
        if(first == Pair(0,0) || second == Pair(0,0))
            return Pair(0,0)
        val distance = Pair((first.first - second.first) / 2, (first.second - second.second) / 2)
        val out = Pair(second.first + distance.first, second.second + distance.second)
        println("$tabs $name is between $first and $second at $out")
        return out
    } else if(def[1] == "from") {
        println()
        val from = locate(def[2],"$tabs  ")
        if(from == Pair(0,0))
            return Pair(0,0)
        val numbers = def[0].split(",")
        val distance = Pair(numbers[0].toInt(), numbers[1].toInt())
        val out = Pair(from.first + distance.first, from.second + distance.second)
        println("$tabs $name is $distance from $from at $out")
        return out
    }
    println("ERROR with $name")
    return Pair(0,0)
}

fun main(args: Array<String>) {
    val reader = File(args[0])
    lines = reader.readLines().map { Pair(it.split(" is ")[0], it.split(" is ")[1]) }

    val target = lines.find { it.first == "SHOVEL" }
    if(target == null)
        return

    //Part 1
    println("SHOVEL: $target")
    //val shovel = locate("SHOVEL", "")
    //println("${shovel.first},${shovel.second}")
    println()

    //Part 2
    val x = locate("X", "")
    println("${x.first},${x.second}")

    //Needs more work deciding which rule to use
}