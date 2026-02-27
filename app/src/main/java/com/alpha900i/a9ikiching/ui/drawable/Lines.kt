package com.alpha900i.a9ikiching.ui.drawable

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.alpha900i.a9ikiching.R
import com.alpha900i.a9ikiching.ui.state.LineState
import com.alpha900i.a9ikiching.ui.theme.LocalAppColors


@Composable
fun LineIcon(
    lineState: LineState,
    modifier: Modifier = Modifier
) {
    val colors = LocalAppColors.current
    val contentDescriptionResource: Int =
        when (lineState) {
            LineState.NO_LINE -> R.string.no_line_content_description
            LineState.BROKEN -> R.string.broken_line_content_description
            LineState.UNBROKEN -> R.string.unbroken_line_content_description
        }
    val icon = remember(lineState, colors.iChingLine, colors.iChingBackgroundLine) {
        lineOutline(
            lineState = lineState,
            lineColor = colors.iChingLine,
            backgroundColor = colors.iChingBackgroundLine
        )
    }
    Image(
        imageVector = icon,
        contentDescription = stringResource(contentDescriptionResource),
        contentScale = ContentScale.FillWidth,
        modifier = modifier.fillMaxWidth(1f)
            .height(height = dimensionResource(R.dimen.line_height))
            .padding(vertical = dimensionResource(R.dimen.line_vertical_padding))
    )
}

fun lineOutline(
    lineState: LineState,
    lineColor: Color,
    backgroundColor: Color,
): ImageVector {
    return when (lineState) {
        LineState.NO_LINE -> {
            lineNoOutline()
        }
        LineState.UNBROKEN -> {
            lineUnbrokenOutline(
                lineColor = lineColor,
                backgroundColor = backgroundColor
            )
        }
        LineState.BROKEN -> {
            lineBrokenOutline(
                lineColor = lineColor,
                backgroundColor = backgroundColor
            )
        }
    }
}

fun lineUnbrokenOutline(
    lineColor: Color,
    backgroundColor: Color,
): ImageVector {
    return ImageVector.Builder(
        defaultWidth = 16.dp,
        defaultHeight = 4.dp,
        viewportWidth = 16f,
        viewportHeight = 4f,
    ).apply {
        addPath(
            pathData = PathParser().parsePathString("M0,0 h16 v4 h-16z")
                .toNodes(),
            fill = SolidColor(backgroundColor)
        )
        addPath(
            pathData = PathParser().parsePathString("M0,2 h16").toNodes(),
            fill = null,
            stroke = SolidColor(lineColor),
            strokeLineWidth = 2f
        )
    }.build()
}

fun lineBrokenOutline(
    lineColor: Color,
    backgroundColor: Color,
): ImageVector {
    return ImageVector.Builder(
        defaultWidth = 16.dp,
        defaultHeight = 4.dp,
        viewportWidth = 16f,
        viewportHeight = 4f,
    ).apply {
        addPath(
            pathData = PathParser().parsePathString("M0,0 h16 v4 h-16z").toNodes(),
            fill = SolidColor(backgroundColor)
        )
        addPath(
            pathData = PathParser().parsePathString("M0,2 h6 m4,0 h6").toNodes(),
            fill = null,
            stroke = SolidColor(lineColor),
            strokeLineWidth = 2f
        )
    }.build()
}
fun lineNoOutline(): ImageVector {
    return ImageVector.Builder(
        defaultWidth = 16.dp,
        defaultHeight = 4.dp,
        viewportWidth = 16f,
        viewportHeight = 4f,
    ).build()
}