package dao;

import modelo.Curso;

/*
*
*   INTERFAZ QUE HEREDA DE GENERICO CON ACCESO A LOS METOOS CRUD
*
*   PODEMOS ESCRIBIR LA  FIRMA DE OTROS METODOS PERSONALIZADOS PARA CADA ENTIDAD
*  Y  QUE SU LOGICA SERIA DESARROLLADA EN CursoDaoImp
*
*
* */
public interface CursoDAO extends GenericoDao <Curso, Integer> {
}
