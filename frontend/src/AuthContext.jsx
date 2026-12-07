import { createContext, useContext, useState } from 'react'
import { CHAVE_SAIU, api, lerSessao, salvarSessao } from './api.js'

const AuthContext = createContext(null)

export function AuthProvider({ children }) {
  const [usuario, setUsuario] = useState(lerSessao)

  async function entrar(login, senha) {
    const resposta = await api('/auth/login', { method: 'POST', body: { login, senha } })
    salvarSessao(resposta)
    setUsuario(resposta)
    return resposta
  }

  function sair() {
    sessionStorage.setItem(CHAVE_SAIU, '1')
    salvarSessao(null)
    setUsuario(null)
  }

  return <AuthContext.Provider value={{ usuario, entrar, sair }}>{children}</AuthContext.Provider>
}

// eslint-disable-next-line react-refresh/only-export-components
export function useAuth() {
  return useContext(AuthContext)
}
