package tn.esprit.wesleti_walaeddine_4.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResourceNotFoundExceptionTest {

    @Test
    void leMessageContientLaRessourceEtLIdentifiant() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Client", 7L);

        assertEquals("Client introuvable avec l'identifiant 7", ex.getMessage());
    }
}
