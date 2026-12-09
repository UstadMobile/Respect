package world.respect.lib.xapi.nanohttpd

import fi.iki.elonen.NanoHTTPD
import world.respect.lib.xapi.nanohttpd.request.ParsedIHTTPSession

/**
 * Interface for NanoHttpdXapiResource respnoders
 */
interface NanoHttpdXapiResponder {

    suspend fun serveXapiEndpoint(
        session: ParsedIHTTPSession,
        pathSegments: List<String>,
    ): NanoHTTPD.Response

}