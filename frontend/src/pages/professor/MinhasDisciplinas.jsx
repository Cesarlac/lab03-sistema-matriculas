import { useEffect, useState } from 'react'
import { api } from '../../api.js'
import Aviso from '../../components/Aviso.jsx'
import StatusDisciplina from '../../components/StatusDisciplina.jsx'

export default function MinhasDisciplinas() {
  const [disciplinas, setDisciplinas] = useState([])
  const [selecionada, setSelecionada] = useState(null)
  const [alunos, setAlunos] = useState([])
  const [semestre, setSemestre] = useState('')
  const [erro, setErro] = useState('')

  useEffect(() => {
    api('/professor/disciplinas').then(setDisciplinas).catch((e) => setErro(e.message))
  }, [])

  async function verAlunos(d) {
    setErro('')
    try {
      const lista = await api(`/professor/disciplinas/${d.id}/alunos`)
      setAlunos(lista)
      setSemestre(lista[0]?.semestre ?? '')
      setSelecionada(d)
    } catch (e) {
      setErro(e.message)
    }
  }

  const semestres = [...new Set(alunos.map((a) => a.semestre))]
  const doSemestre = alunos.filter((a) => a.semestre === semestre)

  return (
    <section>
      <h2>Minhas disciplinas</h2>
      <Aviso erro={erro} />
      <table>
        <thead><tr><th>Código</th><th>Disciplina</th><th>Curso</th><th>Situação</th><th className="col-acoes">Ações</th></tr></thead>
        <tbody>
          {disciplinas.length === 0 && <tr><td colSpan={5} className="vazio">Nenhuma disciplina atribuída a você.</td></tr>}
          {disciplinas.map((d) => (
            <tr key={d.id} className={selecionada?.id === d.id ? 'selecionada' : ''}>
              <td>{d.codigo}</td>
              <td>{d.nome}</td>
              <td>{d.curso ?? '—'}</td>
              <td><StatusDisciplina status={d.status} /></td>
              <td className="col-acoes"><button className="link" onClick={() => verAlunos(d)}>Ver alunos</button></td>
            </tr>
          ))}
        </tbody>
      </table>

      {selecionada && (
        <div className="cartao">
          <div className="cabecalho">
            <h3>{selecionada.codigo} · {selecionada.nome} — {doSemestre.length} aluno(s) matriculado(s)</h3>
            <button className="secundario" onClick={() => setSelecionada(null)}>Fechar</button>
          </div>
          {semestres.length > 1 && (
            <label className="campo-curto">
              Semestre
              <select value={semestre} onChange={(e) => setSemestre(e.target.value)}>
                {semestres.map((s) => <option key={s} value={s}>{s}</option>)}
              </select>
            </label>
          )}
          {semestres.length === 1 && <p className="ajuda">Semestre {semestre}</p>}
          <table>
            <thead><tr><th>Nº de matrícula</th><th>Aluno</th><th>Tipo</th></tr></thead>
            <tbody>
              {doSemestre.length === 0 && <tr><td colSpan={3} className="vazio">Nenhum aluno matriculado.</td></tr>}
              {doSemestre.map((a) => (
                <tr key={a.matriculaId}>
                  <td>{a.matricula}</td>
                  <td>{a.nome}</td>
                  <td>{a.tipo === 'OBRIGATORIA' ? 'Obrigatória' : 'Optativa'}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </section>
  )
}
