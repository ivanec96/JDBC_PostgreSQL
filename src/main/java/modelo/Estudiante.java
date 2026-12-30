package modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {

    private int id;
    private String nombre;
    private List<Curso> cursos = new ArrayList<>();

    public Estudiante (int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
}
