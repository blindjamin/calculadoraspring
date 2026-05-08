package cl.usm.calculadoraspring.controllers;

import cl.usm.calculadoraspring.entities.CalculadoraRequest;
import cl.usm.calculadoraspring.services.CalculadoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculadoraController {

    @Autowired
    private CalculadoraService calculadoraService;

    @PostMapping("/calcular")
    public ResponseEntity<?> calcular(@RequestBody CalculadoraRequest calculadoraRequest) {
        if (calculadoraRequest.getN1() == null || calculadoraRequest.getN2() == null || calculadoraRequest.getOperacion() == null) {
            return new ResponseEntity<>("Faltan parámetros", HttpStatus.BAD_REQUEST);
        }

        try {
            double res = calculadoraService.calcular(calculadoraRequest.getOperacion(), calculadoraRequest.getN1(), calculadoraRequest.getN2());
            return new ResponseEntity<>(res, HttpStatus.OK);
        } catch (NumberFormatException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
