package academia.classes

class ExamDestinations(prefix: String, private val root: String) {
    private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
    fun index() = prefix
    fun structure() = "$prefix/structure"
    fun section(uid: String) = ExamSectionDestinations(this.prefix, "structure/$uid")
    fun instructions() = "$prefix/instructions"
    fun papers() = "$prefix/papers"
    fun paper(uid: String) = ExamPaperDestinations(this.prefix, "papers/$uid")
    fun routes() = "$root/*"
    fun isolated() = ExamDestinations("", root)
}