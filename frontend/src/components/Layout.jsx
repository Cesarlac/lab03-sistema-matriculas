import { NavLink } from 'react-router-dom'
import { useAuth } from '../AuthContext.jsx'
import logo from '../assets/logopuc.png'

const MENU = {
  SECRETARIA: [
    ['/secretaria/periodos', 'Períodos de matrícula'],
    ['/secretaria/curriculos', 'Currículos'],
    ['/secretaria/disciplinas', 'Disciplinas'],
    ['/secretaria/cursos', 'Cursos'],
    ['/secretaria/professores', 'Professores'],
    ['/secretaria/alunos', 'Alunos'],
  ],
  ALUNO: [['/aluno/matriculas', 'Minhas matrículas']],
  PROFESSOR: [['/professor/disciplinas', 'Minhas disciplinas']],
}

const NOME_PERFIL = { SECRETARIA: 'Secretaria', ALUNO: 'Aluno', PROFESSOR: 'Professor' }

export default function Layout({ children }) {
  const { usuario, sair } = useAuth()

  return (
    <div className="app">
      <header className="topo">
        <div className="marca">
          <img src={logo} alt="" />
          <span>Sistema de Matrículas</span>
        </div>
        <nav>
          {MENU[usuario.perfil].map(([para, texto]) => (
            <NavLink key={para} to={para}>{texto}</NavLink>
          ))}
        </nav>
        <div className="usuario">
          <span>{usuario.nome} · <small>{NOME_PERFIL[usuario.perfil]}</small></span>
          <button className="secundario" onClick={sair}>Sair</button>
        </div>
      </header>
      <main className="conteudo">{children}</main>
    </div>
  )
}
