package nxcloud.foundation.core.data.jpa.repository.support

import jakarta.persistence.EntityManager
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory
import org.springframework.data.repository.core.RepositoryMetadata

open class AdvancedJpaRepositoryFactory(
    protected val entityManager: EntityManager,
) : JpaRepositoryFactory(entityManager) {

    override fun getRepositoryBaseClass(metadata: RepositoryMetadata): Class<*> {
        return AdvancedJpaRepository::class.java
    }
}
