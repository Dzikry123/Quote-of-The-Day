package com.example.quoteoftheday.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quoteoftheday.data.utils.handleResponse
import com.example.quoteoftheday.domain.model.Quote
import com.example.quoteoftheday.domain.usecases.QuoteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val useCase: QuoteUseCase
) : ViewModel() {

    private val _state =
        MutableStateFlow(QuoteFavoriteState())

    val state = _state.asStateFlow()

    init {
        getAllFavoriteQuotes()
    }

    private fun getAllFavoriteQuotes() =
        viewModelScope.launch {

            useCase.getFavoriteQuotes()
                .handleResponse(
                    onError = { e ->
                        _state.update {
                            it.copy(
                                error = e?.message,
                                isLoading = false
                            )
                        }
                    },
                    onLoading = {
                        _state.update {
                            it.copy(
                                error = null,
                                isLoading = true
                            )
                        }
                    }
                ) { quotes ->

                    _state.update {
                        it.copy(
                            favoriteQuotes = quotes,
                            error = null,
                            isLoading = false
                        )
                    }
                }
        }

    fun deleteFavoriteQuote(
        quote: Quote
    ) = viewModelScope.launch {
        useCase.deleteFavoriteQuote(quote)
    }
}

data class QuoteFavoriteState(
    val favoriteQuotes: List<Quote> = emptyList(),
    val error: String? = null,
    val isLoading: Boolean = false
)