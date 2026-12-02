import { useState } from 'react'
import { api } from '../../api.js'
import Feedback from '../../components/Feedback.jsx'

const VAZIO = { nome: '', login: '', senha: '', numeroMatricula: '', cursoId: '', departamento: '' }

export default function Pessoas() {
  const [tipo, setTipo] = useState('alunos')
  const [form, setForm] = useState(VAZIO)
  const [erro, setErro] = useState('')
  const [ok, setOk] = useState('')

  const set = (k) => (e) => setForm({ ...form, [k]: e.target.value })

  async function salvar(e) {
    e.preventDefault()
    setErro(''); setOk('')
    try {
      await api(`/${tipo}`, { method: 'POST', body: form })
      setOk(tipo === 'alunos' ? 'Aluno cadastrado.' : 'Professor cadastrado.')
      setForm(VAZIO)
    } catch (err) { setErro(err.message) }
  }

  return (
    <section>
      <h2>Cadastro de pessoas</h2>
      <div className="tabs">
        <button className={tipo === 'alunos' ? 'active' : ''} onClick={() => setTipo('alunos')}>Aluno</button>
        <button className={tipo === 'professores' ? 'active' : ''} onClick={() => setTipo('professores')}>Professor</button>
      </div>
      <form className="card form" onSubmit={salvar}>
        <label>Nome<input value={form.nome} onChange={set('nome')} required /></label>
        <label>Login<input value={form.login} onChange={set('login')} required /></label>
        <label>Senha inicial<input type="password" value={form.senha} onChange={set('senha')} required /></label>
        {tipo === 'alunos' ? (
          <>
            <label>Nº de matrícula<input value={form.numeroMatricula} onChange={set('numeroMatricula')} required /></label>
            <label>ID do curso<input value={form.cursoId} onChange={set('cursoId')} required /></label>
          </>
        ) : (
          <label>Departamento<input value={form.departamento} onChange={set('departamento')} required /></label>
        )}
        <button type="submit">Cadastrar</button>
      </form>
      <Feedback erro={erro} ok={ok} />
    </section>
  )
}
