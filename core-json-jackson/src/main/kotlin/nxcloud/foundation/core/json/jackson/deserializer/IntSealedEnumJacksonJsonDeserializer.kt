package nxcloud.foundation.core.json.jackson.deserializer

import io.github.oshai.kotlinlogging.KotlinLogging
import nxcloud.foundation.core.lang.enumeration.IntSealedEnum
import tools.jackson.core.JsonParser
import tools.jackson.core.JsonToken
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.ValueDeserializer

open class IntSealedEnumJacksonJsonDeserializer<T : IntSealedEnum>(
    private val enumType: Class<T>
) : ValueDeserializer<T>() {

    private val logger = KotlinLogging.logger {}

    override fun deserialize(
        p: JsonParser,
        ctxt: DeserializationContext
    ): T? {
        val currentToken = p.currentToken()
        var value: Int? = null
        if (currentToken == JsonToken.VALUE_NUMBER_INT) {
            value = p.intValue
        } else if (currentToken == JsonToken.VALUE_STRING) {
            val s = p.valueAsString
            if (s != null) {
                try {
                    value = s.toInt()
                } catch (e: NumberFormatException) {
                    logger.error(e) {
                        ("解析自定义enum出错, 无效的值: $s")
                    }
                }
            }
        }

        return value
            ?.let {
                IntSealedEnum.valueOf(enumType, it)
            }
    }

}
