package day5

data object ToOctal: Button("to_octal") {
    override fun performOperation(input: String): String {
        return "%o".format(input.toInt())
    }
}
