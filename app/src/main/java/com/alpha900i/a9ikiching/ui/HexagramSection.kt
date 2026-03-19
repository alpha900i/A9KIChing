package com.alpha900i.a9ikiching.ui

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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import com.alpha900i.a9ikiching.R
import com.alpha900i.a9ikiching.data.MockRepository
import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import com.alpha900i.a9ikiching.domain.MainProcessor
import com.alpha900i.a9ikiching.ui.drawable.LineIcon
import com.alpha900i.a9ikiching.ui.state.LineState
import com.alpha900i.a9ikiching.ui.theme.A9IKIChingTheme
import com.alpha900i.a9ikiching.ui.theme.LocalAppColors

@Composable
fun HexagramSection(
    modifier: Modifier = Modifier,
    mainLines: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.UNBROKEN },
    altLines: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.UNBROKEN },
    hexagramProvider: (Int) -> Hexagram?,
    trigramProvider: (Int) -> Trigram?
) {
    Row(
        modifier = modifier
            .fillMaxWidth(1f)
    ) {
        HexagramView(
            modifier = Modifier.weight(1f),
            lines = mainLines,
            hexagramProvider = hexagramProvider,
            trigramProvider = trigramProvider
        )
        Spacer(
            modifier = Modifier
                .fillMaxHeight(1f)
                .background(color = LocalAppColors.current.sectionDivision)
                .width(width = dimensionResource(R.dimen.universal_padding))
        )
        HexagramView(
            modifier = Modifier.weight(1f),
            lines = altLines,
            hexagramProvider = hexagramProvider,
            trigramProvider = trigramProvider
        )
    }
}

@Composable
fun HexagramView(
    modifier: Modifier = Modifier,
    lines: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.UNBROKEN },
    hexagramProvider: (Int) -> Hexagram?,
    trigramProvider: (Int) -> Trigram?
) {
    //"remember" makes it so hexagram would be recounted only when lines actually changed
    val hexagram: Hexagram? = remember(lines) {
        hexagramProvider(
            MainProcessor.getHexagramIndex(
                lines
            )
        )
    }

    Column(
        modifier = modifier
            .fillMaxHeight(1f)
    ) {
        HexagramTextSection(
            hexagram = hexagram,
            modifier = Modifier
                .weight(1f)
                .padding(bottom = dimensionResource(R.dimen.universal_padding))
        )
        //IntrinsicSize.Max her helps to make whole block just the size of the tallest of its children
        //(HexagramLineSection) and forces TrigramSection to repeat same height
        Row(modifier = Modifier.height(IntrinsicSize.Max)) {
            HexagramLineSection(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = dimensionResource(R.dimen.universal_padding)),
                lines = lines
            )
            TrigramSection(
                modifier = Modifier.weight(1f),
                lines = lines,
                trigramProvider = trigramProvider
            )
        }
    }
}

@Composable
fun HexagramTextSection(
    hexagram: Hexagram?,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        BasicText(
            text = hexagram?.getFullTitle() ?: "",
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
            text = hexagram?.description ?: "",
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
            LineIcon(lineState = lineState)
        }
    }
}

@Composable
fun TrigramSection(
    modifier: Modifier = Modifier,
    lines: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.UNBROKEN },
    trigramProvider: (Int) -> Trigram?
) {
    //"remember" for both trigrams makes it so they would be recounted only when lines actually changed
    //yeah, both trigram recounted, when one of the lines changed - but using sublist for remember key
    //is suboptimal, because it recounts too often
    val lowTrigram: Trigram? = remember(lines) {
        trigramProvider(
            MainProcessor.getTrigramIndex(
                lines.subList(0, 3)
            )
        )
    }
    val highTrigram: Trigram? =  remember(lines) {
        trigramProvider(
            MainProcessor.getTrigramIndex(
                lines.subList(3, 6)
            )
        )
    }
    Column(
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        BasicText(
            text = highTrigram?.title ?: "",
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
            text = lowTrigram?.title ?: "",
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
fun HexagramViewPreview() {
    val mockRepository = MockRepository()
    A9IKIChingTheme {
        HexagramView(
            modifier = Modifier,
            lines = PreviewData.lines110011,
            hexagramProvider = { mockRepository.getHexagram(it) },
            trigramProvider = { mockRepository.getTrigram(it) },
        )
    }
}
