import { Link } from 'react-router-dom'
import logo from '../assets/logopuc.png'
import Icone from './Icone.jsx'

/** Moldura das telas de acesso: foto do campus ao fundo e cartão de vidro com o brasão da PUC Minas. */
export default function TelaAcesso({ titulo, subtitulo, children }) {
  return (
    <div className="tela-acesso">
      <Link to="/" className="voltar-inicio"><Icone nome="seta" tamanho={14} /> Página inicial</Link>
      <div className="cartao-vidro">
        <img className="logo-puc" src={logo} alt="PUC Minas" />
        {titulo && <h1>{titulo}</h1>}
        {subtitulo && <p className="subtitulo-vidro">{subtitulo}</p>}
        {children}
      </div>
    </div>
  )
}
