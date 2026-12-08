package day7

data class Relative(override val tag: String, val offset: Coordinate, val fromTag: String): Instruction("relative") {
    override fun getCoordinate(map: Map<String, Instruction>): Coordinate {
        return map[fromTag]!!.getCoordinate(map) + offset
    }
}
