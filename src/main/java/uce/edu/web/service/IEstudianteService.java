package uce.edu.web.service;

import java.util.List;

import uce.edu.web.repository.modelo.Estudiante;

public interface IEstudianteService {

    public List<Estudiante> buscarTodos();
    
    public Estudiante buscarPorId(Integer Id);

    public void borrarPorId(Integer id);

    public void guardar(Estudiante estudiante);

    public List<Estudiante> buscarPorGenero(String genero);

}
