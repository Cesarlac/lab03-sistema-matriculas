import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { useAuth } from '../AuthContext.jsx'
import { CHAVE_SAIU } from '../api.js'
import TelaAcesso from '../components/TelaAcesso.jsx'

export default function Login() {
  const { entrar } = useAuth()
  const [login, setLogin] = useState('')
  const [senha, setSenha] = useState('')
  const [erro, setErro] = useState('')
  const [saiu] = useState(() => sessionStorage.getItem(CHAVE_SAIU) === '1')
  const [carregando, setCarregando] = useState(false)

  useEffect(() => { sessionStorage.removeItem(CHAVE_SAIU) }, [])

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
    <TelaAcesso titulo="Sistema de Matrículas" subtitulo="Entre com seu usuário e senha">
      <form onSubmit={enviar} className="form-vidro">
        <input aria-label="Usuário" placeholder="Usuário" value={login} autoComplete="username"
          onChange={(e) => setLogin(e.target.value)} autoFocus required />
        <input aria-label="Senha" type="password" placeholder="Senha" value={senha} autoComplete="current-password"
          onChange={(e) => setSenha(e.target.value)} required />

        {erro && <p className="mensagem-vidro erro" role="alert">{erro}</p>}
        {!erro && saiu && <p className="mensagem-vidro sucesso" role="status">Você saiu do sistema.</p>}

        <button type="submit" className="botao-vidro" disabled={carregando}>
          {carregando ? 'Entrando…' : 'Entrar'}
        </button>
      </form>
      <p className="links-vidro">
        <Link to="/recuperar-senha">Esqueceu sua senha?</Link>
      </p>
    </TelaAcesso>
  )
}
