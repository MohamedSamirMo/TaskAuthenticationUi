package com.example.authapp.presentation.screen
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.authapp.data.repo.AuthRepository
import com.example.authapp.presentation.styles.babyBlueColor
import com.example.authapp.presentation.styles.mainColor
import com.example.authapp.presentation.styles.topTextColor
import com.example.authapp.presentation.viewmodel.AuthViewModel
import com.example.authapp.presentation.widgets.MainButtonWidget
import com.example.authapp.presentation.widgets.PhoneFieldWidget

@Composable
fun PhoneScreen(viewModel: AuthViewModel) {

    val countries = viewModel.countries.collectAsState()
    val isPoliciesChecked = viewModel.isPoliciesChecked.collectAsState()
    val phoneNumber = viewModel.phoneNumber.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getCountries()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            DisplayTopSlogan(Modifier.padding(bottom = 2.dp).fillMaxWidth())

            if (countries.value.isNotEmpty()) {
                Spacer(modifier = Modifier.fillMaxHeight(0.02f))

                PhoneFieldWidget(
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    isExpanded = remember { mutableStateOf(false) },
                    countries = countries, // ✅ StateFlow بعد الـ collectAsState بيرجع State<T> مش List مباشرة
                    cornerRadius = 10.dp,
                    phoneNumber = phoneNumber,
                    onPhoneNumberChange = { viewModel.setPhoneNumber(it) } // ✅

                )
            }

            Text(
                "We will use this to verify your account",
                fontSize = 10.sp,
                color = Color.Gray
            )

            DisplayPoliciesCheckBox(
                Modifier.padding(top = 15.dp, bottom = 25.dp).fillMaxWidth(),
                isPoliciesChecked.value
            ) { value ->
                viewModel.setPoliciesChecked(value)
            }

            MainButtonWidget(
                modifier = Modifier.fillMaxWidth().fillMaxHeight(0.10f),
                cornerRadius = 0.dp,
                buttonColor = mainColor,
                title = { Text("Continue", fontSize = 16.sp, color = Color.White) },
                icon = { Icon(Icons.AutoMirrored.Filled.ArrowForward, tint = Color.White, contentDescription = "arrowIcon") }
            ) {
                // Add onClick logic
            }
        }
    }
}

@Composable
fun DisplayPoliciesCheckBox(
    modifier: Modifier,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {

        Checkbox(
            checked = isChecked,
            modifier = Modifier.size(24.dp),
            colors = CheckboxDefaults.colors(
                checkedColor = mainColor,
                checkmarkColor = Color.White
            ),
            onCheckedChange = onCheckedChange
        )

        Spacer(modifier = Modifier.fillMaxWidth(0.01f))

        Text(
            text = buildAnnotatedString {
                append("I agree and comply to the ")
                withStyle(style = SpanStyle(color = babyBlueColor)) {
                    append("community guidelines")
                }
            },
            fontSize = 12.sp
        )
    }
}


@Composable
fun DisplayTopSlogan(modifier: Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally){
        Text(text = "One last step", modifier = Modifier.padding(bottom = 10.dp , top = 10.dp), fontSize = 22.sp, color = topTextColor, fontWeight = FontWeight.Bold)
        Text(
            modifier = Modifier.padding(top = 5.dp),
            text = buildAnnotatedString {
                append("Please login or signup for a\n")
                withStyle(style = SpanStyle(fontSize = 15.sp, color = topTextColor, fontWeight = FontWeight.Bold)){
                    append("free ")
                }
                append("account to continue")
            }, textAlign = TextAlign.Center, fontSize = 15.sp, color = topTextColor)
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
@Preview
fun AuthScreenPreview(){
    val fakeRepository = AuthRepository()
    val fakeViewModel = AuthViewModel(fakeRepository)
    PhoneScreen(fakeViewModel)
}