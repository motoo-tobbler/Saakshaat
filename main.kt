fun main() {
    val class1 = Classroom("meow");
    val subs = Courses()
    println(class1.classname())

    with (subs) {
        addCourse("Major 1: Data Structures and Algorithms", "CSC-202", "Potrika", 1)
        addCourse("Major 2: Web Technologies", "CSC-207", "Dengui Colony", 1)
        addCourse()
        deleteCourse(2)
        // deleteCourse(3)
        printSubs()
        // printCourseByIndex(3)
        editCourseByIndex(1, teacher = "Dangui Colony")
        printCourseByIndex(1)
    }
}
