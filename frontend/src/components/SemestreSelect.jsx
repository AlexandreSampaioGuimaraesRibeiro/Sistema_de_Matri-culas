import { useEffect, useState } from 'react'
import { api } from '../api.js'

// Lista semestres via GET /api/semestres; se o endpoint não existir, cai para digitação manual do ID.
export default function SemestreSelect({ value, onChange }) {
  const [lista, setLista] = useState(null)

  useEffect(() => {
    api('/semestres').then(setLista).catch(() => setLista(false))
  }, [])

  if (lista === false || lista === null) {
    return (
      <label>Semestre (ID)
        <input value={value} onChange={(e) => onChange(e.target.value)} placeholder="ID do semestre" />
      </label>
    )
  }
  return (
    <label>Semestre
      <select value={value} onChange={(e) => onChange(e.target.value)}>
        <option value="">Selecione...</option>
        {lista.map((s) => (
          <option key={s.id} value={s.id}>{s.ano}/{s.periodo} — {s.status}</option>
        ))}
      </select>
    </label>
  )
}
