# Front-end — Sistema de Matrículas

React + Vite. Consome a API Spring Boot (`/api`), com login obrigatório.

```
npm install
npm run dev     # http://localhost:5173
```

O Vite encaminha `/api` para `http://localhost:8080` (ver `vite.config.js`). Suba o back-end antes.

## Telas por perfil
- **Secretaria:** Cursos, Disciplinas, Pessoas (cadastro de alunos e professores), Semestres (gerar currículo, abrir/encerrar período)
- **Aluno:** Matrículas (ofertas do semestre, matricular, cancelar, minhas matrículas)
- **Professor:** Turmas (minhas disciplinas e lista de alunos)

## Pendências conhecidas do back-end
O front tenta `GET /api/semestres` para listar semestres e, se não existir, pede o ID manualmente.
Em "Semestres", o professor da oferta é informado pelo ID até existir `GET /api/professores`.
