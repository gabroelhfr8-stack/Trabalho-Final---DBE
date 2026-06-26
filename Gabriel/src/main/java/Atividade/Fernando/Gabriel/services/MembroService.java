package Atividade.Fernando.Gabriel.services;

import Atividade.Fernando.Gabriel.exceptions.ResourceNotFoundException;
import Atividade.Fernando.Gabriel.model.Membro;
import Atividade.Fernando.Gabriel.repositories.MembroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class MembroService {

    @Autowired
    private MembroRepository membroRepository;

    public List<Membro> listarTodos() {
        return membroRepository.findAll();
    }

    public Membro buscarPorId(Long id) {
        return membroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membro nao encontrado com id " + id));
    }

    public Membro cadastrar(Membro membro) {
        membro.setDataCadastro(LocalDate.now());
        return membroRepository.save(membro);
    }
}
