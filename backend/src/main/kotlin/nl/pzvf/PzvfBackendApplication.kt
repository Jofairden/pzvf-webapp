package nl.pzvf

import io.quarkus.runtime.Quarkus
import io.quarkus.runtime.QuarkusApplication
import io.quarkus.runtime.annotations.QuarkusMain

@QuarkusMain
class PzvfBackendApplication : QuarkusApplication
{
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            // This boots the Quarkus engine and hooks into the Dev Mode live reloader
            Quarkus.run(PzvfBackendApplication::class.java, *args)
        }
    }

    @Throws(Exception::class)
    override fun run(vararg args: String): Int {
        println("======================================================")
        println("🚀 PZVF Backend Started Successfully!")
        println("🌐 Serving Frontend Assets via META-INF/resources")
        println("======================================================")

        // Keeps the Quarkus application alive and listening for code changes
        Quarkus.waitForExit()
        return 0
    }
}