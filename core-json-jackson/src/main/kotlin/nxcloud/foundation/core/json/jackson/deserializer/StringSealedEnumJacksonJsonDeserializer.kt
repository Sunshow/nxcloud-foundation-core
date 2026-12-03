package nxcloud.foundation.core.json.jackson.deserializer

import io.github.oshai.kotlinlogging.KotlinLogging
import nxcloud.foundation.core.lang.enumeration.StringSealedEnum
import tools.jackson.core.JsonParser
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.ValueDeserializer

open class StringSealedEnumJacksonJsonDeserializer<T : StringSealedEnum>(
    private val enumType: Class<T>
) : ValueDeserializer<T>() {

    private val logger = KotlinLogging.logger {}

    override fun deserialize(
        p: JsonParser,
        ctxt: DeserializationContext
    ): T? {
        val value: String? = p.valueAsString

        return value
            ?.let {
                StringSealedEnum.valueOf(enumType, it)
            }
    }

}
