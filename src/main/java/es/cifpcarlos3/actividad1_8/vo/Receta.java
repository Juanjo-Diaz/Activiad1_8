package es.cifpcarlos3.actividad1_8.vo;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Receta {
    String nombre;
    String tipo;
    Origen origen;
    List<Ingrediente> ingredientes;
}
