package day5

data class AppendWith(val number: Char): Button("append") {
    override fun performOperation(input: String): String {
        return input + number
    }
}
