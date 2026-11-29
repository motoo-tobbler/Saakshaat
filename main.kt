fun main() {
    val class1 = Classroom("meow");
    val subs = Courses()
    println(class1.classname())

    with (subs) {
        addCourse("Major 1: Data Structures and Algorithms", "Computer Science", "CSC-202", "Potrika", 1)
        addCourse("Major 2: Web Technologies", "Computer Science", "CSC-207", "Dengui Colony", 1)
        addCourse()
        deleteCourse(2)
        // deleteCourse(3)
        printSubs()
        // printCourseByIndex(3)
        editCourseByIndex(1, teacher = "Dangui Colony")
        printCourseByIndex(1)
        println("\n\n")
        val tt = TimeTable()
        with(tt.schedule) {
            put("mon", null)
            put("tue", null)
            put("wed", null)
            put("thu", null)
            put("fri", null)
            put("sat", null)
            put("sun", null)
        }

        tt.addLecture("mon", 0)
    }
}
