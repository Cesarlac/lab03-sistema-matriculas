import logo from '../assets/logopuc.png'

/** Moldura das telas de acesso: foto do campus ao fundo e cartão translúcido com o brasão da PUC Minas. */
export default function TelaAcesso({ titulo, subtitulo, children }) {
  return (
    <div className="tela-acesso">
      <div className="cartao-vidro">
        <img className="logo-puc" src={logo} alt="PUC Minas" />
        {titulo && <h1>{titulo}</h1>}
        {subtitulo && <p className="subtitulo-vidro">{subtitulo}</p>}
        {children}
      </div>
    </div>
  )
}
