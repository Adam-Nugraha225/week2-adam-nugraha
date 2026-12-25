package com.example.week2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.week2.ui.theme.Week2Theme

@Composable
fun IdentityPage(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        // Empty canvas for the next checkpoints
    }
}

@Preview(showBackground = true)
@Composable
fun IdentityPagePreview() {
    Week2Theme {
        IdentityPage()
    }
}
