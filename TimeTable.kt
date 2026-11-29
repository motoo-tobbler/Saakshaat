data class Lecture(
    val course: Course? = null,
    val iHour: Int, val iMin: Int,
    val fHour: Int, val fMin: Int,
    val practical: Boolean,
    val batch: Int,
    val room: String,
    val teacher: String,
    val overlap: Boolean,
    val countsFrom: Int, // Has to be date value
)

class TimeTable {
    //lectures in a week
    val schedule = mutableMapOf<String, MutableList<Lecture>?>();


    fun defineLecture(
        course: Course? = null,
        iHour: Int = 0, iMin: Int = 0,
        fHour: Int = 0, fMin: Int = 0,
        practical: Boolean = false,
        batch: Int = 0,
        room: String = "Roomless",
        teacher: String = "",
        overlap: Boolean = false,
        countsFrom: Int /* Has to be date value) */) {
    }

    fun addLecture(day: String = "sun" /* 0 -> sunday */, index: Int = 0, lec: Lecture? = null) {
        if (schedule.isEmpty()) {
            with(schedule) {
                put("mon", null)
                put("tue", null)
                put("wed", null)
                put("thu", null)
                put("fri", null)
                put("sat", null)
                put("sun", null)
            }
        }
        if (index in schedule[day]?.indices) {
            print(schedule[day][index])
        }
    }
}
