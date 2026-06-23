package com.logcat.realtimechatapp.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.logcat.realtimechatapp.data.model.User
import com.logcat.realtimechatapp.viewmodel.UserViewModel

@Composable
fun HomeScreen(
    onUserClick: (User) -> Unit
) {

    val viewModel: UserViewModel =
        viewModel()

    LazyColumn {

        items(viewModel.users) { user ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable {

                        onUserClick(user)

                    }
            )
            {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {

                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}