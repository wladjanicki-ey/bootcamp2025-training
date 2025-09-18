package org.bootcamp2025_ey.wlad.bootcamp2025_training;

import org.bootcamp2025_ey.wlad.bootcamp2025_training.controlers.PolicyController;
import org.bootcamp2025_ey.wlad.bootcamp2025_training.model.Policy;
import org.bootcamp2025_ey.wlad.bootcamp2025_training.services.PolicyService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class PolicyControllerTest {

    @Mock
    private PolicyService service;

    @InjectMocks
    private PolicyController controller;

    @Test
    void policiesByCityEndpointReturnsJson() throws Exception {
        // arrange
        Policy p = new Policy();
        p.setPolicyNumber("TEST-123");
        when(service.findPoliciesByCity("Rome")).thenReturn(List.of(p));

        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        // act + assert
        mockMvc.perform(get("/policies/city/Rome").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].policyNumber").value("TEST-123"));
    }
}