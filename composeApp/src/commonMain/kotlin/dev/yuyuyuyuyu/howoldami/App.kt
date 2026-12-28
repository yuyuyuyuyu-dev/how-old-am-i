package dev.yuyuyuyuyu.howoldami

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dev.yuyuyuyuyu.howoldami.ui.main.MainScreen
import dev.yuyuyuyuyu.mycomposables.LittleDivaTheme
import kotlinx.datetime.TimeZone
import kotlinx.datetime.TimeZoneContext
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
@Preview
fun App(
    clock: Clock = Clock.System,
    timeZone: TimeZone = TimeZoneContext.System.currentTimeZone(),
) {
    LittleDivaTheme {
        MainScreen(clock = clock, timeZone = timeZone)
    }
}
