import { useEffect, useState } from 'react'
import { api } from '../../api.js'
import Feedback from '../../components/Feedback.jsx'

export default function Turmas() {
  const [ofertas, setOfertas] = useState([])
  const [alunos, setAlunos] = useState([])
  const [selecionada, setSelecionada] = useState(null)
  const [erro, setErro] = useState('')

  useEffect(() => {
    api('/professores/minhas-ofertas').then(setOfertas).catch((e) => setErro(e.message))
  }, [])

  async function verAlunos(oferta) {
    setErro(''); setSelecionada(oferta); setAlunos([])
    try { setAlunos(await api(`/ofertas/${oferta.id}/alunos`)) }
    catch (e) { setErro(e.message) }
  }

  return (
    <section>
      <h2>Minhas turmas</h2>
      <Feedback erro={erro} />
      <table>
        <thead><tr><th>Disciplina</th><th>Inscritos</th><th>Status</th><th></th></tr></thead>
        <tbody>
          {ofertas.map((o) => (
            <tr key={o.id}>
              <td>{o.disciplinaId}</td>
              <td>{o.inscritos}/{o.vagasMaximas}</td>
              <td>{o.status}</td>
              <td className="actions"><button className="link" onClick={() => verAlunos(o)}>Ver alunos</button></td>
            </tr>
          ))}
          {ofertas.length === 0 && <tr><td colSpan="4" className="vazio">Nenhuma turma.</td></tr>}
        </tbody>
      </table>

      {selecionada && (
        <>
          <h3>Alunos matriculados</h3>
          <table>
            <thead><tr><th>Nome</th><th>Nº de matrícula</th></tr></thead>
            <tbody>
              {alunos.map((a) => <tr key={a.id}><td>{a.nome}</td><td>{a.numeroMatricula}</td></tr>)}
              {alunos.length === 0 && <tr><td colSpan="2" className="vazio">Nenhum aluno matriculado.</td></tr>}
            </tbody>
          </table>
        </>
      )}
    </section>
  )
}
