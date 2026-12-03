package nxcloud.foundation.core.json.jackson.serializer

import nxcloud.foundation.core.lang.enumeration.StringSealedEnum
import tools.jackson.core.JsonGenerator
import tools.jackson.databind.SerializationContext
import tools.jackson.databind.ValueSerializer

open class StringSealedEnumJacksonJsonSerializer : ValueSerializer<StringSealedEnum>() {

    override fun serialize(value: StringSealedEnum, gen: JsonGenerator, ctxt: SerializationContext) {
        gen.writeString(value.value)
    }

}
