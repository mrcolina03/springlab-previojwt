package espe.edu.ec.springlabpreviojwt.service;

import espe.edu.ec.springlabpreviojwt.dto.StudentRequestData;
import espe.edu.ec.springlabpreviojwt.dto.StudentResponse;

import java.util.List;

public interface StudentService {

    //Crear un estudiante a partir del DTO validado
    StudentResponse create(StudentRequestData request);

    //Búsqueda por ID
    StudentResponse getById(Long id);

    //Listar todos los estudiantes
    List<StudentResponse> list();

    //Cambiar estado del estudiante a falso
    StudentResponse deactivate(Long id);

    //Cambiar el estado del estudainte a verdadero
    StudentResponse activate(Long id);

    //Actializar todo el estudiante
    StudentResponse update(Long id, StudentRequestData request);

    //Estadisticas
    Object getStats();
}
