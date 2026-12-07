import { Fragment, useCallback, useEffect, useLayoutEffect, useRef, useState } from 'react'
import { Link } from 'react-router-dom'
import { gsap } from 'gsap'
import { ScrollTrigger } from 'gsap/ScrollTrigger'
import { useAuth } from '../AuthContext.jsx'
import { PAGINA_INICIAL } from '../rotas.js'
import Icone from '../components/Icone.jsx'
import fundo from '../assets/fundo.jpg'
import logo from '../assets/logopuc.png'
import './inicio.css'

/*
 * Página de apresentação do sistema. Layout e animações adaptados do template
 * "Summit Teams Template" (licença MIT): moldura do topo que se fecha ao rolar,
 * passos que avançam sozinhos, abas com prévia das telas e cartões das regras.
 */

// #region dados de exemplo (apenas ilustrativos; os dados reais vêm da API)
const DISCIPLINAS = [
  { codigo: 'ES101', nome: 'Algoritmos e Estruturas de Dados', professor: 'Helena Duarte', matriculados: 41 },
  { codigo: 'ES102', nome: 'Engenharia de Requisitos', professor: 'Marcos Vieira', matriculados: 60 },
  { codigo: 'ES103', nome: 'Banco de Dados', professor: 'Helena Duarte', matriculados: 23 },
  { codigo: 'ES104', nome: 'Programação Modular', professor: 'Marcos Vieira', matriculados: 12 },
  { codigo: 'ES105', nome: 'Interação Humano-Computador', professor: 'Helena Duarte', matriculados: 2 },
  { codigo: 'ES106', nome: 'Computação em Nuvem', professor: 'Marcos Vieira', matriculados: 7 },
]

const ALUNOS_DA_TURMA = [
  { nome: 'Lucas Martins', matricula: '2026000001', tipo: 'Obrigatória' },
  { nome: 'Ana Ribeiro', matricula: '2026000002', tipo: 'Obrigatória' },
  { nome: 'Pedro Alves', matricula: '2026000003', tipo: 'Optativa' },
  { nome: 'Júlia Costa', matricula: '2026000004', tipo: 'Obrigatória' },
  { nome: 'Rafael Nunes', matricula: '2026000011', tipo: 'Obrigatória' },
  { nome: 'Camila Rocha', matricula: '2026000017', tipo: 'Optativa' },
]

const PASSOS = [
  {
    titulo: 'A secretaria gera o currículo',
    texto: 'Escolhe as disciplinas oferecidas no semestre, cada uma ligada a um curso e a um professor.',
    cartao: 'curriculo',
  },
  {
    titulo: 'Abre o período de matrículas',
    texto: 'Define a data de início e de fim. Só dentro desse período o aluno pode se matricular ou cancelar.',
    cartao: 'periodo',
  },
  {
    titulo: 'O aluno escolhe as disciplinas',
    texto: 'Até 4 obrigatórias e 2 optativas. A cada matrícula, o sistema de cobranças é avisado.',
    cartao: 'matricula',
  },
  {
    titulo: 'O encerramento define as turmas',
    texto: 'Com 3 alunos ou mais a disciplina fica ativa; com menos, é cancelada. O professor vê a lista final.',
    cartao: 'encerramento',
  },
]

const PERFIS = [
  { rotulo: 'Secretaria', visao: 'secretaria', icone: 'escudo' },
  { rotulo: 'Aluno', visao: 'aluno', icone: 'formatura' },
  { rotulo: 'Professor', visao: 'professor', icone: 'livro' },
]

const REGRAS = [
  { numero: 4, titulo: 'Obrigatórias', texto: 'Disciplinas de 1ª opção que cada aluno pode escolher no semestre.', icone: 'livro' },
  { numero: 2, titulo: 'Optativas', texto: 'Alternativas extras, para quando uma 1ª opção não se confirmar.', icone: 'lista' },
  { numero: 3, titulo: 'Alunos no mínimo', texto: 'Abaixo disso, a disciplina é cancelada no encerramento do período.', icone: 'usuarios' },
  { numero: 60, titulo: 'Vagas por disciplina', texto: 'Ao chegar a 60 alunos, a disciplina fica lotada e fecha as matrículas.', icone: 'grade', destaque: true },
]
// #endregion

const DURACAO_PASSO = 5600
const ANO = new Date().getFullYear()
const MIN_ALUNOS = 3
const MAX_ALUNOS = 60

function iniciais(nome) {
  const partes = nome.trim().split(/\s+/)
  return ((partes[0]?.[0] ?? '') + (partes.length > 1 ? partes.at(-1)[0] : '')).toUpperCase()
}

function Avatar({ nome, tamanho = 28 }) {
  const tom = [...nome].reduce((h, c) => (h * 31 + c.charCodeAt(0)) % 360, 7)
  return (
    <span className="in-avatar" aria-hidden="true"
      style={{ width: tamanho, height: tamanho, fontSize: tamanho * 0.36, background: `linear-gradient(140deg, hsl(${tom} 32% 40%), hsl(${(tom + 40) % 360} 30% 24%))` }}>
      {iniciais(nome)}
    </span>
  )
}

function useMovimentoReduzido() {
  const [reduzido, setReduzido] = useState(() => window.matchMedia?.('(prefers-reduced-motion: reduce)').matches ?? false)
  useEffect(() => {
    const mq = window.matchMedia?.('(prefers-reduced-motion: reduce)')
    if (!mq) return
    const mudar = () => setReduzido(mq.matches)
    mq.addEventListener('change', mudar)
    return () => mq.removeEventListener('change', mudar)
  }, [])
  return reduzido
}

/** Verdadeiro enquanto o elemento aparece na tela. */
function useNaTela(ref) {
  const [naTela, setNaTela] = useState(false)
  useEffect(() => {
    const el = ref.current
    if (!el || typeof IntersectionObserver !== 'function') return setNaTela(true)
    const io = new IntersectionObserver(([e]) => setNaTela(e.isIntersecting))
    io.observe(el)
    return () => io.disconnect()
  }, [ref])
  return naTela
}

/** Palavras separadas para subirem uma a uma, mascaradas. */
function Palavras({ texto }) {
  return (
    <span aria-label={texto}>
      {texto.split(/\s+/).map((p, i) => (
        <Fragment key={i}>
          {i > 0 && ' '}
          <span className="in-p" aria-hidden="true"><span>{p}</span></span>
        </Fragment>
      ))}
    </span>
  )
}

function Cabecalho({ rotulo, titulo, texto, id }) {
  return (
    <div className="in-cab">
      <div>
        <span className="in-pilula" data-revelar="">{rotulo}</span>
        <h2 id={id} className="in-h2"><Palavras texto={titulo} /></h2>
      </div>
      <p className="in-lide" data-revelar="">{texto}</p>
    </div>
  )
}

function Barra({ valor, max, alerta }) {
  return (
    <span className="in-barra" data-alerta={alerta ? '' : undefined}>
      <i style={{ width: `${Math.min(100, (valor / max) * 100)}%` }} />
    </span>
  )
}

function Selo({ status }) {
  const texto = { ABERTA: 'Aberta', LOTADA: 'Lotada', ATIVA: 'Ativa', CANCELADA: 'Cancelada' }[status]
  return <span className={`selo ${status.toLowerCase()}`}>{texto}</span>
}

/* ------------------------------------------------------------------ */
/* Como funciona                                                       */
/* ------------------------------------------------------------------ */

function CartaoPasso({ tipo, reduzido }) {
  const [marcadas, setMarcadas] = useState(['ES101', 'ES102', 'ES103', 'ES104'])
  const [escolhas, setEscolhas] = useState({ ES103: 'OBRIGATORIA' })
  const barrasRef = useRef(null)

  useEffect(() => {
    if (tipo !== 'encerramento' || reduzido || !barrasRef.current) return
    const t = gsap.fromTo(barrasRef.current.querySelectorAll('.in-barra i'), { scaleX: 0 },
      { scaleX: 1, duration: 1, ease: 'power3.out', stagger: 0.08, transformOrigin: '0 50%' })
    return () => { t.kill() }
  }, [tipo, reduzido])

  if (tipo === 'curriculo') {
    return (
      <>
        <div className="in-cartao-topo"><Icone nome="livro" tamanho={15} /> Currículo 2027/1</div>
        <ul className="in-marcar">
          {DISCIPLINAS.slice(0, 5).map((d) => {
            const on = marcadas.includes(d.codigo)
            return (
              <li key={d.codigo}>
                <button type="button" aria-pressed={on} data-on={on ? '' : undefined}
                  onClick={() => setMarcadas((m) => (on ? m.filter((c) => c !== d.codigo) : [...m, d.codigo]))}>
                  <span className="in-caixa"><Icone nome="check" tamanho={10} /></span>
                  <b>{d.codigo}</b> {d.nome}
                </button>
              </li>
            )
          })}
        </ul>
        <p className="in-dica">{marcadas.length} disciplina(s) no currículo do semestre.</p>
      </>
    )
  }

  if (tipo === 'periodo') {
    return (
      <>
        <div className="in-cartao-topo"><Icone nome="calendario" tamanho={15} /> Período de matrículas</div>
        <div className="in-datas">
          <div><span>Início</span><strong>01/12 · 08:00</strong></div>
          <Icone nome="seta" tamanho={14} />
          <div><span>Fim</span><strong>15/12 · 23:59</strong></div>
        </div>
        <div className="in-linha-tempo"><i /></div>
        <div className="in-status">
          <span><i className="in-ponto" /> Aberto · faltam 8 dias</span>
          <span className="selo aberta">2027/1</span>
        </div>
        <p className="in-dica">Fora dessas datas, matricular e cancelar ficam indisponíveis para o aluno.</p>
      </>
    )
  }

  if (tipo === 'matricula') {
    const contar = (t) => Object.values(escolhas).filter((v) => v === t).length
    const escolher = (codigo, t) => setEscolhas((e) => ({ ...e, [codigo]: t }))
    const ultima = Object.keys(escolhas).length > 1
    return (
      <>
        <div className="in-cartao-topo"><Icone nome="formatura" tamanho={15} /> Minhas matrículas</div>
        <div className="in-mini-kpis">
          <div><span>Obrigatórias</span><strong>{contar('OBRIGATORIA')} / 4</strong><Barra valor={contar('OBRIGATORIA')} max={4} /></div>
          <div><span>Optativas</span><strong>{contar('OPTATIVA')} / 2</strong><Barra valor={contar('OPTATIVA')} max={2} /></div>
        </div>
        <ul className="in-ofertas">
          {DISCIPLINAS.slice(0, 4).filter((d) => d.codigo !== 'ES102').map((d) => (
            <li key={d.codigo}>
              <span><b>{d.codigo}</b> {d.nome}</span>
              {escolhas[d.codigo] ? (
                <span className="selo ativa">{escolhas[d.codigo] === 'OBRIGATORIA' ? 'Obrigatória' : 'Optativa'}</span>
              ) : (
                <span className="in-botoes">
                  <button type="button" disabled={contar('OBRIGATORIA') >= 4} onClick={() => escolher(d.codigo, 'OBRIGATORIA')}>Obrigatória</button>
                  <button type="button" disabled={contar('OPTATIVA') >= 2} onClick={() => escolher(d.codigo, 'OPTATIVA')}>Optativa</button>
                </span>
              )}
            </li>
          ))}
        </ul>
        <p className="in-dica" data-ok={ultima ? '' : undefined}>
          {ultima ? <><Icone nome="cartao" tamanho={12} /> Sistema de cobranças notificado.</> : 'Experimente: escolha uma disciplina.'}
        </p>
      </>
    )
  }

  return (
    <>
      <div className="in-cartao-topo"><Icone nome="escudo" tamanho={15} /> Encerramento · 2027/1</div>
      <ul className="in-resultado" ref={barrasRef}>
        {[DISCIPLINAS[0], DISCIPLINAS[3], DISCIPLINAS[4]].map((d) => {
          const ativa = d.matriculados >= MIN_ALUNOS
          return (
            <li key={d.codigo}>
              <div><b>{d.codigo}</b> {d.nome}<span>{d.matriculados} aluno(s)</span></div>
              <Barra valor={d.matriculados} max={MAX_ALUNOS} alerta={!ativa} />
              <Selo status={ativa ? 'ATIVA' : 'CANCELADA'} />
            </li>
          )
        })}
      </ul>
      <p className="in-dica">Mínimo de {MIN_ALUNOS} alunos para a disciplina acontecer.</p>
    </>
  )
}

function ComoFunciona({ reduzido, aoVerPerfis }) {
  const [ativo, setAtivo] = useState(0)
  const [pausado, setPausado] = useState(false)
  const secaoRef = useRef(null)
  const cartaoRef = useRef(null)
  const midiaRef = useRef(null)
  const naTela = useNaTela(secaoRef)
  const tocando = naTela && !pausado && !reduzido

  useEffect(() => {
    if (reduzido) return
    const tl = gsap.timeline()
    if (cartaoRef.current) tl.fromTo(cartaoRef.current, { opacity: 0, y: 22, filter: 'blur(8px)' }, { opacity: 1, y: 0, filter: 'blur(0px)', duration: 0.7, ease: 'power3.out' }, 0)
    if (midiaRef.current) tl.to(midiaRef.current, { scale: 1.08 + ativo * 0.04, xPercent: -ativo * 2.2, duration: 1.6, ease: 'power2.inOut' }, 0)
    return () => { tl.kill() }
  }, [ativo, reduzido])

  return (
    <section className="in-secao" id="como-funciona" ref={secaoRef} aria-labelledby="como-funciona-t">
      <Cabecalho id="como-funciona-t" rotulo="Como funciona" titulo="Do currículo à turma em quatro passos"
        texto="O semestre segue sempre o mesmo caminho: a secretaria prepara a oferta, os alunos escolhem e o encerramento confirma quais disciplinas vão acontecer." />
      <div className="in-como">
        <div className="in-passos-col" onMouseEnter={() => setPausado(true)} onMouseLeave={() => setPausado(false)}>
          <ol className="in-passos">
            {PASSOS.map((p, i) => (
              <li key={p.titulo} data-ativo={i === ativo ? '' : undefined} data-feito={i < ativo ? '' : undefined} data-revelar="">
                <button type="button" aria-expanded={i === ativo} onClick={() => setAtivo(i)}>
                  <span className="in-check"><Icone nome="check" tamanho={12} /></span>
                  <span className="in-passo-titulo">{p.titulo}</span>
                  <span className="in-passo-num">0{i + 1}</span>
                </button>
                <div className="in-passo-corpo"><p>{p.texto}</p></div>
                <span className="in-passo-linha" aria-hidden="true">
                  {i === ativo && (
                    <i key={ativo + (tocando ? 'p' : 's')} className="in-passo-progresso"
                      style={{ animationDuration: `${DURACAO_PASSO}ms`, animationPlayState: tocando ? 'running' : 'paused' }}
                      onAnimationEnd={() => setAtivo((a) => (a + 1) % PASSOS.length)} />
                  )}
                </span>
              </li>
            ))}
          </ol>
          <button type="button" className="in-btn in-btn-claro in-btn-p" onClick={aoVerPerfis} data-revelar="">
            Ver cada perfil <Icone nome="chevron" tamanho={13} />
          </button>
        </div>
        <div className="in-como-visual" data-revelar="">
          <div className="in-como-midia" ref={midiaRef}><img src={fundo} alt="" /></div>
          <div className="in-como-sombra" />
          <div className="in-flutuante" aria-live="polite">
            <div ref={cartaoRef} key={ativo}>
              <CartaoPasso tipo={PASSOS[ativo].cartao} reduzido={reduzido} />
            </div>
          </div>
          <div className="in-pontos" aria-hidden="true">
            {PASSOS.map((p, i) => <i key={p.titulo} data-on={i === ativo ? '' : undefined} />)}
          </div>
        </div>
      </div>
    </section>
  )
}

/* ------------------------------------------------------------------ */
/* Perfis: prévia das telas                                            */
/* ------------------------------------------------------------------ */

function VisaoSecretaria() {
  const total = DISCIPLINAS.reduce((s, d) => s + d.matriculados, 0)
  return (
    <div className="in-visao">
      <div className="in-app-titulo">
        <h3>Disciplinas do período 2027/1</h3>
        <span>Acompanhe as matrículas e encerre o período quando terminar.</span>
      </div>
      <div className="in-kpis">
        <div className="in-kpi"><span>Disciplinas ofertadas</span><strong>{DISCIPLINAS.length}</strong></div>
        <div className="in-kpi"><span>Matrículas ativas</span><strong>{total}</strong></div>
        <div className="in-kpi"><span>Lotadas</span><strong>{DISCIPLINAS.filter((d) => d.matriculados >= MAX_ALUNOS).length}</strong></div>
      </div>
      <div className="in-tabela" role="table" aria-label="Disciplinas do período">
        <div className="in-tr in-th" role="row">
          <span role="columnheader">Disciplina</span><span role="columnheader">Professor</span>
          <span role="columnheader">Matriculados</span><span role="columnheader">Situação</span>
        </div>
        {DISCIPLINAS.map((d) => (
          <div key={d.codigo} className="in-tr" role="row">
            <span role="cell"><b>{d.codigo}</b> {d.nome}</span>
            <span role="cell" className="in-suave">{d.professor}</span>
            <span role="cell" className="in-cel-barra">{d.matriculados}/{MAX_ALUNOS}<Barra valor={d.matriculados} max={MAX_ALUNOS} alerta={d.matriculados < MIN_ALUNOS} /></span>
            <span role="cell"><Selo status={d.matriculados >= MAX_ALUNOS ? 'LOTADA' : 'ABERTA'} /></span>
          </div>
        ))}
      </div>
    </div>
  )
}

function VisaoAluno() {
  const [escolhas, setEscolhas] = useState({ ES101: 'OBRIGATORIA', ES103: 'OBRIGATORIA' })
  const [aviso, setAviso] = useState('')
  const contar = (t) => Object.values(escolhas).filter((v) => v === t).length
  function escolher(d, tipo) {
    setEscolhas((e) => ({ ...e, [d.codigo]: tipo }))
    setAviso(`Matrícula em ${d.nome} realizada. O sistema de cobranças foi notificado.`)
  }
  return (
    <div className="in-visao">
      <div className="in-app-titulo">
        <h3>Minhas matrículas</h3>
        <span>Semestre 2027/1 · período aberto até 15/12 às 23:59</span>
      </div>
      <div className="in-kpis in-kpis-2">
        <div className="in-kpi"><span>Obrigatórias (1ª opção)</span><strong>{contar('OBRIGATORIA')} / 4</strong><Barra valor={contar('OBRIGATORIA')} max={4} /></div>
        <div className="in-kpi"><span>Optativas (alternativas)</span><strong>{contar('OPTATIVA')} / 2</strong><Barra valor={contar('OPTATIVA')} max={2} /></div>
      </div>
      {aviso && <div className="in-aviso" key={aviso}><Icone nome="check" tamanho={13} /> {aviso}</div>}
      <div className="in-tabela" role="table" aria-label="Disciplinas oferecidas">
        <div className="in-tr in-tr-aluno in-th" role="row">
          <span role="columnheader">Disciplina</span><span role="columnheader">Vagas</span><span role="columnheader">Matricular como</span>
        </div>
        {DISCIPLINAS.map((d) => {
          const minha = escolhas[d.codigo]
          const lotada = d.matriculados >= MAX_ALUNOS
          return (
            <div key={d.codigo} className="in-tr in-tr-aluno" role="row">
              <span role="cell"><b>{d.codigo}</b> {d.nome}</span>
              <span role="cell" className="in-suave">{MAX_ALUNOS - d.matriculados - (minha ? 1 : 0)}</span>
              <span role="cell" className="in-botoes">
                {minha ? <span className="selo ativa">Matriculado · {minha === 'OBRIGATORIA' ? 'obrigatória' : 'optativa'}</span>
                  : lotada ? <Selo status="LOTADA" />
                    : (
                      <>
                        <button type="button" disabled={contar('OBRIGATORIA') >= 4} onClick={() => escolher(d, 'OBRIGATORIA')}>Obrigatória</button>
                        <button type="button" disabled={contar('OPTATIVA') >= 2} onClick={() => escolher(d, 'OPTATIVA')}>Optativa</button>
                      </>
                    )}
              </span>
            </div>
          )
        })}
      </div>
    </div>
  )
}

function VisaoProfessor() {
  const minhas = DISCIPLINAS.filter((d) => d.professor === 'Helena Duarte')
  const [selecionada, setSelecionada] = useState(minhas[0].codigo)
  const disciplina = minhas.find((d) => d.codigo === selecionada)
  const alunos = ALUNOS_DA_TURMA.slice(0, Math.min(ALUNOS_DA_TURMA.length, disciplina.matriculados))
  return (
    <div className="in-visao in-visao-prof">
      <div className="in-prof-lista">
        <div className="in-app-titulo">
          <h3>Minhas disciplinas</h3>
          <span>Professora Helena Duarte · Engenharia de Software</span>
        </div>
        <ul>
          {minhas.map((d) => (
            <li key={d.codigo}>
              <button type="button" data-on={d.codigo === selecionada ? '' : undefined} onClick={() => setSelecionada(d.codigo)}>
                <span><b>{d.codigo}</b> {d.nome}</span>
                <span className="in-suave">{d.matriculados} aluno(s) <Icone nome="chevron" tamanho={13} /></span>
              </button>
            </li>
          ))}
        </ul>
      </div>
      <aside className="in-detalhes" aria-label="Alunos matriculados">
        <div className="in-detalhes-topo"><Icone nome="usuarios" tamanho={14} /> {disciplina.codigo} · alunos matriculados</div>
        <ul key={selecionada}>
          {alunos.map((a) => (
            <li key={a.matricula}>
              <Avatar nome={a.nome} tamanho={28} />
              <div><b>{a.nome}</b><span>{a.matricula}</span></div>
              <i>{a.tipo}</i>
            </li>
          ))}
          {disciplina.matriculados > alunos.length && <li className="in-mais">+ {disciplina.matriculados - alunos.length} aluno(s)</li>}
        </ul>
      </aside>
    </div>
  )
}

function Perfis({ reduzido }) {
  const [aba, setAba] = useState(0)
  const abasRef = useRef(null)
  const barraRef = useRef(null)
  const painelRef = useRef(null)
  const primeira = useRef(true)

  const posicionar = useCallback((animar) => {
    const botao = abasRef.current?.querySelectorAll('button')[aba]
    if (!botao || !barraRef.current) return
    const alvo = { x: botao.offsetLeft, width: botao.offsetWidth }
    if (animar && !reduzido) gsap.to(barraRef.current, { ...alvo, duration: 0.55, ease: 'power3.inOut' })
    else gsap.set(barraRef.current, alvo)
  }, [aba, reduzido])

  useLayoutEffect(() => {
    posicionar(!primeira.current)
    if (!primeira.current && painelRef.current && !reduzido) {
      gsap.fromTo(painelRef.current, { opacity: 0, y: 16, clipPath: 'inset(0% 0% 14% 0%)' },
        { opacity: 1, y: 0, clipPath: 'inset(0% 0% 0% 0%)', duration: 0.6, ease: 'power3.out', clearProps: 'clipPath' })
    }
    primeira.current = false
  }, [aba, posicionar, reduzido])

  useEffect(() => {
    const ajustar = () => posicionar(false)
    window.addEventListener('resize', ajustar)
    return () => window.removeEventListener('resize', ajustar)
  }, [posicionar])

  function teclado(e) {
    if (e.key !== 'ArrowRight' && e.key !== 'ArrowLeft') return
    e.preventDefault()
    const n = (aba + (e.key === 'ArrowRight' ? 1 : PERFIS.length - 1)) % PERFIS.length
    setAba(n)
    abasRef.current?.querySelectorAll('button')[n]?.focus()
  }

  const visao = PERFIS[aba].visao
  return (
    <section className="in-secao" id="perfis" aria-labelledby="perfis-t">
      <Cabecalho id="perfis-t" rotulo="Perfis" titulo="Cada perfil vê só o que precisa"
        texto="Depois do login, o sistema mostra apenas as telas do seu perfil. Clique nas prévias abaixo: elas funcionam como o sistema real." />
      <div className="in-abas" ref={abasRef} role="tablist" aria-label="Perfis" onKeyDown={teclado} data-revelar="">
        <span className="in-abas-barra" ref={barraRef} aria-hidden="true" />
        {PERFIS.map((p, i) => (
          <button key={p.visao} type="button" role="tab" id={`aba-${p.visao}`} aria-selected={aba === i} aria-controls="painel-perfil"
            tabIndex={aba === i ? 0 : -1} data-on={aba === i ? '' : undefined} onClick={() => setAba(i)}>
            <span>0{i + 1}</span> {p.rotulo}
          </button>
        ))}
      </div>
      <div className="in-palco">
        <div className="in-palco-midia"><img src={fundo} alt="" /></div>
        <div className="in-app-moldura">
          <div className="in-app">
            <nav className="in-trilho" aria-label="Perfis">
              <img src={logo} alt="" className="in-trilho-logo" />
              {PERFIS.map((p, i) => (
                <button key={p.visao} type="button" aria-label={p.rotulo} title={p.rotulo}
                  data-on={aba === i ? '' : undefined} onClick={() => setAba(i)}>
                  <Icone nome={p.icone} tamanho={16} />
                </button>
              ))}
            </nav>
            <div className="in-painel" id="painel-perfil" role="tabpanel" aria-labelledby={`aba-${visao}`} ref={painelRef}>
              {visao === 'secretaria' && <VisaoSecretaria />}
              {visao === 'aluno' && <VisaoAluno />}
              {visao === 'professor' && <VisaoProfessor />}
            </div>
          </div>
        </div>
      </div>
    </section>
  )
}

/* ------------------------------------------------------------------ */
/* Regras                                                              */
/* ------------------------------------------------------------------ */

function Regras() {
  const destacar = (e) => {
    const r = e.currentTarget.getBoundingClientRect()
    e.currentTarget.style.setProperty('--mx', `${e.clientX - r.left}px`)
    e.currentTarget.style.setProperty('--my', `${e.clientY - r.top}px`)
  }
  return (
    <section className="in-secao" id="regras" aria-labelledby="regras-t">
      <Cabecalho id="regras-t" rotulo="Regras do semestre" titulo="Quatro números que o sistema garante"
        texto="As regras de matrícula são verificadas no servidor a cada operação, então ninguém passa do limite, nem mesmo com duas abas abertas." />
      <div className="in-regras">
        {REGRAS.map((r) => (
          <article key={r.titulo} className="in-regra" data-destaque={r.destaque ? '' : undefined} onMouseMove={destacar} data-regra="">
            <span className="in-regra-icone"><Icone nome={r.icone} tamanho={26} /></span>
            <strong className="in-numero" data-alvo={r.numero}>{r.numero}</strong>
            <h3>{r.titulo}</h3>
            <p>{r.texto}</p>
          </article>
        ))}
      </div>
    </section>
  )
}

/* ------------------------------------------------------------------ */
/* Página                                                              */
/* ------------------------------------------------------------------ */

export default function Inicio() {
  const { usuario } = useAuth()
  const reduzido = useMovimentoReduzido()
  const [menu, setMenu] = useState(false)
  const [atual, setAtual] = useState('')
  const raizRef = useRef(null)
  const navRef = useRef(null)
  const destino = usuario ? PAGINA_INICIAL[usuario.perfil] : '/login'
  const textoEntrar = usuario ? 'Ir para o sistema' : 'Entrar'

  useLayoutEffect(() => {
    const raiz = raizRef.current
    if (!raiz) return
    gsap.registerPlugin(ScrollTrigger)
    const q = gsap.utils.selector(raiz)
    let removerPonteiro = () => {}

    const ctx = gsap.context(() => {
      // a barra de navegação vira uma pílula de vidro quando a página rola
      ScrollTrigger.create({
        trigger: raiz, start: 'top+=80 top', end: 'bottom top',
        onToggle: (self) => navRef.current?.toggleAttribute('data-rolou', self.isActive),
      })
      // seção atual marcada no menu
      ;['como-funciona', 'perfis', 'regras'].forEach((id) => {
        const el = raiz.querySelector(`#${id}`)
        if (el) ScrollTrigger.create({ trigger: el, start: 'top 45%', end: 'bottom 45%', onToggle: (self) => self.isActive && setAtual(id), onLeaveBack: () => id === 'como-funciona' && setAtual('') })
      })

      if (reduzido) return

      // abertura: a foto assenta e as palavras sobem
      gsap.timeline({ defaults: { ease: 'power3.out' } })
        .fromTo(q('.in-topo-midia'), { scale: 1.22 }, { scale: 1.06, duration: 2.4, ease: 'power2.out' }, 0)
        .fromTo(q('.in-nav-interna'), { y: -24, opacity: 0 }, { y: 0, opacity: 1, duration: 0.9 }, 0.3)
        .fromTo(q('.in-sobretitulo'), { y: 16, opacity: 0, filter: 'blur(6px)' }, { y: 0, opacity: 1, filter: 'blur(0px)', duration: 0.9 }, 0.45)
        .fromTo(q('.in-titulo .in-p > span'), { yPercent: 110, rotate: 4 }, { yPercent: 0, rotate: 0, duration: 1.1, stagger: 0.07 }, 0.55)
        .fromTo(q('.in-topo-texto, .in-topo-cta'), { y: 18, opacity: 0 }, { y: 0, opacity: 1, duration: 0.9, stagger: 0.1 }, 1)
        .fromTo(q('.in-rolar'), { opacity: 0 }, { opacity: 1, duration: 0.8 }, 1.5)

      // ao rolar: a moldura se fecha, a foto desce e o texto sai
      const topo = q('.in-topo')[0]
      gsap.timeline({ scrollTrigger: { trigger: topo, start: 'top top', end: 'bottom top', scrub: 0.6 } })
        .fromTo(q('.in-topo-moldura'), { clipPath: 'inset(0px 0px 0px 0px round 28px)' }, { clipPath: 'inset(70px 48px 0px 48px round 44px)', ease: 'none' }, 0)
        .to(q('.in-topo-midia'), { yPercent: 16, scale: 1.16, ease: 'none' }, 0)
        .to(q('.in-topo-copia'), { yPercent: -36, opacity: 0, ease: 'none' }, 0)

      // a foto acompanha o ponteiro
      if (window.matchMedia?.('(hover: hover)').matches) {
        const mx = gsap.quickTo(q('.in-topo-midia')[0], 'x', { duration: 1.4, ease: 'power3' })
        const my = gsap.quickTo(q('.in-topo-midia')[0], 'y', { duration: 1.4, ease: 'power3' })
        const mover = (e) => {
          const r = topo.getBoundingClientRect()
          mx(((e.clientX - r.left) / r.width - 0.5) * -26)
          my(((e.clientY - r.top) / r.height - 0.5) * -16)
        }
        topo.addEventListener('pointermove', mover)
        removerPonteiro = () => topo.removeEventListener('pointermove', mover)
      }

      // títulos das seções sobem palavra por palavra
      q('.in-h2').forEach((h) => {
        gsap.fromTo(h.querySelectorAll('.in-p > span'), { yPercent: 105 },
          { yPercent: 0, duration: 1, ease: 'power3.out', stagger: 0.05, scrollTrigger: { trigger: h, start: 'top 88%', once: true } })
      })
      const revelar = q('[data-revelar]')
      gsap.set(revelar, { opacity: 0, y: 30 })
      ScrollTrigger.batch(revelar, {
        start: 'top 90%', once: true,
        onEnter: (els) => gsap.to(els, { opacity: 1, y: 0, duration: 1, ease: 'power3.out', stagger: 0.08, overwrite: true }),
      })

      // a prévia do sistema se levanta e fica plana ao chegar
      gsap.fromTo(q('.in-app-moldura'), { rotateX: 24, scale: 0.86, y: 80, opacity: 0.75 },
        { rotateX: 0, scale: 1, y: 0, opacity: 1, ease: 'none', scrollTrigger: { trigger: q('.in-palco')[0], start: 'top 95%', end: 'top 40%', scrub: 0.6 } })
      gsap.fromTo(q('.in-palco-midia'), { scale: 1.25 }, { scale: 1, ease: 'none', scrollTrigger: { trigger: q('.in-palco')[0], start: 'top bottom', end: 'bottom top', scrub: true } })

      // cartões das regras entram em sequência e os números contam
      const regras = q('.in-regras')[0]
      gsap.timeline({ scrollTrigger: { trigger: regras, start: 'top 82%', once: true } })
        .fromTo(q('[data-regra]'), { y: 70, opacity: 0, rotate: (i) => (i % 2 ? 3 : -3) }, { y: 0, opacity: 1, rotate: 0, duration: 1, ease: 'power3.out', stagger: 0.1 })
      q('.in-numero').forEach((el) => {
        const alvo = Number(el.dataset.alvo)
        const o = { v: 0 }
        el.textContent = '0'
        gsap.to(o, { v: alvo, duration: 1.4, ease: 'power3.out', delay: 0.3, scrollTrigger: { trigger: regras, start: 'top 82%', once: true }, onUpdate: () => { el.textContent = String(Math.round(o.v)) } })
      })

      // o convite final se abre como uma janela
      const convite = q('.in-convite-cartao')[0]
      gsap.timeline({ scrollTrigger: { trigger: convite, start: 'top bottom', end: 'center 55%', scrub: 0.6 } })
        .fromTo(convite, { clipPath: 'inset(10% 16% 10% 16% round 48px)' }, { clipPath: 'inset(0% 0% 0% 0% round 28px)', ease: 'none' }, 0)
        .fromTo(q('.in-convite-midia'), { scale: 1.3 }, { scale: 1, ease: 'none' }, 0)

      // o nome do rodapé sobe e se espalha
      const rodape = q('.in-rodape')[0]
      gsap.fromTo(q('.in-marca-texto'), { attr: { y: 560 } }, { attr: { y: 330 }, ease: 'none', scrollTrigger: { trigger: rodape, start: 'top bottom', end: 'bottom bottom', scrub: 0.6 } })
      gsap.fromTo(q('.in-marca-texto'), { attr: { textLength: 1180 } }, { attr: { textLength: 1560 }, ease: 'none', scrollTrigger: { trigger: rodape, start: 'top 80%', end: 'bottom bottom', scrub: 0.6 } })
    }, raiz)

    let quadro = 0
    const ro = new ResizeObserver(() => {
      cancelAnimationFrame(quadro)
      quadro = requestAnimationFrame(() => ScrollTrigger.refresh())
    })
    ro.observe(raiz)
    return () => {
      ro.disconnect()
      cancelAnimationFrame(quadro)
      removerPonteiro()
      ctx.revert()
    }
  }, [reduzido])

  function ir(id) {
    setMenu(false)
    const el = id ? document.getElementById(id) : raizRef.current
    if (!el) return
    window.scrollTo({ top: el.getBoundingClientRect().top + window.scrollY - (id ? 8 : 0), behavior: reduzido ? 'auto' : 'smooth' })
  }

  const links = [['como-funciona', 'Como funciona'], ['perfis', 'Perfis'], ['regras', 'Regras']]

  return (
    <div ref={raizRef} className="in-raiz" data-movimento={reduzido ? 'reduzido' : 'completo'}>
      <div className="in-nav-apoio">
        <div className="in-nav" ref={navRef}>
          <div className="in-nav-interna">
            <a href="#" className="in-logo" onClick={(e) => { e.preventDefault(); ir('') }} aria-label="Sistema de Matrículas, voltar ao topo">
              <img src={logo} alt="" />
              <span>Sistema de Matrículas</span>
            </a>
            <nav className="in-links" aria-label="Seções">
              {links.map(([id, texto]) => (
                <a key={id} href={`#${id}`} aria-current={atual === id ? 'true' : undefined} onClick={(e) => { e.preventDefault(); ir(id) }}>{texto}</a>
              ))}
            </nav>
            <div className="in-nav-acoes">
              <Link to={destino} className="in-btn in-btn-claro in-btn-p">{textoEntrar}</Link>
              <button type="button" className="in-icone-btn in-hamburguer" aria-label={menu ? 'Fechar menu' : 'Abrir menu'} aria-expanded={menu} onClick={() => setMenu(!menu)}>
                <Icone nome={menu ? 'fechar' : 'menu'} tamanho={16} />
              </button>
            </div>
          </div>
          {menu && (
            <div className="in-folha">
              {links.map(([id, texto]) => (
                <a key={id} href={`#${id}`} onClick={(e) => { e.preventDefault(); ir(id) }}>{texto} <Icone nome="seta" tamanho={14} /></a>
              ))}
            </div>
          )}
        </div>
      </div>

      <main>
        <section className="in-topo" aria-labelledby="in-titulo">
          <div className="in-topo-moldura">
            <div className="in-topo-midia"><img src={fundo} alt="Campus da PUC Minas" /></div>
            <div className="in-topo-brilho" aria-hidden="true" />
            <div className="in-topo-fade" aria-hidden="true" />
            <div className="in-topo-copia">
              <span className="in-sobretitulo">
                PUC Minas
                <span className="in-sobretitulo-tag"><Icone nome="formatura" tamanho={13} /> Engenharia de Software</span>
              </span>
              <h1 id="in-titulo" className="in-titulo">
                <span className="in-linha"><Palavras texto="Matrículas do semestre," /></span>{' '}
                <span className="in-linha"><Palavras texto="do currículo à sala de aula." /></span>
              </h1>
              <p className="in-topo-texto">
                A secretaria monta o currículo e abre o período, os alunos escolhem suas disciplinas e os professores
                acompanham as turmas, tudo em um só lugar.
              </p>
              <Link to={destino} className="in-btn in-btn-claro in-topo-cta">
                {usuario ? 'Ir para o sistema' : 'Acessar o sistema'}
                <span className="in-btn-seta"><Icone nome="seta" tamanho={14} /></span>
              </Link>
            </div>
            <button type="button" className="in-rolar" onClick={() => ir('como-funciona')} aria-label="Ir para Como funciona"><span /></button>
          </div>
        </section>

        <ComoFunciona reduzido={reduzido} aoVerPerfis={() => ir('perfis')} />
        <Perfis reduzido={reduzido} />
        <Regras />

        <section className="in-secao in-convite" aria-labelledby="convite-t">
          <div className="in-convite-cartao">
            <div className="in-convite-midia"><img src={fundo} alt="" /></div>
            <div className="in-convite-sombra" aria-hidden="true" />
            <div className="in-convite-copia">
              <img src={logo} alt="" className="in-convite-logo" />
              <h2 id="convite-t">Pronto para montar o seu semestre?</h2>
              <p>Entre com o usuário e a senha fornecidos pela secretaria acadêmica.</p>
              <div className="in-convite-botoes">
                <Link to={destino} className="in-btn in-btn-claro">{textoEntrar} <Icone nome="seta" tamanho={14} /></Link>
                {!usuario && <Link to="/recuperar-senha" className="in-btn in-btn-fantasma">Esqueci minha senha</Link>}
              </div>
            </div>
          </div>
        </section>
      </main>

      <footer className="in-rodape">
        <div className="in-rodape-midia" aria-hidden="true"><img src={fundo} alt="" /></div>
        <div className="in-rodape-sombra" aria-hidden="true" />
        <div className="in-rodape-topo">
          <div className="in-rodape-marca">
            <strong>Sistema de Matrículas</strong>
            <p>Laboratório 03 de Desenvolvimento de Software · Engenharia de Software · PUC Minas.</p>
            <div className="in-social">
              <a href="https://github.com/Cesarlac/lab03-sistema-matriculas" aria-label="Repositório no GitHub" title="Repositório no GitHub"><Icone nome="github" tamanho={17} /></a>
            </div>
          </div>
          <div className="in-rodape-colunas">
            <div>
              <h3>Sistema</h3>
              <ul>
                <li><Link to={destino}>{textoEntrar}</Link></li>
                <li><Link to="/recuperar-senha">Recuperar senha</Link></li>
              </ul>
            </div>
            <div>
              <h3>Nesta página</h3>
              <ul>
                {links.map(([id, texto]) => (
                  <li key={id}><a href={`#${id}`} onClick={(e) => { e.preventDefault(); ir(id) }}>{texto}</a></li>
                ))}
              </ul>
            </div>
          </div>
        </div>
        <svg className="in-marca" viewBox="0 0 1600 380" role="img" aria-label="Matrículas">
          <defs>
            <linearGradient id="in-marca-grad" x1="0" y1="0" x2="0" y2="1">
              <stop offset="0" stopColor="#fff" stopOpacity="0.95" />
              <stop offset="1" stopColor="#fff" stopOpacity="0.5" />
            </linearGradient>
          </defs>
          <text className="in-marca-texto" x="800" y="330" textAnchor="middle" textLength="1560" lengthAdjust="spacingAndGlyphs" fill="url(#in-marca-grad)">Matrículas</text>
        </svg>
        <div className="in-rodape-base">
          <span>© {ANO} PUC Minas · Sistema de Matrículas</span>
          <button type="button" className="in-voltar" onClick={() => ir('')}>Voltar ao topo <Icone nome="cima" tamanho={13} /></button>
        </div>
      </footer>
    </div>
  )
}
