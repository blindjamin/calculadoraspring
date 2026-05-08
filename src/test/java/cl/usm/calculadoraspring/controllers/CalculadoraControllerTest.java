package cl.usm.calculadoraspring.controllers;

import cl.usm.calculadoraspring.entities.CalculadoraRequest;
import cl.usm.calculadoraspring.services.CalculadoraService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CalculadoraController.class)
public class CalculadoraControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CalculadoraService calculadoraService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCalcularSumaExitosa() throws Exception {
        CalculadoraRequest request = new CalculadoraRequest("+", 10.0, 5.0);
        Mockito.when(calculadoraService.calcular("+", 10.0, 5.0)).thenReturn(15.0);

        mockMvc.perform(post("/calcular")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("15.0"));
    }

    @Test
    public void testCalcularFaltanParametros() throws Exception {
        CalculadoraRequest request = new CalculadoraRequest(); // Request vacío
        request.setOperacion("+");
        request.setN1(10.0);
        // Faltaría N2

        mockMvc.perform(post("/calcular")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Faltan parámetros"));
    }

    @Test
    public void testCalcularDivisionPorCero() throws Exception {
        CalculadoraRequest request = new CalculadoraRequest("/", 10.0, 0.0);
        Mockito.when(calculadoraService.calcular(eq("/"), eq(10.0), eq(0.0)))
                .thenThrow(new NumberFormatException("Division by zero"));

        mockMvc.perform(post("/calcular")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Division by zero"));
    }
}
