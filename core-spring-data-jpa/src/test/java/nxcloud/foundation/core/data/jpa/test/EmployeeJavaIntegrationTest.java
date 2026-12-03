package nxcloud.foundation.core.data.jpa.test;

import nxcloud.foundation.core.spring.boot.autoconfigure.support.NXSpringDataJpaAutoConfiguration;
import nxcloud.foundation.core.spring.boot.autoconfigure.support.NXSpringSupportAutoConfiguration;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.autoconfigure.aop.AopAutoConfiguration;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@EntityScan
@DataJpaTest
@ImportAutoConfiguration(classes = {AopAutoConfiguration.class, NXSpringSupportAutoConfiguration.class, NXSpringDataJpaAutoConfiguration.class})
@AutoConfigureTestDatabase
public class EmployeeJavaIntegrationTest {

    @Autowired
    TestEntityManager entityManager;

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    EmployeeService employeeService;

    @Test
    void test() {
        Assertions.assertNotNull(entityManager);
        Assertions.assertNotNull(employeeRepository);
    }

    @Test
    void testPersistent() {
        Employee employee = new Employee("John", 18, false);
        entityManager.persist(employee);
        entityManager.flush();

        Employee found = employeeRepository.findByName(employee.getName());
        Assertions.assertNotNull(found);
    }
}
