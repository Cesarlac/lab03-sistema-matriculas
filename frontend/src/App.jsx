import { Navigate, Route, Routes } from 'react-router-dom'
import { useAuth } from './AuthContext.jsx'
import Layout from './components/Layout.jsx'
import Inicio from './pages/Inicio.jsx'
import Login from './pages/Login.jsx'
import RecuperarSenha from './pages/RecuperarSenha.jsx'
import { Alunos, Cursos, Disciplinas, Professores } from './pages/secretaria/Cadastros.jsx'
import Cobrancas from './pages/secretaria/Cobrancas.jsx'
import Curriculos from './pages/secretaria/Curriculos.jsx'
import Periodos from './pages/secretaria/Periodos.jsx'
import Matriculas from './pages/aluno/Matriculas.jsx'
import MinhasDisciplinas from './pages/professor/MinhasDisciplinas.jsx'
import { PAGINA_INICIAL } from './rotas.js'

function Protegida({ perfil, children }) {
  const { usuario } = useAuth()
  if (!usuario) return <Navigate to="/login" replace />
  if (usuario.perfil !== perfil) return <Navigate to={PAGINA_INICIAL[usuario.perfil]} replace />
  return <Layout>{children}</Layout>
}

export default function App() {
  const { usuario } = useAuth()
  const inicio = usuario ? PAGINA_INICIAL[usuario.perfil] : '/'

  return (
    <Routes>
      <Route path="/" element={<Inicio />} />
      <Route path="/login" element={usuario ? <Navigate to={inicio} replace /> : <Login />} />
      <Route path="/recuperar-senha" element={usuario ? <Navigate to={inicio} replace /> : <RecuperarSenha />} />

      <Route path="/secretaria/periodos" element={<Protegida perfil="SECRETARIA"><Periodos /></Protegida>} />
      <Route path="/secretaria/curriculos" element={<Protegida perfil="SECRETARIA"><Curriculos /></Protegida>} />
      <Route path="/secretaria/disciplinas" element={<Protegida perfil="SECRETARIA"><Disciplinas /></Protegida>} />
      <Route path="/secretaria/cursos" element={<Protegida perfil="SECRETARIA"><Cursos /></Protegida>} />
      <Route path="/secretaria/professores" element={<Protegida perfil="SECRETARIA"><Professores /></Protegida>} />
      <Route path="/secretaria/alunos" element={<Protegida perfil="SECRETARIA"><Alunos /></Protegida>} />
      <Route path="/secretaria/cobrancas" element={<Protegida perfil="SECRETARIA"><Cobrancas /></Protegida>} />

      <Route path="/aluno/matriculas" element={<Protegida perfil="ALUNO"><Matriculas /></Protegida>} />

      <Route path="/professor/disciplinas" element={<Protegida perfil="PROFESSOR"><MinhasDisciplinas /></Protegida>} />

      <Route path="*" element={<Navigate to={inicio} replace />} />
    </Routes>
  )
}
