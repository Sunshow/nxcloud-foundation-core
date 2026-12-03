package nxcloud.foundation.core.json.jackson.filter

import nxcloud.foundation.core.json.annotation.NXJsonSceneFilter
import org.junit.jupiter.api.Test
import tools.jackson.core.JsonGenerator
import tools.jackson.databind.BeanDescription
import tools.jackson.databind.BeanProperty
import tools.jackson.databind.SerializationConfig
import tools.jackson.databind.SerializationContext
import tools.jackson.databind.ValueSerializer
import tools.jackson.databind.json.JsonMapper
import tools.jackson.databind.module.SimpleModule
import tools.jackson.databind.ser.ValueSerializerModifier
import tools.jackson.databind.ser.std.StdSerializer
import java.io.StringWriter

class NXJsonSceneFilterTest {

    @Test
    fun testSceneFilter() {
        val employee = Employee("张三", 18, listOf("篮球", "足球", "乒乓球"))
        val objectMapper = JsonMapper.builder()
            .addModule(object : SimpleModule() {
                override fun setupModule(context: SetupContext) {
                    super.setupModule(context)

                    context.addSerializerModifier(object : ValueSerializerModifier() {
                        override fun modifySerializer(
                            config: SerializationConfig,
                            beanDescRef: BeanDescription.Supplier,
                            serializer: ValueSerializer<*>
                        ): ValueSerializer<*> {
                            @Suppress("UNCHECKED_CAST")
                            return SceneJsonSerializer(config, beanDescRef.get(), serializer as ValueSerializer<Any>)
                        }
                    })
                }
            })
            .build()

        val writer = SceneStringWriter("test")
        objectMapper.writeValue(writer, employee)

        println(writer.toString())
    }

    internal class SceneStringWriter(val scene: String) : StringWriter()

    internal class SceneJsonSerializer<T : Any>(
        private val config: SerializationConfig,
        private val beanDesc: BeanDescription,
        private val defaultSerializer: ValueSerializer<T>,
    ) : StdSerializer<T>(beanDesc.type) {

        override fun serialize(value: T, gen: JsonGenerator, ctxt: SerializationContext) {
            val outputTarget = gen.streamWriteOutputTarget()
            if (outputTarget is SceneStringWriter) {
                val scene = outputTarget.scene
            }
            defaultSerializer.serialize(value, gen, ctxt)
        }

        override fun createContextual(ctxt: SerializationContext, property: BeanProperty?): ValueSerializer<*> {
            println(property)
            println(beanDesc.classAnnotations.get(NXJsonSceneFilter::class.java))
            println(property?.getAnnotation(NXJsonSceneFilter::class.java))
            return this
        }
    }
}