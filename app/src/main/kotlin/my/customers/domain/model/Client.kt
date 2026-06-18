package my.customers.domain.model

enum class ClientType {
    REGULAR,
    MEDIUM,
    PREMIUM
}

data class Client(
    val id: String,
    val name: String,
    val account: String,
    val phone: String,
    val type: ClientType,
    val assistantPhone: String? = null
) {
    fun cashbackForDays(days: Int): Double? =
        if (type == ClientType.MEDIUM) days * 15.0 else null

    val isSpecial: Boolean
        get() = type == ClientType.MEDIUM || type == ClientType.PREMIUM
}
