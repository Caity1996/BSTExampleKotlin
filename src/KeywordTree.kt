class KeywordTree<T> {
    private inner class Node(
        val key: String,
        val items: MutableList<T> = mutableListOf(),
        var left: Node? = null,
        var right: Node? = null
    )

    private var root: Node? = null

    // Insert a value under a key (case-insensitive)
    fun insert(key: String, value: T) {
        val upperKey = key.uppercase()
        root = insertRecursive(root, upperKey, value)
    }

    private fun insertRecursive(node: Node?, key: String, value: T): Node {
        if (node == null) {
            val newNode = Node(key)
            newNode.items.add(value)
            return newNode
        }
        return when {
            key == node.key -> {
                node.items.add(value)
                node
            }

            key < node.key -> {
                node.left = insertRecursive(node.left, key, value)
                node
            }

            else -> {
                node.right = insertRecursive(node.right, key, value)
                node
            }
        }
    }

    // Search for all items associated with a key
    fun search(key: String): List<T> {
        val upperKey = key.uppercase()
        val node = searchRecursive(root, upperKey)
        return node?.items ?: emptyList()

    }

    private fun searchRecursive(node: Node?, key: String): Node? {
        if (node == null) return null
        return when {
            key == node.key -> node
            key < node.key -> searchRecursive(node.left, key)
            else -> searchRecursive(node.right, key)
        }
    }

    // Print all keys and their values in order
    fun printTree() {
        printInOrder(root)
    }

    private fun printInOrder(node: Node?) {
        if (node == null) return
        printInOrder(node.left)
        println("${node.key} → ${node.items}")
        printInOrder(node.right)
    }
}