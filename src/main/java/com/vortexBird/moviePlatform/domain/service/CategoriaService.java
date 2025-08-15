package com.vortexBird.moviePlatform.domain.service;


import com.vortexBird.moviePlatform.domain.Categoria;
import com.vortexBird.moviePlatform.domain.Categoria;
import com.vortexBird.moviePlatform.domain.Pelicula;
import com.vortexBird.moviePlatform.domain.SalaCine;
import com.vortexBird.moviePlatform.domain.repository.CategoriaRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.NoResultException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {
    @Autowired
    private CategoriaRepository categoriaRepository;

    public Optional<Categoria> obtenerCategoria(int categoriaId) {
        return categoriaRepository.obtenerCategoria(categoriaId);
    }

    public List<Categoria> obtenerTodas(){
        List<Categoria> emptyList = new ArrayList<>();
        return  categoriaRepository.obtenerTodas().orElse(emptyList);
    }

    public Optional<List<Categoria>> obtenerPorCoincidenciaNombre(String keyword){
        return categoriaRepository.obtenerPorCoincidenciaNombre(keyword);
    }

    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public boolean update(Categoria categoria){
        try {
            categoriaRepository.update(categoria);
            return true;
        } catch (NoResultException e){
            return false;
        }
    }

    public boolean delete(int categoriaId) {
        return obtenerCategoria(categoriaId).map(categoria -> {
            categoriaRepository.delete(categoriaId);
            return true;
        }).orElse(false);
    }
}
