package com.example.authapp.data.repo

import com.example.authapp.data.remote.CountryDataSource
import com.example.authapp.domain.model.CountryModel
import com.example.authapp.domain.repo.IAuthRepository

class AuthRepository : IAuthRepository {
    override fun getCountries(): List<CountryModel> {
        return CountryDataSource.countries
    }
}
