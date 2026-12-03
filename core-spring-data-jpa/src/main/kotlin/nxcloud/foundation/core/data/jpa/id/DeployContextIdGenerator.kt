package nxcloud.foundation.core.data.jpa.id

import org.hibernate.annotations.IdGeneratorType

/**
 * 基于部署上下文 IdGeneratorFacade 生成主键（Hibernate 7 @IdGeneratorType 现代方式）
 */
@IdGeneratorType(DeployContextIdentifierGenerator::class)
@Target(AnnotationTarget.FIELD, AnnotationTarget.PROPERTY_GETTER)
@Retention(AnnotationRetention.RUNTIME)
annotation class DeployContextIdGenerator
