package day5

data class DivideBy(val number: Char): Button("divide") {
    override fun performOperation(input: String): String {
        return (input.toInt() / number.digitToInt()).toString()
    }
}
