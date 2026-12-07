import { useCallback, useEffect, useState } from 'react'
import { api } from '../../api.js'
import Aviso from '../../components/Aviso.jsx'
import StatusDisciplina from '../../components/StatusDisciplina.jsx'
import { formatarData } from '../../formatos.js'

const MAX = { OBRIGATORIA: 4, OPTATIVA: 2 }

export default function Matriculas() {
  const [periodo, setPeriodo] = useState(null)
  const [disciplinas, setDisciplinas] = useState([])
  const [matriculas, setMatriculas] = useState([])
  const [erro, setErro] = useState('')
  const [sucesso, setSucesso] = useState('')

  const carregar = useCallback(async () => {
    setMatriculas(await api('/aluno/matriculas'))
    try {
      setPeriodo(await api('/aluno/periodo'))
      setDisciplinas(await api('/aluno/disciplinas'))
    } catch {
      setPeriodo(null)
      setDisciplinas([])
    }
  }, [])

  useEffect(() => { carregar().catch((e) => setErro(e.message)) }, [carregar])

  const doPeriodo = periodo ? matriculas.filter((m) => m.semestre === periodo.semestre) : []
  const ativas = doPeriodo.filter((m) => m.status === 'ATIVA')
  const contar = (tipo) => ativas.filter((m) => m.tipo === tipo).length
  const matriculaDe = (disciplinaId) => ativas.find((m) => m.disciplinaId === disciplinaId)
  const podeAlterar = periodo?.aberto

  async function matricular(disciplina, tipo) {
    setErro('')
    setSucesso('')
    try {
      await api('/aluno/matriculas', { method: 'POST', body: { disciplinaId: disciplina.id, tipo } })
      setSucesso(`Matrícula em ${disciplina.nome} realizada. O sistema de cobranças foi notificado.`)
      await carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  async function cancelar(matricula) {
    if (!window.confirm(`Cancelar a matrícula em ${matricula.disciplina}?`)) return
    setErro('')
    setSucesso('')
    try {
      await api(`/aluno/matriculas/${matricula.id}`, { method: 'DELETE' })
      setSucesso(`Matrícula em ${matricula.disciplina} cancelada.`)
      await carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  return (
    <section>
      <h2>Minhas matrículas</h2>

      {periodo ? (
        <div className={`faixa ${podeAlterar ? 'aberta' : 'fechada'}`}>
          <strong>Semestre {periodo.semestre}</strong> · período de matrículas de {formatarData(periodo.dataInicio)} até{' '}
          {formatarData(periodo.dataFim)} · {podeAlterar ? 'aberto' : 'fora das datas'}
        </div>
      ) : (
        <div className="faixa fechada">Não há período de matrículas aberto no momento.</div>
      )}

      <Aviso erro={erro} sucesso={sucesso} />

      {periodo && (
        <>
          <div className="contadores">
            {[['OBRIGATORIA', 'Obrigatórias (1ª opção)'], ['OPTATIVA', 'Optativas (alternativas)']].map(([tipo, texto]) => (
              <div key={tipo} className="contador">
                <span>{contar(tipo)} / {MAX[tipo]}</span>{texto}
                <i className="barra"><i style={{ width: `${(contar(tipo) / MAX[tipo]) * 100}%` }} /></i>
              </div>
            ))}
          </div>

          <h3>Disciplinas oferecidas</h3>
          <table>
            <thead>
              <tr><th>Código</th><th>Disciplina</th><th>Créditos</th><th>Professor</th><th>Vagas</th><th>Situação</th><th className="col-acoes">Matricular como</th></tr>
            </thead>
            <tbody>
              {disciplinas.map((d) => {
                const minha = matriculaDe(d.id)
                const semVaga = d.vagas === 0 || d.status !== 'ABERTA'
                return (
                  <tr key={d.id}>
                    <td>{d.codigo}</td>
                    <td>{d.nome}</td>
                    <td>{d.creditos}</td>
                    <td>{d.professor ?? '—'}</td>
                    <td>{d.vagas}</td>
                    <td><StatusDisciplina status={d.status} /></td>
                    <td className="col-acoes">
                      {minha ? (
                        <span className="selo ativa">Matriculado ({minha.tipo === 'OBRIGATORIA' ? 'obrigatória' : 'optativa'})</span>
                      ) : (
                        <>
                          <button className="pequeno" disabled={!podeAlterar || semVaga || contar('OBRIGATORIA') >= MAX.OBRIGATORIA}
                            onClick={() => matricular(d, 'OBRIGATORIA')}>Obrigatória</button>
                          <button className="pequeno secundario" disabled={!podeAlterar || semVaga || contar('OPTATIVA') >= MAX.OPTATIVA}
                            onClick={() => matricular(d, 'OPTATIVA')}>Optativa</button>
                        </>
                      )}
                    </td>
                  </tr>
                )
              })}
            </tbody>
          </table>
        </>
      )}

      <h3>Histórico</h3>
      <table>
        <thead>
          <tr><th>Semestre</th><th>Disciplina</th><th>Tipo</th><th>Matrícula</th><th>Disciplina no semestre</th><th className="col-acoes">Ações</th></tr>
        </thead>
        <tbody>
          {matriculas.length === 0 && <tr><td colSpan={6} className="vazio">Você ainda não tem matrículas.</td></tr>}
          {matriculas.map((m) => (
            <tr key={m.id} className={m.status === 'CANCELADA' ? 'apagada' : ''}>
              <td>{m.semestre}</td>
              <td><strong>{m.codigo}</strong> {m.disciplina}</td>
              <td>{m.tipo === 'OBRIGATORIA' ? 'Obrigatória' : 'Optativa'}</td>
              <td>{m.status === 'ATIVA' ? 'Ativa' : 'Cancelada'}</td>
              <td>{m.status === 'ATIVA' ? <StatusDisciplina status={m.statusDisciplina} /> : '—'}</td>
              <td className="col-acoes">
                {m.status === 'ATIVA' && podeAlterar && m.semestre === periodo?.semestre && (
                  <button className="link perigo" onClick={() => cancelar(m)}>Cancelar</button>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </section>
  )
}
