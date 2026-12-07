import { Link, NavLink } from 'react-router-dom'
import { useAuth } from '../AuthContext.jsx'
import logo from '../assets/logopuc.png'
import Icone from './Icone.jsx'

const MENU = {
  SECRETARIA: [
    ['/secretaria/periodos', 'Períodos de matrícula'],
    ['/secretaria/curriculos', 'Currículos'],
    ['/secretaria/disciplinas', 'Disciplinas'],
    ['/secretaria/cursos', 'Cursos'],
    ['/secretaria/professores', 'Professores'],
    ['/secretaria/alunos', 'Alunos'],
    ['/secretaria/cobrancas', 'Cobranças'],
  ],
  ALUNO: [['/aluno/matriculas', 'Minhas matrículas']],
  PROFESSOR: [['/professor/disciplinas', 'Minhas disciplinas']],
}

const NOME_PERFIL = { SECRETARIA: 'Secretaria', ALUNO: 'Aluno', PROFESSOR: 'Professor' }

function iniciais(nome) {
  const partes = nome.trim().split(/\s+/)
  return ((partes[0]?.[0] ?? '') + (partes.length > 1 ? partes.at(-1)[0] : '')).toUpperCase()
}

export default function Layout({ children }) {
  const { usuario, sair } = useAuth()

  return (
    <div className="app">
      <div className="topo-apoio">
        <header className="topo">
          <Link to="/" className="marca" title="Página inicial">
            <img src={logo} alt="" />
            <span>Sistema de Matrículas</span>
          </Link>
          <nav>
            {MENU[usuario.perfil].map(([para, texto]) => (
              <NavLink key={para} to={para}>{texto}</NavLink>
            ))}
          </nav>
          <div className="usuario">
            <span className="usuario-avatar" aria-hidden="true">{iniciais(usuario.nome)}</span>
            <span className="usuario-nome">{usuario.nome}<small>{NOME_PERFIL[usuario.perfil]}</small></span>
            <button className="secundario" onClick={sair}><Icone nome="sair" tamanho={14} /> Sair</button>
          </div>
        </header>
      </div>
      <main className="conteudo">
        <span className="pilula">{NOME_PERFIL[usuario.perfil]}</span>
        {children}
      </main>
    </div>
  )
}
