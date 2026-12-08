package day7

data class Fixed(override val tag: String, val coordinate: Coordinate): Instruction("fixed") {
    override fun getCoordinate(map: Map<String, Instruction>): Coordinate = coordinate
}
