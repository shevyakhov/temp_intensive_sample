package ru.shift.android_intensive_sample.ui.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.shift.andorid_intensive_sample.R
import ru.shift.android_intensive_sample.presentation.users

@Composable
internal fun UserComponent(text: String, imageRes: Int, isOnline: Boolean) {
    Row(modifier = Modifier.padding(4.dp)) {
        ProfilePicture(imageRes, isOnline)

        Text(
            modifier = Modifier
                .width(150.dp)
                .align(Alignment.CenterVertically)
                .padding(horizontal = 8.dp),
            text = text,
            fontSize = 12.sp,
            color = Color.Black,
        )
    }
}

@Composable
private fun ProfilePicture(imageRes: Int, isOnline: Boolean) {
    Box(modifier = Modifier) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            contentScale = ContentScale.Inside,
            modifier = Modifier
                .size(30.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondary)
        )
        if (isOnline) {
            Box(
                modifier = Modifier
                    .padding(end = 4.dp, bottom = 4.dp)
                    .size(5.dp)
                    .clip(CircleShape)
                    .background(Color.Green)
                    .border(
                        width = 1.dp, MaterialTheme.colorScheme.surface, shape = CircleShape
                    )
                    .align(Alignment.BottomEnd)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfilePicturePreview() {
    ProfilePicture(
        imageRes = R.drawable.ic_person,
        isOnline = true
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewUser() {
    val user = users.first()
    UserComponent(user.name, user.pictureRes, user.isOnline)
}

@Preview(showBackground = true)
@Composable
private fun PreviewUsers() {
    Column {
        users.forEach { user ->
            UserComponent(user.name, user.pictureRes, user.isOnline)
        }
    }
}