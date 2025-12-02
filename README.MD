# Projeto P2 - Sistema de Gestão de Alunos (Spring Boot)

Projeto desenvolvido por Guilherme Santana Santos.

## Funcionalidades

- **Gestão de Cursos:** Cadastro e listagem de cursos com carga horária.
- **Gestão de Alunos:** Matrícula de alunos vinculados a um curso existente (Relacionamento One-to-Many).
- **Interface:** Desenvolvida com Bootstrap 5 e Thymeleaf.

## Estrutura do Projeto (Pacotes)

- `models`: Entidades JPA (Aluno, Curso).
- `controllers`: Lógica de navegação e rotas.
- `repositories`: Interfaces de acesso ao banco de dados (Spring Data JPA).
- `resources/templates`: Telas HTML (Views).

## Como rodar

1. Tenha a versão 21 ou superior do Java instalado.
2. Abra o terminal na pasta raiz do projeto.
3. Execute o comando: ./mvnw spring-boot:run.
4. Acesse no navegador a url: `http://localhost:8080`.

## Link do Vídeo Explicativo

https://youtu.be/MmKJFiaTEc0
