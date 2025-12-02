package br.com.fatec.p2_gestao_alunos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.com.fatec.p2_gestao_alunos.models.Curso;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
}