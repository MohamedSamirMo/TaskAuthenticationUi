package com.example.authapp.data.remote

import com.example.authapp.R
import com.example.authapp.domain.model.CountryModel

object CountryDataSource {

    val countries = listOf(
        CountryModel("UK", R.drawable.uk_flag, "+44"),
        CountryModel("USA", R.drawable.usa_flag, "+1"),
        CountryModel("Egypt", R.drawable.egypt_flag, "+20"),
        CountryModel("UAE", R.drawable.uae_flag, "+971"),
        CountryModel("Saudi Arabia", R.drawable.saudi_flag, "+966"),
        CountryModel("Germany", R.drawable.germany_flag, "+49"),
        CountryModel("France", R.drawable.france_flag, "+33"),
        CountryModel("Italy", R.drawable.italy_flag, "+39"),
        CountryModel("Spain", R.drawable.spain_flag, "+34"),
        CountryModel("Canada", R.drawable.canada_flag, "+1"),
        CountryModel("Australia", R.drawable.australia_flag, "+61"),
        CountryModel("India", R.drawable.india_flag, "+91"),
        CountryModel("China", R.drawable.china_flag, "+86"),
        CountryModel("Japan", R.drawable.japan_flag, "+81"),
        CountryModel("Russia", R.drawable.russia_flag, "+7"),
        CountryModel("Brazil", R.drawable.brazil_flag, "+55"),
    )
}
