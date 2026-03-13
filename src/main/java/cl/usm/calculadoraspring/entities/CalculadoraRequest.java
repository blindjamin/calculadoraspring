package cl.usm.calculadoraspring.entities;

import lombok.*;
;
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor

public class CalculadoraRequest {

    private String operacion;
    private Double n1;
    private Double n2;


}
