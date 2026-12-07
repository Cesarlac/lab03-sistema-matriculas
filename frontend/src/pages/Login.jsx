import { useState } from 'react'
import { useAuth } from '../AuthContext.jsx'
import Aviso from '../components/Aviso.jsx'

export default function Login() {
  const { entrar } = useAuth()
  const [login, setLogin] = useState('')
  const [senha, setSenha] = useState('')
  const [erro, setErro] = useState('')
  const [carregando, setCarregando] = useState(false)

  async function enviar(evento) {
    evento.preventDefault()
    setErro('')
    setCarregando(true)
    try {
      await entrar(login, senha)
    } catch (e) {
      setErro(e.message)
    } finally {
      setCarregando(false)
    }
  }

  return (
    <div className="pagina-login">
      <form className="cartao login" onSubmit={enviar}>
        <h1>Sistema de Matrículas</h1>
        <p className="subtitulo">Entre com seu usuário e senha</p>
        <label>
          Usuário
          <input value={login} onChange={(e) => setLogin(e.target.value)} autoFocus required />
        </label>
        <label>
          Senha
          <input type="password" value={senha} onChange={(e) => setSenha(e.target.value)} required />
        </label>
        <Aviso erro={erro} />
        <button type="submit" disabled={carregando}>{carregando ? 'Entrando…' : 'Entrar'}</button>
      </form>
    </div>
  )
}
