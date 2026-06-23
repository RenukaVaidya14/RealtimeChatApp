package com.logcat.realtimechatapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.logcat.realtimechatapp.data.model.Message
import com.logcat.realtimechatapp.data.repository.ChatRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    userUid: String,
    userName: String
) {

    val repository = ChatRepository()

    val currentUid =
        FirebaseAuth.getInstance()
            .currentUser?.uid ?: ""

    val roomId = listOf(
        currentUid,
        userUid
    ).sorted().joinToString("_")

    var message by remember {
        mutableStateOf("")
    }

    val messages = remember {
        mutableStateListOf<Message>()
    }

    val listState = androidx.compose.foundation.lazy.rememberLazyListState()


    LaunchedEffect(messages.size) {

        if (messages.isNotEmpty()) {

            listState.animateScrollToItem(
                messages.size - 1
            )
        }
    }

    DisposableEffect(roomId) {

        val listener = repository.getMessages(roomId) { fetchedMessages ->

            messages.clear()
            messages.addAll(fetchedMessages)

            repository.markMessagesAsSeen(
                roomId,
                currentUid
            )
        }

        onDispose {
            listener.remove()
        }
    }

    LaunchedEffect(roomId) {

        repository.markMessagesAsSeen(
            roomId,
            currentUid
        )
    }


    Scaffold(

        topBar = {

            TopAppBar(
                title = {
                    Text(userName)
                }
            )
        }

    )
    { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(8.dp),
                state = listState
            ) {

                items(messages) { msg ->

                    val isMe = msg.senderId == currentUid

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),

                        horizontalArrangement =
                            if (isMe)
                                Arrangement.End
                            else
                                Arrangement.Start
                    ) {

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    if (isMe)
                                        MaterialTheme.colorScheme.primaryContainer
                                    else
                                        MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {

                            Column(
                                modifier = Modifier.padding(
                                    horizontal = 12.dp,
                                    vertical = 8.dp
                                )
                            ) {

                                Text(
                                    text = msg.message
                                )

                                Spacer(
                                    modifier = Modifier.height(4.dp)
                                )

                                Row {

                                    Text(
                                        text = java.text.SimpleDateFormat(
                                            "hh:mm a",
                                            java.util.Locale.getDefault()
                                        ).format(
                                            java.util.Date(msg.timestamp)
                                        ),
                                        style = MaterialTheme.typography.bodySmall
                                    )

                                    if (msg.senderId == currentUid) {

                                        Spacer(
                                            modifier = Modifier.width(4.dp)
                                        )

                                        Text(
                                            text =
                                                if (msg.isSeen)
                                                    "✓✓"
                                                else
                                                    "✓",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {

                OutlinedTextField(
                    value = message,
                    onValueChange = {
                        message = it
                    },
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text("Type message...")
                    }
                )

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Button(
                    onClick = {

                        if (message.isNotBlank()) {

                            repository.sendMessage(
                                roomId,
                                Message(
                                    senderId = currentUid,
                                    receiverId = userUid,
                                    message = message
                                )
                            )

                            android.util.Log.d("CHAT_DEBUG", "RoomId = $roomId")
                            android.util.Log.d("CHAT_DEBUG", "Message = $message")
                            android.util.Log.d("CHAT_DEBUG", "Current UID = $currentUid")
                            android.util.Log.d("CHAT_DEBUG", "Receiver UID = $userUid")
                            android.util.Log.d("CHAT_DEBUG", "Room ID = $roomId")

                            message = ""
                        }
                    }
                ) {
                    Text("Send")
                }
            }
        }
    }
}