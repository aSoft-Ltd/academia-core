package academia.classes

class ExamPaperDestinations(prefix: String, private val root: String) {
    private val prefix by lazy { if (prefix.isEmpty()) root else "$prefix/$root" }
    fun index() = prefix
    fun sections() = "$prefix/sections"
    fun section(uid: String) = ExamSectionDestinations(this.prefix, "sections/$uid")
    fun instructions() = "$prefix/instructions"
    fun markingScheme() = "$prefix/marking-scheme"
    fun routes() = "$root/*"
    fun isolated() = ExamPaperDestinations("", root)
}