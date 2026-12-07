import { useEffect, useState } from 'react'
import { api } from '../../api.js'
import Aviso from '../../components/Aviso.jsx'

export default function Curriculos() {
  const [curriculos, setCurriculos] = useState([])
  const [disciplinas, setDisciplinas] = useState([])
  const [semestre, setSemestre] = useState('')
  const [selecionadas, setSelecionadas] = useState([])
  const [criando, setCriando] = useState(false)
  const [erro, setErro] = useState('')
  const [sucesso, setSucesso] = useState('')

  async function carregar() {
    try {
      setCurriculos(await api('/secretaria/curriculos'))
    } catch (e) {
      setErro(e.message)
    }
  }

  useEffect(() => { carregar() }, [])

  async function novo() {
    setErro('')
    setSucesso('')
    setDisciplinas(await api('/secretaria/disciplinas'))
    setSemestre('')
    setSelecionadas([])
    setCriando(true)
  }

  function alternar(id) {
    setSelecionadas((atual) => (atual.includes(id) ? atual.filter((x) => x !== id) : [...atual, id]))
  }

  async function gerar(evento) {
    evento.preventDefault()
    setErro('')
    if (selecionadas.length === 0) {
      setErro('Selecione pelo menos uma disciplina')
      return
    }
    try {
      await api('/secretaria/curriculos', { method: 'POST', body: { semestre, disciplinaIds: selecionadas } })
      setCriando(false)
      setSucesso(`Currículo ${semestre} gerado.`)
      carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  async function remover(c) {
    if (!window.confirm(`Remover o currículo ${c.semestre}?`)) return
    try {
      await api(`/secretaria/curriculos/${c.id}`, { method: 'DELETE' })
      setSucesso('Currículo removido.')
      carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  return (
    <section>
      <div className="cabecalho">
        <h2>Currículos</h2>
        {!criando && <button onClick={novo}>Gerar currículo</button>}
      </div>
      <p className="ajuda">O currículo define as disciplinas oferecidas no semestre.</p>
      <Aviso erro={erro} sucesso={sucesso} />

      {criando && (
        <form className="cartao formulario" onSubmit={gerar}>
          <h3>Gerar currículo do semestre</h3>
          <label className="campo-curto">
            Semestre
            <input value={semestre} onChange={(e) => setSemestre(e.target.value)} placeholder="2027/1" required />
          </label>
          <fieldset>
            <legend>Disciplinas oferecidas ({selecionadas.length} selecionadas)</legend>
            {disciplinas.length === 0 && <p className="vazio">Cadastre disciplinas primeiro.</p>}
            <div className="lista-marcar">
              {disciplinas.map((d) => (
                <label key={d.id} className="marcar">
                  <input type="checkbox" checked={selecionadas.includes(d.id)} onChange={() => alternar(d.id)} />
                  <span><strong>{d.codigo}</strong> {d.nome}</span>
                </label>
              ))}
            </div>
          </fieldset>
          <div className="acoes">
            <button type="submit">Gerar</button>
            <button type="button" className="secundario" onClick={() => setCriando(false)}>Cancelar</button>
          </div>
        </form>
      )}

      <table>
        <thead><tr><th>Semestre</th><th>Disciplinas</th><th className="col-acoes">Ações</th></tr></thead>
        <tbody>
          {curriculos.length === 0 && <tr><td colSpan={3} className="vazio">Nenhum currículo gerado.</td></tr>}
          {curriculos.map((c) => (
            <tr key={c.id}>
              <td><strong>{c.semestre}</strong></td>
              <td>{c.disciplinas.map((d) => d.codigo).join(', ')}</td>
              <td className="col-acoes"><button className="link perigo" onClick={() => remover(c)}>Remover</button></td>
            </tr>
          ))}
        </tbody>
      </table>
    </section>
  )
}
