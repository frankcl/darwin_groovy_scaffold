import org.slf4j.LoggerFactory
import xin.manong.weapon.base.http.HttpClient
import xin.manong.weapon.base.http.HttpRequest
import xin.manong.weapon.base.http.RequestFormat

class HTTPExecutor {

    static var logger = LoggerFactory.getLogger(HTTPExecutor.class)

    var httpClient = new HttpClient()

    def executeGetRequest(String requestURL, Map<String, Object> paramMap) {
        var httpRequest = HttpRequest.buildGetRequest(requestURL, paramMap)
        return executeHTTPRequest(httpRequest)
    }

    def executePostRequest(String requestURL, Map<String, Object> requestBody, RequestFormat format) {
        format = format == null ? RequestFormat.JSON : format
        var httpRequest = HttpRequest.buildPostRequest(requestURL, format, requestBody)
        return executeHTTPRequest(httpRequest)
    }

    def executeHTTPRequest(HttpRequest httpRequest) {
        try (var response = httpClient.execute(httpRequest)) {
            if (!response.isSuccessful()) {
                logger.error("Execute HTTP request failed, code:{}", response.code())
                return null
            }
            return response.body().string()
        }
    }
}
