import xin.manong.darwin.parser.sdk.ParseRequest

class Main {

    static void main(String[] args) {
        var httpExecutor = new HTTPExecutor()
        var parser = new GroovyParser()
        var request = new ParseRequest()
        request.url = "https://www.sina.com.cn"
        request.text = httpExecutor.executeGetRequest(request.url, null)
        var parseResponse = parser.parse(request)
        parseResponse.fieldMap.each { key, value -> println(key + "->" + value) }
    }
}
