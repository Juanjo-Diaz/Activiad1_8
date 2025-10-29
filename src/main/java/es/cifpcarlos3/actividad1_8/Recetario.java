package es.cifpcarlos3.actividad1_8;

import java.nio.file.Files;
import java.nio.file.Path;

import es.cifpcarlos3.actividad1_8.vo.Ingrediente;
import es.cifpcarlos3.actividad1_8.vo.Receta;
import tools.jackson.databind.json.JsonMapper;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Recetario {
    public static void main(String[] args) {
        Path dir = Path.of("src", "main", "java", "es", "cifpcarlos3", "actividad1_8");
        Path json = dir.resolve("receta.json");
        var mapper = JsonMapper.builder().build();
        try(var jsonReader = Files.newBufferedReader(json)){
            Receta receta = mapper.readValue(jsonReader, Receta.class);
            if(receta.getNombre() == null || receta.getTipo() == null|| receta.getOrigen().getPais() == null){
                System.out.println("Faltan datos obligatorios, cerrando el programa.");
                System.exit(1);
            }
            if(!receta.getIngredientes().isEmpty()) {
                for (Ingrediente ingrediente : receta.getIngredientes()){
                    if(ingrediente.getNombre()==null||ingrediente.getCantidad()==null){
                        System.out.println("Faltan datos obligatorios, cerrando el programa.");
                        System.exit(1);
                    }
                }
            }
            System.out.println("Receta: " + receta.getNombre() + " (tipo: " + receta.getTipo() + ")");
            System.out.println("Origen: " + receta.getOrigen().getPais() + " - " + receta.getOrigen().getRegion() + "\n");
            System.out.println("Ingredientes: "+ "(" + receta.getIngredientes().size() + ")");
            for (Ingrediente ingrediente : receta.getIngredientes()){
                System.out.println(ingrediente.getNombre() + " - " + ingrediente.getCantidad());
            }
        }
        catch(Exception e){
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
