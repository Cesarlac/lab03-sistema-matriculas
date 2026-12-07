/** Mostra uma mensagem de erro ou de sucesso. */
export default function Aviso({ erro, sucesso }) {
  if (erro) return <div className="aviso erro" role="alert">{erro}</div>
  if (sucesso) return <div className="aviso sucesso" role="status">{sucesso}</div>
  return null
}
