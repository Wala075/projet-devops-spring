package tn.esprit.wesleti_walaeddine_4.webcontroller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.wesleti_walaeddine_4.domaine.Client;
import tn.esprit.wesleti_walaeddine_4.services.IClientService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class ClientRestControllerTest {

    @Mock
    private IClientService service;

    @InjectMocks
    private ClientRestController controller;

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void httpGet_clients_retourne200() throws Exception {
        when(service.findAll()).thenReturn(List.of(new Client()));

        mvc.perform(get("/clients")).andExpect(status().isOk());
    }

    @Test
    void httpDelete_client_retourne200() throws Exception {
        mvc.perform(delete("/clients/1")).andExpect(status().isOk());

        verify(service).deleteById(1L);
    }

    @Test
    void create_delegueAuService() {
        Client c = new Client();
        when(service.create(c)).thenReturn(c);

        assertSame(c, controller.create(c));
    }

    @Test
    void findAll_delegueAuService() {
        when(service.findAll()).thenReturn(List.of(new Client()));

        assertEquals(1, controller.findAll().size());
    }

    @Test
    void findById_delegueAuService() {
        Client c = new Client();
        when(service.findById(1L)).thenReturn(c);

        assertSame(c, controller.findById(1L));
    }

    @Test
    void update_delegueAuService() {
        Client c = new Client();
        when(service.update(1L, c)).thenReturn(c);

        assertSame(c, controller.update(1L, c));
    }

    @Test
    void deleteById_delegueAuService() {
        controller.deleteById(1L);

        verify(service).deleteById(1L);
    }
}
