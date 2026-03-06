package com.alpha900i.a9ikiching.ui.drawable

import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.alpha900i.a9ikiching.R
import com.alpha900i.a9ikiching.ui.state.CoinState
import com.alpha900i.a9ikiching.ui.theme.LocalAppColors

@Composable
fun CoinIcon(
    coinState: CoinState,
    modifier: Modifier = Modifier
) {
    val colors = LocalAppColors.current
    val icon = remember(coinState, colors.primaryCoin, colors.secondaryCoin) {
        coinOutline(
            coinState = coinState,
            primaryColor = colors.primaryCoin,
            secondaryColor = colors.secondaryCoin
        )
    }
    val contentDescriptionResource: Int =
        when (coinState) {
            CoinState.NO_COIN -> R.string.no_coin_content_description
            CoinState.TWO_LINES -> R.string.blue_coin_content_description
            CoinState.THREE_LINES -> R.string.orange_coin_content_description
        }
    Icon(
        imageVector = icon,
        contentDescription = stringResource(contentDescriptionResource),
        tint = Color.Unspecified,
        modifier = modifier
    )
}

fun coinOutline(
    coinState: CoinState,
    primaryColor: Color,
    secondaryColor: Color,
): ImageVector {
    return when (coinState) {
        CoinState.NO_COIN -> {
            coinNoOutline()
        }
        CoinState.TWO_LINES -> {
            coinTwoOutline(
                primaryColor = primaryColor,
                secondaryColor = secondaryColor
            )
        }
        CoinState.THREE_LINES -> {
            coinThreeOutline(
                primaryColor = primaryColor,
                secondaryColor = secondaryColor
            )
        }
    }
}
fun coinTwoOutline(
    primaryColor: Color,
    secondaryColor: Color,
): ImageVector {
    return ImageVector.Builder(
        defaultWidth = 16.dp,
        defaultHeight = 16.dp,
        viewportWidth = 16f,
        viewportHeight = 16f,
    ).apply {
        //circle
        addPath(
            pathData = PathParser().parsePathString("M1,8 a7,7 0 1,0 7,-7 a7,7 0 0,0 -7,7")
                .toNodes(),
            fill = SolidColor(primaryColor),
            stroke = SolidColor(secondaryColor),
            strokeLineWidth = 1f
        )
        //vertical line 1
        addPath(
            pathData = PathParser().parsePathString("M7,4 v8").toNodes(),
            fill = null,
            stroke = SolidColor(secondaryColor),
            strokeLineWidth = 1f
        )
        //vertical line 2
        addPath(
            pathData = PathParser().parsePathString("M9,4 v8").toNodes(),
            fill = null,
            stroke = SolidColor(secondaryColor),
            strokeLineWidth = 1f
        )
    }.build()
}
fun coinThreeOutline(
    primaryColor: Color,
    secondaryColor: Color,
): ImageVector {
    return ImageVector.Builder(
        defaultWidth = 16.dp,
        defaultHeight = 16.dp,
        viewportWidth = 16f,
        viewportHeight = 16f,
    ).apply {
        //circle
        addPath(
            pathData = PathParser().parsePathString("M1,8 a7,7 0 1,0 7,-7 a7,7 0 0,0 -7,7")
                .toNodes(),
            fill = SolidColor(secondaryColor),
            stroke = SolidColor(primaryColor),
            strokeLineWidth = 1f
        )
        //vertical line 1
        addPath(
            pathData = PathParser().parsePathString("M6,4 v8").toNodes(),
            fill = null,
            stroke = SolidColor(primaryColor),
            strokeLineWidth = 1f
        )
        //vertical line 2
        addPath(
            pathData = PathParser().parsePathString("M8,4 v8").toNodes(),
            fill = null,
            stroke = SolidColor(primaryColor),
            strokeLineWidth = 1f
        )
        //vertical line 3
        addPath(
            pathData = PathParser().parsePathString("M10,4 v8").toNodes(),
            fill = null,
            stroke = SolidColor(primaryColor),
            strokeLineWidth = 1f
        )
    }.build()
}
fun coinNoOutline(): ImageVector {
    return ImageVector.Builder(
        defaultWidth = 16.dp,
        defaultHeight = 16.dp,
        viewportWidth = 16f,
        viewportHeight = 16f,
    ).build()
}