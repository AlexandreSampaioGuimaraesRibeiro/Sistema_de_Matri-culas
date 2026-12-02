// Mensagem de erro/sucesso reutilizável.
export default function Feedback({ erro, ok }) {
  if (erro) return <p className="msg erro">{erro}</p>
  if (ok) return <p className="msg ok">{ok}</p>
  return null
}
