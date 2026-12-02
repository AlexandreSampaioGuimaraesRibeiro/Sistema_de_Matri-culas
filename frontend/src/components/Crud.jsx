import { useEffect, useState } from 'react'
import { api } from '../api.js'
import Feedback from './Feedback.jsx'

/**
 * CRUD genérico.
 * fields: [{ name, label, type? }]  — campos do formulário e colunas da tabela.
 */
export default function Crud({ titulo, endpoint, fields }) {
  const vazio = Object.fromEntries(fields.map((f) => [f.name, '']))
  const [itens, setItens] = useState([])
  const [form, setForm] = useState(vazio)
  const [editando, setEditando] = useState(null)
  const [erro, setErro] = useState('')
  const [ok, setOk] = useState('')

  const carregar = () => api(endpoint).then(setItens).catch((e) => setErro(e.message))
  useEffect(() => { carregar() }, [endpoint])

  async function salvar(e) {
    e.preventDefault()
    setErro(''); setOk('')
    const body = { ...form }
    fields.forEach((f) => { if (f.type === 'number') body[f.name] = Number(body[f.name]) })
    try {
      if (editando) await api(`${endpoint}/${editando}`, { method: 'PUT', body })
      else await api(endpoint, { method: 'POST', body })
      setOk('Salvo com sucesso.')
      setForm(vazio); setEditando(null)
      carregar()
    } catch (err) { setErro(err.message) }
  }

  async function remover(id) {
    if (!confirm('Remover este registro?')) return
    try { await api(`${endpoint}/${id}`, { method: 'DELETE' }); carregar() }
    catch (err) { setErro(err.message) }
  }

  function editar(item) {
    setEditando(item.id)
    setForm(Object.fromEntries(fields.map((f) => [f.name, item[f.name] ?? ''])))
  }

  return (
    <section>
      <h2>{titulo}</h2>
      <form className="card form" onSubmit={salvar}>
        {fields.map((f) => (
          <label key={f.name}>{f.label}
            <input
              type={f.type || 'text'}
              value={form[f.name]}
              onChange={(e) => setForm({ ...form, [f.name]: e.target.value })}
              required
            />
          </label>
        ))}
        <div className="row">
          <button type="submit">{editando ? 'Atualizar' : 'Cadastrar'}</button>
          {editando && <button type="button" className="secondary" onClick={() => { setEditando(null); setForm(vazio) }}>Cancelar</button>}
        </div>
      </form>
      <Feedback erro={erro} ok={ok} />
      <table>
        <thead><tr>{fields.map((f) => <th key={f.name}>{f.label}</th>)}<th></th></tr></thead>
        <tbody>
          {itens.map((i) => (
            <tr key={i.id}>
              {fields.map((f) => <td key={f.name}>{String(i[f.name] ?? '')}</td>)}
              <td className="actions">
                <button className="link" onClick={() => editar(i)}>Editar</button>
                <button className="link danger" onClick={() => remover(i.id)}>Remover</button>
              </td>
            </tr>
          ))}
          {itens.length === 0 && <tr><td colSpan={fields.length + 1} className="vazio">Nenhum registro.</td></tr>}
        </tbody>
      </table>
    </section>
  )
}
