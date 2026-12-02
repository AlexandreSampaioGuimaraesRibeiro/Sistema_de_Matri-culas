import { useState } from 'react'
import { Navigate, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext.jsx'
import Feedback from '../components/Feedback.jsx'

export const HOME = { SECRETARIA: '/secretaria/cursos', ALUNO: '/aluno/matriculas', PROFESSOR: '/professor/turmas' }

export default function Login() {
  const { auth, login } = useAuth()
  const navigate = useNavigate()
  const [user, setUser] = useState('')
  const [senha, setSenha] = useState('')
  const [erro, setErro] = useState('')
  const [carregando, setCarregando] = useState(false)

  if (auth) return <Navigate to={HOME[auth.perfil]} replace />

  async function entrar(e) {
    e.preventDefault()
    setErro(''); setCarregando(true)
    try {
      const data = await login(user, senha)
      navigate(HOME[data.perfil])
    } catch (err) {
      setErro(err.message || 'Falha ao entrar.')
    } finally { setCarregando(false) }
  }

  return (
    <div className="login-wrap">
      <form className="card login" onSubmit={entrar}>
        <h1>Sistema de Matrículas</h1>
        <label>Usuário
          <input value={user} onChange={(e) => setUser(e.target.value)} autoFocus required />
        </label>
        <label>Senha
          <input type="password" value={senha} onChange={(e) => setSenha(e.target.value)} required />
        </label>
        <Feedback erro={erro} />
        <button type="submit" disabled={carregando}>{carregando ? 'Entrando...' : 'Entrar'}</button>
      </form>
    </div>
  )
}
