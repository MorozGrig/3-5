fun main() {
    val words = listOf("eat", "tea", "tan", "ate", "nat", "bat")
    val grouped = words.groupBy { word ->
        word.toCharArray().sorted().joinToString("")
    }
    for ((key, group) in grouped) {
        println(group)
    }
}