package dao;

import modelo.Estudiante;

import java.util.List;

public class EstudianteDaoImpl implements EstudianteDAO{
    @Override
    public int insertOne(Estudiante entity) {
        return 0;
    }

    @Override
    public int updateOne(Estudiante entity) {
        return 0;
    }

    @Override
    public int deleteOne(Integer atributoID) {
        return 0;
    }

    @Override
    public Estudiante findById(Integer atributoID) {
        return null;
    }

    @Override
    public List<Estudiante> findAll() {
        return List.of();
    }
}
