import { api } from '../../api.js'
import Cadastro from '../../components/Cadastro.jsx'
import StatusDisciplina from '../../components/StatusDisciplina.jsx'

export function Cursos() {
  return (
    <Cadastro
      titulo="Cursos"
      recurso="cursos"
      campos={[
        { nome: 'nome', rotulo: 'Nome', obrigatorio: true },
        { nome: 'creditos', rotulo: 'Créditos', tipo: 'number', obrigatorio: true },
      ]}
      colunas={[
        { rotulo: 'Nome', valor: (c) => c.nome },
        { rotulo: 'Créditos', valor: (c) => c.creditos },
      ]}
      paraFormulario={(c) => ({ nome: c.nome, creditos: c.creditos })}
    />
  )
}

export function Disciplinas() {
  return (
    <Cadastro
      titulo="Disciplinas"
      recurso="disciplinas"
      campos={[
        { nome: 'codigo', rotulo: 'Código', obrigatorio: true },
        { nome: 'nome', rotulo: 'Nome', obrigatorio: true },
        { nome: 'creditos', rotulo: 'Créditos', tipo: 'number', obrigatorio: true },
        {
          nome: 'cursoId', rotulo: 'Curso', tipo: 'select', obrigatorio: true,
          opcoes: async () => (await api('/secretaria/cursos')).map((c) => ({ valor: c.id, texto: c.nome })),
        },
        {
          nome: 'professorId', rotulo: 'Professor', tipo: 'select',
          opcoes: async () => (await api('/secretaria/professores')).map((p) => ({ valor: p.id, texto: p.nome })),
        },
      ]}
      colunas={[
        { rotulo: 'Código', valor: (d) => d.codigo },
        { rotulo: 'Nome', valor: (d) => d.nome },
        { rotulo: 'Créditos', valor: (d) => d.creditos },
        { rotulo: 'Curso', valor: (d) => d.curso ?? '—' },
        { rotulo: 'Professor', valor: (d) => d.professor ?? '—' },
        { rotulo: 'Situação', valor: (d) => <StatusDisciplina status={d.status} /> },
      ]}
      paraFormulario={(d) => ({
        codigo: d.codigo, nome: d.nome, creditos: d.creditos,
        cursoId: d.cursoId ?? '', professorId: d.professorId ?? '',
      })}
    />
  )
}

export function Professores() {
  return (
    <Cadastro
      titulo="Professores"
      recurso="professores"
      campos={[
        { nome: 'nome', rotulo: 'Nome', obrigatorio: true },
        { nome: 'departamento', rotulo: 'Departamento' },
        { nome: 'login', rotulo: 'Usuário (login)', obrigatorio: true },
        { nome: 'senha', rotulo: 'Senha', tipo: 'password', obrigatorio: true },
      ]}
      colunas={[
        { rotulo: 'Nome', valor: (p) => p.nome },
        { rotulo: 'Departamento', valor: (p) => p.departamento || '—' },
        { rotulo: 'Usuário', valor: (p) => p.login },
      ]}
      paraFormulario={(p) => ({ nome: p.nome, departamento: p.departamento ?? '', login: p.login, senha: '' })}
    />
  )
}

export function Alunos() {
  return (
    <Cadastro
      titulo="Alunos"
      recurso="alunos"
      campos={[
        { nome: 'nome', rotulo: 'Nome', obrigatorio: true },
        { nome: 'matricula', rotulo: 'Nº de matrícula', obrigatorio: true },
        { nome: 'login', rotulo: 'Usuário (login)', obrigatorio: true },
        { nome: 'senha', rotulo: 'Senha', tipo: 'password', obrigatorio: true },
      ]}
      colunas={[
        { rotulo: 'Nome', valor: (a) => a.nome },
        { rotulo: 'Nº de matrícula', valor: (a) => a.matricula },
        { rotulo: 'Usuário', valor: (a) => a.login },
      ]}
      paraFormulario={(a) => ({ nome: a.nome, matricula: a.matricula, login: a.login, senha: '' })}
    />
  )
}
