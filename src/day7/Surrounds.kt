package day7

data class Surrounds(override val tag: String, val inBetween: String, val partner: String): Instruction("surrounds") {
    override fun getCoordinate(map: Map<String, Instruction>): Coordinate {
        val inBetweenCoordinate = map[inBetween]!!.getCoordinate(map)
        val partnerCoordinate = map[partner]!!.getCoordinate(map)

        return inBetweenCoordinate * 2 - partnerCoordinate
    }
}
