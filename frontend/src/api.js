// Cliente HTTP simples: injeta o token JWT e padroniza erros ({ "erro": "mensagem" }).
const TOKEN_KEY = 'matriculas.auth'

export function getAuth() {
  try { return JSON.parse(localStorage.getItem(TOKEN_KEY)) } catch { return null }
}
export function saveAuth(auth) { localStorage.setItem(TOKEN_KEY, JSON.stringify(auth)) }
export function clearAuth() { localStorage.removeItem(TOKEN_KEY) }

export async function api(path, { method = 'GET', body } = {}) {
  const auth = getAuth()
  const res = await fetch(`/api${path}`, {
    method,
    headers: {
      'Content-Type': 'application/json',
      ...(auth?.token ? { Authorization: `Bearer ${auth.token}` } : {}),
    },
    body: body ? JSON.stringify(body) : undefined,
  })
  if (res.status === 401 && path !== '/auth/login') {
    clearAuth()
    window.location.href = '/login'
    throw new Error('Sessão expirada. Faça login novamente.')
  }
  const text = await res.text()
  const data = text ? JSON.parse(text) : null
  if (!res.ok) throw new Error(data?.erro || data?.message || `Erro ${res.status}`)
  return data
}
