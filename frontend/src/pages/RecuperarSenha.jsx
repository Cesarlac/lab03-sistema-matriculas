import { Link } from 'react-router-dom'
import TelaAcesso from '../components/TelaAcesso.jsx'

/**
 * As contas são criadas e mantidas pela secretaria (requisito do sistema),
 * por isso a redefinição de senha também é feita por ela.
 */
export default function RecuperarSenha() {
  return (
    <TelaAcesso titulo="Recuperar senha">
      <div className="texto-vidro">
        <p>
          As contas de alunos e professores são criadas pela <strong>secretaria acadêmica</strong>, que também é
          responsável por redefinir senhas.
        </p>
        <p>
          Procure a secretaria e informe seu <strong>nome</strong> e seu <strong>usuário</strong> (ou nº de matrícula).
          Você receberá uma nova senha para acessar o sistema.
        </p>
      </div>
      <p className="links-vidro">
        Lembrou a senha? <Link to="/login">Voltar ao login</Link>
      </p>
    </TelaAcesso>
  )
}
