package jan.jan.trouble_ticket_service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jan.jan.trouble_ticket_service.model.Error;
import jan.jan.trouble_ticket_service.model.Note;
import jan.jan.trouble_ticket_service.model.TroubleTicket;
import jan.jan.trouble_ticket_service.model.TroubleTicketSummary;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.time.temporal.ChronoUnit;
import java.util.List;

import static jan.jan.trouble_ticket_service.enums.TroubleTicketStatus.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import({PostgresTestConfiguration.class,
        MockMvcTestConfiguration.class})
public class TroubleTicketApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTroubleTicketApi() throws Exception {
        // CREATION ATTEMPT WITHOUT BEARER TOKEN
        ResultActions actions = mockMvc.perform(post("/api/v1/troubleTicket")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "externalId": "OK-123456789001",
                          "serviceId": 987654321,
                          "description": "Brak transmisji danych dla usługi klienta.",
                          "status": "new",
                          "note": "Zgłoszenie utworzone przez konto API partnera."
                        }
                        """));
        actions.andExpect(status().isUnauthorized());

        Error error = objectMapper.readValue(
                actions.andReturn().getResponse().getContentAsString(),
                Error.class
        );

        assertThat(error.getCode()).isEqualTo("UNAUTHORIZED");
        assertThat(error.getMessage()).isEqualTo("Brak poprawnego Bearer tokenu.");
        assertThat(error.getRequestId()).isNotBlank();







        // FETCH JWT
        actions = mockMvc.perform(get("/api/v1/jwt?tenantId=Telecom"));
        actions.andExpect(status().isOk());
        MockHttpServletResponse response = actions.andReturn().getResponse();

        String telecomJwt = response.getContentAsString();
        assertNotNull(telecomJwt);





        // CREATION ATTEMPT WITH PROPER BEARER TOKEN
        actions = mockMvc.perform(post("/api/v1/troubleTicket")
                .header("Authorization", "Bearer " + telecomJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "externalId": "OK-123456789001",
                          "serviceId": 987654321,
                          "description": "Brak transmisji danych dla usługi klienta.",
                          "status": "new",
                          "note": "Zgłoszenie utworzone przez konto API partnera."
                        }
                        """));
        actions.andExpect(status().isCreated());

        response = actions.andReturn().getResponse();
        TroubleTicket createdTicket = objectMapper.readValue(
                response.getContentAsString(),
                TroubleTicket.class
        );

        assertEquals( "OK-123456789001", createdTicket.getExternalId());
        assertEquals(987654321, createdTicket.getServiceId());
        assertEquals("Brak transmisji danych dla usługi klienta.", createdTicket.getDescription());
        assertThat(createdTicket.getStatus()).isIn(List.of(NEW, ACKNOWLEDGED));

        assertNotNull(createdTicket.getNotes());
        assertEquals(1, createdTicket.getNotes().size());
        assertEquals("NOTE-000001", createdTicket.getNotes().get(0).getCanonicalId());
        assertEquals("Zgłoszenie utworzone przez konto API partnera.", createdTicket.getNotes().get(0).getText());
        var creationDate = createdTicket.getNotes().get(0).getCreationDate();
        assertNotNull(creationDate);

        var year = creationDate.getYear();
        var prefix = "TT-%d-".formatted(year);
        assertThat(createdTicket.getCanonicalId()).startsWith(prefix);
        assertThat(createdTicket.getCanonicalId().substring(prefix.length()))
                .isNotBlank().matches("\\d+");

        String location = response.getHeaderValue("Location").toString();
        assertThat(location).endsWith("/troubleTicket/" + createdTicket.getCanonicalId());









        // CREATION ATTEMPT WITH THE SAME EXTERNAL ID
        actions = mockMvc.perform(post("/api/v1/troubleTicket")
                .header("Authorization", "Bearer " + telecomJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "externalId": "OK-123456789001",
                          "serviceId": 987654321,
                          "description": "Brak transmisji danych dla usługi klienta.",
                          "status": "new",
                          "note": "Zgłoszenie utworzone przez konto API partnera."
                        }
                        """));
        actions.andExpect(status().isOk());

        response = actions.andReturn().getResponse();
        createdTicket = objectMapper.readValue(
                response.getContentAsString(),
                TroubleTicket.class
        );

        assertEquals( "OK-123456789001", createdTicket.getExternalId());
        assertEquals(987654321, createdTicket.getServiceId());
        assertEquals("Brak transmisji danych dla usługi klienta.", createdTicket.getDescription());
        assertNotNull(createdTicket);

        assertNotNull(createdTicket.getNotes());
        assertThat(createdTicket.getNotes()).hasSizeGreaterThanOrEqualTo(1);
        assertEquals("NOTE-000001", createdTicket.getNotes().get(0).getCanonicalId());
        assertEquals("Zgłoszenie utworzone przez konto API partnera.", createdTicket.getNotes().get(0).getText());
        assertEquals(creationDate.truncatedTo(ChronoUnit.SECONDS), createdTicket.getNotes().get(0).getCreationDate().truncatedTo(ChronoUnit.SECONDS));

        year = createdTicket.getNotes().get(0).getCreationDate().getYear();
        prefix = "TT-%d-".formatted(year);
        assertThat(createdTicket.getCanonicalId()).startsWith(prefix);
        assertThat(createdTicket.getCanonicalId().substring(prefix.length()))
                .isNotBlank().matches("\\d+");

        assertEquals(location, response.getHeaderValue("Location"));










        // GET ATTEMPT WITH MALFORMED JWT
        actions = mockMvc.perform(get("/api/v1/troubleTicket/" + createdTicket.getCanonicalId())
                .header("Authorization", "Bearer " + telecomJwt.substring(0, telecomJwt.length()-5) + "ERroR"));
        actions.andExpect(status().isUnauthorized());

        error = objectMapper.readValue(
                actions.andReturn().getResponse().getContentAsString(),
                Error.class
        );

        assertThat(error.getCode()).isEqualTo("UNAUTHORIZED");
        assertThat(error.getMessage()).isEqualTo("Brak poprawnego Bearer tokenu.");
        assertThat(error.getRequestId()).isNotBlank();







        // GET ATTEMPT WITH NON-EXISTING ID
        actions = mockMvc.perform(get("/api/v1/troubleTicket/TT-1410-000001")
                .header("Authorization", "Bearer " + telecomJwt));
        actions.andExpect(status().isNotFound());

        error = objectMapper.readValue(
                actions.andReturn().getResponse().getContentAsString(),
                Error.class
        );

        assertThat(error.getCode()).isEqualTo("TROUBLE_TICKET_NOT_FOUND");
        assertThat(error.getMessage()).isEqualTo("Zgłoszenie nie istnieje albo nie jest widoczne w tenant scope użytkownika.");
        assertThat(error.getRequestId()).isNotBlank();






        // GET ATTEMPT WITH PROPER JWT
        actions = mockMvc.perform(get("/api/v1/troubleTicket/" + createdTicket.getCanonicalId())
                .header("Authorization", "Bearer " + telecomJwt));
        actions.andExpect(status().isOk());

        response = actions.andReturn().getResponse();
        createdTicket = objectMapper.readValue(
                response.getContentAsString(),
                TroubleTicket.class
        );

        assertEquals( "OK-123456789001", createdTicket.getExternalId());
        assertEquals(987654321, createdTicket.getServiceId());
        assertEquals("Brak transmisji danych dla usługi klienta.", createdTicket.getDescription());
        assertNotNull(createdTicket);

        assertNotNull(createdTicket.getNotes());
        assertThat(createdTicket.getNotes()).hasSizeGreaterThanOrEqualTo(1);
        assertEquals("NOTE-000001", createdTicket.getNotes().get(0).getCanonicalId());
        assertEquals("Zgłoszenie utworzone przez konto API partnera.", createdTicket.getNotes().get(0).getText());
        assertEquals(creationDate.truncatedTo(ChronoUnit.SECONDS), createdTicket.getNotes().get(0).getCreationDate().truncatedTo(ChronoUnit.SECONDS));

        year = createdTicket.getNotes().get(0).getCreationDate().getYear();
        prefix = "TT-%d-".formatted(year);
        assertThat(createdTicket.getCanonicalId()).startsWith(prefix);
        assertThat(createdTicket.getCanonicalId().substring(prefix.length()))
                .isNotBlank().matches("\\d+");







        // NOTE CREATION ATTEMPT
        actions = mockMvc.perform(post("/api/v1/troubleTicket/%s/note".formatted(createdTicket.getCanonicalId()))
                .header("Authorization", "Bearer " + telecomJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "text": "Zgłoszenie zostało przyjęte do realizacji."
                        }
                        """));
        actions.andExpect(status().isCreated());

        response = actions.andReturn().getResponse();
        Note createdNote = objectMapper.readValue(
                response.getContentAsString(),
                Note.class
        );


        assertThat(createdNote.getCanonicalId()).isEqualTo("NOTE-000002");
        assertThat(createdNote.getText()).isEqualTo("Zgłoszenie zostało przyjęte do realizacji.");
        assertThat(createdNote.getCreationDate()).isAfter(creationDate);







        // FETCH ANOTHER JWT
        actions = mockMvc.perform(get("/api/v1/jwt?tenantId=NetGo"));
        actions.andExpect(status().isOk());
        response = actions.andReturn().getResponse();

        String netGoJwt = response.getContentAsString();
        assertNotNull(netGoJwt);





        // CREATION ATTEMPT WITH ANOTHER BEARER TOKEN BUT WITH INVALID STATUS
        actions = mockMvc.perform(post("/api/v1/troubleTicket")
                .header("Authorization", "Bearer " + netGoJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "externalId": "OK-123456789001",
                          "serviceId": 987654321,
                          "description": "Internet siadł :(",
                          "status": "acknowledge",
                          "note": "Zgłoszenie utworzone przez użytkownika końcowego."
                        }
                        """));
        actions.andExpect(status().isBadRequest());

        response = actions.andReturn().getResponse();
        error = objectMapper.readValue(
                response.getContentAsString(),
                Error.class
        );

        assertThat(error.getCode()).isEqualTo("VALIDATION_ERROR");
        assertThat(error.getMessage()).isEqualTo("Pole 'status' ma niedozwoloną wartość dla tej operacji.");
        assertThat(error.getRequestId()).isNotBlank();







        // CREATION ATTEMPT WITH ANOTHER BEARER TOKEN
        actions = mockMvc.perform(post("/api/v1/troubleTicket")
                .header("Authorization", "Bearer " + netGoJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "externalId": "OK-123456789001",
                          "serviceId": 987654321,
                          "description": "Internet siadł :(",
                          "status": "new",
                          "note": "Zgłoszenie utworzone przez użytkownika końcowego."
                        }
                        """));
        actions.andExpect(status().isCreated());

        response = actions.andReturn().getResponse();
        TroubleTicket anotherCreatedTicket = objectMapper.readValue(
                response.getContentAsString(),
                TroubleTicket.class
        );


        assertEquals( "OK-123456789001", anotherCreatedTicket.getExternalId());
        assertEquals(987654321, anotherCreatedTicket.getServiceId());
        assertEquals("Internet siadł :(", anotherCreatedTicket.getDescription());
        assertThat(anotherCreatedTicket.getStatus()).isIn(List.of(NEW, ACKNOWLEDGED));

        assertNotNull(anotherCreatedTicket.getNotes());
        assertEquals(1, anotherCreatedTicket.getNotes().size());
        assertEquals("NOTE-000001", anotherCreatedTicket.getNotes().get(0).getCanonicalId());
        assertEquals("Zgłoszenie utworzone przez użytkownika końcowego.", anotherCreatedTicket.getNotes().get(0).getText());
        var anotherCreationDate = anotherCreatedTicket.getNotes().get(0).getCreationDate();
        assertNotNull(creationDate);

        year = anotherCreationDate.getYear();
        prefix = "TT-%d-".formatted(year);
        assertThat(anotherCreatedTicket.getCanonicalId()).startsWith(prefix);
        assertThat(anotherCreatedTicket.getCanonicalId().substring(prefix.length()))
                .isNotBlank().matches("\\d+");

        location = response.getHeaderValue("Location").toString();
        assertThat(location).endsWith("/troubleTicket/" + anotherCreatedTicket.getCanonicalId());

        assertThat(anotherCreationDate).isAfter(creationDate);










        // SECOND CREATION ATTEMPT WITH ANOTHER BEARER TOKEN
        actions = mockMvc.perform(post("/api/v1/troubleTicket")
                .header("Authorization", "Bearer " + netGoJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "externalId": "OK-123456789002",
                          "serviceId": 987654321,
                          "description": "Mi też net siadł :/",
                          "status": "new",
                          "note": "Zgłoszenie utworzone przez innego użytkownika końcowego."
                        }
                        """));
        actions.andExpect(status().isCreated());

        response = actions.andReturn().getResponse();
        TroubleTicket secondAnotherCreatedTicket = objectMapper.readValue(
                response.getContentAsString(),
                TroubleTicket.class
        );


        assertEquals( "OK-123456789002", secondAnotherCreatedTicket.getExternalId());
        assertEquals(987654321, secondAnotherCreatedTicket.getServiceId());
        assertEquals("Mi też net siadł :/", secondAnotherCreatedTicket.getDescription());
        assertThat(secondAnotherCreatedTicket.getStatus()).isIn(List.of(NEW, ACKNOWLEDGED));

        assertNotNull(secondAnotherCreatedTicket.getNotes());
        assertEquals(1, secondAnotherCreatedTicket.getNotes().size());
        assertEquals("NOTE-000001", secondAnotherCreatedTicket.getNotes().get(0).getCanonicalId());
        assertEquals("Zgłoszenie utworzone przez innego użytkownika końcowego.", secondAnotherCreatedTicket.getNotes().get(0).getText());
        var secondAnotherCreationDate = secondAnotherCreatedTicket.getNotes().get(0).getCreationDate();
        assertNotNull(creationDate);

        year = secondAnotherCreationDate.getYear();
        prefix = "TT-%d-".formatted(year);
        assertThat(secondAnotherCreatedTicket.getCanonicalId()).startsWith(prefix);
        assertThat(secondAnotherCreatedTicket.getCanonicalId().substring(prefix.length()))
                .isNotBlank().matches("\\d+");

        location = response.getHeaderValue("Location").toString();
        assertThat(location).endsWith("/troubleTicket/" + secondAnotherCreatedTicket.getCanonicalId());

        assertThat(secondAnotherCreationDate).isAfter(anotherCreationDate);
        assertThat(secondAnotherCreatedTicket.getCanonicalId()).isNotEqualTo(anotherCreatedTicket.getCanonicalId());







        // GET ALL TICKETS FOR ANOTHER TENANT
        actions = mockMvc.perform(get("/api/v1/troubleTicket")
                .header("Authorization", "Bearer " + netGoJwt));
        actions.andExpect(status().isOk());

        response = actions.andReturn().getResponse();
        List<TroubleTicketSummary> tickets = objectMapper.readValue(
                response.getContentAsString(),
                new TypeReference<List<TroubleTicketSummary>>() {});



        assertThat(tickets).hasSize(2);
        var anotherCreatedTicketSummary = tickets.stream().filter(t -> "OK-123456789001".equals(t.getExternalId())).findFirst().get();
        var secondAnotherCreatedTicketSummary = tickets.stream().filter(t -> "OK-123456789002".equals(t.getExternalId())).findFirst().get();

        assertThat(anotherCreatedTicketSummary.getServiceId()).isEqualTo(anotherCreatedTicket.getServiceId());
        assertThat(anotherCreatedTicketSummary.getDescription()).isEqualTo(anotherCreatedTicket.getDescription());
        assertThat(anotherCreatedTicketSummary.getStatus()).isEqualTo(anotherCreatedTicket.getStatus());

        assertThat(secondAnotherCreatedTicketSummary.getServiceId()).isEqualTo(secondAnotherCreatedTicket.getServiceId());
        assertThat(secondAnotherCreatedTicketSummary.getDescription()).isEqualTo(secondAnotherCreatedTicket.getDescription());
        assertThat(secondAnotherCreatedTicketSummary.getStatus()).isEqualTo(secondAnotherCreatedTicket.getStatus());






        // SECOND NOTE CREATION ATTEMPT FOR FIRST TENANT FOR NON-EXISTING TICKET
        actions = mockMvc.perform(post("/api/v1/troubleTicket/TT-2026-000002/note")
                .header("Authorization", "Bearer " + telecomJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "text": "Zgłoszenie przeznaczono do zamknięcia."
                        }
                        """));
        actions.andExpect(status().isNotFound());

        error = objectMapper.readValue(
                actions.andReturn().getResponse().getContentAsString(),
                Error.class
        );

        assertThat(error.getCode()).isEqualTo("TROUBLE_TICKET_NOT_FOUND");
        assertThat(error.getMessage()).isEqualTo("Zgłoszenie nie istnieje albo nie jest widoczne w tenant scope użytkownika.");
        assertThat(error.getRequestId()).isNotBlank();











        // SECOND NOTE CREATION ATTEMPT FOR FIRST TENANT
        actions = mockMvc.perform(post("/api/v1/troubleTicket/%s/note".formatted(createdTicket.getCanonicalId()))
                .header("Authorization", "Bearer " + telecomJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "text": "Zgłoszenie przeznaczono do zamknięcia."
                        }
                        """));
        actions.andExpect(status().isCreated());

        response = actions.andReturn().getResponse();
        createdNote = objectMapper.readValue(
                response.getContentAsString(),
                Note.class
        );


        assertThat(createdNote.getCanonicalId()).isEqualTo("NOTE-000003");
        assertThat(createdNote.getText()).isEqualTo("Zgłoszenie przeznaczono do zamknięcia.");
        assertThat(createdNote.getCreationDate()).isAfter(creationDate);






        // ATTEMPT OF CLOSING TICKET OF FIRST TENANT WITH WRONG FIELD NAME
        actions = mockMvc.perform(patch("/api/v1/troubleTicket/%s".formatted(createdTicket.getCanonicalId()))
                .header("Authorization", "Bearer " + telecomJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "statut": "closed"
                        }
                        """));
        actions.andExpect(status().isBadRequest());
        error = objectMapper.readValue(
                actions.andReturn().getResponse().getContentAsString(),
                Error.class
        );

        assertThat(error.getCode()).isEqualTo("VALIDATION_ERROR");
        assertThat(error.getMessage()).isEqualTo("Pole 'status' musi mieć wartość.");
        assertThat(error.getRequestId()).isNotBlank();






        // CLOSING TICKET OF FIRST TENANT
        actions = mockMvc.perform(patch("/api/v1/troubleTicket/%s".formatted(createdTicket.getCanonicalId()))
                .header("Authorization", "Bearer " + telecomJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "status": "closed"
                        }
                        """));
        actions.andExpect(status().isOk());

        response = actions.andReturn().getResponse();
        TroubleTicket closedTicket = objectMapper.readValue(
                response.getContentAsString(),
                TroubleTicket.class
        );

        assertEquals( "OK-123456789001", closedTicket.getExternalId());
        assertEquals(987654321, closedTicket.getServiceId());
        assertEquals("Brak transmisji danych dla usługi klienta.", closedTicket.getDescription());
        assertThat(closedTicket.getStatus()).isEqualTo(CLOSED);

        assertNotNull(closedTicket.getNotes());
        assertEquals(3, closedTicket.getNotes().size());

        var note1 = closedTicket.getNotes().stream().filter(n -> "NOTE-000001".equals(n.getCanonicalId())).findFirst().get();
        var note2 = closedTicket.getNotes().stream().filter(n -> "NOTE-000002".equals(n.getCanonicalId())).findFirst().get();
        var note3 = closedTicket.getNotes().stream().filter(n -> "NOTE-000003".equals(n.getCanonicalId())).findFirst().get();

        assertEquals("Zgłoszenie utworzone przez konto API partnera.", note1.getText());
        assertEquals("Zgłoszenie zostało przyjęte do realizacji.", note2.getText());
        assertEquals("Zgłoszenie przeznaczono do zamknięcia.", note3.getText());
        assertThat(note1.getCreationDate()).isBefore(note2.getCreationDate()).isBefore(note3.getCreationDate());

        creationDate = note1.getCreationDate();
        assertNotNull(creationDate);

        year = creationDate.getYear();
        prefix = "TT-%d-".formatted(year);
        assertThat(closedTicket.getCanonicalId()).startsWith(prefix);
        assertThat(closedTicket.getCanonicalId().substring(prefix.length()))
                .isNotBlank().matches("\\d+");









        // GET ALL FOR FIRST TENANT
        actions = mockMvc.perform(get("/api/v1/troubleTicket")
                .header("Authorization", "Bearer " + telecomJwt));
        actions.andExpect(status().isOk());

        response = actions.andReturn().getResponse();
        tickets = objectMapper.readValue(
                response.getContentAsString(),
                new TypeReference<List<TroubleTicketSummary>>() {});

        assertThat(tickets).hasSize(1);
        assertThat(tickets.getFirst().getExternalId()).isEqualTo("OK-123456789001");
        assertThat(tickets.getFirst().getServiceId()).isEqualTo(987654321);
        assertThat(tickets.getFirst().getDescription()).isEqualTo("Brak transmisji danych dla usługi klienta.");
        assertThat(tickets.getFirst().getStatus()).isEqualTo(CLOSED);

    }

}
