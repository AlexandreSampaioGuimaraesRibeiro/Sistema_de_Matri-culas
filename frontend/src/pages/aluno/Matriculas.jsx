import { useEffect, useState } from 'react'
import { api } from '../../api.js'
import Feedback from '../../components/Feedback.jsx'
import SemestreSelect from '../../components/SemestreSelect.jsx'

const LIMITES = { OBRIGATORIA: 4, OPTATIVA: 2 }

export default function Matriculas() {
  const [semestreId, setSemestreId] = useState('')
  const [ofertas, setOfertas] = useState([])
  const [minhas, setMinhas] = useState([])
  const [erro, setErro] = useState('')
  const [ok, setOk] = useState('')

  async function carregar() {
    if (!semestreId) return
    setErro('')
    try {
      const [o, m] = await Promise.all([
        api(`/ofertas?semestreId=${semestreId}`),
        api(`/matriculas/minhas?semestreId=${semestreId}`),
      ])
      setOfertas(o); setMinhas(m.filter((x) => x.status === 'ATIVA'))
    } catch (e) { setErro(e.message) }
  }
  useEffect(() => { carregar() }, [semestreId])

  const contar = (tipo) => minhas.filter((m) => m.tipo === tipo).length
  const matriculada = (ofertaId) => minhas.some((m) => m.ofertaId === ofertaId)

  async function matricular(ofertaId, tipo) {
    setErro(''); setOk('')
    try {
      await api('/matriculas', { method: 'POST', body: { ofertaId, tipo } })
      setOk('Matrícula realizada.')
      carregar()
    } catch (e) { setErro(e.message) }
  }

  async function cancelar(id) {
    setErro(''); setOk('')
    try {
      await api(`/matriculas/${id}`, { method: 'DELETE' })
      setOk('Matrícula cancelada.')
      carregar()
    } catch (e) { setErro(e.message) }
  }

  const nomeOferta = (id) => ofertas.find((o) => o.id === id)?.disciplinaId ?? id

  return (
    <section>
      <h2>Matrículas</h2>
      <div className="card form"><SemestreSelect value={semestreId} onChange={setSemestreId} /></div>
      <Feedback erro={erro} ok={ok} />

      {semestreId && (
        <>
          <p className="contadores">
            Obrigatórias: <b>{contar('OBRIGATORIA')}/{LIMITES.OBRIGATORIA}</b> · Optativas: <b>{contar('OPTATIVA')}/{LIMITES.OPTATIVA}</b>
          </p>

          <h3>Disciplinas ofertadas</h3>
          <table>
            <thead><tr><th>Disciplina</th><th>Vagas</th><th>Status</th><th></th></tr></thead>
            <tbody>
              {ofertas.map((o) => {
                const lotada = o.inscritos >= o.vagasMaximas
                return (
                  <tr key={o.id}>
                    <td>{o.disciplinaId}</td>
                    <td>{o.inscritos}/{o.vagasMaximas}</td>
                    <td>{o.status}</td>
                    <td className="actions">
                      {matriculada(o.id) ? <em>Matriculado</em> : lotada ? <em>Lotada</em> : (
                        <>
                          <button disabled={contar('OBRIGATORIA') >= LIMITES.OBRIGATORIA} onClick={() => matricular(o.id, 'OBRIGATORIA')}>Obrigatória</button>
                          <button className="secondary" disabled={contar('OPTATIVA') >= LIMITES.OPTATIVA} onClick={() => matricular(o.id, 'OPTATIVA')}>Optativa</button>
                        </>
                      )}
                    </td>
                  </tr>
                )
              })}
              {ofertas.length === 0 && <tr><td colSpan="4" className="vazio">Nenhuma disciplina ofertada.</td></tr>}
            </tbody>
          </table>

          <h3>Minhas matrículas</h3>
          <table>
            <thead><tr><th>Disciplina</th><th>Tipo</th><th></th></tr></thead>
            <tbody>
              {minhas.map((m) => (
                <tr key={m.id}>
                  <td>{nomeOferta(m.ofertaId)}</td>
                  <td>{m.tipo === 'OBRIGATORIA' ? 'Obrigatória' : 'Optativa'}</td>
                  <td className="actions"><button className="link danger" onClick={() => cancelar(m.id)}>Cancelar</button></td>
                </tr>
              ))}
              {minhas.length === 0 && <tr><td colSpan="3" className="vazio">Você ainda não está matriculado.</td></tr>}
            </tbody>
          </table>
        </>
      )}
    </section>
  )
}
