package br.com.fatec.p2_gestao_alunos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.com.fatec.p2_gestao_alunos.models.Aluno;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}