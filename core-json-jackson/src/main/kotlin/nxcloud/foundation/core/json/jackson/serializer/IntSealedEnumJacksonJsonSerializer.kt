package nxcloud.foundation.core.json.jackson.serializer

import nxcloud.foundation.core.lang.enumeration.IntSealedEnum
import tools.jackson.core.JsonGenerator
import tools.jackson.databind.SerializationContext
import tools.jackson.databind.ValueSerializer

open class IntSealedEnumJacksonJsonSerializer : ValueSerializer<IntSealedEnum>() {

    override fun serialize(value: IntSealedEnum, gen: JsonGenerator, ctxt: SerializationContext) {
        gen.writeNumber(value.value)
    }

}
