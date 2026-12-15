package shape
fun main() {
    val shapes = mutableListOf<Shape>()

    shapes.add(Rectangle("red", 5, 4))
    shapes.add(Triangle("blue", 6, 3))

    for (shape in shapes) {
        println(shape)
        println("Area: ${shape.getArea()}")
    }
}

abstract class Shape(var color: String) {

    abstract fun getArea(): Double

    override fun toString(): String {
        return "Shape with color $color"
    }
}

class Rectangle(color: String, var length: Int, var width: Int) : Shape(color) {

    override fun getArea(): Double {
        return (length * width).toDouble()
    }

    override fun toString(): String {
        return "Rectangle: color = $color, length = $length, width = $width"
    }
}

class Triangle(color: String, var base: Int, var height: Int) : Shape(color) {

    override fun getArea(): Double {
        return 0.5 * base * height
    }

    override fun toString(): String {
        return "Triangle: color = $color, base = $base, height = $height"
    }
}