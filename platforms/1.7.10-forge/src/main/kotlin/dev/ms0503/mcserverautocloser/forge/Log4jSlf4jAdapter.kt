// As this class was written with the help of GPT-6 Luna, I would like to pay tribute to it here.

package dev.ms0503.mcserverautocloser.forge

import java.lang.reflect.InvocationHandler
import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Method
import java.lang.reflect.Proxy
import java.util.Collections
import java.util.IdentityHashMap
import java.util.concurrent.ConcurrentHashMap
import org.apache.logging.log4j.MarkerManager
import org.apache.logging.log4j.Logger as Log4jLogger
import org.apache.logging.log4j.Marker as Log4jMarker
import org.slf4j.Logger as Slf4jLogger
import org.slf4j.Marker as Slf4jMarker

object Log4jSlf4jAdapter {
    fun adapt(logger: Log4jLogger): Slf4jLogger {
        return Proxy.newProxyInstance(
            Slf4jLogger::class.java.classLoader,
            arrayOf(Slf4jLogger::class.java),
            Handler(logger)
        ) as Slf4jLogger
    }

    private fun convertMarker(marker: Slf4jMarker): Log4jMarker {
        val visited = Collections.newSetFromMap(IdentityHashMap<Slf4jMarker, Boolean>())
        return convertMarkerRecursive(marker, visited)
    }

    private fun convertMarkerRecursive(marker: Slf4jMarker, visited: MutableSet<Slf4jMarker>): Log4jMarker {
        var result = MarkerManager.getMarker(marker.name)
        if(!visited.add(marker)) {
            return result
        }
        try {
            val iterator = marker.iterator()
            while(iterator.hasNext()) {
                val parent = iterator.next()
                val log4jParent = convertMarkerRecursive(parent, visited)
                result = MarkerManager.getMarker(marker.name, log4jParent)
            }
        } finally {
            visited.remove(marker)
        }
        return result
    }

    private class Handler(private val logger: Log4jLogger) : InvocationHandler {
        private val methodCache = ConcurrentHashMap<Method, Method>()

        override fun invoke(proxy: Any, method: Method, args: Array<out Any?>?): Any? {
            when(method.name) {
                "equals" -> return proxy === args?.getOrNull(0)
                "hashCode" -> return System.identityHashCode(proxy)
                "toString" -> return "SLF4JAdapter(${logger.name})"
            }
            val actualArgs = args?.map { arg ->
                when(arg) {
                    is Slf4jMarker -> convertMarker(arg)
                    else -> arg
                }
            }?.toTypedArray() ?: emptyArray()
            val parameterTypes = method.parameterTypes.map { type ->
                if(type == Slf4jMarker::class.java) {
                    Log4jMarker::class.java
                } else {
                    type
                }
            }.toTypedArray()
            val targetMethod = this.methodCache.computeIfAbsent(method) {
                Log4jLogger::class.java.getMethod(method.name, *parameterTypes)
            }
            try {
                return targetMethod.invoke(logger, *actualArgs)
            } catch(e: InvocationTargetException) {
                throw e.targetException
            }
        }
    }
}
