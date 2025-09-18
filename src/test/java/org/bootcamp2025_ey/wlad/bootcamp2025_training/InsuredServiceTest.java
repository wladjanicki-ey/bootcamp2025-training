package org.bootcamp2025_ey.wlad.bootcamp2025_training;

import org.bootcamp2025_ey.wlad.bootcamp2025_training.model.Insured;
import org.bootcamp2025_ey.wlad.bootcamp2025_training.repository.InsuredCustomDAOJPA;
import org.bootcamp2025_ey.wlad.bootcamp2025_training.repository.InsuredsRepository;
import org.bootcamp2025_ey.wlad.bootcamp2025_training.services.InsuredService;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class InsuredServiceTest {

    private final InsuredsRepository repo = mock(InsuredsRepository.class);
    private final InsuredCustomDAOJPA customDAO = mock(InsuredCustomDAOJPA.class);
    private final InsuredService service = new InsuredService(repo, customDAO);

    @Test
    void getAllInsuredsDelegatesToRepository() {
        when(repo.findAll()).thenReturn(Collections.emptyList());
        assertThat(service.getAllInsureds()).isEmpty();
        verify(repo).findAll();
    }

    @Test
    void getInsuredsForCityDelegatesToCustomDAO() {
        when(customDAO.findInsuredsForCity("Paris")).thenReturn(Collections.emptyList());
        assertThat(service.getInsuredsForCity("Paris")).isEmpty();
        verify(customDAO).findInsuredsForCity("Paris");
    }
}