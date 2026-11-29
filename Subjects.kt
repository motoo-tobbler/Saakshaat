private data class Course(
    val name: String,               // course name
    val subject: String,            // subject of course
    val code: String,               // course code (e.g. CSC-202)
    val teacher: String,            // course teacher
    val type: Int,                  // 0 = none, 1 = major, 2 = minor, 3 = mc, 4 = sec, 5 = aec, 6 = vac
    val minAttendancePercent: Int,  // (e.g. 50% per course)
    val countedBy: Int              // [date of counting that course]
)

class Courses {
    private val subs = mutableListOf<Course>()

    fun addCourse(name: String = "Unnamed",
                   subject: String = "Unassigned",
                   code: String = "ABC-123",
                   teacher: String = "Ant",
                   type: Int = 0,
                   minAttendancePercent: Int = 50,
                   countedBy: Int = 0) {
        subs.add(Course(name, subject, code, teacher, type, minAttendancePercent, countedBy))
    }

    fun editCourseByIndex(i: Int,
                           name: String? = null,
                           subject: String? = null,
                           code: String? = null,
                           teacher: String? = null,
                           type: Int? = null,
                           minAttendancePercent: Int? = null,
                           countedBy: Int? = null) {
        if (i in subs.indices) {
            val x = subs[i]

            subs[i] = x.copy(name = name ?: x.name,
                            subject: subject ?= x.subject,
                            code = code ?: x.code,
                            teacher = teacher ?: x.teacher,
                            type = type ?: x.type,
                            minAttendancePercent = minAttendancePercent ?: x.minAttendancePercent,
                            countedBy = countedBy ?: x.countedBy)

        } else
            println("[ERROR]\tCourse with i: $i not found.")
    }

    fun deleteCourse(i: Int) { if (i in subs.indices) subs.removeAt(i) else println("[ERROR]\tCourse with i: $i not found.") }
    val printCourseByIndex = {i: Int -> if (i in subs.indices) println(subs[i]) else println("[ERROR]\tCourse with index: $i not found.")}

    fun printSubs() {
        println("---------------------------------------\nIndex\t|\tCourse\n--------|------------------------------")

        subs.forEachIndexed {
            i, s -> println("$i:\t|\t$s")
        }

        println("________|______________________________")
    }
}

