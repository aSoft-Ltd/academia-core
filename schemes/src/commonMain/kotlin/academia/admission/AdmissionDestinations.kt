package academia.admission

import academia.admission.bulk.ReviewDestinations

class AdmissionDestinations(prefix: String, private val root: String) {
    private val prefix by lazy { if (prefix.isEmpty()) "" else "$prefix/$root" }
    fun home() = prefix
    fun invited() = "$prefix/invited"
    val invited by lazy { ReviewDestinations(this.prefix, "invited") }
    fun attended() = "$prefix/attended"
    val attended by lazy { ReviewDestinations(this.prefix, "attended") }
    fun booked() = "$prefix/booked"
    val booked by lazy { ReviewDestinations(this.prefix, "booked") }
    fun enrolled() = "$prefix/enrolled"
    val enrolled by lazy { ReviewDestinations(this.prefix, "enrolled") }
    fun admitted() = "$prefix/admitted"
    val admitted by lazy { ReviewDestinations(this.prefix, "admitted") }
    fun rejected() = "$prefix/rejected"
    val rejected by lazy { ReviewDestinations(this.prefix, "rejected") }
    fun reminded() = "$prefix/reminded"
    val reminded by lazy { ReviewDestinations(this.prefix, "reminded") }
    fun adverts() = "$prefix/adverts"
    fun applicants() = "$prefix/applicants"
    fun opportunities() = "$prefix/opportunities"
    fun applicant(uid: String) = ApplicantDestinations(this.prefix, "applicants/$uid")
    val guardian by lazy { GuardianDestinations(this.prefix, "guardians") }
    val opportunity by lazy { OpportunityDestinations(this.prefix, "opportunity") }
    fun isolated() = AdmissionDestinations("", root)
    fun routes() = "$root/*"
}