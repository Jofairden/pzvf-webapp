package nl.pzvf.infastructure

import io.quarkus.dev.spi.HotReplacementContext
import io.quarkus.dev.spi.HotReplacementSetup
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.logging.Logger

class ViteLiveReloadTrigger : HotReplacementSetup {

    private val log = Logger.getLogger(ViteLiveReloadTrigger::class.java.name)
    private val executor = Executors.newSingleThreadScheduledExecutor()

    override fun setupHotDeployment(context: HotReplacementContext) {
        log.info("🔌 [Quarkus SPI] HotReplacementSetup registered. Background file-watcher initiated.")

        // Quarkus passes a HotReplacementContext which contains the scanForChanges() function.
        // We set up a lightweight periodic task to force Quarkus to check for modified files
        // every 500 milliseconds automatically while in Dev Mode.
        executor.scheduleWithFixedDelay({
            try {

                // This native Quarkus function triggers the compilation/hot-swap loop
                // exactly like a real incoming HTTP request would do.
                val changed = context.doScan(false)
                if (changed) {
                    log.info("⚡ [Quarkus SPI] Source changes captured and recompiled successfully!")
                }
            } catch (e: Exception) {
                log.severe("❌ Error running background hot replacement check: ${e.message}")
            }
        }, 500, 500, TimeUnit.MILLISECONDS)
    }

    override fun close() {
        executor.shutdown()
        log.info("🔌 [Quarkus SPI] HotReplacementSetup executor closed.")
    }
}
