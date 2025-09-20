package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString(exclude = "empresa")
@EqualsAndHashCode(exclude = "empresa")


public class Sucursal {
    private String Nombre;
    private LocalTime HorarioApertura;
    private LocalTime HorarioCierre;
    private boolean es_Casa_Matriz;

    private Domicilio domicilio;

    private Empresa empresa;
}
