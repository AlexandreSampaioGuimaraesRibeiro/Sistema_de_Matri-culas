import { createContext, useContext, useState } from 'react'
import { api, getAuth, saveAuth, clearAuth } from '../api.js'

const AuthContext = createContext(null)

export function AuthProvider({ children }) {
  const [auth, setAuth] = useState(getAuth())

  async function login(login, senha) {
    const data = await api('/auth/login', { method: 'POST', body: { login, senha } })
    saveAuth(data)
    setAuth(data)
    return data
  }

  function logout() {
    clearAuth()
    setAuth(null)
  }

  return <AuthContext.Provider value={{ auth, login, logout }}>{children}</AuthContext.Provider>
}

export const useAuth = () => useContext(AuthContext)
