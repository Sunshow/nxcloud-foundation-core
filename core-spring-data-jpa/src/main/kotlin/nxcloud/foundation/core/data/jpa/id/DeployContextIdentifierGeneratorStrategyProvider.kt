package nxcloud.foundation.core.data.jpa.id

import nxcloud.foundation.core.data.jpa.constant.JpaConstants

class DeployContextIdentifierGeneratorStrategyProvider : IdentifierGeneratorStrategyProvider {
    override fun getStrategies(): Map<String, Class<*>> {
        return mapOf(JpaConstants.ID_GENERATOR_STRATEGY to DeployContextIdentifierGenerator::class.java)
    }
}