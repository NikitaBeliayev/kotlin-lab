package my.customers.mvi

import my.customers.domain.model.Client
import my.customers.domain.model.ClientType

data class CustomersUiState(
    val isLoading: Boolean = true,
    val allClients: List<Client> = emptyList(),
    val displayedClients: List<Client> = emptyList(),
    val searchQuery: String = "",
    val selectedFilter: ClientFilter = ClientFilter.ALL,
    val selectedClient: Client? = null,
    val errorMessage: String? = null
)

enum class ClientFilter(val label: String) {
    ALL("All"),
    REGULAR("Regular"),
    MEDIUM("Medium"),
    PREMIUM("Premium"),
    SPECIAL("Special")
}

sealed interface CustomersIntent {
    data object LoadClients : CustomersIntent
    data object RefreshClients : CustomersIntent
    data class SearchChanged(val query: String) : CustomersIntent
    data class FilterChanged(val filter: ClientFilter) : CustomersIntent
    data class ClientSelected(val client: Client) : CustomersIntent
    data object ClientDeselected : CustomersIntent
    data object ErrorDismissed : CustomersIntent
}

sealed interface CustomersEffect {
    data class ShowSnackbar(val message: String) : CustomersEffect
}
