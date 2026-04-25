package br.com.fatec.catalogo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.fatec.catalogo.models.CategoriaModel;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<CategoriaModel, Long> {

    List<CategoriaModel> findByNomeContainingIgnoreCase(String nome);

    boolean existsByNome(String nome);
}