package day5

data object Backspace: Button("backspace") {
    override fun performOperation(input: String): String {
        return if (input.length <= 1) "0" else input.dropLast(1)
    }
}
