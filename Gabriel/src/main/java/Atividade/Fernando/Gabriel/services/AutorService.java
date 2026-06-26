package Atividade.Fernando.Gabriel.services;

import Atividade.Fernando.Gabriel.exceptions.ResourceNotFoundException;
import Atividade.Fernando.Gabriel.model.Autor;
import Atividade.Fernando.Gabriel.repositories.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    public Autor buscarPorId(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Autor nao encontrado com id " + id));
    }

    public Autor cadastrar(Autor autor) {
        return autorRepository.save(autor);
    }
}
