package modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Curso {

    private int id;
    private String nombre;
    private Profesor profesor;
    private List<Estudiante> estudiantes;
}
