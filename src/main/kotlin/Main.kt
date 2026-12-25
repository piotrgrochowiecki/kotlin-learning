fun main() {
    val fruit: MutableSet<String> = mutableSetOf("apple", "banana", "cherry")

    println("Mutable set before $fruit")

    fruit.add("orange")

    println("Mutable set after modification $fruit")

    val lockedFruit: Set<String> = fruit
    println("Locked set has ${lockedFruit.size}")
}