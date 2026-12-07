import { useEffect, useState } from 'react'
import { api } from '../../api.js'
import Aviso from '../../components/Aviso.jsx'
import StatusDisciplina from '../../components/StatusDisciplina.jsx'
import { formatarData } from '../../formatos.js'

export default function Periodos() {
  const [periodos, setPeriodos] = useState([])
  const [curriculos, setCurriculos] = useState([])
  const [form, setForm] = useState(null)
  const [detalhe, setDetalhe] = useState(null)
  const [erro, setErro] = useState('')
  const [sucesso, setSucesso] = useState('')

  async function carregar() {
    try {
      setPeriodos(await api('/secretaria/periodos'))
    } catch (e) {
      setErro(e.message)
    }
  }

  useEffect(() => { carregar() }, [])

  async function novo() {
    setErro('')
    setSucesso('')
    setCurriculos(await api('/secretaria/curriculos'))
    setForm({ curriculoId: '', dataInicio: '', dataFim: '' })
  }

  async function abrir(evento) {
    evento.preventDefault()
    setErro('')
    try {
      await api('/secretaria/periodos', { method: 'POST', body: form })
      setForm(null)
      setSucesso('Período de matrículas aberto.')
      carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  async function verDisciplinas(p) {
    setErro('')
    try {
      setDetalhe({ periodo: p, disciplinas: await api(`/secretaria/periodos/${p.id}/disciplinas`) })
    } catch (e) {
      setErro(e.message)
    }
  }

  async function encerrar(p) {
    const ok = window.confirm(
      `Encerrar o período ${p.semestre}?\n\nDisciplinas com pelo menos 3 alunos ficarão ATIVAS; as demais serão CANCELADAS. ` +
      'Depois disso não será possível matricular nem cancelar.',
    )
    if (!ok) return
    setErro('')
    try {
      const disciplinas = await api(`/secretaria/periodos/${p.id}/encerrar`, { method: 'POST' })
      setSucesso(`Período ${p.semestre} encerrado.`)
      setDetalhe({ periodo: { ...p, encerrado: true }, disciplinas })
      carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  function situacao(p) {
    if (p.encerrado) return <span className="selo cancelada">Encerrado</span>
    if (p.aberto) return <span className="selo ativa">Aberto</span>
    return <span className="selo lotada">Fora das datas</span>
  }

  return (
    <section>
      <div className="cabecalho">
        <h2>Períodos de matrícula</h2>
        {!form && <button onClick={novo}>Abrir período</button>}
      </div>
      <p className="ajuda">
        Durante o período, os alunos podem se matricular e cancelar matrículas. Ao encerrar, disciplinas com pelo
        menos 3 alunos ficam ativas e as demais são canceladas.
      </p>
      <Aviso erro={erro} sucesso={sucesso} />

      {form && (
        <form className="cartao formulario" onSubmit={abrir}>
          <h3>Abrir período de matrículas</h3>
          <div className="grade-campos">
            <label>
              Currículo
              <select value={form.curriculoId} required onChange={(e) => setForm({ ...form, curriculoId: e.target.value })}>
                <option value="">Selecione…</option>
                {curriculos.map((c) => <option key={c.id} value={c.id}>{c.semestre}</option>)}
              </select>
            </label>
            <label>
              Início
              <input type="datetime-local" value={form.dataInicio} required
                onChange={(e) => setForm({ ...form, dataInicio: e.target.value })} />
            </label>
            <label>
              Fim
              <input type="datetime-local" value={form.dataFim} required
                onChange={(e) => setForm({ ...form, dataFim: e.target.value })} />
            </label>
          </div>
          <div className="acoes">
            <button type="submit">Abrir</button>
            <button type="button" className="secundario" onClick={() => setForm(null)}>Cancelar</button>
          </div>
        </form>
      )}

      <table>
        <thead>
          <tr><th>Semestre</th><th>Início</th><th>Fim</th><th>Situação</th><th className="col-acoes">Ações</th></tr>
        </thead>
        <tbody>
          {periodos.length === 0 && <tr><td colSpan={5} className="vazio">Nenhum período cadastrado.</td></tr>}
          {periodos.map((p) => (
            <tr key={p.id}>
              <td><strong>{p.semestre}</strong></td>
              <td>{formatarData(p.dataInicio)}</td>
              <td>{formatarData(p.dataFim)}</td>
              <td>{situacao(p)}</td>
              <td className="col-acoes">
                <button className="link" onClick={() => verDisciplinas(p)}>Disciplinas</button>
                {!p.encerrado && <button className="link perigo" onClick={() => encerrar(p)}>Encerrar</button>}
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {detalhe && (
        <div className="cartao">
          <div className="cabecalho">
            <h3>Disciplinas do período {detalhe.periodo.semestre}</h3>
            <button className="secundario" onClick={() => setDetalhe(null)}>Fechar</button>
          </div>
          <table>
            <thead><tr><th>Código</th><th>Disciplina</th><th>Professor</th><th>Matriculados</th><th>Situação</th></tr></thead>
            <tbody>
              {detalhe.disciplinas.map((d) => (
                <tr key={d.id}>
                  <td>{d.codigo}</td>
                  <td>{d.nome}</td>
                  <td>{d.professor ?? '—'}</td>
                  <td>{d.matriculados} / 60</td>
                  <td><StatusDisciplina status={d.status} /></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </section>
  )
}
