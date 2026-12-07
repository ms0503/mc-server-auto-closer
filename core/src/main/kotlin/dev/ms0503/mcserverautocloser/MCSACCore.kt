package dev.ms0503.mcserverautocloser

import dev.ms0503.mcserverautocloser.api.ICommandSender
import dev.ms0503.mcserverautocloser.api.IPlayerCounter
import java.time.Duration
import java.time.LocalTime
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.toKotlinDuration
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.slf4j.Logger

object MCSACCore {
    private const val DAY_MS = 1000L * 60L * 60L * 24L
    private lateinit var log: Logger
    private val scope = CoroutineScope(Dispatchers.Default)
    private var thread: Job? = null

    fun init(logger: Logger) {
        this.log = logger
    }

    fun onServerStarted(cmdSender: ICommandSender) {
        val now = LocalTime.now()
        if(isBetween(now, MCSACConfig.config.enableTimeStart, MCSACConfig.config.enableTimeEnd)) {
            this.thread =
                scope.launch {
                    try {
                        stop(cmdSender)
                    } catch(_: CancellationException) {
                        // no-op
                    }
                }
            this.log.info("Waiting for players...")
        } else {
            val waitForEnable = getWaitTimeForEnable(now)
            this.thread =
                scope.launch {
                    try {
                        delay(waitForEnable)
                        stop(cmdSender)
                    } catch(_: CancellationException) {
                        // no-op
                    }
                }
        }
    }

    fun onPlayerJoined() {
        this.thread?.cancel()
        if(this.thread != null) {
            this.log.info("Canceled waiting for players.")
        }
        this.thread = null
    }

    fun onPlayerLeft(cmdSender: ICommandSender, playerCounter: IPlayerCounter) {
        val now = LocalTime.now()
        val waitForDisable = this.getWaitTimeForDisable(now)
        if(playerCounter.getPlayerCount() == 1) {
            if(MCSACConfig.config.waitTime.milliseconds <= waitForDisable) {
                this.thread =
                    scope.launch {
                        try {
                            stop(cmdSender)
                        } catch(_: CancellationException) {
                            // no-op
                        }
                    }
                this.log.info("There is no player! Waiting for players...")
            } else {
                val waitForEnable = this.getWaitTimeForEnable(now)
                this.thread =
                    scope.launch {
                        try {
                            delay(waitForEnable)
                            stop(cmdSender)
                        } catch(_: CancellationException) {
                            // no-op
                        }
                    }
                this.log.info("There is no player! But disabling time will come soon.")
            }
        }
    }

    private fun getWaitTimeForDisable(now: LocalTime) =
        Duration.between(now, MCSACConfig.config.enableTimeEnd).toKotlinDuration().let {
            if(it.isNegative()) DAY_MS.milliseconds + it else it
        }

    private fun getWaitTimeForEnable(now: LocalTime) =
        Duration.between(now, MCSACConfig.config.enableTimeStart).toKotlinDuration().let {
            if(it.isNegative()) DAY_MS.milliseconds + it else it
        }

    private fun isBetween(time: LocalTime, start: LocalTime, end: LocalTime) =
        if(start < end) {
            time in start..<end
        } else {
            time !in end..<start
        }

    private suspend fun stop(cmdSender: ICommandSender) {
        delay(MCSACConfig.config.waitTime.milliseconds)
        cmdSender.sendCommand("stop")
    }
}
