package nxcloud.foundation.core.data.jpa.id

/**
 * Hibernate 7 移除了 org.hibernate.jpa.spi.IdentifierGeneratorStrategyProvider，
 * 保留同名策略提供者接口以兼容历史配置引用。
 */
interface IdentifierGeneratorStrategyProvider {
    fun getStrategies(): Map<String, Class<*>>
}
