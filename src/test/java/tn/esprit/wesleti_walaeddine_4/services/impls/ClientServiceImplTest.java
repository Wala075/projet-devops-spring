package tn.esprit.wesleti_walaeddine_4.services.impls;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Client;
import tn.esprit.wesleti_walaeddine_4.repository.IClientRepository;
import tn.esprit.wesleti_walaeddine_4.exception.ResourceNotFoundException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private IClientRepository repository;

    @InjectMocks
    private ClientServiceImpl service;

    private Client client(String nom, String email) {
        Client c = new Client();
        c.setNom(nom);
        c.setEmail(email);
        return c;
    }

    @Test
    void create_sauvegardeUnClientValide() {
        Client c = client("Ben Ali", "a@mail.com");
        when(repository.save(c)).thenReturn(c);

        assertSame(c, service.create(c));
        verify(repository).save(c);
    }

    @Test
    void create_refuseUnClientAvecIdentifiant() {
        Client c = client("Ben Ali", "a@mail.com");
        c.setIdClient(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(c));
        verify(repository, never()).save(any());
    }

    @Test
    void create_refuseUnNomVide() {
        Client invalide1 = client(" ", "a@mail.com");
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide1));
        Client invalide2 = client(null, "a@mail.com");
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide2));
    }

    @Test
    void create_refuseUnEmailVide() {
        Client invalide3 = client("Ben Ali", "");
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide3));
    }

    @Test
    void findById_retourneLeClient() {
        Client c = client("Ben Ali", "a@mail.com");
        when(repository.findById(1L)).thenReturn(Optional.of(c));

        assertSame(c, service.findById(1L));
    }

    @Test
    void findById_leveUneExceptionSiAbsent() {
        when(repository.findById(9L)).thenReturn(Optional.empty());

        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> service.findById(9L));
        assertTrue(ex.getMessage().contains("9"));
    }

    @Test
    void findAll_retourneLaListe() {
        when(repository.findAll()).thenReturn(List.of(new Client(), new Client()));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void update_recopieLesAttributs() {
        Client existant = client("Ancien", "old@mail.com");
        Client nouveau = client("Nouveau", "new@mail.com");
        nouveau.setPrenom("Ahmed");
        nouveau.setTelephone("123");
        nouveau.setNumPermis("P1");
        nouveau.setDateInscription(LocalDate.of(2026, 1, 1));
        when(repository.findById(1L)).thenReturn(Optional.of(existant));
        when(repository.save(existant)).thenReturn(existant);

        Client resultat = service.update(1L, nouveau);

        assertEquals("Nouveau", resultat.getNom());
        assertEquals("new@mail.com", resultat.getEmail());
        assertEquals("Ahmed", resultat.getPrenom());
        assertEquals("123", resultat.getTelephone());
        assertEquals("P1", resultat.getNumPermis());
        assertEquals(LocalDate.of(2026, 1, 1), resultat.getDateInscription());
    }

    @Test
    void update_refuseDesDonneesInvalides() {
        when(repository.findById(1L)).thenReturn(Optional.of(new Client()));

        Client invalide4 = client("", "a@mail.com");
        assertThrows(IllegalArgumentException.class, () -> service.update(1L, invalide4));
        verify(repository, never()).save(any());
    }

    @Test
    void deleteById_supprimeSiExistant() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void deleteById_leveUneExceptionSiAbsent() {
        when(repository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(1L));
        verify(repository, never()).deleteById(any());
    }
}
