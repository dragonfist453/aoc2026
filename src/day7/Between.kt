package day7

data class Between(override val tag: String, val first: String, val second: String): Instruction("between") {
    override fun getCoordinate(map: Map<String, Instruction>): Coordinate {
        val firstCoordinate = map[first]!!.getCoordinate(map)
        val secondCoordinate = map[second]!!.getCoordinate(map)

        return (firstCoordinate + secondCoordinate)/2
    }
}
