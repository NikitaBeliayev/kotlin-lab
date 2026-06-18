package my.customers.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import my.customers.data.ClientRepository
import my.customers.domain.model.Client
import my.customers.domain.model.ClientType

class CustomersViewModel(
    private val repository: ClientRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CustomersUiState())
    val uiState: StateFlow<CustomersUiState> = _uiState.asStateFlow()

    private val _effects = Channel<CustomersEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    init {
        handleIntent(CustomersIntent.LoadClients)
    }

    fun handleIntent(intent: CustomersIntent) {
        when (intent) {
            CustomersIntent.LoadClients -> loadClients(showRefreshMessage = false)
            CustomersIntent.RefreshClients -> loadClients(showRefreshMessage = true)
            is CustomersIntent.SearchChanged -> updateSearch(intent.query)
            is CustomersIntent.FilterChanged -> updateFilter(intent.filter)
            is CustomersIntent.ClientSelected -> selectClient(intent.client)
            CustomersIntent.ClientDeselected -> deselectClient()
            CustomersIntent.ErrorDismissed -> dismissError()
        }
    }

    private fun loadClients(showRefreshMessage: Boolean) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching { repository.getClients() }
                .onSuccess { clients ->
                    _uiState.update { state ->
                        val filtered = applyFilters(clients, state.searchQuery, state.selectedFilter)
                        state.copy(
                            isLoading = false,
                            allClients = clients,
                            displayedClients = filtered
                        )
                    }
                    if (showRefreshMessage) {
                        _effects.send(CustomersEffect.ShowSnackbar("Client list refreshed"))
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Failed to load clients"
                        )
                    }
                }
        }
    }

    private fun updateSearch(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                displayedClients = applyFilters(state.allClients, query, state.selectedFilter)
            )
        }
    }

    private fun updateFilter(filter: ClientFilter) {
        _uiState.update { state ->
            state.copy(
                selectedFilter = filter,
                displayedClients = applyFilters(state.allClients, state.searchQuery, filter)
            )
        }
    }

    private fun selectClient(client: Client) {
        _uiState.update { it.copy(selectedClient = client) }
    }

    private fun deselectClient() {
        _uiState.update { it.copy(selectedClient = null) }
    }

    private fun dismissError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private fun applyFilters(
        clients: List<Client>,
        query: String,
        filter: ClientFilter
    ): List<Client> {
        val normalizedQuery = query.trim().lowercase()

        return clients
            .filter { client ->
                when (filter) {
                    ClientFilter.ALL -> true
                    ClientFilter.REGULAR -> client.type == ClientType.REGULAR
                    ClientFilter.MEDIUM -> client.type == ClientType.MEDIUM
                    ClientFilter.PREMIUM -> client.type == ClientType.PREMIUM
                    ClientFilter.SPECIAL -> client.isSpecial
                }
            }
            .filter { client ->
                normalizedQuery.isEmpty() ||
                    client.name.lowercase().contains(normalizedQuery) ||
                    client.account.lowercase().contains(normalizedQuery) ||
                    client.phone.contains(normalizedQuery)
            }
    }
}
