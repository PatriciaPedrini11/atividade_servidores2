package br.com.fatec.catalogo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import br.com.fatec.catalogo.models.CategoriaModel;
import br.com.fatec.catalogo.repositories.CategoriaRepository;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    // Criar categoria
    @PostMapping
    public CategoriaModel criar(@RequestBody CategoriaModel categoria) {
        return categoriaRepository.save(categoria);
    }

    // Listar todas
    @GetMapping
    public List<CategoriaModel> listar() {
        return categoriaRepository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public CategoriaModel buscarPorId(@PathVariable Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

    // Deletar
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        categoriaRepository.deleteById(id);
    }

    // Atualizar
    @PutMapping("/{id}")
    public CategoriaModel atualizar(@PathVariable Long id, @RequestBody CategoriaModel categoria) {
        CategoriaModel existente = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        existente.setNome(categoria.getNome());
        return categoriaRepository.save(existente);
    }
}