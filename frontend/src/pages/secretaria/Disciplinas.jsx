import Crud from '../../components/Crud.jsx'

export default function Disciplinas() {
  return (
    <Crud titulo="Disciplinas" endpoint="/disciplinas"
      fields={[
        { name: 'codigo', label: 'Código' },
        { name: 'nome', label: 'Nome' },
        { name: 'creditos', label: 'Créditos', type: 'number' },
        { name: 'cursoId', label: 'ID do curso' },
      ]} />
  )
}
