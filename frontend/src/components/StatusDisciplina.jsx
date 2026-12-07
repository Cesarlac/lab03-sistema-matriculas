const TEXTO = { ABERTA: 'Aberta', LOTADA: 'Lotada', ATIVA: 'Ativa', CANCELADA: 'Cancelada' }

export default function StatusDisciplina({ status }) {
  return <span className={`selo ${status?.toLowerCase()}`}>{TEXTO[status] ?? status}</span>
}
