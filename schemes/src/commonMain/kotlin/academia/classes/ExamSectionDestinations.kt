package academia.classes

import academia.classes.ClassesDestinations.ClassDestinations.SubjectDestinations.QuestionDestinations

class ExamSectionDestinations(prefix: String, private val root: String) {
    private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
    fun index() = prefix
    fun question(uid: String) = QuestionDestinations(this.prefix, "questions/$uid")
    fun routes() = "$root/*"
    fun isolated() = ExamSectionDestinations("", root)
}