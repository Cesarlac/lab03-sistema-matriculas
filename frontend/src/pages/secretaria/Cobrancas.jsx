import { useEffect, useState } from 'react'
import { api } from '../../api.js'
import Aviso from '../../components/Aviso.jsx'
import { formatarData } from '../../formatos.js'

const MOTIVO = {
  MATRICULA: ['Matrícula', 'ativa'],
  CANCELAMENTO: ['Cancelamento', 'lotada'],
  DISCIPLINA_CANCELADA: ['Estorno', 'cancelada'],
}

/** Notificações enviadas ao sistema de cobranças a cada matrícula, cancelamento ou disciplina cancelada. */
export default function Cobrancas() {
  const [notificacoes, setNotificacoes] = useState([])
  const [erro, setErro] = useState('')

  useEffect(() => {
    api('/secretaria/cobrancas').then(setNotificacoes).catch((e) => setErro(e.message))
  }, [])

  const contar = (...motivos) => notificacoes.filter((n) => motivos.includes(n.motivo)).length

  return (
    <section>
      <h2>Sistema de cobranças</h2>
      <p className="dica">
        A cada matrícula ou cancelamento o sistema de cobranças recebe as disciplinas que o aluno deve pagar no semestre.
        Quando uma disciplina é cancelada no encerramento do período, os alunos dela recebem uma notificação de estorno.
      </p>

      <Aviso erro={erro} />

      <div className="contadores">
        <div className="contador"><span>{notificacoes.length}</span>Notificações enviadas</div>
        <div className="contador"><span>{contar('MATRICULA')}</span>Matrículas</div>
        <div className="contador"><span>{contar('CANCELAMENTO', 'DISCIPLINA_CANCELADA')}</span>Cancelamentos e estornos</div>
      </div>

      <table>
        <thead>
          <tr><th>Data</th><th>Aluno</th><th>Semestre</th><th>Motivo</th><th>Disciplina</th><th>Disciplinas cobradas</th><th>Créditos</th></tr>
        </thead>
        <tbody>
          {notificacoes.length === 0 && <tr><td colSpan={7} className="vazio">Nenhuma notificação enviada até agora.</td></tr>}
          {notificacoes.map((n) => {
            const [texto, classe] = MOTIVO[n.motivo] ?? [n.motivo, '']
            return (
              <tr key={n.id}>
                <td>{formatarData(n.dataHora)}</td>
                <td>{n.alunoNome}<small className="dica"> · {n.alunoMatricula}</small></td>
                <td>{n.semestre}</td>
                <td><span className={`selo ${classe}`}>{texto}</span></td>
                <td><strong>{n.disciplinaCodigo}</strong> {n.disciplinaNome}</td>
                <td>{n.disciplinasCobradas.length ? n.disciplinasCobradas.join(', ') : '—'}</td>
                <td>{n.creditosCobrados}</td>
              </tr>
            )
          })}
        </tbody>
      </table>
    </section>
  )
}
