package com.ivy.design.system

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Material 3 Expressive shape scale for Ivy Wallet.
 *
 * The expanded radius progression gives cards, dialogs and controls a softer, more expressive
 * silhouette while retaining a clear hierarchy between compact and prominent surfaces. These
 * tokens also feed the legacy UI bridge so migrated and legacy screens remain visually coherent.
 */
val IvyExpressiveShapes: Shapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(30.dp),
    extraLarge = RoundedCornerShape(40.dp),
)
