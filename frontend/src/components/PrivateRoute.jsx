import { Navigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext.jsx'

// Exige login e, opcionalmente, um dos perfis informados.
export default function PrivateRoute({ perfis, children }) {
  const { auth } = useAuth()
  if (!auth) return <Navigate to="/login" replace />
  if (perfis && !perfis.includes(auth.perfil)) return <Navigate to="/" replace />
  return children
}
