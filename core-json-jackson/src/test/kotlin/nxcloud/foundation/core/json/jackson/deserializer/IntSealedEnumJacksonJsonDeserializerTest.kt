package nxcloud.foundation.core.json.jackson.deserializer

import nxcloud.foundation.core.lang.enumeration.YesNoStatus
import tools.jackson.databind.json.JsonMapper
import tools.jackson.databind.module.SimpleModule
import kotlin.test.Test
import kotlin.test.assertEquals

class IntSealedEnumJacksonJsonDeserializerTest {

    private val objectMapper = JsonMapper.builder()
        .addModule(object : SimpleModule() {
            init {
                addDeserializer(
                    YesNoStatus::class.java,
                    IntSealedEnumJacksonJsonDeserializer(YesNoStatus::class.java)
                )
            }
        })
        .build()

    @Test
    fun testDeserialize() {
        assertEquals(YesNoStatus.Yes, objectMapper.readValue("1", YesNoStatus::class.java))
        assertEquals(YesNoStatus.No, objectMapper.readValue("0", YesNoStatus::class.java))
    }

}