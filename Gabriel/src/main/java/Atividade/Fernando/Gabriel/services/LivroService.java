package Atividade.Fernando.Gabriel.services;

import Atividade.Fernando.Gabriel.exceptions.ResourceNotFoundException;
import Atividade.Fernando.Gabriel.model.Autor;
import Atividade.Fernando.Gabriel.model.Categoria;
import Atividade.Fernando.Gabriel.model.Livro;
import Atividade.Fernando.Gabriel.model.StatusLivro;
import Atividade.Fernando.Gabriel.repositories.AutorRepository;
import Atividade.Fernando.Gabriel.repositories.CategoriaRepository;
import Atividade.Fernando.Gabriel.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro nao encontrado com id " + id));
    }

    public Livro cadastrar(Livro livro) {
        Long idAutor = livro.getAutor().getId();
        Autor autor = autorRepository.findById(idAutor)
                .orElseThrow(() -> new ResourceNotFoundException("Autor nao encontrado com id " + idAutor));

        Long idCategoria = livro.getCategoria().getId();
        Categoria categoria = categoriaRepository.findById(idCategoria)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria nao encontrada com id " + idCategoria));

        livro.setAutor(autor);
        livro.setCategoria(categoria);
        livro.setStatus(StatusLivro.DISPONIVEL);
        return livroRepository.save(livro);
    }
}
