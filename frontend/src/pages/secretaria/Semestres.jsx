import { useState } from 'react'
import { api } from '../../api.js'
import Feedback from '../../components/Feedback.jsx'
import SemestreSelect from '../../components/SemestreSelect.jsx'

export default function Semestres() {
  const [form, setForm] = useState({ ano: new Date().getFullYear(), periodo: 1, inicioMatricula: '', fimMatricula: '' })
  const [ofertas, setOfertas] = useState([{ disciplinaId: '', professorId: '' }])
  const [semestreId, setSemestreId] = useState('')
  const [erro, setErro] = useState('')
  const [ok, setOk] = useState('')

  const setOferta = (i, k, v) => setOfertas(ofertas.map((o, idx) => (idx === i ? { ...o, [k]: v } : o)))

  async function gerar(e) {
    e.preventDefault()
    setErro(''); setOk('')
    try {
      const s = await api('/semestres', {
        method: 'POST',
        body: { ...form, ano: Number(form.ano), periodo: Number(form.periodo), ofertas: ofertas.filter((o) => o.disciplinaId) },
      })
      setOk(`Currículo gerado. ID do semestre: ${s.id}`)
      setSemestreId(s.id)
    } catch (err) { setErro(err.message) }
  }

  async function acao(tipo) {
    setErro(''); setOk('')
    try {
      const s = await api(`/semestres/${semestreId}/${tipo}`, { method: 'POST' })
      setOk(`Período ${tipo === 'abrir' ? 'aberto' : 'encerrado'} (${s.status}).`)
    } catch (err) { setErro(err.message) }
  }

  return (
    <section>
      <h2>Semestres e período de matrículas</h2>

      <form className="card form" onSubmit={gerar}>
        <h3>Gerar currículo</h3>
        <label>Ano<input type="number" value={form.ano} onChange={(e) => setForm({ ...form, ano: e.target.value })} required /></label>
        <label>Período<input type="number" min="1" max="2" value={form.periodo} onChange={(e) => setForm({ ...form, periodo: e.target.value })} required /></label>
        <label>Início das matrículas<input type="date" value={form.inicioMatricula} onChange={(e) => setForm({ ...form, inicioMatricula: e.target.value })} required /></label>
        <label>Fim das matrículas<input type="date" value={form.fimMatricula} onChange={(e) => setForm({ ...form, fimMatricula: e.target.value })} required /></label>

        <h4>Disciplinas ofertadas</h4>
        {ofertas.map((o, i) => (
          <div className="row" key={i}>
            <input placeholder="ID da disciplina" value={o.disciplinaId} onChange={(e) => setOferta(i, 'disciplinaId', e.target.value)} />
            <input placeholder="ID do professor" value={o.professorId} onChange={(e) => setOferta(i, 'professorId', e.target.value)} />
            {ofertas.length > 1 && <button type="button" className="link danger" onClick={() => setOfertas(ofertas.filter((_, idx) => idx !== i))}>Remover</button>}
          </div>
        ))}
        <div className="row">
          <button type="button" className="secondary" onClick={() => setOfertas([...ofertas, { disciplinaId: '', professorId: '' }])}>+ Disciplina</button>
          <button type="submit">Gerar currículo</button>
        </div>
      </form>

      <div className="card form">
        <h3>Período de matrículas</h3>
        <SemestreSelect value={semestreId} onChange={setSemestreId} />
        <div className="row">
          <button disabled={!semestreId} onClick={() => acao('abrir')}>Abrir período</button>
          <button disabled={!semestreId} className="danger-btn" onClick={() => acao('encerrar')}>Encerrar período</button>
        </div>
        <small>Ao encerrar, disciplinas com menos de 3 alunos são canceladas.</small>
      </div>
      <Feedback erro={erro} ok={ok} />
    </section>
  )
}
