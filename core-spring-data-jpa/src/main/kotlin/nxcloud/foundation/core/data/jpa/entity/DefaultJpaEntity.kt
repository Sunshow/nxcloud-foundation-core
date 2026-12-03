package nxcloud.foundation.core.data.jpa.entity

import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.MappedSuperclass
import nxcloud.foundation.core.data.jpa.id.DeployContextIdGenerator
import java.time.LocalDateTime

@MappedSuperclass
abstract class DefaultJpaEntity : JpaEntity(), LongIdPK, CreatedTimeField, UpdatedTimeField {

    @Id
    @DeployContextIdGenerator
    @GeneratedValue
    override var id: Long = 0

    override var createdTime: LocalDateTime = LocalDateTime.now()

    override var updatedTime: LocalDateTime = LocalDateTime.now()

}