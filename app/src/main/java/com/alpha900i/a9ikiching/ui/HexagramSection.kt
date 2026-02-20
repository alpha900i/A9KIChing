package com.alpha900i.a9ikiching.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.alpha900i.a9ikiching.R
import com.alpha900i.a9ikiching.data.MockRepository
import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.domain.MainProcessor
import com.alpha900i.a9ikiching.ui.state.LineState
import com.alpha900i.a9ikiching.ui.theme.A9IKIChingTheme
import com.alpha900i.a9ikiching.ui.theme.LocalAppColors


@Composable
fun HexagramSection(
    modifier: Modifier = Modifier,
    mainLines: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.UNBROKEN },
    altLines: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.UNBROKEN }
) {
    Row(
        modifier = modifier
            .fillMaxWidth(1f)
    ) {
        HexagramView(
            modifier = Modifier.weight(1f),
            lines = mainLines
        )
        Spacer(
            modifier = Modifier
                .fillMaxHeight(1f)
                .background(color = LocalAppColors.current.sectionDivision)
                .width(width = dimensionResource(R.dimen.universal_padding))
        )
        HexagramView(
            modifier = Modifier.weight(1f),
            lines = altLines
        )
    }
}

@Composable
fun HexagramView(
    modifier: Modifier = Modifier,
    lines: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.UNBROKEN }
) {
    val viewModel: AppViewModel = viewModel(factory = AppViewModel.Factory)
    Column(
        modifier = modifier
            .fillMaxHeight(1f)
    ) {
        HexagramTextSection(
            hexagram = viewModel.getHexagram(MainProcessor.getHexagramIndex(lines)),
            modifier = Modifier
                .weight(1f)
                .padding(bottom = dimensionResource(R.dimen.universal_padding))
        )
        Row(modifier = Modifier.height(IntrinsicSize.Max)) {
            HexagramLineSection(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = dimensionResource(R.dimen.universal_padding)),
                lines = lines
            )
            TrigramSection(
                modifier = Modifier.weight(1f),
                lines = lines
            )
        }
    }
}

@Composable
fun HexagramTextSection(
    hexagram: Hexagram,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        BasicText(
            text = hexagram.getFullTitle(),
            maxLines = 1,
            autoSize = TextAutoSize.StepBased(),
            style = MaterialTheme.typography.headlineSmall.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            modifier = Modifier
                .fillMaxWidth(1f)
        )
        Spacer(
            modifier = Modifier
                .fillMaxWidth(1f)
                .background(color = LocalAppColors.current.sectionDivision)
                .height(height = dimensionResource(R.dimen.universal_padding))
        )
        Text(
            text = hexagram.description,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            modifier = Modifier
                .fillMaxWidth(1f)
                .weight(1f)
                .verticalScroll(rememberScrollState())
        )
    }
}

@Composable
fun HexagramLineSection(
    modifier: Modifier = Modifier,
    lines: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.UNBROKEN }
) {
    Column(
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        for (lineState: LineState in lines.asReversed()) {
            HexagramLine(state = lineState)
        }
    }
}

@Composable
fun HexagramLine(
    state: LineState = LineState.NO_LINE
) {
    val (drawableResource: Int, contentDescriptionResource: Int) =
        when (state) {
            LineState.NO_LINE -> R.drawable.no_line to R.string.no_line_content_description
            LineState.BROKEN -> R.drawable.broken_line to R.string.broken_line_content_description
            LineState.UNBROKEN -> R.drawable.unbroken_line to R.string.unbroken_line_content_description
        }
    Image(
        painter = painterResource(drawableResource),
        contentDescription = stringResource(contentDescriptionResource),
        contentScale = ContentScale.FillWidth,
        modifier = Modifier
            .fillMaxWidth(1f)
            .height(height = dimensionResource(R.dimen.line_height))
            .padding(vertical = dimensionResource(R.dimen.line_vertical_padding))
    )
}

@Composable
fun TrigramSection(
    modifier: Modifier = Modifier,
    lines: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.UNBROKEN }
) {
    val viewModel: AppViewModel = viewModel(factory = AppViewModel.Factory)
    val lowTrigram = viewModel.getTrigram(MainProcessor.getTrigramIndex(lines.subList(0, 3)))
    val highTrigram = viewModel.getTrigram(MainProcessor.getTrigramIndex(lines.subList(3, 6)))
    Column(
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        BasicText(
            text = highTrigram.title,
            maxLines = 1,
            autoSize = TextAutoSize.StepBased(),
            style = MaterialTheme.typography.headlineSmall.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            modifier = Modifier
                .fillMaxWidth(1f)
                .weight(1f)
        )
        Spacer(
            modifier = Modifier
                .fillMaxWidth(1f)
                .background(color = LocalAppColors.current.sectionDivision)
                .height(height = dimensionResource(R.dimen.universal_padding))
        )
        BasicText(
            text = lowTrigram.title,
            maxLines = 1,
            autoSize = TextAutoSize.StepBased(),
            style = MaterialTheme.typography.headlineSmall.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            modifier = Modifier
                .fillMaxWidth(1f)
                .weight(1f)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun HexagramTextSectionPreview() {
    A9IKIChingTheme {
        HexagramTextSection(
            hexagram = MockRepository().getHexagram(0)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LinesPreview() {
    A9IKIChingTheme {
        HexagramLineSection(
            lines = listOf(
                LineState.UNBROKEN,
                LineState.NO_LINE,
                LineState.UNBROKEN,
                LineState.BROKEN,
                LineState.BROKEN,
                LineState.UNBROKEN
            )
        )
    }
}
