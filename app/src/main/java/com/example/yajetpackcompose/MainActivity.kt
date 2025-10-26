package com.example.yajetpackcompose

import ads_mobile_sdk.h6
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.getString
import com.example.yajetpackcompose.Contact
import com.example.yajetpackcompose.ui.theme.YaJetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val contact = Contact(
            name = "Павел",
            surname = "Дмитриевич",
            familyName = "Виноградов",
            imageRes = null,
            isFavorite = false,
            phone = "111",
            address = "222",
            email = "mr@ya.ru"
        )
        setContent {
            YaJetpackComposeTheme {
                ContactDetails(contact)
            }
        }
    }
}

@Composable
private fun ContactDetails(contact: Contact) {
    Column {
        DrawAvatar(contact)
        DrawFullName(contact)
        DrawContactInfo(contact)
    }
}

@Preview
@Composable
private fun ContactDetailsPreview() {
    ContactDetails(
        contact = Contact(
            name = "Павел",
            surname = "Дмитриевич",
            familyName = "Виноградов",
            imageRes = null,
            isFavorite = true,
            phone = "111",
            address = "222",
            email = "mr@ya.ru"
        )
    )
}

@Composable
private fun DrawAvatar(contact: Contact) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        if (contact.imageRes != null) {
            Image(
                painter = painterResource(id = contact.imageRes),
                contentDescription = null
            )
        } else {
            Image(
                painter = painterResource(id = R.drawable.circle),
                contentDescription = null
            )
            Text(
                getInitials(contact.name, contact.familyName),
                style = MaterialTheme.typography.titleLarge

            )
        }
    }
}

@Composable
private fun DrawFullName(contact: Contact) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "${contact.name} ${contact.surname}",
            style = MaterialTheme.typography.titleMedium
        )
        Row {
            Text(
                modifier = Modifier.padding(end = 10.dp),
                text = contact.familyName,
                style = MaterialTheme.typography.titleLarge
            )
            if (contact.isFavorite) {
                Image(
                    painter = painterResource(id = R.drawable.star_big_on),
                    contentDescription = null
                )
            }
        }
    }
}

@Composable
private fun DrawContactInfo(contact: Contact) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 60.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row {
            Text(
                text = "${stringResource(R.string.phone)}: ${contact.phone}"
            )
        }
        Row {
            Text(
                text = "${stringResource(R.string.address)}: ${contact.address}"
            )
        }
        Row {
            Text(
                text = "${stringResource(R.string.email)}: ${contact.email}"
            )
        }
    }
}

fun getInitials(name: String, familyName: String): String {
    return "${name.take(1)}${familyName.take(1)}"
}