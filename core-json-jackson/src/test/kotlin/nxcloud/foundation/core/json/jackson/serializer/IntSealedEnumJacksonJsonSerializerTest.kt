package nxcloud.foundation.core.json.jackson.serializer

import nxcloud.foundation.core.lang.enumeration.YesNoStatus
import tools.jackson.databind.json.JsonMapper
import tools.jackson.databind.module.SimpleModule
import kotlin.test.Test
import kotlin.test.assertEquals

class IntSealedEnumJacksonJsonSerializerTest {

    private val objectMapper = JsonMapper.builder()
        .addModule(object : SimpleModule() {
            init {
                addSerializer(YesNoStatus::class.java, IntSealedEnumJacksonJsonSerializer())
            }
        })
        .build()

    @Test
    fun testSerialize() {
        assertEquals("1", objectMapper.writeValueAsString(YesNoStatus.Yes))
        assertEquals("0", objectMapper.writeValueAsString(YesNoStatus.No))
    }

}