import { Navigate, Route, Routes } from 'react-router-dom'
import { useAuth } from './AuthContext.jsx'
import Layout from './components/Layout.jsx'
import Login from './pages/Login.jsx'
import RecuperarSenha from './pages/RecuperarSenha.jsx'
import { Alunos, Cursos, Disciplinas, Professores } from './pages/secretaria/Cadastros.jsx'
import Curriculos from './pages/secretaria/Curriculos.jsx'
import Periodos from './pages/secretaria/Periodos.jsx'
import Matriculas from './pages/aluno/Matriculas.jsx'
import MinhasDisciplinas from './pages/professor/MinhasDisciplinas.jsx'

export const PAGINA_INICIAL = {
  SECRETARIA: '/secretaria/periodos',
  ALUNO: '/aluno/matriculas',
  PROFESSOR: '/professor/disciplinas',
}

function Protegida({ perfil, children }) {
  const { usuario } = useAuth()
  if (!usuario) return <Navigate to="/login" replace />
  if (usuario.perfil !== perfil) return <Navigate to={PAGINA_INICIAL[usuario.perfil]} replace />
  return <Layout>{children}</Layout>
}

export default function App() {
  const { usuario } = useAuth()
  const inicio = usuario ? PAGINA_INICIAL[usuario.perfil] : '/login'

  return (
    <Routes>
      <Route path="/login" element={usuario ? <Navigate to={inicio} replace /> : <Login />} />
      <Route path="/recuperar-senha" element={usuario ? <Navigate to={inicio} replace /> : <RecuperarSenha />} />

      <Route path="/secretaria/periodos" element={<Protegida perfil="SECRETARIA"><Periodos /></Protegida>} />
      <Route path="/secretaria/curriculos" element={<Protegida perfil="SECRETARIA"><Curriculos /></Protegida>} />
      <Route path="/secretaria/disciplinas" element={<Protegida perfil="SECRETARIA"><Disciplinas /></Protegida>} />
      <Route path="/secretaria/cursos" element={<Protegida perfil="SECRETARIA"><Cursos /></Protegida>} />
      <Route path="/secretaria/professores" element={<Protegida perfil="SECRETARIA"><Professores /></Protegida>} />
      <Route path="/secretaria/alunos" element={<Protegida perfil="SECRETARIA"><Alunos /></Protegida>} />

      <Route path="/aluno/matriculas" element={<Protegida perfil="ALUNO"><Matriculas /></Protegida>} />

      <Route path="/professor/disciplinas" element={<Protegida perfil="PROFESSOR"><MinhasDisciplinas /></Protegida>} />

      <Route path="*" element={<Navigate to={inicio} replace />} />
    </Routes>
  )
}
