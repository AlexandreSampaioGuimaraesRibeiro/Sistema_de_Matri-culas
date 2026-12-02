import Crud from '../../components/Crud.jsx'

export default function Cursos() {
  return (
    <Crud titulo="Cursos" endpoint="/cursos"
      fields={[{ name: 'nome', label: 'Nome' }, { name: 'creditos', label: 'Créditos', type: 'number' }]} />
  )
}
