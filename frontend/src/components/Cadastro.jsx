import { useCallback, useEffect, useState } from 'react'
import { api } from '../api.js'
import Aviso from './Aviso.jsx'

const SENHA_MINIMA = 6
const confirmacaoDe = (nome) => `${nome}__confirmacao`

/** Valida as senhas do formulário. Retorna a mensagem de erro ou null. */
function validarSenhas(campos, form, editando) {
  for (const campo of campos.filter((c) => c.tipo === 'password')) {
    const senha = form[campo.nome] ?? ''
    const confirmacao = form[confirmacaoDe(campo.nome)] ?? ''
    if (editando && !senha && !confirmacao) continue
    if (senha.length < SENHA_MINIMA) return `A senha deve ter pelo menos ${SENHA_MINIMA} caracteres.`
    if (senha !== confirmacao) return 'As senhas não coincidem.'
  }
  return null
}

/**
 * Tela genérica de cadastro (listar, criar, editar e remover).
 * campos: [{ nome, rotulo, tipo: 'text'|'number'|'password'|'select', obrigatorio, opcoes: async () => [{valor, texto}] }]
 *   Campos de senha ganham "Confirmar senha" e os requisitos mínimos.
 * colunas: [{ rotulo, valor: (item) => texto }]
 */
export default function Cadastro({ titulo, recurso, campos, colunas, paraFormulario }) {
  const [itens, setItens] = useState([])
  const [opcoes, setOpcoes] = useState({})
  const [form, setForm] = useState(null)
  const [editandoId, setEditandoId] = useState(null)
  const [erro, setErro] = useState('')
  const [sucesso, setSucesso] = useState('')

  const carregar = useCallback(async () => {
    try {
      setItens(await api(`/secretaria/${recurso}`))
    } catch (e) {
      setErro(e.message)
    }
  }, [recurso])

  useEffect(() => { carregar() }, [carregar])

  async function abrirFormulario(item) {
    setErro('')
    setSucesso('')
    const carregadas = {}
    for (const campo of campos.filter((c) => c.opcoes)) {
      carregadas[campo.nome] = await campo.opcoes()
    }
    setOpcoes(carregadas)
    setEditandoId(item?.id ?? null)
    const vazio = Object.fromEntries(campos.map((c) => [c.nome, '']))
    setForm(item ? { ...vazio, ...paraFormulario(item) } : vazio)
  }

  async function salvar(evento) {
    evento.preventDefault()
    setErro('')
    const erroSenha = validarSenhas(campos, form, Boolean(editandoId))
    if (erroSenha) {
      setErro(erroSenha)
      return
    }
    try {
      const corpo = Object.fromEntries(
        campos.map((c) => [c.nome, c.tipo === 'number' ? Number(form[c.nome]) : form[c.nome]]),
      )
      if (editandoId) await api(`/secretaria/${recurso}/${editandoId}`, { method: 'PUT', body: corpo })
      else await api(`/secretaria/${recurso}`, { method: 'POST', body: corpo })
      setForm(null)
      setSucesso(editandoId ? 'Alterações salvas.' : 'Cadastro realizado.')
      carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  async function remover(item) {
    if (!window.confirm(`Remover "${item.nome}"?`)) return
    setErro('')
    setSucesso('')
    try {
      await api(`/secretaria/${recurso}/${item.id}`, { method: 'DELETE' })
      setSucesso('Removido.')
      carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  return (
    <section>
      <div className="cabecalho">
        <h2>{titulo}</h2>
        {!form && <button onClick={() => abrirFormulario(null)}>Novo</button>}
      </div>
      <Aviso erro={erro} sucesso={sucesso} />

      {form && (
        <form className="cartao formulario" onSubmit={salvar}>
          <h3>{editandoId ? 'Editar' : 'Novo cadastro'}</h3>
          <div className="grade-campos">
            {campos.flatMap((campo) => [
              <label key={campo.nome}>
                {campo.rotulo}
                {campo.tipo === 'select' ? (
                  <select value={form[campo.nome] ?? ''} required={campo.obrigatorio}
                    onChange={(e) => setForm({ ...form, [campo.nome]: e.target.value })}>
                    <option value="">{campo.obrigatorio ? 'Selecione…' : '— Nenhum —'}</option>
                    {(opcoes[campo.nome] ?? []).map((o) => <option key={o.valor} value={o.valor}>{o.texto}</option>)}
                  </select>
                ) : (
                  <input type={campo.tipo ?? 'text'} value={form[campo.nome] ?? ''}
                    required={campo.obrigatorio && !(campo.tipo === 'password' && editandoId)}
                    placeholder={campo.tipo === 'password' && editandoId ? 'Deixe em branco para manter' : ''}
                    min={campo.tipo === 'number' ? 1 : undefined}
                    onChange={(e) => setForm({ ...form, [campo.nome]: e.target.value })} />
                )}
                {campo.tipo === 'password' && (
                  <small className="dica">Mínimo de {SENHA_MINIMA} caracteres.</small>
                )}
              </label>,
              campo.tipo === 'password' && (
                <label key={confirmacaoDe(campo.nome)}>
                  Confirmar senha
                  <input type="password" value={form[confirmacaoDe(campo.nome)] ?? ''}
                    required={!editandoId || Boolean(form[campo.nome])}
                    placeholder={editandoId ? 'Repita a nova senha' : ''}
                    onChange={(e) => setForm({ ...form, [confirmacaoDe(campo.nome)]: e.target.value })} />
                </label>
              ),
            ])}
          </div>
          <div className="acoes">
            <button type="submit">Salvar</button>
            <button type="button" className="secundario" onClick={() => setForm(null)}>Cancelar</button>
          </div>
        </form>
      )}

      <table>
        <thead>
          <tr>{colunas.map((c) => <th key={c.rotulo}>{c.rotulo}</th>)}<th className="col-acoes">Ações</th></tr>
        </thead>
        <tbody>
          {itens.length === 0 && <tr><td colSpan={colunas.length + 1} className="vazio">Nenhum registro.</td></tr>}
          {itens.map((item) => (
            <tr key={item.id}>
              {colunas.map((c) => <td key={c.rotulo}>{c.valor(item)}</td>)}
              <td className="col-acoes">
                <button className="link" onClick={() => abrirFormulario(item)}>Editar</button>
                <button className="link perigo" onClick={() => remover(item)}>Remover</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </section>
  )
}
