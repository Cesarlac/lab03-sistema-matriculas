# 🏷️ Sistema de Matrículas 👨‍💻

> [!NOTE]
> Sistema web para informatizar as matrículas de uma universidade: alunos se matriculam em disciplinas, professores consultam os alunos matriculados e a secretaria gerencia currículos, disciplinas, professores e alunos.  
> Laboratório 03 – Desenvolvimento e Integração de Aplicações Web (DIAW) – Engenharia de Software – PUC Minas.

---

## 🚧 Status do Projeto

![Status](https://img.shields.io/badge/Status-Protótipo_concluído-2ea44f?style=for-the-badge) ![Java](https://img.shields.io/badge/Java-25-007ec6?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.10-007ec6?style=for-the-badge&logo=springboot&logoColor=white) ![React](https://img.shields.io/badge/React-19-007ec6?style=for-the-badge&logo=react&logoColor=white) ![Vite](https://img.shields.io/badge/Vite-8-007ec6?style=for-the-badge&logo=vite&logoColor=white) ![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-007ec6?style=for-the-badge&logo=mongodb&logoColor=white) ![GitHub last commit](https://img.shields.io/github/last-commit/Cesarlac/lab03-sistema-matriculas?style=for-the-badge&logo=github)

---

## 📚 Índice
- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Modelo de Análise](#-modelo-de-análise)
  - [Diagrama de Casos de Uso](#diagrama-de-casos-de-uso)
- [Histórias de Usuário](#-histórias-de-usuário)
- [Projeto Estrutural](#-projeto-estrutural)
  - [Diagrama de Classes](#diagrama-de-classes)
  - [Projeto Spring Boot](#projeto-spring-boot)
  - [Rotas da API](#rotas-da-api)
  - [Regras do enunciado no código](#regras-do-enunciado-no-código)
- [Autenticação](#-autenticação)
  - [Interface](#interface)
  - [Usuários de exemplo](#usuários-de-exemplo)
  - [Dados de exemplo](#dados-de-exemplo)
- [Como executar](#️-como-executar)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
  - [Modelo de dados no MongoDB](#modelo-de-dados-no-mongodb)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Testes](#-testes)
- [Documentações utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Agradecimentos](#-agradecimentos)

---

## 📝 Sobre o Projeto
Projeto acadêmico desenvolvido no **Laboratório 03** da disciplina **Desenvolvimento e Integração de Aplicações Web (DIAW)**, do curso de Engenharia de Software da PUC Minas.

O sistema informatiza o processo de matrículas de uma universidade:

- A **secretaria** gera o currículo de cada semestre e mantém as informações de disciplinas, professores e alunos.
- Os **alunos** podem se matricular em até 4 disciplinas obrigatórias e 2 optativas, ou cancelar matrículas, durante o período de matrículas.
- Uma disciplina só fica ativa se tiver pelo menos 3 alunos matriculados, com limite de 60 alunos.
- Após a matrícula, o **sistema de cobranças** é notificado para cobrar o aluno pelas disciplinas do semestre.
- Os **professores** consultam os alunos matriculados em cada disciplina.
- Todos os usuários acessam o sistema com **login e senha**.

**Stack:** Java (JDK 25), Spring Boot 4.0.x, Maven, React + Vite e MongoDB Atlas.

---

## ✨ Funcionalidades Principais

- 🔐 **Login obrigatório** para alunos, professores e secretaria (senha com BCrypt e token JWT), com telas e permissões por perfil.
- 🏫 **Secretaria:** cadastro de cursos, disciplinas, professores e alunos; geração do currículo do semestre; abertura e encerramento do período de matrículas.
- 📝 **Aluno:** matrícula em até **4 disciplinas obrigatórias** (1ª opção) e **2 optativas**, cancelamento durante o período e histórico por semestre.
- 🚫 **Limite de 60 alunos:** ao atingir 60 matriculados, a disciplina fica **lotada** e as matrículas são encerradas.
- ✅ **Encerramento do período:** disciplinas com **pelo menos 3 alunos** ficam **ativas**; as demais são **canceladas**.
- 💳 **Sistema de cobranças:** notificado a cada matrícula ou cancelamento com as disciplinas e os créditos que o aluno deve pagar no semestre. Quando uma disciplina é cancelada no encerramento do período, os alunos dela recebem um **estorno**. As notificações ficam gravadas e a secretaria as consulta na tela **Cobranças** (integração simulada).
- 👨‍🏫 **Professor:** consulta dos alunos matriculados em cada uma das suas disciplinas, por semestre.
- 🧪 **Dados de exemplo:** na primeira execução o sistema já cria cursos, disciplinas, o currículo 2027/1 com período aberto e algumas matrículas, para demonstrar sem precisar cadastrar tudo.

---

## 🧩 Modelo de Análise

### Diagrama de Casos de Uso

<p align="center">
  <img src="docs/casos-de-uso/casos-de-uso-v1.png" alt="Diagrama de Casos de Uso - Sistema de Matrículas" width="900px"/>
</p>

> [!NOTE]
> Código-fonte do diagrama (PlantUML): [`docs/casos-de-uso/casos-de-uso-v1.puml`](docs/casos-de-uso/casos-de-uso-v1.puml). Cada nova versão do diagrama é salva com um número novo (v1, v2, ...) para manter o histórico.

**Atores:**

| Ator | Descrição |
|------|-----------|
| **Usuário** | Generalização de todos os usuários que acessam o sistema com login e senha. |
| **Aluno** | Matricula-se em disciplinas e cancela matrículas durante o período de matrículas. |
| **Professor** | Consulta os alunos matriculados em cada uma das suas disciplinas. |
| **Secretaria** | Mantém cursos, disciplinas, professores e alunos, gera o currículo do semestre e controla o período de matrículas. |
| **Sistema de Cobranças** | Sistema externo notificado após a matrícula do aluno, para que ele seja cobrado pelas disciplinas do semestre. |

**Casos de uso:**

| ID | Caso de Uso | Ator(es) |
|----|-------------|----------|
| UC01 | Realizar Login | Usuário (Aluno, Professor, Secretaria) |
| UC02 | Matricular-se em Disciplina | Aluno |
| UC03 | Cancelar Matrícula | Aluno |
| UC04 | Consultar Minhas Matrículas | Aluno |
| UC05 | Notificar Sistema de Cobranças | Sistema de Cobranças |
| UC06 | Consultar Alunos Matriculados por Disciplina | Professor |
| UC07 | Manter Cursos | Secretaria |
| UC08 | Manter Disciplinas | Secretaria |
| UC09 | Manter Professores | Secretaria |
| UC10 | Manter Alunos | Secretaria |
| UC11 | Gerar Currículo do Semestre | Secretaria |
| UC12 | Gerenciar Período de Matrículas | Secretaria |
| UC13 | Encerrar Período de Matrículas | Secretaria |
| UC14 | Ativar ou Cancelar Disciplinas | Secretaria |

---

## 📋 Histórias de Usuário

### HU01 – Realizar login
**Como** usuário do sistema (aluno, professor ou secretaria), **quero** entrar com meu usuário e senha **para** acessar as funcionalidades do meu perfil.

**Critérios de aceitação:**
- O sistema só permite acesso com usuário e senha válidos.
- Com credenciais inválidas, o sistema mostra uma mensagem de erro e não libera o acesso.
- Após o login, o usuário vê apenas as funcionalidades do seu perfil (aluno, professor ou secretaria).

### HU02 – Matricular-se em disciplinas
**Como** aluno, **quero** me matricular nas disciplinas do semestre **para** cursá-las no semestre seguinte.

**Critérios de aceitação:**
- A matrícula só é permitida durante um período de matrículas aberto.
- O aluno pode escolher no máximo 4 disciplinas como 1ª opção (obrigatórias) e 2 alternativas (optativas).
- Disciplinas que já atingiram 60 alunos matriculados não aceitam novas matrículas.
- Após a matrícula, o sistema de cobranças é notificado (HU04).

### HU03 – Cancelar matrícula
**Como** aluno, **quero** cancelar uma matrícula feita anteriormente **para** ajustar minhas disciplinas do semestre.

**Critérios de aceitação:**
- O cancelamento só é permitido durante o período de matrículas.
- Ao cancelar, a vaga volta a ficar disponível na disciplina.

### HU04 – Notificar o sistema de cobranças
**Como** universidade, **quero** que o sistema de cobranças seja notificado quando um aluno se matricula **para** que ele seja cobrado pelas disciplinas daquele semestre.

**Critérios de aceitação:**
- A notificação contém o aluno, o semestre e as disciplinas matriculadas.
- Cancelamentos feitos durante o período de matrículas também atualizam a cobrança.

### HU05 – Consultar minhas matrículas
**Como** aluno, **quero** ver as disciplinas em que estou matriculado **para** conferir minhas escolhas do semestre.

**Critérios de aceitação:**
- A lista mostra cada disciplina, indicando se é obrigatória ou optativa.
- Após o fim do período, a lista mostra se a disciplina ficou ativa ou foi cancelada.

### HU06 – Consultar alunos matriculados
**Como** professor, **quero** ver os alunos matriculados em cada disciplina que leciono **para** me organizar para as aulas.

**Critérios de aceitação:**
- O professor só vê as disciplinas sob sua responsabilidade.
- A lista mostra os alunos matriculados em cada disciplina.

### HU07 – Manter cursos
**Como** secretaria, **quero** cadastrar, editar, consultar e remover cursos **para** manter a oferta da universidade atualizada.

**Critérios de aceitação:**
- Cada curso tem nome e número de créditos.
- Um curso é composto por várias disciplinas.

### HU08 – Manter disciplinas
**Como** secretaria, **quero** cadastrar, editar, consultar e remover disciplinas **para** que elas possam ser oferecidas nos currículos.

**Critérios de aceitação:**
- Cada disciplina pertence a um curso e pode ter um professor responsável.
- O limite de 60 alunos por disciplina é respeitado pelo sistema.

### HU09 – Manter professores
**Como** secretaria, **quero** cadastrar, editar, consultar e remover professores **para** associá-los às disciplinas.

**Critérios de aceitação:**
- Ao cadastrar um professor, é criado o seu acesso com usuário e senha.

### HU10 – Manter alunos
**Como** secretaria, **quero** cadastrar, editar, consultar e remover alunos **para** que eles possam se matricular.

**Critérios de aceitação:**
- Ao cadastrar um aluno, é criado o seu acesso com usuário e senha.

### HU11 – Gerar currículo do semestre
**Como** secretaria, **quero** gerar o currículo de cada semestre **para** definir quais disciplinas estarão disponíveis para matrícula.

**Critérios de aceitação:**
- O currículo indica o semestre e as disciplinas oferecidas.
- Apenas as disciplinas do currículo aparecem para matrícula.

### HU12 – Gerenciar período de matrículas
**Como** secretaria, **quero** abrir o período de matrículas com data de início e fim **para** controlar quando os alunos podem se matricular ou cancelar matrículas.

**Critérios de aceitação:**
- Fora do período, as opções de matrícula e cancelamento ficam indisponíveis para o aluno.

### HU13 – Encerrar período e definir disciplinas ativas
**Como** secretaria, **quero** encerrar o período de matrículas **para** que o sistema defina quais disciplinas vão ocorrer no semestre seguinte.

**Critérios de aceitação:**
- Disciplinas com pelo menos 3 alunos matriculados ficam ativas.
- Disciplinas com menos de 3 alunos matriculados são canceladas.
- Após o encerramento, não são aceitas novas matrículas nem cancelamentos.

---

## 🧱 Projeto Estrutural

### Diagrama de Classes

<p align="center">
  <img src="docs/diagrama-de-classes/diagrama-de-classes-v4.png" alt="Diagrama de Classes - Sistema de Matrículas" width="100%"/>
</p>

> [!NOTE]
> Versão atual: **v4** ([PlantUML](docs/diagrama-de-classes/diagrama-de-classes-v4.puml)).

**Histórico de versões do diagrama de classes:**

| Versão | Alterações |
|--------|------------|
| [v1](docs/diagrama-de-classes/diagrama-de-classes-v1.png) | Modelo inicial: classes de domínio, enums e serviços com *stubs*. |
| [v2](docs/diagrama-de-classes/diagrama-de-classes-v2.png) | Autenticação: `Usuario.autenticar` passa a receber o `PasswordEncoder` (BCrypt); `AutenticacaoService.login` retorna `LoginResponse` com o token; novos `TokenService`, `AutenticacaoController`, DTOs, `SecurityConfig` e `CargaInicialDeUsuarios`. |
| [v3](docs/diagrama-de-classes/diagrama-de-classes-v3.png) | Protótipo: `Matricula` ganha `semestre` e `situacaoFinal` (resultado da disciplina no semestre, preservado no histórico) e `registrarSituacaoFinal`; `Curriculo.contemDisciplina`; serviços de cadastro (`CursoService`, `DisciplinaService`, `AlunoService`, `ProfessorService`) e controllers por perfil (`SecretariaController`, `AlunoController`, `ProfessorController`); `MatriculaService.cancelar` e `listarAlunosPorDisciplina` passam a receber o usuário logado. |
| [v4](docs/diagrama-de-classes/diagrama-de-classes-v4.png) | Cobranças: `SistemaCobrancas.notificarMatricula` vira `notificar(aluno, semestre, motivo, disciplina, matriculasCobradas)` e ganha `listarNotificacoes`; novos `NotificacaoCobranca`, `MotivoCobranca` (matrícula, cancelamento e disciplina cancelada) e `NotificacaoCobrancaRepository`; `PeriodoMatriculaService` passa a notificar o estorno no encerramento; `SecretariaController.listarCobrancas`; `CargaDeDadosDeExemplo`. |

### Projeto Spring Boot

O back-end está em [`backend/`](backend/) (Java 25, Spring Boot 4.0.10, Maven, Spring Data MongoDB). O código segue o diagrama de classes v3, organizado em pacotes:

| Pacote | Conteúdo |
|--------|----------|
| `model` | `Usuario` (abstrata), `Aluno`, `Professor`, `Secretaria`, `Curso`, `Disciplina`, `Curriculo`, `PeriodoMatricula`, `Matricula`, `NotificacaoCobranca` |
| `model.enums` | `Perfil`, `TipoMatricula`, `StatusMatricula`, `StatusDisciplina`, `MotivoCobranca` |
| `repository` | Repositórios Spring Data MongoDB de cada coleção |
| `service` | `AutenticacaoService`, `MatriculaService`, `PeriodoMatriculaService`, `CurriculoService`, serviços de cadastro e a interface `SistemaCobrancas` |
| `controller` | `AutenticacaoController`, `SecretariaController`, `AlunoController` e `ProfessorController` (API REST) |
| `dto` | Objetos de entrada e saída da API (a senha nunca é devolvida) |
| `config` | `SecurityConfig` (JWT e permissões por perfil), `CargaInicialDeUsuarios` e `CargaDeDadosDeExemplo` |
| `exception` | Exceções de negócio e `TratadorDeErros` (respostas 401, 404 e 422) |

As regras de negócio ficam nas classes de domínio (`Aluno.podeMatricular`, `Disciplina.possuiVagas`, `Disciplina.definirSituacaoFinal`, `PeriodoMatricula.estaAberto`) e são orquestradas pelos serviços.

### Rotas da API

Todas as rotas (exceto o login) exigem o header `Authorization: Bearer <token>`.

| Perfil | Método e rota | Descrição |
|--------|---------------|-----------|
| Todos | `POST /api/auth/login` · `GET /api/auth/me` | Login e dados do usuário logado |
| Secretaria | `GET/POST/PUT/DELETE /api/secretaria/{cursos|disciplinas|professores|alunos}` | Cadastros |
| Secretaria | `GET/POST /api/secretaria/curriculos` · `DELETE /api/secretaria/curriculos/{id}` | Currículos do semestre |
| Secretaria | `GET/POST /api/secretaria/periodos` · `GET /api/secretaria/periodos/{id}/disciplinas` | Períodos de matrícula |
| Secretaria | `POST /api/secretaria/periodos/{id}/encerrar` | Encerra o período e define disciplinas ativas/canceladas |
| Secretaria | `GET /api/secretaria/cobrancas` | Notificações enviadas ao sistema de cobranças (mais recentes primeiro) |
| Aluno | `GET /api/aluno/periodo` · `GET /api/aluno/disciplinas` | Período aberto e disciplinas oferecidas (com vagas) |
| Aluno | `GET/POST /api/aluno/matriculas` · `DELETE /api/aluno/matriculas/{id}` | Minhas matrículas, matricular e cancelar |
| Professor | `GET /api/professor/disciplinas` · `GET /api/professor/disciplinas/{id}/alunos` | Minhas disciplinas e alunos matriculados |

**Exemplo com `curl`** (login como aluno e matrícula em uma disciplina):

```bash
# 1. Login: a resposta traz o token JWT
curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"login": "lucas.martins", "senha": "<SENHA_INICIAL>"}'

# 2. Disciplinas oferecidas no período aberto (copie o "id" de uma delas)
curl -s http://localhost:8080/api/aluno/disciplinas -H "Authorization: Bearer <token>"

# 3. Matrícula como obrigatória → 201; se alguma regra for violada → 422 com a mensagem
curl -s -X POST http://localhost:8080/api/aluno/matriculas \
  -H "Authorization: Bearer <token>" -H "Content-Type: application/json" \
  -d '{"disciplinaId": "<id>", "tipo": "OBRIGATORIA"}'
```

### Regras do enunciado no código

| Regra do enunciado | Onde está no código |
|--------------------|---------------------|
| Acesso com login e senha | `Usuario.autenticar` (BCrypt) · `AutenticacaoService.login` · `TokenService` · `SecurityConfig` (perfil por rota) |
| Matrícula só durante o período de matrículas | `PeriodoMatricula.estaAberto` · `MatriculaService.matricular` e `cancelar` |
| Disciplinas da matrícula vêm do currículo do semestre | `Curriculo.contemDisciplina` · `MatriculaService.matricular` |
| Até 4 disciplinas obrigatórias (1ª opção) e 2 optativas | `Aluno.podeMatricular` (`MAX_OBRIGATORIAS`, `MAX_OPTATIVAS`) |
| Máximo de 60 alunos; ao atingir, as matrículas são encerradas | `Disciplina.possuiVagas` (`MAX_ALUNOS`) · status `LOTADA` em `MatriculaService.matricular` |
| Cancelar matrícula durante o período | `Matricula.cancelar` · `MatriculaService.cancelar` (a disciplina lotada volta a `ABERTA`) |
| Disciplina só ocorre com pelo menos 3 alunos | `Disciplina.definirSituacaoFinal` (`MIN_ALUNOS`) · `PeriodoMatriculaService.encerrar` |
| Notificar o sistema de cobranças após a matrícula | Interface `SistemaCobrancas` · `SistemaCobrancasSimulado` · `MatriculaService` (matrícula e cancelamento) · `PeriodoMatriculaService` (estorno) |
| Professor consulta os alunos de cada disciplina | `MatriculaService.listarAlunosPorDisciplina` (só as disciplinas do próprio professor) |
| Secretaria gera o currículo e mantém disciplinas, professores e alunos | `CurriculoService.gerar` · `CursoService`, `DisciplinaService`, `ProfessorService`, `AlunoService` |

---

## 🔐 Autenticação

Todos os usuários (alunos, professores e secretaria) acessam o sistema com **usuário e senha**.

- As senhas são armazenadas no MongoDB Atlas como *hash* **BCrypt** (nunca em texto puro).
- No login, `Usuario.autenticar` compara a senha informada com o *hash*. Se estiver correta, o back-end devolve um **token JWT** (válido por 8 horas) com o perfil do usuário.
- As demais rotas da API exigem o header `Authorization: Bearer <token>`. Rotas de `/api/secretaria/**`, `/api/professor/**` e `/api/aluno/**` são restritas ao respectivo perfil.

| Método | Rota | Descrição |
|--------|------|-----------|
| `POST` | `/api/auth/login` | Recebe `{ "login", "senha" }` e retorna o token e os dados do usuário. Senha inválida → `401`. |
| `GET` | `/api/auth/me` | Retorna os dados do usuário dono do token. Sem token → `401`. |

### Interface

O visual do sistema combina dois projetos:

- **[SecureLoginPUC](https://github.com/Cesarlac/SecureLoginPUC):** foto do campus, brasão da PUC Minas, cartão de login em vidro (*glassmorphism*) e o roxo usado como cor de destaque.
- **[Summit Teams Template](https://kedhar-components.pages.dev/#summit-teams-template)** (licença MIT, de Kedhareswer Naidu): tema escuro, barra de navegação em pílula de vidro, botões arredondados e as animações com [GSAP](https://gsap.com/) da página inicial. Foram aproveitadas a estrutura e as animações; o conteúdo foi reescrito para o sistema de matrículas, e as seções sem relação com o trabalho (preços, depoimentos, lista de espera) ficaram de fora.

**Página inicial (`/`)**, pública, apresenta o sistema antes do login:

- **Topo:** a foto do campus se fecha numa moldura ao rolar a página e o título sobe palavra por palavra.
- **Como funciona:** os 4 passos do semestre (gerar currículo → abrir período → matricular → encerrar) avançam sozinhos, cada um com uma prévia interativa.
- **Perfis:** abas com a prévia das telas da secretaria, do aluno e do professor (clicáveis, com dados de exemplo).
- **Regras:** os números 4, 2, 3 e 60 em cartões.
- Respeita a preferência do sistema operacional por **menos movimento** (sem animações) e se adapta ao celular.

| <img src="docs/telas/inicio.jpg" alt="Página inicial" width="400"/> | <img src="docs/telas/como-funciona.jpg" alt="Como funciona" width="400"/> |
|:---:|:---:|
| Página inicial | Como funciona |
| <img src="docs/telas/perfis.jpg" alt="Prévia dos perfis" width="400"/> | <img src="docs/telas/login.jpg" alt="Tela de login" width="400"/> |
| Prévia dos perfis | Login |
| <img src="docs/telas/aluno-matriculas.jpg" alt="Matrículas do aluno" width="400"/> | <img src="docs/telas/secretaria-periodo.jpg" alt="Período de matrículas na secretaria" width="400"/> |
| Matrículas do aluno | Período de matrículas (secretaria) |

- **Login:** mensagem de erro para usuário ou senha inválidos e aviso "Você saiu do sistema" após o logout.
- **Recuperar senha:** orienta o usuário a procurar a secretaria, que redefine a senha editando o cadastro do aluno ou professor.
- **Sem cadastro público ("Cadastre-se"):** pelo enunciado, é a **secretaria** que mantém as informações de alunos e professores; uma tela aberta de cadastro permitiria que qualquer pessoa criasse uma conta no sistema.
- **Cadastro de alunos e professores (secretaria):** campos **Senha** e **Confirmar senha**, com as validações "As senhas não coincidem" e "mínimo de 6 caracteres" (a regra de tamanho também é validada no back-end).

<p align="center"><img src="docs/telas/cadastro-aluno.jpg" alt="Cadastro de aluno com validação de senha" width="700"/></p>

#### Usuários de exemplo

Quando o banco está vazio, a aplicação cria usuários com **nomes fictícios**, todos com a senha definida em `SENHA_INICIAL`. São quatro alunos para que seja possível ver uma disciplina atingir o mínimo de 3 matriculados.

| Perfil | Nome | Usuário |
|--------|------|---------|
| Secretaria | Secretaria Acadêmica | `secretaria` |
| Professor | Helena Duarte (Engenharia de Software) | `helena.duarte` |
| Professor | Marcos Vieira (Ciência da Computação) | `marcos.vieira` |
| Aluno | Lucas Martins (2026000001) | `lucas.martins` |
| Aluno | Ana Ribeiro (2026000002) | `ana.ribeiro` |
| Aluno | Pedro Alves (2026000003) | `pedro.alves` |
| Aluno | Júlia Costa (2026000004) | `julia.costa` |

#### Dados de exemplo

Depois dos usuários, se ainda não houver cursos nem currículos, a classe `CargaDeDadosDeExemplo` monta um semestre pronto para a demonstração. As matrículas são feitas pelo próprio `MatriculaService`, então passam pelas mesmas regras de uma matrícula feita na tela e geram as notificações de cobrança.

| O quê | Dados |
|-------|-------|
| Cursos | Engenharia de Software e Ciência da Computação |
| Disciplinas | ES101 Algoritmos e Estruturas de Dados, ES103 Banco de Dados, ES105 Interação Humano-Computador e ES107 Gestão de Projetos (Helena Duarte) · ES102 Engenharia de Requisitos, ES104 Programação Modular, ES106 Computação em Nuvem e CC101 Inteligência Artificial (Marcos Vieira) |
| Currículo | 2027/1, com as 8 disciplinas |
| Período de matrículas | Aberto: de 2 dias antes até 14 dias depois da primeira execução |
| Matrículas | **Ana:** 4 obrigatórias e 2 optativas (no limite) · **Pedro:** 3 obrigatórias e 1 optativa · **Júlia:** 2 obrigatórias e 1 optativa · **Lucas:** nenhuma, para matricular durante a demonstração |

Com esses dados, só ES101 tem 3 alunos. Ao encerrar o período, ela fica **ativa** e as demais com matrículas são **canceladas**, gerando os estornos na tela **Cobranças**. Para não criar esses dados, use `DADOS_EXEMPLO=false` no `.env`.

### Configuração (arquivo `backend/.env`)

Copie `backend/.env.example` para `backend/.env` e preencha os valores (o `.env` **não** é enviado ao GitHub):

```properties
MONGODB_URI=mongodb+srv://<usuario>:<senha>@<cluster>.mongodb.net/sistema-matriculas?retryWrites=true&w=majority
JWT_SECRET=<texto aleatório com pelo menos 32 caracteres>
SENHA_INICIAL=<senha dos usuários iniciais>
# DADOS_EXEMPLO=false   (opcional: não cria cursos, disciplinas e matrículas de exemplo)
```

> [!TIP]
> Se aparecer o erro `Failed looking up SRV record`, o DNS da rede não resolve endereços `mongodb+srv://`. Use a string no formato padrão (`mongodb://host1:27017,host2:27017,host3:27017/...?ssl=true&replicaSet=...&authSource=admin`), disponível no Atlas em *Connect → Drivers*, escolhendo uma versão antiga do driver.

## ▶️ Como executar

Pré-requisitos: **JDK 25**, **Maven 3.9+**, **Node.js 20+** e o arquivo `backend/.env` configurado (seção anterior).

```bash
# Terminal 1 – back-end (http://localhost:8080)
cd backend
mvn spring-boot:run

# Terminal 2 – front-end (http://localhost:5173)
cd frontend
npm install
npm run dev
```

Acesse **http://localhost:5173**, clique em **Entrar** e use um dos [usuários de exemplo](#usuários-de-exemplo) (senha definida em `SENHA_INICIAL`).

**Roteiro de demonstração:**
Com os [dados de exemplo](#dados-de-exemplo), o período 2027/1 já começa aberto:

1. **Aluno (`lucas.martins`):** matricule-se em algumas disciplinas (obrigatórias e optativas) e cancele uma. Entre como `ana.ribeiro` para ver os limites de 4 obrigatórias e 2 optativas já atingidos.
2. **Professor (`helena.duarte`):** veja os alunos matriculados nas suas disciplinas.
3. **Secretaria:** em **Cobranças**, veja as notificações de cada matrícula e cancelamento. Em **Períodos de matrícula**, encerre o período: disciplinas com 3 ou mais alunos ficam ativas e as outras são canceladas, gerando os estornos em **Cobranças**.
4. Para um novo semestre: cadastre cursos, professores, alunos e disciplinas → gere o currículo → abra o período.

**Testes automatizados:** `cd backend && mvn test`

---

## 🛠 Tecnologias Utilizadas

### 💻 Front-end

* **Biblioteca:** React 19 com React Router 7 (rotas protegidas por perfil)
* **Linguagem:** JavaScript (ES2022+) com JSX
* **Estilização:** CSS próprio (tema escuro, sem framework de UI) e animações com GSAP 3 (ScrollTrigger)
* **Estado:** Context API (`AuthContext`) para a sessão do usuário
* **Build e qualidade:** Vite 8 e oxlint

### 🖥️ Back-end

* **Linguagem/Runtime:** Java 25 (JDK 25)
* **Framework:** Spring Boot 4.0.10 (Spring Web MVC e Bean Validation)
* **Banco de Dados:** MongoDB Atlas, com Spring Data MongoDB
* **Autenticação:** Spring Security com OAuth2 Resource Server (token JWT HS256) e senhas com BCrypt
* **Build e testes:** Maven 3.9+ e JUnit 5

### 🧰 Ferramentas

* **Diagramas:** PlantUML (arquivos `.puml` em [`docs/`](docs/))
* **Versionamento:** Git e GitHub

---

## 🏗 Arquitetura

O sistema é um **monólito em camadas** com arquitetura **cliente-servidor**: o front-end em React roda no navegador e conversa com a API REST do Spring Boot por HTTP/JSON. O back-end é o único que acessa o banco de dados no MongoDB Atlas.

<p align="center">
  <img src="docs/arquitetura/arquitetura-v2.png" alt="Diagrama de arquitetura do Sistema de Matrículas" width="100%"/>
</p>

> [!NOTE]
> Versão atual: **v2** ([PlantUML](docs/arquitetura/arquitetura-v2.puml)). A [v1](docs/arquitetura/arquitetura-v1.png) não tinha a coleção de notificações de cobrança nem a carga de dados de exemplo.

**Camadas do back-end** (cada uma só conversa com a de baixo):

| Camada | Papel |
|--------|-------|
| **Spring Security** | Valida o token JWT de cada requisição e libera as rotas `/api/secretaria/**`, `/api/aluno/**` e `/api/professor/**` apenas para o perfil correspondente. |
| **controller** | Recebe as requisições REST, converte os dados com os DTOs e chama os serviços. Não contém regra de negócio. |
| **service** | Orquestra os casos de uso (matricular, cancelar, abrir e encerrar período, gerar currículo, cadastros) e notifica o sistema de cobranças. |
| **model** | Entidades do domínio com as regras de negócio: `Aluno.podeMatricular` (4 obrigatórias e 2 optativas), `Disciplina.possuiVagas` (60 alunos), `Disciplina.definirSituacaoFinal` (mínimo de 3), `PeriodoMatricula.estaAberto`. |
| **repository** | Acesso às coleções do MongoDB com Spring Data (consultas derivadas do nome do método). |

**Padrões de projeto adotados:**

- **Service Layer** e **Repository:** separam a lógica dos casos de uso do acesso a dados.
- **DTO:** a API recebe e devolve objetos próprios (`*Request` e `*Response`), então as entidades e o *hash* da senha nunca são expostos.
- **Inversão de dependência:** os serviços dependem da interface `SistemaCobrancas`. Hoje a implementação é `SistemaCobrancasSimulado`, que grava cada notificação na coleção `notificacoes_cobranca` e a registra no log; a integração real pode ser trocada sem mudar o `MatriculaService` nem o `PeriodoMatriculaService`.
- **Tratamento centralizado de erros:** `TratadorDeErros` transforma as exceções em respostas HTTP (401, 404 e 422) com mensagem em português, exibida pelo front-end.

**Fluxo de uma matrícula**, do clique do aluno até a notificação de cobrança:

<p align="center">
  <img src="docs/arquitetura/sequencia-matricula-v2.png" alt="Diagrama de sequência da matrícula" width="100%"/>
</p>

> [!NOTE]
> Diagrama de sequência **v2** ([PlantUML](docs/arquitetura/sequencia-matricula-v2.puml)). Na [v1](docs/arquitetura/sequencia-matricula-v1.png) a notificação ainda se chamava `notificarMatricula` e não era gravada no banco.

**Decisões e limitações:**

- **Sessão sem estado (*stateless*):** o servidor não guarda sessão. O token JWT (válido por 8 horas) carrega o id, o nome e o perfil do usuário.
- **Concorrência:** `matricular` e `cancelar` são `synchronized`, então duas matrículas simultâneas não ultrapassam o limite de 60 alunos. Isso vale para **uma** instância do back-end; com várias instâncias seria preciso um controle no banco (transação ou contador atômico).
- **Modelagem no MongoDB:** alunos, professores e a secretaria ficam na coleção `usuarios`, diferenciados pelo tipo. As referências entre documentos (`@DocumentReference`) são carregadas sob demanda, para evitar consultas desnecessárias.
- **Sistema de cobranças simulado:** o enunciado trata esse sistema como externo, por isso ele aparece fora do back-end no diagrama.
- **Cobrança como "foto" do semestre:** cada notificação leva a lista completa de disciplinas e créditos que o aluno deve pagar depois da mudança, e não só a diferença. Assim o sistema de cobranças não precisa somar notificações anteriores, e uma notificação perdida é corrigida pela seguinte.

### Modelo de dados no MongoDB

| Coleção | Documento | Referências |
|---------|-----------|-------------|
| `usuarios` | `Secretaria`, `Professor` e `Aluno` na mesma coleção, diferenciados pelo campo `_class` (`secretaria`, `professor`, `aluno`). `login` é único; `senha` guarda o *hash* BCrypt. | — |
| `cursos` | `nome`, `creditos` | — |
| `disciplinas` | `codigo`, `nome`, `creditos`, `status` (`ABERTA`, `LOTADA`, `ATIVA`, `CANCELADA`) | `curso` → `cursos` · `professor` → `usuarios` |
| `curriculos` | `semestre` (ex.: `2027/1`) | `disciplinas` → lista de `disciplinas` |
| `periodos_matricula` | `dataInicio`, `dataFim`, `encerrado` | `curriculo` → `curriculos` |
| `matriculas` | `semestre`, `tipo`, `status`, `dataMatricula`, `situacaoFinal` | `aluno` → `usuarios` · `disciplina` → `disciplinas` · `periodo` → `periodos_matricula` |
| `notificacoes_cobranca` | Aluno (id, nome e matrícula), `semestre`, `motivo`, disciplina alterada, `disciplinasCobradas`, `creditosCobrados`, `dataHora` | Sem referências: os dados ficam copiados, como em uma mensagem enviada a outro sistema |

As referências usam `@DocumentReference` (guardam só o id do outro documento) e são carregadas sob demanda.

---

## 📂 Estrutura de Pastas

```
.
├── backend/                          # 🖥️ API REST (Spring Boot)
│   ├── pom.xml                       # Dependências e build (Maven)
│   ├── .env                          # 🔒 Conexão do Atlas, chave do JWT e senha inicial (não versionado)
│   ├── .env.example                  # Modelo do .env, sem valores reais
│   └── src/
│       ├── main/java/br/pucminas/matriculas/
│       │   ├── config/               # Segurança (JWT, perfis), usuários e dados de exemplo
│       │   ├── controller/           # Rotas da API por perfil
│       │   ├── dto/                  # Dados de entrada e saída da API
│       │   ├── exception/            # Exceções de negócio e tratamento de erros
│       │   ├── model/                # Entidades e regras do domínio (enums/ com os tipos e situações)
│       │   ├── repository/           # Acesso ao MongoDB (Spring Data)
│       │   └── service/              # Casos de uso e sistema de cobranças
│       ├── main/resources/
│       │   └── application.properties
│       └── test/java/br/pucminas/matriculas/   # 🧪 Testes automatizados
├── frontend/                         # 💻 Interface (React + Vite)
│   ├── vite.config.js                # Encaminha /api para o back-end (localhost:8080)
│   └── src/
│       ├── assets/                   # Foto do campus e brasão da PUC Minas
│       ├── components/               # Layout, cadastro genérico, tela de acesso, ícones
│       ├── pages/                    # Página inicial, login e recuperar senha
│       │   ├── secretaria/           # Períodos, currículos, cadastros e cobranças
│       │   ├── aluno/                # Minhas matrículas
│       │   └── professor/            # Minhas disciplinas e alunos matriculados
│       ├── api.js                    # Chamadas à API com o token JWT
│       ├── AuthContext.jsx           # Sessão do usuário (login e logout)
│       ├── rotas.js                  # Página inicial de cada perfil
│       └── index.css                 # Tema visual
├── docs/                             # 📚 Documentação
│   ├── arquitetura/                  # Diagramas de arquitetura e de sequência
│   ├── casos-de-uso/                 # Diagrama de casos de uso
│   ├── diagrama-de-classes/          # Diagrama de classes (v1 a v4)
│   └── telas/                        # Capturas de tela usadas neste README
├── .gitignore
└── README.md
```

---

## 🧪 Testes

### Testes automatizados (back-end)

```bash
cd backend
mvn test
```

*Ferramentas: JUnit 5, Mockito, AssertJ e Spring Boot Test.* São 19 testes. Os testes de serviço usam repositórios simulados com o Mockito, então não precisam de banco de dados:

| Classe | O que verifica |
|--------|----------------|
| `RegrasDoDominioTest` (5) | Limites de 4 obrigatórias e 2 optativas, limite de 60 alunos, mínimo de 3 alunos para a disciplina ficar ativa, período de matrículas aberto ou fechado e cancelamento de matrícula. |
| `AutenticacaoServiceTest` (3) | Login com senha correta nos três perfis (gera o token), senha errada e usuário inexistente. |
| `MatriculaServiceTest` (9) | Matrícula válida notifica a cobrança; recusa fora do período, fora do currículo, em duplicidade e acima de 4 obrigatórias / 2 optativas; o 60º aluno lota a disciplina e o 61º é recusado; cancelamento reabre a disciplina lotada e notifica a cobrança; aluno não cancela matrícula de outro; professor só vê os alunos das suas disciplinas. |
| `PeriodoMatriculaServiceTest` (1) | Encerramento: disciplina com 3 alunos fica ativa, com menos é cancelada, e o aluno recebe o estorno sendo cobrado só pelas disciplinas ativas. |
| `SistemaMatriculasApplicationTests` (1) | O contexto do Spring Boot sobe com todas as configurações. |

### Front-end

```bash
cd frontend
npm run lint     # análise estática (oxlint)
npm run build    # gera a versão de produção
```

As regras de negócio também foram conferidas manualmente seguindo o [roteiro de demonstração](#️-como-executar), com os três perfis.

---

## 🔗 Documentações utilizadas

* 📖 **Front-end:** [React](https://react.dev/reference/react) · [React Router](https://reactrouter.com/) · [Vite](https://vite.dev/config/) · [GSAP e ScrollTrigger](https://gsap.com/docs/v3/)
* 📖 **Back-end:** [Spring Boot](https://docs.spring.io/spring-boot/) · [Spring Security – OAuth2 Resource Server (JWT)](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html) · [Spring Data MongoDB](https://docs.spring.io/spring-data/mongodb/reference/)
* 📖 **Banco de dados:** [MongoDB Atlas](https://www.mongodb.com/docs/atlas/)
* 📖 **Diagramas:** [PlantUML](https://plantuml.com/)

---

## 👥 Autores

| 👤 Nome | 🖼️ Foto | :octocat: GitHub |
|---------|----------|-----------------|
| Cesar Lacerda | <div align="center"><img src="https://github.com/Cesarlac.png" width="70px" height="70px"></div> | <div align="center"><a href="https://github.com/Cesarlac"><img src="https://joaopauloaramuni.github.io/image/github6.png" width="50px" height="50px"></a></div> |

---

## 🙏 Agradecimentos

* [**Engenharia de Software PUC Minas**](https://www.instagram.com/engsoftwarepucminas/) – pelo apoio institucional e pela estrutura acadêmica.
* [**Prof. Dr. João Paulo Aramuni**](https://github.com/joaopauloaramuni) – pelo modelo de README e pelos ensinamentos sobre arquitetura de software.
