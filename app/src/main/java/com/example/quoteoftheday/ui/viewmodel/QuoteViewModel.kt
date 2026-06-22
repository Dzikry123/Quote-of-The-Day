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
class QuoteViewModel @Inject constructor(
    private val useCase: QuoteUseCase
): ViewModel() {
    private val _state = MutableStateFlow(QuoteState())
    val state = _state.asStateFlow()


    init {
        getQuoteOfTheDay()
    }

    fun getQuoteOfTheDay() {
        viewModelScope.launch {
            useCase.getQuoteOfTheDay().handleResponse(
                onError = { e->
                    _state.update {
                        it.copy(
                            isError = e?.message,
                            isLoading = false,
                            isSuccess = false
                        )
                    }
                },
                onLoading = {
                    _state.update {
                        it.copy(
                            isError = null,
                            isLoading = true,
                            isSuccess = false
                        )
                    }
                }
            ) { quote ->
                _state.update {
                    it.copy(
                        isError = null,
                        isLoading = false,
                        isSuccess = true,
                        quote = quote
                    )
                }
            }
        }
    }

    fun saveFavoriteQuote(
        quote: Quote
    ) {
        viewModelScope.launch {
            useCase.saveFavoriteQuote(quote)
        }
    }
}

data class QuoteState(
    val quote: Quote? = null,
    val isSuccess: Boolean? = false,
    val isError : String? = null,
    val isLoading: Boolean? = false
)