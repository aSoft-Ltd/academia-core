package academia.authentication

import kotlinx.serialization.Serializable

@Serializable
data class SignInParams(
    var email: String?,
    var password: String?
)