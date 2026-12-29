package dao;

import modelo.Estudiante;
/*
 *
 *   INTERFAZ QUE HEREDA DE GENERICO CON ACCESO A LOS METOOS CRUD
 *
 *   PODEMOS ESCRIBIR LA  FIRMA DE OTROS METODOS PERSONALIZADOS PARA CADA ENTIDAD
 *  Y  QUE SU LOGICA SERIA DESARROLLADA EN EstudianteDaoImp
 *
 *
 * */
public interface EstudianteDAO extends GenericoDao<Estudiante, Integer> {
}
