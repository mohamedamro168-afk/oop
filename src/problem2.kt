package androide


import kotlin.math.sqrt

open class GeometricObject(var color: String, var filled: Boolean) {

    constructor() : this("white", false)

    override fun toString(): String {
        return "Color: $color, Filled: $filled"
    }
}

fun main() {
    val t = Triangle(3.0, 4.0, 5.0)
    println(t)
    println("Area: ${t.getArea()}")
    println("Perimeter: ${t.getPerimeter()}")

    val r = Rectangle(4.0, 5.0, "red", true)
    println(r)
    println("Area: ${r.getArea()}")
    println("Perimeter: ${r.getPerimeter()}")
    println("Color: ${r.color}, Filled: ${r.filled}")

    val r2 = Rectangle()
    println(r2)
}

class Triangle(var side1: Double, var side2: Double, var side3: Double) : GeometricObject() {

    constructor() : this(1.0, 1.0, 1.0)

    fun getArea(): Double {
        val s = (side1 + side2 + side3) / 2
        return sqrt(s * (s - side1) * (s - side2) * (s - side3))
    }

    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}

class Rectangle(var width: Double, var height: Double, color: String, filled: Boolean) :
    GeometricObject(color, filled) {

    constructor() : this(1.0, 1.0, "white", false)

    fun getArea(): Double {
        return width * height
    }

    fun getPerimeter(): Double {
        return 2 * (width + height)
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"
    }
}