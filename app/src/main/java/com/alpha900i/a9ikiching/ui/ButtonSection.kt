package com.alpha900i.a9ikiching.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.alpha900i.a9ikiching.R
import com.alpha900i.a9ikiching.ui.theme.A9IKIChingTheme


@Composable
fun ButtonSection(
    tossMode: Boolean = false,
    tossOneAction: () -> Unit = {},
    tossAllAction: () -> Unit = {},
    clearAction: () -> Unit = {}
) {
    Row(modifier = Modifier.background(color = MaterialTheme.colorScheme.background)) {
        if (tossMode) {
            Button(
                onClick = tossOneAction,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = stringResource(R.string.toss_one_button_title)
                )
            }
            Button(
                onClick = tossAllAction,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = stringResource(R.string.toss_all_button_title)
                )

            }
        } else {
            Button(
                onClick = clearAction,
                modifier = Modifier.fillMaxWidth(1f)
            ) {
                Text(
                    text = stringResource(R.string.clear_button_title)
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ButtonsCompleteModePreview() {
    A9IKIChingTheme {
        ButtonSection(tossMode = false)
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonsTossModePreview() {
    A9IKIChingTheme {
        ButtonSection(tossMode = true)
    }
}