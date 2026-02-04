import xin.manong.darwin.parser.sdk.HTMLParser
import xin.manong.darwin.parser.sdk.ParseRequest
import xin.manong.darwin.parser.sdk.ParseResponse

class GroovyParser extends HTMLParser {

    @Override
    ParseResponse parse(ParseRequest request) throws Exception {
        var fieldMap = new HashMap()
        fieldMap.put("html", request.text)
        return ParseResponse.buildOK(fieldMap)
    }
}
