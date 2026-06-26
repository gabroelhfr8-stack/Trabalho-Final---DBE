package Atividade.Fernando.Gabriel.repositories;

import Atividade.Fernando.Gabriel.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

    List<Emprestimo> findByDataDevolucaoIsNull();

    long countByMembroIdAndDataDevolucaoIsNull(Long membroId);
}
