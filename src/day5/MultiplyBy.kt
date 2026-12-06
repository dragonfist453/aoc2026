package day5

data class MultiplyBy(val number: Char): Button("multiply") {
    override fun performOperation(input: String): String {
        return (input.toInt() * number.digitToInt()).toString()
    }
}
