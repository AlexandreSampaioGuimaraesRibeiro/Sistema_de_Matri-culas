# Sistema de Matrículas

Sistema de matrículas para uma universidade.

**Stack:** Java 25 · Spring Boot 4.0.x · Maven · React + Vite · MongoDB Atlas · Spring Security (login obrigatório)

---

## 1. Atores

| Ator | Descrição |
|---|---|
| **Aluno** | Matricula-se e cancela matrículas durante o período de matrículas. |
| **Professor** | Consulta os alunos matriculados nas suas disciplinas. |
| **Secretaria** | Gera o currículo do semestre, mantém cursos, disciplinas, professores e alunos, e controla o período de matrículas. |
| **Sistema de Cobranças** (externo) | Recebe a notificação de matrícula para cobrar o aluno. |

---

## 2. Diagrama de Casos de Uso

```mermaid
flowchart LR
  Aluno([Aluno])
  Prof([Professor])
  Sec([Secretaria])
  Cob([Sistema de Cobranças])

  subgraph Sistema de Matrículas
    UC01((UC01 Autenticar))
    UC02((UC02 Gerenciar cursos))
    UC03((UC03 Gerenciar disciplinas))
    UC04((UC04 Gerenciar professores))
    UC05((UC05 Gerenciar alunos))
    UC06((UC06 Gerar currículo do semestre))
    UC07((UC07 Abrir/encerrar período de matrículas))
    UC08((UC08 Matricular-se em disciplinas))
    UC09((UC09 Cancelar matrícula))
    UC10((UC10 Consultar minhas matrículas))
    UC11((UC11 Consultar alunos da disciplina))
    UC12((UC12 Processar fim do período))
    UC13((UC13 Notificar cobrança))
  end

  Aluno --- UC01 & UC08 & UC09 & UC10
  Prof --- UC01 & UC11
  Sec --- UC01 & UC02 & UC03 & UC04 & UC05 & UC06 & UC07
  UC07 -. include .-> UC12
  UC08 -. include .-> UC13
  UC13 --- Cob
  UC08 -. include .-> UC01
  UC09 -. include .-> UC01
```

---

## 3. Regras de Negócio

| ID | Regra |
|---|---|
| RN01 | O aluno pode se matricular em **até 4 disciplinas obrigatórias** (1ª opção) e **até 2 optativas** (alternativas) por semestre. |
| RN02 | Matrículas e cancelamentos só são permitidos **dentro do período de matrículas** aberto. |
| RN03 | Cada disciplina aceita **no máximo 60 alunos**; ao atingir 60, as matrículas dela são encerradas. |
| RN04 | Ao fim do período, disciplina com **menos de 3 alunos é cancelada**; com 3 ou mais fica **ativa** para o semestre seguinte. |
| RN05 | Ao concluir a matrícula do semestre, o **Sistema de Cobranças é notificado** com as disciplinas do aluno. |
| RN06 | Todo acesso exige **login**; senhas armazenadas com **hash BCrypt**. |
| RN07 | Professor só vê alunos das **disciplinas que leciona**; aluno só vê as **próprias** matrículas. |
| RN08 | Um aluno não pode se matricular duas vezes na mesma disciplina no mesmo semestre. |
| RN09 | Cada curso tem nome, número de créditos e é composto por diversas disciplinas. |

---

## 4. Histórias de Usuário

### Autenticação
- **US01** — Como **usuário** (aluno, professor ou secretaria), quero entrar com login e senha para acessar as funções do meu perfil.
  - *Critérios:* credenciais inválidas retornam erro 401; sucesso devolve token (JWT); rotas protegidas por perfil; senha nunca trafega em resposta.

### Secretaria
- **US02** — Como **secretaria**, quero cadastrar, editar e remover cursos (nome, créditos) para manter a estrutura acadêmica.
- **US03** — Como **secretaria**, quero cadastrar disciplinas e associá-las a cursos e a um professor.
- **US04** — Como **secretaria**, quero cadastrar e manter professores (com senha inicial).
- **US05** — Como **secretaria**, quero cadastrar e manter alunos (com curso e senha inicial).
- **US06** — Como **secretaria**, quero gerar o currículo de um semestre escolhendo as disciplinas ofertadas, para que os alunos possam se matricular.
- **US07** — Como **secretaria**, quero abrir e encerrar o período de matrículas de um semestre.
  - *Critérios:* ao encerrar, ofertas com < 3 alunos viram `CANCELADA` e as demais `ATIVA` (RN04).

### Aluno
- **US08** — Como **aluno**, quero ver as disciplinas ofertadas no semestre (com vagas restantes) para escolher onde me matricular.
- **US09** — Como **aluno**, quero me matricular em até 4 disciplinas obrigatórias e 2 optativas.
  - *Critérios:* bloqueia fora do período (RN02), acima dos limites (RN01), em disciplina lotada (RN03) ou duplicada (RN08); mostra mensagem clara do motivo.
- **US10** — Como **aluno**, quero cancelar uma matrícula feita anteriormente, dentro do período, para ajustar minha grade.
- **US11** — Como **aluno**, quero consultar minhas matrículas do semestre e seu status.
- **US12** — Como **aluno**, quero que a cobrança seja gerada após minha matrícula para pagar as disciplinas do semestre (RN05).

### Professor
- **US13** — Como **professor**, quero ver as disciplinas que leciono e a lista de alunos matriculados em cada uma.

---

## 5. Diagrama de Classes

```mermaid
classDiagram
  class Usuario {
    <<abstract>>
    -String id
    -String nome
    -String login
    -String senhaHash
    -Perfil perfil
    +autenticar(senha, encoder) boolean
  }
  class Aluno {
    -String numeroMatricula
    -String cursoId
    +matricular(ofertaId, tipo) Matricula
    +cancelarMatricula(matriculaId) void
    +consultarMatriculas(semestreId) List~Matricula~
  }
  class Professor {
    -String departamento
    +consultarAlunos(ofertaId) List~Aluno~
  }
  class Secretaria {
    +gerarCurriculo(semestreId, disciplinaIds) void
    +abrirPeriodo(semestreId) void
    +encerrarPeriodo(semestreId) void
  }
  class Curso {
    -String id
    -String nome
    -int creditos
    -List~String~ disciplinaIds
  }
  class Disciplina {
    -String id
    -String codigo
    -String nome
    -int creditos
    -String cursoId
  }
  class Semestre {
    -String id
    -int ano
    -int periodo
    -LocalDate inicioMatricula
    -LocalDate fimMatricula
    -StatusPeriodo status
    +estaAberto() boolean
  }
  class OfertaDisciplina {
    -String id
    -String disciplinaId
    -String semestreId
    -String professorId
    -int vagasMaximas = 60
    -int minimoAlunos = 3
    -int inscritos
    -StatusOferta status
    +temVaga() boolean
    +atingiuMinimo() boolean
  }
  class Matricula {
    -String id
    -String alunoId
    -String ofertaId
    -String semestreId
    -TipoMatricula tipo
    -StatusMatricula status
    -LocalDateTime data
  }
  class CobrancaService {
    <<interface>>
    +notificar(alunoId, semestreId, matriculas) void
  }

  Usuario <|-- Aluno
  Usuario <|-- Professor
  Usuario <|-- Secretaria
  Curso "1" o-- "*" Disciplina
  Aluno "*" --> "1" Curso
  Semestre "1" *-- "*" OfertaDisciplina
  OfertaDisciplina "*" --> "1" Disciplina
  OfertaDisciplina "*" --> "1" Professor
  Matricula "*" --> "1" Aluno
  Matricula "*" --> "1" OfertaDisciplina
  Aluno ..> CobrancaService : notifica
```

**Enums:** `Perfil {ALUNO, PROFESSOR, SECRETARIA}` · `TipoMatricula {OBRIGATORIA, OPTATIVA}` · `StatusMatricula {ATIVA, CANCELADA}` · `StatusOferta {ABERTA, LOTADA, ATIVA, CANCELADA}` · `StatusPeriodo {FECHADO, ABERTO, ENCERRADO}`

---

## 6. Arquitetura

```mermaid
flowchart LR
  subgraph Front[React + Vite]
    P[Páginas por perfil] --> S[api.js - fetch + token JWT] 
  end
  subgraph Back[Spring Boot 4]
    SEC[Spring Security + JWT] --> C[Controllers REST]
    C --> SV[Services - regras de negócio]
    SV --> R[Repositories - Spring Data MongoDB]
    SV --> CB[CobrancaService]
  end
  S -- HTTPS/JSON --> SEC
  R --> DB[(MongoDB Atlas)]
  CB -. notificação .-> EXT[Sistema de Cobranças]
```

**Estrutura de pacotes (back-end):**

```
com.universidade.matriculas
├── config/        SecurityConfig, CorsConfig
├── security/      JwtService (stub)   [previstos: JwtFilter, UserDetailsServiceImpl]
├── model/         Usuario, Aluno, Professor, Secretaria, Curso, Disciplina,
│                  Semestre, OfertaDisciplina, Matricula, enums
├── dto/           records de request/response
├── repository/    interfaces MongoRepository
├── service/       AuthService, UsuarioService, CursoService, DisciplinaService,
│                  SemestreService, MatriculaService, ProfessorService,
│                  CobrancaService (interface) + CobrancaServiceStub
├── controller/    AuthController, UsuarioController, CursoController, DisciplinaController,
│                  SemestreController, MatriculaController, ProfessorController
└── exception/     BusinessException, GlobalExceptionHandler
```

**Estrutura do front-end:** `src/pages/Login.jsx`, `src/pages/{secretaria,aluno,professor}/*`, `src/api.js` (fetch com token no header), `src/components/{Layout,PrivateRoute,Crud,SemestreSelect,Feedback}.jsx` (PrivateRoute faz a guarda por perfil), `src/context/AuthContext.jsx`.

---

## 7. Modelo de Dados (MongoDB)

| Coleção | Campos principais |
|---|---|
| `usuarios` | `_id`, `nome`, `login` (único), `senhaHash`, `perfil`, `numeroMatricula`/`cursoId` (aluno), `departamento` (professor) |
| `cursos` | `_id`, `nome`, `creditos`, `disciplinaIds[]` |
| `disciplinas` | `_id`, `codigo`, `nome`, `creditos`, `cursoId` |
| `semestres` | `_id`, `ano`, `periodo`, `inicioMatricula`, `fimMatricula`, `status` |
| `ofertas` | `_id`, `disciplinaId`, `semestreId`, `professorId`, `vagasMaximas`, `inscritos`, `status` |
| `matriculas` | `_id`, `alunoId`, `ofertaId`, `semestreId`, `tipo`, `status`, `data` — índice único (`alunoId`, `ofertaId`) |

---

## 8. API REST

| Método | Rota | Perfil | Descrição |
|---|---|---|---|
| POST | `/api/auth/login` | público | Retorna JWT + perfil |
| CRUD | `/api/cursos` | SECRETARIA | Gerencia cursos |
| CRUD | `/api/disciplinas` | SECRETARIA | Gerencia disciplinas |
| POST | `/api/professores` | SECRETARIA | Cadastra professor (listar, editar e remover: previstos) |
| POST | `/api/alunos` | SECRETARIA | Cadastra aluno (listar, editar e remover: previstos) |
| POST | `/api/semestres` | SECRETARIA | Cria semestre e gera currículo (ofertas) |
| POST | `/api/semestres/{id}/abrir` | SECRETARIA | Abre período de matrículas |
| POST | `/api/semestres/{id}/encerrar` | SECRETARIA | Encerra e processa ofertas (RN04) |
| GET | `/api/ofertas?semestreId=` | ALUNO | Disciplinas ofertadas com vagas |
| POST | `/api/matriculas` | ALUNO | Matricula (`ofertaId`, `tipo`) |
| DELETE | `/api/matriculas/{id}` | ALUNO | Cancela matrícula |
| GET | `/api/matriculas/minhas?semestreId=` | ALUNO | Matrículas do aluno logado |
| GET | `/api/professores/minhas-ofertas` | PROFESSOR | Disciplinas do professor |
| GET | `/api/ofertas/{id}/alunos` | PROFESSOR | Alunos matriculados |

**Fluxo de `POST /api/matriculas` (MatriculaService):**
1. Valida que o semestre está `ABERTO` (RN02).
2. Valida duplicidade (RN08) e limites por tipo: ≤ 4 obrigatórias, ≤ 2 optativas (RN01).
3. Incrementa `inscritos` de forma **atômica** (`findAndModify` com condição `inscritos < 60`) para evitar corrida (RN03); se chegar a 60, status vira `LOTADA`.
4. Salva a matrícula e chama `CobrancaService.notificar(...)` (RN05).

---

## 9. Plano de Entregas

1. **Modelo de análise** — este README (casos de uso + histórias).
2. **Projeto estrutural** — diagrama de classes + projeto Spring Boot com classes, atributos e stubs.
3. **Autenticação** — login para os três perfis, BCrypt + JWT.
4. **Protótipo** — telas React + persistência no MongoDB Atlas.
5. **Correção dos diagramas** — versões atualizadas conforme feedback; manter versões anteriores em `/docs/uml/`.

---

## 10. Situação atual da implementação

| Parte | Situação |
|---|---|
| Cursos e disciplinas (CRUD) | Implementado no back-end e no front |
| `GET /api/ofertas`, `GET /api/professores/minhas-ofertas` | Implementados |
| Login (`AuthService`, `JwtService`) e `JwtFilter` | Stub / previsto |
| Cadastro de alunos e professores (`UsuarioService`) | Stub |
| Gerar currículo, abrir e encerrar período (`SemestreService`) | Stub |
| Matricular, cancelar e consultar matrículas (`MatriculaService`) | Stub, com os passos RN01 a RN05 comentados |
| Alunos da oferta (`ProfessorService.alunosDaOferta`) | Stub |
| Notificação de cobrança | `CobrancaServiceStub` registra em log |
| Rotas protegidas por perfil | Previsto: hoje `permitAll()` em `SecurityConfig` |
| Telas React (login, secretaria, aluno, professor) | Prontas; dependem dos stubs acima |

**Rotas que o front usa e o back-end ainda não tem:** `GET /api/semestres` (listar semestres) e `GET /api/professores` (listar professores). Enquanto não existirem, o front pede os IDs manualmente.

> Dica para a apresentação: mostrar o que mudou entre o modelo inicial e o código final (ex.: surgimento de `OfertaDisciplina` para contar inscritos por semestre).
