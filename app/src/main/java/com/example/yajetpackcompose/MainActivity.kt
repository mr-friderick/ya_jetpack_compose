package com.example.yajetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.yajetpackcompose.ui.theme.YaJetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YaJetpackComposeTheme {
                ContactDetails(getContactExample())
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

@Preview(
    name = "Избранный контакт без фотографии (с инициалами), с заданным электронным адресом"
)
@Composable
private fun ContactDetailsPreview1() {
    ContactDetails(
        contact = getContactExample()
    )
}

@Preview(
    name = "Контакт не из списка избранных, с фотографией, без электронного адреса"
)
@Composable
private fun ContactDetailsPreview2() {
    ContactDetails(
        contact = Contact(
            name = "Павел",
            surname = null,
            familyName = "Виноградов",
            imageRes = R.drawable.dog,
            isFavorite = false,
            phone = "+ 7 (999) 999-99-99",
            address = "12345, г. Москва, улица Новая, дом 111, подъезд 222, квартира 333",
            email = null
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
            text = "${contact.name} ${contact.surname ?: ""}",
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
            .padding(top = 40.dp)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        InfoRow(
            label = "${stringResource(R.string.phone)}:",
            value = contact.phone
        )

        Spacer(modifier = Modifier.height(8.dp))

        InfoRow(
            label = "${stringResource(R.string.address)}:",
            value = contact.address
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (contact.email != null && contact.email.isNotEmpty()) {
            InfoRow(
                label = "${stringResource(R.string.email)}:",
                value = contact.email
            )
        }
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier
            .widthIn(max = 320.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(90.dp)
                .padding(end = 8.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic
            )
        }

        Box(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

fun getInitials(name: String, familyName: String): String {
    return "${name.take(1)}${familyName.take(1)}"
}

fun getContactExample(): Contact {
    return Contact(
        name = "Павел",
        surname = "Дмитриевич",
        familyName = "Виноградов",
        imageRes = null,
        isFavorite = true,
        phone = "+ 7 (999) 999-99-99",
        address = "12345, г. Москва, улица Новая, дом 111, подъезд 222, квартира 333",
        email = "some_email@yandex.ru"
    )
}