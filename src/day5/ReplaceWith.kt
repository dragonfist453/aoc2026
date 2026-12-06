package day5

data class ReplaceAWithB(val numberA: Char, val numberB: Char): Button("replaceWith") {
    override fun performOperation(input: String): String {
        return input.replace(numberA, numberB)
    }
}
