import { Navigate, Route, Routes } from 'react-router-dom'
import { useAuth } from './context/AuthContext.jsx'
import Layout from './components/Layout.jsx'
import PrivateRoute from './components/PrivateRoute.jsx'
import Login, { HOME } from './pages/Login.jsx'
import Cursos from './pages/secretaria/Cursos.jsx'
import Disciplinas from './pages/secretaria/Disciplinas.jsx'
import Pessoas from './pages/secretaria/Pessoas.jsx'
import Semestres from './pages/secretaria/Semestres.jsx'
import Matriculas from './pages/aluno/Matriculas.jsx'
import Turmas from './pages/professor/Turmas.jsx'

export default function App() {
  const { auth } = useAuth()
  const sec = (el) => <PrivateRoute perfis={['SECRETARIA']}>{el}</PrivateRoute>

  return (
    <Routes>
      <Route path="/login" element={<Login />} />
      <Route element={<PrivateRoute><Layout /></PrivateRoute>}>
        <Route path="/secretaria/cursos" element={sec(<Cursos />)} />
        <Route path="/secretaria/disciplinas" element={sec(<Disciplinas />)} />
        <Route path="/secretaria/pessoas" element={sec(<Pessoas />)} />
        <Route path="/secretaria/semestres" element={sec(<Semestres />)} />
        <Route path="/aluno/matriculas" element={<PrivateRoute perfis={['ALUNO']}><Matriculas /></PrivateRoute>} />
        <Route path="/professor/turmas" element={<PrivateRoute perfis={['PROFESSOR']}><Turmas /></PrivateRoute>} />
      </Route>
      <Route path="*" element={<Navigate to={auth ? HOME[auth.perfil] : '/login'} replace />} />
    </Routes>
  )
}
