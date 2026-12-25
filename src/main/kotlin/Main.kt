fun main() {
    val shapes: MutableList<String> = mutableListOf("triangle", "square", "circle")
    println("Original list: $shapes")

    shapes.add("line")
    println("List after adding line to it $shapes")

    shapes.remove("square")
    println("List after removing square from it $shapes")

    println("List has ${shapes.size} elements")

    println("Is square in the list: ${"square" in shapes}")
}