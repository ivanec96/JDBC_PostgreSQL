package dao;

/*
*   INTERFAZ DONDE OBTENEMOS LOS METODOS CRUD QUE TODAS LAS ENTIDADES VAN A NECESITAR
*   GENERICOS E -> ENTIDAD
*             ID -> TIPO DATO DEL ID DE LA ENTIDAD A TRABAJAR
* */

import java.util.List;

public interface GenericoDao <E, ID> {

    int insertOne (E entity);
    int updateOne (E entity);
    int deleteOne (ID atributoID);
    E findById (ID atributoID);
    List<E> findAll();
}
