package com.example.notesapp.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val check_small: ImageVector
  get() {
    if (_check_small != null) {
      return _check_small!!
    }
    _check_small =
      ImageVector.Builder(
          name = "check_small",
          defaultWidth = 24.dp,
          defaultHeight = 24.dp,
          viewportWidth = 24f,
          viewportHeight = 24f,
        )
        .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(10f, 16.4f)
            lineToRelative(-4f, -4f)
            lineTo(7.4f, 11f)
            lineTo(10f, 13.6f)
            lineTo(16.6f, 7f)
            lineTo(18f, 8.4f)
            lineToRelative(-8f, 8f)
            close()
          }
        }
        .build()
    return _check_small!!
  }

private var _check_small: ImageVector? = null