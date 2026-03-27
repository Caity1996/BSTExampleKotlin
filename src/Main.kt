fun main() {
    val tree = KeywordTree<String>()
    tree.insert("apple", "🍎")
    tree.insert("banana", "🍌")
    tree.insert("apple", "🍏")
    tree.insert("cherry", "🍒")
    println("Search for 'apple': ${tree.search("apple")}") // [🍎, 🍏]
    println("Search for 'grape': ${tree.search("grape")}") // []
    println("\nTree contents:")
    tree.printTree()

    val result = tree.search("apple")
    println("\n" + result) // Output: [🍎, 🍏]
    println("\n" + tree.search("grape")) // Output: []

    val peopleTree = KeywordTree<Person>()
    peopleTree.insert("alice", Person("Alice", 30))
    peopleTree.insert("bob", Person("Bob", 25))
    peopleTree.insert("alice", Person("Alice", 22))
    val matches = peopleTree.search("alice")
    println("\n" + matches)
}