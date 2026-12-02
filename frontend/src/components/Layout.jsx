import { NavLink, Outlet, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext.jsx'

const MENUS = {
  SECRETARIA: [
    ['/secretaria/cursos', 'Cursos'],
    ['/secretaria/disciplinas', 'Disciplinas'],
    ['/secretaria/pessoas', 'Pessoas'],
    ['/secretaria/semestres', 'Semestres'],
  ],
  ALUNO: [['/aluno/matriculas', 'Matrículas']],
  PROFESSOR: [['/professor/turmas', 'Turmas']],
}

export default function Layout() {
  const { auth, logout } = useAuth()
  const navigate = useNavigate()

  return (
    <>
      <header className="topbar">
        <strong>Sistema de Matrículas</strong>
        <nav>
          {MENUS[auth.perfil]?.map(([to, label]) => (
            <NavLink key={to} to={to}>{label}</NavLink>
          ))}
        </nav>
        <span className="user">
          {auth.nome} ({auth.perfil.toLowerCase()})
          <button className="link" onClick={() => { logout(); navigate('/login') }}>Sair</button>
        </span>
      </header>
      <main className="container"><Outlet /></main>
    </>
  )
}
