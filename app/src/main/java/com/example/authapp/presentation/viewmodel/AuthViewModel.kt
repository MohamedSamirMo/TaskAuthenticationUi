package com.example.authapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.authapp.domain.model.CountryModel
import com.example.authapp.domain.repo.IAuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: IAuthRepository): ViewModel() {

    private val _countries = MutableStateFlow<List<CountryModel>>(emptyList())
    val countries: StateFlow<List<CountryModel>> get() = _countries

    private val _isPoliciesChecked = MutableStateFlow(false)
    val isPoliciesChecked: StateFlow<Boolean> get() = _isPoliciesChecked

    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> get() = _phoneNumber

    fun getCountries() {
        viewModelScope.launch {
            _countries.value = repository.getCountries()
        }
    }

    fun setPoliciesChecked(value: Boolean) {
        _isPoliciesChecked.value = value
    }

    fun setPhoneNumber(value: String) {
        _phoneNumber.value = value
    }
}
