package org.bootcamp2025_ey.wlad.bootcamp2025_training;

import org.bootcamp2025_ey.wlad.bootcamp2025_training.model.*;
import org.bootcamp2025_ey.wlad.bootcamp2025_training.repository.InsuredsRepository;
import org.bootcamp2025_ey.wlad.bootcamp2025_training.repository.PolicyRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest   // boots only JPA layer with in-memory DB
class PolicyRepositoryTest {

    @Autowired
    private PolicyRepository policyRepository;

    @Autowired
    private InsuredsRepository insuredsRepository;

    @Test
    @DisplayName("findAllByInsuredCity returns only policies of insureds in given city")
    void findPoliciesByCity() {
        // Arrange: create insureds in different cities
        CustomerAddress warsawAddr = new CustomerAddress("00-001", "Main St 1", "Warsaw");
        Insured insuredWarsaw = new Insured("Alice Warsaw", "1990-01-01", warsawAddr);
        insuredWarsaw = insuredsRepository.save(insuredWarsaw);

        CustomerAddress krakowAddr = new CustomerAddress("30-002", "Side St 2", "Krakow");
        Insured insuredKrakow = new Insured("Bob Krakow", "1992-02-02", krakowAddr);
        insuredKrakow = insuredsRepository.save(insuredKrakow);

        Policy warsawPolicy = new Policy();
        warsawPolicy.setPolicyNumber("POL-WAW-1");
        warsawPolicy.setInsured(insuredWarsaw);
        policyRepository.save(warsawPolicy);

        Policy krakowPolicy = new Policy();
        krakowPolicy.setPolicyNumber("POL-KRK-1");
        krakowPolicy.setInsured(insuredKrakow);
        policyRepository.save(krakowPolicy);

        // Act
        List<Policy> found = policyRepository.findAllByInsuredCity("Warsaw");

        // Assert
        assertThat(found)
                .hasSize(1)
                .first()
                .extracting(Policy::getPolicyNumber)
                .isEqualTo("POL-WAW-1");
    }
}