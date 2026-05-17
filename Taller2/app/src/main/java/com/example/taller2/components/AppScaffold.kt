package com.example.taller2.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    title: String,
    icon: ImageVector? = null,
    onIconClick: () -> Unit = {},
    searchQuery: String = "",
    onSearchQueryChange: (String) -> Unit = {},
    showSearchBar: Boolean = false,
    content: @Composable (PaddingValues) -> Unit
) {

    Scaffold(

        topBar = {

            Column {

                TopAppBar(

                    title = {
                        Text(text = title)
                    },

                    navigationIcon = {

                        icon?.let {

                            IconButton(
                                onClick = onIconClick
                            ) {

                                Icon(
                                    imageVector = it,
                                    contentDescription = null
                                )
                            }
                        }
                    },

                    actions = {

                        if (!showSearchBar) {

                            IconButton(
                                onClick = onIconClick
                            ) {

                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Buscar"
                                )
                            }
                        }
                    }
                )

                if (showSearchBar) {

                    TextField(

                        value = searchQuery,

                        onValueChange = onSearchQueryChange,

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 16.dp,
                                vertical = 8.dp
                            ),

                        placeholder = {
                            Text("Buscar...")
                        },

                        leadingIcon = {

                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null
                            )
                        },

                        trailingIcon = {

                            if (searchQuery.isNotEmpty()) {

                                IconButton(
                                    onClick = {
                                        onSearchQueryChange("")
                                    }
                                ) {

                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = null
                                    )
                                }
                            }
                        },

                        singleLine = true
                    )
                }
            }
        }

    ) { paddingValues ->

        content(paddingValues)
    }
}