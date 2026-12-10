fun main() {
    val readOnlyList = listOf("triangle", "cycle", "circle")
    println(readOnlyList)

    val shapes: MutableList<String> = mutableListOf("triangle", "line")
    println(shapes)
}