package Atividade.Fernando.Gabriel.repositories;

import Atividade.Fernando.Gabriel.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
