package androide

fun main() {
    val s = Student("Ahmed", "Cairo")
    println(s)
    s.addCourseGrade("Math", 90)
    s.addCourseGrade("Physics", 80)
    s.printGrades()
    println("Average: ${s.getAverageGrades()}")

    val t = Teacher("Mona", "Giza")
    println(t)
    println(t.addCourse("Math"))
    println(t.addCourse("Math"))
    println(t.removeCourse("Math"))
    println(t.removeCourse("Math"))
}

open class Person(var name: String, var address: String) {

    override fun toString(): String {
        return "$name($address)"
    }
}

class Student(name: String, address: String) : Person(name, address) {

    var numCourses = 0
    val courses = mutableListOf<String>()
    val grades = mutableListOf<Int>()

    override fun toString(): String {
        return "Student: $name($address)"
    }

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for (i in 0 until numCourses) {
            println("${courses[i]}: ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        if (numCourses == 0) return 0.0
        var sum = 0
        for (g in grades) {
            sum += g
        }
        return sum.toDouble() / numCourses
    }
}

class Teacher(name: String, address: String) : Person(name, address) {

    var numCourses = 0
    val courses = mutableListOf<String>()

    override fun toString(): String {
        return "Teacher: $name($address)"
    }

    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) return false
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) return false
        courses.remove(course)
        numCourses--
        return true
    }
}