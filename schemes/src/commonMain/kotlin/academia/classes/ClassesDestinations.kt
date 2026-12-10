package academia.classes

import academia.attendance.AttendanceDestinations
import academia.attendance.AttendancesDestinations

class ClassesDestinations(prefix: String, private val root: String) {
    private val prefix by lazy { if (prefix.isEmpty()) "" else "$prefix/$root" }
    fun index() = prefix
    fun detail(uid: String) = ClassDestinations(this.prefix, uid)

    fun routes() = "$root/*"
    fun isolated() = ClassesDestinations("", root)

    class ClassDestinations(prefix: String, private val root: String) : ClassUnitDestinations {
        private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
        fun index() = prefix
        fun students() = "$prefix/students"
        override fun streams() = streams(isOnboarding = false)
        fun streams(isOnboarding: Boolean) = "$prefix/streams?isOnboarding=$isOnboarding"
        override fun stream(uid: String) = StreamDestinations(this.prefix, "streams/$uid")

        override fun subjects() = "$prefix/subjects"
        override fun subject(uid: String) = SubjectDestinations(this.prefix, "subjects/$uid")

        fun teachers() = "$prefix/teachers"
        fun attendance() = "$prefix/attendance"
        fun attendance(uid: String) = AttendanceDestinations(this.prefix, "attendance/$uid")

        fun routes() = "$root/*"
        fun isolated() = ClassDestinations("", root)

        class SubjectDestinations(prefix: String, private val root: String) {
            private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
            fun index() = prefix
            fun students() = "$prefix/students"
            fun topics() = "$prefix/topics"
            fun topic(uid: String) = TopicDestinations(this.prefix, "topics/$uid")

            fun periods() = "$prefix/periods"
            fun period(uid: String) = PeriodDestinations(this.prefix, "periods/$uid")

            fun attendance() = "$prefix/attendance"
            fun questions() = "$prefix/questions"
            fun question(uid: String) = QuestionDestinations(this.prefix, "questions/$uid")
            fun exams() = "$prefix/exams"
            fun exam(uid: String) = ExamDestinations(this.prefix, "exams/$uid")
            fun routes() = "$root/*"
            fun isolated() = SubjectDestinations("", root)

            class QuestionDestinations(prefix: String, private val root: String) {
                private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
                fun index() = prefix
                fun part(uid: String) = PartDestinations(this.prefix, "parts/$uid")
                fun routes() = "$root/*"
                fun isolated() = QuestionDestinations("", root)

                class PartDestinations(prefix: String, private val root: String) {
                    private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
                    fun index() = prefix
                    fun routes() = "$root/*"
                    fun isolated() = PartDestinations("", root)
                }
            }

            class PeriodDestinations(prefix: String, private val root: String) {
                private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
                fun index() = prefix
                fun plan() = PlanDestinations(this.prefix, "plan")

                fun lesson(uid: String) = LessonDestinations(this.prefix, "lessons/$uid")

                fun routes() = "$root/*"
                fun isolated() = PeriodDestinations("", root)

                class PlanDestinations(prefix: String, private val root: String) {
                    private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
                    fun index() = prefix
                    fun routes() = "$root/*"
                    fun isolated() = PlanDestinations("", root)
                }

                class LessonDestinations(prefix: String, private val root: String) {
                    private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
                    fun index() = prefix
                    fun lessonPlan() = "$prefix/lesson-plan"
                    fun lessonDevelopment() = "$prefix/lesson-development"
                    fun remarks() = "$prefix/remarks"
                    fun attendance() = "$prefix/attendance"
                    fun routes() = "$root/*"
                    fun isolated() = LessonDestinations("", root)
                }
            }

            class TopicDestinations(prefix: String, private val root: String) {
                private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
                fun index() = prefix
                fun subtopics() = "$prefix/subtopics"
                fun sessions() = "$prefix/sessions"
                fun session(uid: String) = PeriodDestinations(this.prefix, "sessions/$uid")
                fun plans() = "$prefix/plans"
                fun questions() = "$prefix/questions"
                fun question(uid: String) = QuestionDestinations(this.prefix, "questions/$uid")
                fun exams() = "$prefix/exams"
                fun attendance() = "$prefix/attendance"
                fun subtopic(uid: String) = SubtopicDestinations(this.prefix, "subtopics/$uid")

                fun routes() = "$root/*"
                fun isolated() = TopicDestinations("", root)

                class SubtopicDestinations(prefix: String, private val root: String) {
                    private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
                    fun index() = prefix
                    fun generalPlan() = "$prefix/general-plan"
                    fun lessonDevelopment() = "$prefix/lesson-development"
                    fun plans() = "$prefix/plans"
                    fun sessions() = "$prefix/sessions"
                    fun session(uid: String) = PeriodDestinations(this.prefix, "sessions/$uid")
                    fun questions() = "$prefix/questions"
                    fun exams() = "$prefix/exams"
                    fun attendance() = "$prefix/attendance"
                    fun routes() = "$root/*"
                    fun isolated() = SubtopicDestinations("", root)
                }
            }
        }

        class StreamDestinations(prefix: String, private val root: String) {
            private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
            fun index() = prefix
            fun students() = "$prefix/students"
            fun subjects() = "$prefix/subjects"
            fun teachers() = "$prefix/teachers"
            fun attendance() = AttendancesDestinations(prefix, "attendance")

            fun fees() = "$prefix/fees"
            fun routes() = "$root/*"
            fun isolated() = StreamDestinations("", root)
        }
    }
}