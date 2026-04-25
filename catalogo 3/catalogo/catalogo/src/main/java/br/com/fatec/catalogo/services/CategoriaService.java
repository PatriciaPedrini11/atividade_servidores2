package br.com.fatec.catalogo.services;

import br.com.fatec.catalogo.models.CategoriaModel;
import br.com.fatec.catalogo.repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public List<CategoriaModel> listarTodos() {
        return repository.findAll();
    }

    public List<CategoriaModel> buscarPorNome(String nome) {

        if (nome == null || nome.trim().isEmpty()) {
            return repository.findAll();
        }

        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public CategoriaModel buscarPorId(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada: " + id));
    }

    @Transactional
    public void salvar(CategoriaModel categoria) {

        boolean existe = repository.existsByNome(categoria.getNome());

        if (existe) {
            throw new IllegalStateException("Categoria já existe: " + categoria.getNome());
        }

        repository.save(categoria);
    }

    @Transactional
    public void excluir(long id) {
        repository.deleteById(id);
    }
}