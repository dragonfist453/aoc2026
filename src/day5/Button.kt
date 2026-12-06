package day5

sealed class Button(val name: String) {
    companion object {
        fun fromString(str: String): Button {
            return when {
                str.matches(Regex("\\[[\\d]\\]")) -> AppendWith(str.elementAt(1))
                str.matches(Regex("\\[\\*[\\d]\\]")) -> MultiplyBy(str.elementAt(2))
                str.matches(Regex("\\[/[\\d]\\]")) -> DivideBy(str.elementAt(2))
                str.matches(Regex("\\[[\\d]->[\\d]\\]")) -> ReplaceAWithB(str.elementAt(1), str.elementAt(4))
                str.matches(Regex("\\[oct\\]")) -> ToOctal
                str.matches(Regex("\\[bksp\\]")) -> Backspace
                else -> throw IllegalArgumentException("Unknown button input: $str")
            }
        }
    }

    abstract fun performOperation(input: String): String
}