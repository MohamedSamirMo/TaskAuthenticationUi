package com.example.authapp.domain.repo

import com.example.authapp.domain.model.CountryModel

interface IAuthRepository {
    fun getCountries(): List<CountryModel>
}