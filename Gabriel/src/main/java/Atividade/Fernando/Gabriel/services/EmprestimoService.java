package Atividade.Fernando.Gabriel.services;

import Atividade.Fernando.Gabriel.exceptions.ResourceNotFoundException;
import Atividade.Fernando.Gabriel.exceptions.UnsupportedServiceException;
import Atividade.Fernando.Gabriel.model.Emprestimo;
import Atividade.Fernando.Gabriel.model.Livro;
import Atividade.Fernando.Gabriel.model.Membro;
import Atividade.Fernando.Gabriel.model.StatusLivro;
import Atividade.Fernando.Gabriel.repositories.EmprestimoRepository;
import Atividade.Fernando.Gabriel.repositories.LivroRepository;
import Atividade.Fernando.Gabriel.repositories.MembroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class EmprestimoService {

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private MembroRepository membroRepository;

    public Emprestimo realizarEmprestimo(Emprestimo emprestimo) {
        Long idMembro = emprestimo.getMembro().getId();
        Membro membro = membroRepository.findById(idMembro)
                .orElseThrow(() -> new ResourceNotFoundException("Membro nao encontrado com id " + idMembro));

        Long idLivro = emprestimo.getLivro().getId();
        Livro livro = livroRepository.findById(idLivro)
                .orElseThrow(() -> new ResourceNotFoundException("Livro nao encontrado com id " + idLivro));

        if (livro.getStatus() != StatusLivro.DISPONIVEL) {
            throw new UnsupportedServiceException("O livro " + livro.getTitulo() + " nao esta disponivel.");
        }

        long ativos = emprestimoRepository.countByMembroIdAndDataDevolucaoIsNull(idMembro);
        if (ativos >= 3) {
            throw new UnsupportedServiceException("O membro " + membro.getNome() + " ja possui 3 emprestimos ativos.");
        }

        livro.emprestar();
        livroRepository.save(livro);

        emprestimo.setLivro(livro);
        emprestimo.setMembro(membro);
        emprestimo.setDataEmprestimo(LocalDate.now());
        emprestimo.setDataDevolucao(null);
        return emprestimoRepository.save(emprestimo);
    }

    public Emprestimo devolver(Long id) {
        Emprestimo emprestimo = emprestimoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Emprestimo nao encontrado com id " + id));

        if (emprestimo.getDataDevolucao() != null) {
            throw new UnsupportedServiceException("Este emprestimo ja foi devolvido.");
        }

        emprestimo.setDataDevolucao(LocalDate.now());

        Livro livro = emprestimo.getLivro();
        livro.devolver();
        livroRepository.save(livro);

        return emprestimoRepository.save(emprestimo);
    }

    public List<Emprestimo> listarAtivos() {
        return emprestimoRepository.findByDataDevolucaoIsNull();
    }
}
