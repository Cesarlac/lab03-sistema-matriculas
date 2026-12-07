// Chave exclusiva: outros projetos rodando em localhost:5173 compartilham o mesmo localStorage.
const CHAVE_SESSAO = 'sistema-matriculas:sessao'
const PERFIS = ['SECRETARIA', 'PROFESSOR', 'ALUNO']
/** Marca que o usuário acabou de sair, para a tela de login avisar. */
export const CHAVE_SAIU = 'sistema-matriculas:saiu'

/** Lê a sessão salva. Dados inválidos (corrompidos ou de outro sistema) são descartados. */
export function lerSessao() {
  try {
    const sessao = JSON.parse(localStorage.getItem(CHAVE_SESSAO))
    if (sessao && typeof sessao.token === 'string' && PERFIS.includes(sessao.perfil)) {
      return sessao
    }
  } catch {
    // valor que não é JSON: tratado como sem sessão
  }
  localStorage.removeItem(CHAVE_SESSAO)
  return null
}

export function salvarSessao(sessao) {
  if (sessao) localStorage.setItem(CHAVE_SESSAO, JSON.stringify(sessao))
  else localStorage.removeItem(CHAVE_SESSAO)
}

/** Chama a API do back-end enviando o token JWT. Lança Error com a mensagem do servidor. */
export async function api(caminho, { method = 'GET', body } = {}) {
  const sessao = lerSessao()
  const resposta = await fetch(`/api${caminho}`, {
    method,
    headers: {
      'Content-Type': 'application/json',
      ...(sessao?.token ? { Authorization: `Bearer ${sessao.token}` } : {}),
    },
    body: body ? JSON.stringify(body) : undefined,
  })

  if (resposta.status === 401 && caminho !== '/auth/login') {
    salvarSessao(null)
    window.location.href = '/login'
    throw new Error('Sessão expirada. Faça login novamente.')
  }

  const texto = await resposta.text()
  let dados = null
  try {
    dados = texto ? JSON.parse(texto) : null
  } catch {
    dados = { mensagem: texto }
  }
  if (!resposta.ok) {
    const padrao = resposta.status === 403 ? 'Acesso não permitido para o seu perfil' : 'Erro ao comunicar com o servidor'
    throw new Error(dados?.mensagem ?? padrao)
  }
  return dados
}
