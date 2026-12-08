package day7

data class Coordinate(val x: Int, val y: Int) {
    operator fun plus(other: Coordinate) = Coordinate(x + other.x, y + other.y)
    operator fun minus(other: Coordinate) = Coordinate(x - other.x, y - other.y)
    operator fun times(scalar: Int) = Coordinate(x * scalar, y * scalar)
    operator fun div(scalar: Int) = Coordinate(x / scalar, y / scalar)
    operator fun unaryMinus() = Coordinate(-x, -y)
}