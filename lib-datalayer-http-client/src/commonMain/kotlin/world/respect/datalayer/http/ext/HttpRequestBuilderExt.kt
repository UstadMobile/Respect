package world.respect.datalayer.http.ext

import io.ktor.client.plugins.retry
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.util.filter
import world.respect.lib.dataloadstate.DataLoadParams


private val EXCLUDE_HEADERS = listOf("host", "accept-encoding")

private const val DEFAULT_MAX_RETRIES = 3

internal fun HttpRequestBuilder.useRetryOnExceptionOrServerErrors(){
    retry {
        retryOnExceptionOrServerErrors(DEFAULT_MAX_RETRIES)
    }
}

/**
 * Use the request headers and/or other settings on [DataLoadParams] on the receiver
 * [HttpRequestBuilder]. This will filter out headers that SHOULD NOT be sent e.g. host.
 */
fun HttpRequestBuilder.useDataLoadParams(
    dataLoadParams: DataLoadParams
) {
    headers.appendAll(
        stringValues = dataLoadParams.requestHeaders.filter { key, _ ->
            !EXCLUDE_HEADERS.any { it.equals(key, ignoreCase = true) }
        }
    )
}
