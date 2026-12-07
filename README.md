<!-- Este template foi criado para servir como referência e pode ser facilmente adaptado para diferentes projetos de desenvolvimento -->

---

# 🏷️ Sistema de Matrículas 👨‍💻

> [!NOTE]
> Sistema web para informatizar as matrículas de uma universidade: alunos se matriculam em disciplinas, professores consultam os alunos matriculados e a secretaria gerencia currículos, disciplinas, professores e alunos.  
> Laboratório 03 – Desenvolvimento e Integração de Aplicações Web (DIAW) – Engenharia de Software – PUC Minas.

<table>
  <tr>
    <td width="800px">
      <div align="justify">
        Este <b>README.md</b> apresenta um template organizado, ideal para servir como referência acadêmica e profissional em projetos de desenvolvimento, desde trabalhos da faculdade até projetos desenvolvidos para etapas técnicas de processos seletivos. Ele reúne as <i>seções essenciais</i> recomendadas pelo <a href="https://github.com/joaopauloaramuni">Prof. Dr. João Paulo Aramuni</a>, permitindo <i>organização clara</i>, <i>documentação eficiente</i> e <i>padronização</i> entre diferentes trabalhos. O objetivo deste esqueleto é <b>facilitar a construção de projetos bem documentados</b>, oferecendo um <i>guia completo</i> que inclui <b>boas práticas</b>, instruções de execução, tecnologias utilizadas, arquitetura, estruturas de pastas, testes, links úteis e orientações para colaboração. Esse template ajuda estudantes a desenvolverem <b>documentação de qualidade profissional</b> desde os primeiros períodos, promovendo <i>clareza</i>, <i>reprodutibilidade</i> e <i>padronização</i> nos projetos.
      </div>
    </td>
    <td>
      <div>
        <img src="https://joaopauloaramuni.github.io/image/logo_ES_vertical.png" alt="Logo do Projeto" width="120px"/>
      </div>
    </td>
  </tr> 
</table>

---

## 🚧 Status do Projeto

### Exemplos de badges básicos:

[![GitHub Workflow Status](https://img.shields.io/github/actions/workflow/status/joaopauloaramuni/joaopauloaramuni/main.yml?branch=main)](https://github.com/joaopauloaramuni/joaopauloaramuni/actions/workflows/main.yml)
[![Test Coverage](https://codecov.io/gh/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software/branch/main/graph/badge.svg)](https://codecov.io/gh/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software)
[![Versão](https://img.shields.io/badge/Versão-v1.0.0-blue)](https://github.com/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software/releases)
[![Licença](https://img.shields.io/github/license/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software)](#licença)

### Outros exemplos de badges:

[![Versão](https://img.shields.io/badge/Versão-v1.0.0-blue?style=for-the-badge)](https://github.com/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software/releases) ![React](https://img.shields.io/badge/React-19.1.1-007ec6?style=for-the-badge&logo=react&logoColor=white) ![Vite](https://img.shields.io/badge/Vite-7.1.2-007ec6?style=for-the-badge&logo=vite&logoColor=white) ![Java](https://img.shields.io/badge/Java-17-007ec6?style=for-the-badge&logo=openjdk&logoColor=white) ![Maven](https://img.shields.io/badge/Maven-3.9.9-007ec6?style=for-the-badge&logo=apachemaven&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.5-007ec6?style=for-the-badge&logo=springboot&logoColor=white) ![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1.1-007ec6?style=for-the-badge&logo=thymeleaf&logoColor=white) ![GitHub repo size](https://img.shields.io/github/repo-size/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software?style=for-the-badge&logo=files) ![GitHub directory file count](https://img.shields.io/github/directory-file-count/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software?style=for-the-badge&logo=files) ![GitHub stars](https://img.shields.io/github/stars/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software?style=for-the-badge&logo=github) ![GitHub forks](https://img.shields.io/github/forks/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software?style=for-the-badge&logo=git) ![GitHub language count](https://img.shields.io/github/languages/count/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software?style=for-the-badge&logo=python) ![GitHub license](https://img.shields.io/github/license/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software?style=for-the-badge&color=007ec6&logo=opensourceinitiative) ![GitHub commit activity](https://img.shields.io/github/commit-activity/m/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software?style=for-the-badge&color=007ec6&logo=gitkraken) ![GitHub last commit](https://img.shields.io/github/last-commit/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software?style=for-the-badge&logo=clockify) ![Vercel](https://vercelbadge.vercel.app/api/joaopauloaramuni/joaopauloaramuni-portfolio?style=for-the-badge) ![Views Counter](https://views-counter.vercel.app/badge?pageId=https%3A%2F%2Fgithub%2Ecom%2Fjoaopauloaramuni%2Flaboratorio-de-desenvolvimento-de-software&leftColor=555555&rightColor=007ec6&type=total&label=RepoViews)

---

## 📚 Índice
- [Links Úteis](#-links-úteis)
- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Modelo de Análise](#-modelo-de-análise)
  - [Diagrama de Casos de Uso](#diagrama-de-casos-de-uso)
- [Histórias de Usuário](#-histórias-de-usuário)
- [Projeto Estrutural](#-projeto-estrutural)
  - [Diagrama de Classes](#diagrama-de-classes)
  - [Projeto Spring Boot](#projeto-spring-boot)
  - [Rotas da API](#rotas-da-api)
- [Autenticação](#-autenticação)
- [Como executar](#️-como-executar)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
  - [Exemplos de diagramas](#exemplos-de-diagramas)
- [Instalação e Execução](#-instalação-e-execução)
  - [Pré-requisitos](#pré-requisitos)
  - [Variáveis de Ambiente](#-variáveis-de-ambiente)
     - [1 Back-end (Spring Boot)](#1-back-end-spring-boot)
     - [2 Front-end (React, Vite)](#2-front-end-react-vite)
     - [3 Exemplos de Variáveis de Ambiente na Vercel](#3-exemplos-de-variáveis-de-ambiente-na-vercel)
  - [Instalação de Dependências](#-instalação-de-dependências)
    - [Front-end (React)](#front-end-react)
    - [Back-end (Spring Boot)](#back-end-spring-boot)
  - [Inicialização do Banco de Dados (PostgreSQL)](#-inicialização-do-banco-de-dados-postgresql)
  - [Como Executar a Aplicação](#-como-executar-a-aplicação)
    - [Terminal 1: Back-end (Spring Boot)](#terminal-1-back-end-spring-boot)
    - [Terminal 2: Front-end (React, Vite)](#terminal-2-front-end-react-vite)
    - [Execução Local Completa com Docker Compose (Incluindo Banco de Dados)](#-execução-local-completa-com-docker-compose-incluindo-banco-de-dados)
    - [Passos para build, inicialização e execução](#-passos-para-build-inicialização-e-execução)
- [Deploy](#-deploy)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Demonstração](#-demonstração)
  - [Aplicativo Mobile](#-aplicativo-mobile)
  - [Aplicação Web](#-aplicação-web)
  - [Exemplo de saída no Terminal (para Back-end, API, CLI)](#-exemplo-de-saída-no-terminal-para-back-end-api-cli)
- [Testes](#-testes)
- [Documentações utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Contribuição](#-contribuição)
- [Agradecimentos](#-agradecimentos)
- [Licença](#-licença)

---

## 🔗 Links Úteis
* 🌐 **Demo Online:** [Acesse a Aplicação Web](<link-da-demo-web>)
  > 💻 **Descrição:** Link para a aplicação em ambiente de produção (Ex: hospedado na Vercel, Netlify ou AWS S3).
* 📱 **Download Mobile:** [App Store](<link-app-store>) | [Google Play](<link-google-play>) | [APK Direto](<link-para-apk-direto>)
  > 📱 **Descrição:** Links diretos para download nas lojas de aplicativos (se aplicável) e para o arquivo de instalação direta no Android (APK).
* 📖 **Documentação:** [Leia a Wiki/Docs](<link-para-docs>)
  > 📚 **Descrição:** Acesso à documentação técnica completa do projeto (Ex: Swagger/OpenAPI para API, ou Wiki interna).

---

## 📝 Sobre o Projeto
Projeto acadêmico desenvolvido no **Laboratório 03** da disciplina **Desenvolvimento e Integração de Aplicações Web (DIAW)**, do curso de Engenharia de Software da PUC Minas.

O sistema informatiza o processo de matrículas de uma universidade:

- A **secretaria** gera o currículo de cada semestre e mantém as informações de disciplinas, professores e alunos.
- Os **alunos** podem se matricular em até 4 disciplinas obrigatórias e 2 optativas, ou cancelar matrículas, durante o período de matrículas.
- Uma disciplina só fica ativa se tiver pelo menos 3 alunos matriculados, com limite de 60 alunos.
- Após a matrícula, o **sistema de cobranças** é notificado.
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
- 💳 **Sistema de cobranças:** notificado a cada matrícula ou cancelamento com as disciplinas do aluno no semestre (integração simulada).
- 👨‍🏫 **Professor:** consulta dos alunos matriculados em cada uma das suas disciplinas, por semestre.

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
  <img src="docs/diagrama-de-classes/diagrama-de-classes-v3.png" alt="Diagrama de Classes - Sistema de Matrículas" width="100%"/>
</p>

> [!NOTE]
> Versão atual: **v3** ([PlantUML](docs/diagrama-de-classes/diagrama-de-classes-v3.puml)).

**Histórico de versões do diagrama de classes:**

| Versão | Alterações |
|--------|------------|
| [v1](docs/diagrama-de-classes/diagrama-de-classes-v1.png) | Modelo inicial: classes de domínio, enums e serviços com *stubs*. |
| [v2](docs/diagrama-de-classes/diagrama-de-classes-v2.png) | Autenticação: `Usuario.autenticar` passa a receber o `PasswordEncoder` (BCrypt); `AutenticacaoService.login` retorna `LoginResponse` com o token; novos `TokenService`, `AutenticacaoController`, DTOs, `SecurityConfig` e `CargaInicialDeUsuarios`. |
| [v3](docs/diagrama-de-classes/diagrama-de-classes-v3.png) | Protótipo: `Matricula` ganha `semestre` e `situacaoFinal` (resultado da disciplina no semestre, preservado no histórico) e `registrarSituacaoFinal`; `Curriculo.contemDisciplina`; serviços de cadastro (`CursoService`, `DisciplinaService`, `AlunoService`, `ProfessorService`) e controllers por perfil (`SecretariaController`, `AlunoController`, `ProfessorController`); `MatriculaService.cancelar` e `listarAlunosPorDisciplina` passam a receber o usuário logado. |

### Projeto Spring Boot

O back-end está em [`backend/`](backend/) (Java 25, Spring Boot 4.0.10, Maven, Spring Data MongoDB). Ele contém as classes, os atributos e os *stubs* dos métodos do diagrama:

| Pacote | Conteúdo |
|--------|----------|
| `model` | `Usuario` (abstrata), `Aluno`, `Professor`, `Secretaria`, `Curso`, `Disciplina`, `Curriculo`, `PeriodoMatricula`, `Matricula` |
| `model.enums` | `Perfil`, `TipoMatricula`, `StatusMatricula`, `StatusDisciplina` |
| `repository` | Repositórios Spring Data MongoDB de cada coleção |
| `service` | `AutenticacaoService`, `MatriculaService`, `PeriodoMatriculaService`, `CurriculoService`, serviços de cadastro e a interface `SistemaCobrancas` |

| `controller` | `AutenticacaoController`, `SecretariaController`, `AlunoController` e `ProfessorController` (API REST) |
| `dto` | Objetos de entrada e saída da API (a senha nunca é devolvida) |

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
| Aluno | `GET /api/aluno/periodo` · `GET /api/aluno/disciplinas` | Período aberto e disciplinas oferecidas (com vagas) |
| Aluno | `GET/POST /api/aluno/matriculas` · `DELETE /api/aluno/matriculas/{id}` | Minhas matrículas, matricular e cancelar |
| Professor | `GET /api/professor/disciplinas` · `GET /api/professor/disciplinas/{id}/alunos` | Minhas disciplinas e alunos matriculados |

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

### Configuração (arquivo `backend/.env`)

Crie o arquivo `backend/.env` (ele **não** é enviado ao GitHub):

```properties
MONGODB_URI=mongodb+srv://<usuario>:<senha>@<cluster>.mongodb.net/sistema-matriculas?retryWrites=true&w=majority
JWT_SECRET=<texto aleatório com pelo menos 32 caracteres>
SENHA_INICIAL=<senha dos usuários iniciais>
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
1. **Secretaria:** cadastre cursos, professores, alunos e disciplinas → gere o currículo do semestre → abra o período de matrículas.
2. **Aluno:** matricule-se nas disciplinas (obrigatórias e optativas) e, se quiser, cancele alguma.
3. **Professor:** veja os alunos matriculados nas suas disciplinas.
4. **Secretaria:** encerre o período e veja quais disciplinas ficaram ativas (3 ou mais alunos) e quais foram canceladas.

**Testes automatizados:** `cd backend && mvn test`

---

## 🛠 Tecnologias Utilizadas

As seguintes ferramentas, frameworks e bibliotecas foram utilizados na construção deste projeto. Recomenda-se o uso das versões listadas (ou superiores) para garantir a compatibilidade.

### 💻 Front-end

* **Framework/Biblioteca:** [Ex: React v18, Vue.js v3, Angular v17]
* **Linguagem/Superset:** [Ex: TypeScript, JavaScript ES6+]
* **Estilização:** [Ex: Tailwind CSS, Sass, Styled Components, Material UI]
* **Gerenciamento de Estado:** [Ex: Redux Toolkit, Zustand, Context API]
* **Build Tool:** [Ex: Vite, Webpack]

### 🖥️ Back-end

* **Linguagem/Runtime:** [Ex: Java 17 (JDK), Node.js v20, Python 3.11]
* **Framework:** [Ex: Spring Boot 3.x, NestJS, Express, Django]
* **Banco de Dados:** [Ex: PostgreSQL, MySQL, MongoDB]
* **ORM / Query Builder:** [Ex: Hibernate/JPA, Prisma, TypeORM]
* **Autenticação:** [Ex: JWT, OAuth2, Spring Security]

### 📱 Mobile (Opcional)

* **Framework:** [Ex: React Native, Flutter, Kotlin Multiplatform]
* **Ferramentas:** [Ex: Expo, Android Studio, Xcode]

### ⚙️ Infraestrutura & DevOps

* **Containerização:** [Ex: Docker, Docker Compose]
* **Orquestração:** [Ex: Kubernetes (K8s)]
* **Cloud:** [Ex: AWS (EC2, RDS, S3), Vercel, Heroku, Google Cloud]
* **CI/CD:** [Ex: GitHub Actions, Jenkins, SonarQube]

---

## 🏗 Arquitetura

Descreva aqui a **arquitetura completa do sistema**, explicando como as camadas, módulos e componentes foram organizados. Informe também **por que** essa arquitetura foi escolhida e **quais problemas ela ajuda a resolver**.

Você pode incluir:

- **Visão geral da arquitetura** (ex.: camadas, módulos, microsserviços, monólito modular, hexagonal, MVC etc.)
- **Principais componentes** e o papel de cada um
- **Padrões de design adotados** (ex.: Repository, Service Layer, DTOs, Factory, Observer)
- **Fluxo de dados** entre as partes do sistema
- **Tecnologias utilizadas em cada camada**
- **Decisões arquiteturais importantes**
- **Trade-offs** ou limitações relevantes

### Exemplos de diagramas

Para melhor visualização e entendimento da estrutura do sistema, os diagramas principais estão organizados lado a lado.

| Diagrama de Arquitetura | Detalhe da Arquitetura |
| :---: | :---: |
| **Visão Geral (Macro)** | **Camada de Serviço (Micro)** |
| <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Diagrama de Visão Geral do Sistema" width="120px" height="120px"> | <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Diagrama de Componentes ou Serviço X" width="120px" height="120px"> |
| **Modelo de Dados (Entidades)** | **Fluxo de Autenticação** |
| <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Diagrama de Entidade-Relacionamento (DER)" width="120px" height="120px"> | <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Diagrama de Sequência de Login" width="120px" height="120px"> |
| **Infraestrutura (Cloud)** | **API Gateway (Rotas)** |
| <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Diagrama de Deploy na AWS/Vercel" width="120px" height="120px"> | <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Mapa de Endpoints da API" width="120px" height="120px"> |

---

## 🔧 Instalação e Execução

### Pré-requisitos
Certifique-se de que o usuário tenha o ambiente configurado.

* **Java JDK:** Versão **17** ou superior (Necessário para o **Back-end Spring Boot**)
* **Node.js:** Versão LTS (v18.x ou superior) (Necessário para o **Front-end React**)
* **Gerenciador de Pacotes:** npm ou yarn
* **Docker** (Opcional, mas **altamente recomendado** para rodar o Banco de Dados)

---

### 🔑 Variáveis de Ambiente

Crie arquivos `.env` específicos e/ou configure as variáveis de ambiente no seu sistema para cada parte da aplicação.

#### 1 Back-end (Spring Boot)

Configure estas variáveis como **variáveis de ambiente do sistema** ou em um arquivo de configuração do Spring (ex: `application.properties`/`application.yml`).

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `SERVER_PORT` | Porta onde o Back-end será executado. | `8080` |
| `SPRING_DATASOURCE_URL` | URL de conexão JDBC (PostgreSQL). | `jdbc:postgresql://localhost:5432/meubanco` |
| `SPRING_DATASOURCE_USERNAME` | Usuário do banco de dados. | `postgres` |
| `SPRING_DATASOURCE_PASSWORD` | Senha do banco de dados. | `senha-segura-123` |
| `JWT_SECRET` | Chave secreta para assinatura de tokens (Opcional). | `chave_super_segura_base64` |

#### 2 Front-end (React, Vite)

Crie um arquivo **`.env`** na raiz da pasta `/frontend` e use o prefixo `VITE_` (ou `REACT_APP_` se estiver usando CRA) para expor as variáveis ao *bundle* da aplicação.

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `VITE_API_URL` | URL base do endpoint do Backend Spring Boot. | `http://localhost:8080/api` |
| `VITE_EMAILJS_PUBLIC_KEY` | Chave pública para serviços de e-mail (Exemplo). | `sua_public_key_aqui` |
| `VITE_GOOGLE_MAPS_KEY` | Chave de API para serviços de mapas (Opcional). | `AIzaSy...` |

---

#### 3. Exemplos de Variáveis de Ambiente na Vercel

A Vercel permite configurar variáveis no painel (Project Settings > Environment Variables).
Aqui estão exemplos comuns utilizadas em aplicações front-end e full-stack:

---

##### **Exemplo 1 – Front-end com Next.js usando API externa**

```
NEXT_PUBLIC_API_URL=https://meu-backend.vercel.app/api
NEXT_PUBLIC_GOOGLE_ANALYTICS_ID=G-seu_google_analytics_id_aqui
```

---

##### **Exemplo 2 – Aplicação Full-stack (Next.js + Prisma + PostgreSQL)**

```
DATABASE_URL=postgresql://admin:senha-super-segura@ep-meu-banco.aws.neon.tech:5432/verceldb
NEXTAUTH_SECRET=uma_chave_muito_longa_e_segura
NEXTAUTH_URL=https://meu-sistema.vercel.app
```

---

##### **Exemplo 3 – Integração com APIs externas**

```
STRIPE_SECRET_KEY=sk_live_seu_stripe_key_aqui
OPENAI_API_KEY=sk-sua_openai_key_aqui
SENDGRID_API_KEY=SG.sua_sendgrid_key_aqui
```

---

##### **Exemplo 4 – Frontend com Vite (EmailJS)**

```
VITE_EMAILJS_SERVICE_ID=seu_service_id_aqui
VITE_EMAILJS_TEMPLATE_ID_FOR_ME=seu_template_id_for_me_aqui
VITE_EMAILJS_TEMPLATE_ID_FOR_SENDER=seu_template_id_for_sender_aqui
VITE_EMAILJS_PUBLIC_KEY=sua_public_key_aqui
```

> **Obs:** As variáveis de ambiente em projetos **Vite** precisam começar com `VITE_` para que o Vite as reconheça e as inclua no *bundle* do frontend; variáveis sem esse prefixo não ficam disponíveis no código do cliente.

---

Para adicionar essas variáveis:

1.  Acesse a página de Environment Variables do seu projeto no Vercel (ex.: `https://vercel.com/<seu-usuario>/<seu-projeto>/settings/environment-variables`)
2.  Clique em **"Add"** para adicionar cada variável com o nome e valor correspondente.

Alternativamente, se estiver desenvolvendo localmente, crie um arquivo **`.env.local`** dentro da pasta **`frontend`** do seu projeto com o seguinte conteúdo:

```
# Variável essencial para conectar ao Back-end Spring Boot rodando localmente (normalmente na porta 8080)
VITE_API_URL=http://localhost:8080/api

# Variáveis para integrações externas de serviço de e-mail
VITE_EMAILJS_SERVICE_ID=seu_service_id_aqui
VITE_EMAILJS_TEMPLATE_ID_FOR_ME=seu_template_id_for_me_aqui
VITE_EMAILJS_TEMPLATE_ID_FOR_SENDER=seu_template_id_for_sender_aqui
VITE_EMAILJS_PUBLIC_KEY=sua_public_key_aqui

# Outras chaves de serviço
VITE_GOOGLE_MAPS_KEY=AIzaSy...
```

> 💡 **Localização:** Garanta que este arquivo esteja em **`/frontend/.env.local`** para que o **Vite** consiga carregá-lo e disponibilizar as variáveis para o Front-end durante o desenvolvimento.

### 📦 Instalação de Dependências

Clone o repositório e instale as dependências.

1.  **Clone o Repositório:**

```bash
git clone <URL_DO_SEU_REPOSITÓRIO>
cd <pasta-do-projeto>
```

2.  **Instale as Dependências (Monorepo):**

Como o projeto está dividido, você precisa instalar as dependências separadamente para o Front-end (React, usando NPM/Yarn) e garantir que o Back-end (Spring Boot, usando Maven/Gradle Wrapper) tenha suas dependências resolvidas.

#### Front-end (React)

Acesse a pasta do Front-end e instale as dependências do Node.js:

```bash
cd frontend
npm install
# ou
yarn install
cd .. # Retorna para a raiz
```

#### Back-end (Spring Boot)

O Spring Boot utiliza o **Maven Wrapper** (`./mvnw`) ou **Gradle Wrapper** (`./gradlew`) para gerenciar dependências. Execute o comando de instalação/build limpo antes de rodar.

* **Usando Maven (`pom.xml`):**
    ```bash
    cd backend
    ./mvnw clean install
    cd ..
    ```

* **Usando Gradle (`build.gradle`):**
    ```bash
    cd backend
    ./gradlew clean build
    cd ..
    ```

---

### 💾 Inicialização do Banco de Dados (PostgreSQL)

O projeto utiliza **PostgreSQL**. A forma mais fácil de inicializar o banco é via Docker (para execução sem `docker-compose`):

1. **Rode o Container do PostgreSQL:**  
   (Certifique-se que o Docker está em execução)

```bash
docker run --name minha_db -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=senha-segura-123 -e POSTGRES_DB=nome_do_banco -p 5432:5432 -d postgres:16
```

2. **Execute as Migrações:**  
   O Back-end **Spring Boot** geralmente gerencia o schema do banco de dados automaticamente no startup (via Hibernate `ddl-auto`) ou utilizando ferramentas como **Flyway** ou **Liquibase**.

* **Se o Spring Boot gerencia o schema (padrão):** Nenhuma ação manual é necessária, basta rodar o Back-end (veja a próxima seção).
* **Se usar Flyway/Liquibase via Maven:**
    ```bash
    cd backend
    ./mvnw flyway:migrate
    # ou
    ./mvnw liquibase:update
    ```
---

### ⚡ Como Executar a Aplicação
Execute a aplicação em modo de desenvolvimento em **dois terminais separados**.

#### Terminal 1: Back-end (Spring Boot)

Inicie a API do Spring Boot. Ela tentará se conectar ao banco de dados rodando no Docker.

```bash
cd backend
./mvnw spring-boot:run
```
🚀 *O Back-end estará disponível em **http://localhost:8080**.*

---

#### Terminal 2: Front-end (React, Vite)

Inicie o servidor de desenvolvimento do Front-end.

```bash
cd frontend
npm run dev
# ou
yarn dev
```
🎨 *O Front-end estará disponível em **http://localhost:5173** (ou a porta configurada no Vite/CRA).*

---

#### 🐳 Execução Local Completa com Docker Compose (Incluindo Banco de Dados)

Para uma execução local que inclui o serviço de Back-end (**Spring Boot**), Front-end (**React**) e o banco de dados **PostgreSQL**, usaremos o **`docker-compose`** para orquestração.

Antes de tudo, certifique-se de que o **Docker Desktop** (no Mac/Windows) ou o **serviço Docker** (em Linux) está em execução.

- **No Mac/Windows**: basta abrir o aplicativo **Docker Desktop**.
- **No Linux**: rode o comando abaixo para iniciar o serviço:

```bash
sudo systemctl start docker
```

---

#### 📦 Passos para build, inicialização e execução

1. Acesse a pasta raiz do projeto (onde o arquivo `docker-compose.yml` está localizado):

```bash
cd /caminho/do/projeto/nome-do-projeto
```

2. Suba todos os serviços (Back-end, Front-end e Banco de Dados) definidos no `docker-compose.yml`:

```bash
docker-compose up --build -d
```

> [!NOTE]
> 💡 O parâmetro `--build` garante que as imagens mais recentes do projeto sejam geradas, e `-d` executa em segundo plano.

3. Verifique se os containers estão rodando:

```bash
docker ps
```

4. **Execute as Migrações do Banco de Dados:**
   O Back-end **Spring Boot** geralmente gerencia o schema do banco de dados (via Flyway/Liquibase ou Hibernate) na **inicialização do serviço**.

* **Verificação:** Se o serviço de Back-end (`backend` ou `api`) for o responsável pelas migrações, verifique os logs para confirmar se o processo foi concluído.
    ```bash
    docker logs <nome_do_container_backend>
    ```
* *Atenção:* O comando `npm run db:migrate` é exclusivo para Node.js e **não** deve ser usado.

5. Abra no navegador:
   O Front-end deve estar acessível na porta configurada no `docker-compose` (Exemplo: <http://localhost:3000> ou <http://localhost:5173>)

6. Para parar e remover todos os containers, redes e volumes (exceto volumes nomeados):

```bash
docker-compose down
```

✅ **Em resumo:** Usar **`docker-compose`** simplifica a execução do ambiente completo, isolando as dependências de **Java (Spring Boot)** e **Node.js (React)** e garantindo que o PostgreSQL esteja disponível.

---

## 🚀 Deploy
Instruções claras para deploy em produção.

1.  **Build do Projeto:**
    Execute o build separadamente para os dois artefatos (JAR para o Back-end e arquivos estáticos para o Front-end).

```bash
# 1. Build do Front-end (React/Vite) - Gera a pasta /dist com arquivos estáticos
cd frontend
npm run build

# 2. Build do Back-end (Spring Boot/Maven) - Gera o arquivo .jar executável em /target
cd ../backend
./mvnw clean package
```

2.  **Configuração do Ambiente de Produção:** Defina as variáveis de ambiente no seu provedor (e.g., Vercel, Railway, Heroku, DigitalOcean).

> 🔑 **Variáveis Cruciais:** Certifique-se de configurar as variáveis de **conexão com o banco de dados** (`SPRING_DATASOURCE_URL`, etc.) para o Back-end e a **URL da API de produção** (`VITE_API_URL`) para o Front-end.

3.  **Execução em Produção:**
    A forma de execução depende do seu provedor, mas geralmente envolve o seguinte:

```bash
# ☕ Execução do Back-end Spring Boot (Java JAR)
# Este comando inicia a API usando o artefato JAR gerado.
java -jar backend/target/nome-do-do-projeto-0.0.1-SNAPSHOT.jar

# 🟢 Execução do Front-end (React/Vite)
# O Front-end (arquivos estáticos) não é executado via Node, mas servido por um servidor web.
# Exemplo de servidor de arquivos estáticos (usando Nginx, Vercel, Netlify, etc.)
# Para simular a produção localmente ou rodar em uma VPS simples, use o pacote 'serve':
npm install -g serve
serve -s frontend/dist
```

---

## 📂 Estrutura de Pastas

Descreva o propósito das pastas principais.

```
.
├── .editorconfig                # ✍️ Padronização de estilo de código.
├── .env.local                   # 🔒 Variáveis SENSÍVEIS do ambiente LOCAL (não versionado).
├── .env.test                    # 🧪 Variáveis de ambiente para TESTES AUTOMATIZADOS.
├── .env.staging                 # ☁️ Variáveis de ambiente para STAGING/HOMOLOGAÇÃO.
├── .env.example                 # 🧩 Exemplo de TODAS as variáveis necessárias (sem valores sensíveis).
├── .gitignore                   # 🧹 Ignora arquivos/pastas não versionadas (.env, node_modules, target, etc.).
├── .vscode/                     # ⚙️ Configurações de ambiente da IDE (opcional).
├── .github/                     # 🤖 CI/CD (Actions), templates de Issues e Pull Requests.
├── README.md                    # 📘 Documentação principal do projeto.
├── CONTRIBUTING.md              # 🤝 Guia de contribuição.
├── LICENSE                      # ⚖️ Licença do projeto.
├── docker-compose.yml           # 🐳 Orquestração dos containers (front/back/db/etc).
├── docker-compose.override.yml  # 🐳 Configurações extras apenas para desenvolvimento.
│
├── /frontend                    # 📁 Aplicação React
│   ├── .env.example             # 🧩 Variáveis de ambiente do Front-end.
│   ├── Dockerfile               # 🐳 Docker build do Front-end.
│   ├── .eslintrc.js             # ✨ Regras do ESLint.
│   ├── .prettierrc              # 🎨 Configuração do Prettier.
│   ├── /public                  # 📂 Arquivos estáticos e index.html.
│   ├── /src                     # 📂 Código-fonte React
│   │   ├── /components          # 🧱 Componentes reutilizáveis (UI).
│   │   ├── /pages               # 📄 Páginas/rotas da aplicação.
│   │   ├── /services            # 🔌 Serviços e chamadas HTTP.
│   │   ├── /hooks               # 🎣 Hooks personalizados.
│   │   ├── /styles              # 🎨 Estilos globais, temas, Design System.
│   │   ├── /assets              # 🖼️ Recursos estáticos importados
│   │   │   ├── /images          # 🖼️ Imagens.
│   │   │   ├── /icons           # 💡 Ícones.
│   │   │   └── /fonts           # ✒️ Fontes personalizadas.
│   │   └── /utils               # 🛠️ Funções utilitárias.
│   ├── package.json             # 📦 Dependências e scripts.
│   └── yarn.lock / package-lock.json # 🔒 Lockfile das dependências.
│
├── /backend                     # 📁 Aplicação Spring Boot
│   ├── .env.example             # 🧩 Variáveis de ambiente do Back-end.
│   ├── Dockerfile               # 🐳 Docker build do Back-end.
│   │
│   ├── /src/main/java           # 📂 Código-fonte Java
│   │   └── /com/exemplo/app
│   │       ├── /controller      # 🎮 Endpoints REST.
│   │       ├── /service         # ⚙️ Regras e lógica de negócio.
│   │       ├── /repository      # 🗄️ Repositórios (JPA/Hibernate).
│   │       ├── /model           # 🧬 Entidades persistentes (JPA).
│   │       ├── /domain          # 🌐 Objetos de Domínio puro (sem anotações).
│   │       ├── /dto             # ✉️ Data Transfer Objects.
│   │       ├── /config          # 🔧 Configurações gerais (DB, Swagger, CORS, etc.).
│   │       ├── /exception       # 💥 Exceptions e handlers globais.
│   │       └── /security        # 🛡️ Autenticação e Autorização (Spring Security).
│   │
│   ├── /src/main/resources      # 📂 Recursos do Spring Boot
│   │   ├── application.yml         # ⚙️ Configuração principal da aplicação
│   │   ├── application-dev.yml     # 🧪 Configurações específicas do ambiente de DESENVOLVIMENTO
│   │   ├── application-prod.yml    # 🚀 Configurações específicas para PRODUÇÃO
│   │   ├── application-test.yml    # 🧪 Configurações usadas nos testes automatizados
│   │   ├── /static                # 🌐 Arquivos estáticos (HTML/CSS/JS).
│   │   ├── /templates             # 🖼️ Templates Thymeleaf/Freemarker.
│   │   ├── /messages              # 🌎 Arquivos de internacionalização (i18n).
│   │   └── /db                    # 💾 Scripts de banco usados pela aplicação
│   │       └── /migration         # 📜 Migrações do banco (Flyway/Liquibase).
│   │
│   ├── /src/test/java            # 🧪 Testes unitários e de integração.
│   └── pom.xml / build.gradle    # 🛠️ Build e dependências.
│
├── /scripts                      # 📜 Scripts de automação
│   ├── dev.sh                    # 🚀 Ambiente de desenvolvimento completo.
│   ├── build_all.sh              # 🛠️ Build geral (front + back).
│   └── deploy.sh                 # ☁️ Deploy em produção/homologação.
│
├── /docs                         # 📚 Documentação, arquitetura, modelos C4, Swagger/OpenAPI.
└── /tests                        # 🧪 Testes End-to-End (Cypress/Playwright).
```

---

## 🎥 Demonstração

Use GIFs e prints para mostrar o projeto em ação.  

> [!WARNING]
> Dê preferência a hospedar suas imagens em um **CDN** (Content Delivery Network) ou no **GitHub Pages** para garantir que elas carreguem rapidamente e não quebrem. Saiba mais sobre o GitHub Pages clicando [aqui](https://github.com/joaopauloaramuni/joaopauloaramuni.github.io).

### 📱 Aplicativo Mobile

- GIF de demonstração (exemplo de fluxo de usuário):  

| Demonstração 1 | Demonstração 2 | Demonstração 3 | Demonstração 4 |
|----------------|----------------|----------------|----------------|
| <img src="https://joaopauloaramuni.github.io/image/fundo_mobile_engsoft.jpeg" alt="Demonstração 1" height="400"> | <img src="https://joaopauloaramuni.github.io/image/fundo_mobile_engsoft.jpeg" alt="Demonstração 2" height="400"> | <img src="https://joaopauloaramuni.github.io/image/fundo_mobile_engsoft.jpeg" alt="Demonstração 3" height="400"> | <img src="https://joaopauloaramuni.github.io/image/fundo_mobile_engsoft.jpeg" alt="Demonstração 4" height="400"> |
| _Sua gif aqui_ | _Sua gif aqui_ | _Sua gif aqui_ | _Sua gif aqui_ |

Para melhor visualização, as telas principais estão organizadas lado a lado.

| Tela | Captura de Tela |
| :---: | :---: |
| **Tela Inicial (Home)** | **Tela de Perfil / Settings** |
| <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela 1 do Mobile" width="120px" height="120px"> | <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela 2 do Mobile" width="120px" height="120px"> |
| **Tela de Cadastro** | **Tela de Lista / Detalhes** |
| <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela 3 do Mobile" width="120px" height="120px"> | <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela 4 do Mobile" width="120px" height="120px"> |

### 🌐 Aplicação Web

Para melhor visualização, as telas principais estão organizadas lado a lado.

| Tela | Captura de Tela |
| :---: | :---: |
| **Página Inicial (Home)** | **Página de Login** |
| <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela Inicial da Aplicação Web" width="120px" height="120px"> | <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela de Login" width="120px" height="120px"> |
| **Cadastro de Clientes** | **Cadastro de Produtos** |
| <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela de Cadastro de Clientes" width="120px" height="120px"> | <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela de Cadastro de Produtos" width="120px" height="120px"> |
| **Dashboard (Visão Geral)** | **Página Admin / Configurações** |
| <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela de Dashboard" width="120px" height="120px"> | <img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" alt="Tela Administrativa" width="120px" height="120px"> |

### 💻 Exemplo de Saída no Terminal (para Back-end, API, CLI)

Caso o projeto seja focado em serviços de Back-end (API, microserviço, CLI), utilize esta seção para demonstrar a interação com o sistema e a resposta esperada.

#### 1. Demonstração da API (Exemplo com cURL)

Mostra uma chamada simples para um endpoint da API (ex: GET de listagem).

```bash
# Chama o endpoint de listagem de usuários com o token de autenticação
curl -X GET 'http://localhost:3000/api/v1/users' \
     -H 'Authorization: Bearer <seu-jwt-token>'
```

**Saída Esperada:**
```json
{
  "total": 2,
  "users": [
    {
      "id": "1a2b3c",
      "name": "Prof. Aramuni",
      "email": "contato@exemplo.com",
      "status": "active"
    },
    {
      "id": "4d5e6f",
      "name": "Colaborador Teste",
      "email": "teste@exemplo.com",
      "status": "inactive"
    }
  ]
}
```

---

#### 2. Demonstração de Execução de CLI/Script

Mostra como executar uma ferramenta de linha de comando ou um script de manutenção do projeto (ex: rodar migrações ou um job agendado).

```bash
# Executa a ferramenta de validação de Schema
npm run cli validate:schema --target=production
```

**Saída Esperada:**
```text
[INFO] Iniciando validação do banco de dados...
[SUCCESS] 15/15 tabelas verificadas.
[WARNING] Coluna 'descricao' na tabela 'produtos' é nullable.
[SUCCESS] Validação concluída. Nenhum erro crítico encontrado.
Tempo de execução: 1.25s
```

---

## 🧪 Testes

### Testes Unitários e de Integração
Para rodar os testes da unidade e integração:

```
npm run test
```
*Ferramenta utilizada: Jest, Vitest, Mocha, etc.*

### Testes End-to-End (E2E)
Para rodar os testes de ponta a ponta (E2E):

```
npm run test:e2e
```
*Ferramenta utilizada: Cypress, Playwright, Selenium, etc.*

---

## 🔗 Documentações utilizadas

Liste aqui links para documentação técnica, referências de bibliotecas complexas ou guias de estilo que foram cruciais para o projeto.

* 📖 **Framework/Biblioteca (Front-end):** [Documentação Oficial do **React**](https://react.dev/reference/react)
* 📖 **Build Tool (Front-end):** [Guia de Configuração do **Vite**](https://vitejs.dev/config/)
* 📖 **Framework (Back-end):** [Documentação Oficial do **Spring Boot**](https://docs.spring.io/spring-boot/docs/current/reference/html/)
* 📖 **Containerização:** [Documentação de Referência do **Docker**](https://docs.docker.com/)
* 📖 **Guia de Estilo:** [**Conventional Commits** (Padrão de Mensagens)](https://www.conventionalcommits.org/en/v1.0.0/)
* 📖 **Documentação Interna:** [Design System do Projeto](./docs/design-system.md)

---

## 👥 Autores
Liste os principais contribuidores. Você pode usar links para seus perfis.

| 👤 Nome | 🖼️ Foto | :octocat: GitHub | 💼 LinkedIn | 📤 Gmail |
|---------|----------|-----------------|-------------|-----------|
| Cesar Lacerda  | <div align="center"><img src="https://joaopauloaramuni.github.io/image/aramunilogo.png" width="70px" height="70px"></div> | <div align="center"><a href="https://github.com/Cesarlac"><img src="https://joaopauloaramuni.github.io/image/github6.png" width="50px" height="50px"></a></div> | <div align="center"><a href="https://www.linkedin.com/in/user1"><img src="https://joaopauloaramuni.github.io/image/linkedin2.png" width="50px" height="50px"></a></div> | <div align="center"><a href="mailto:user1@gmail.com"><img src="https://joaopauloaramuni.github.io/image/gmail3.png" width="50px" height="50px"></a></div> |

> [!TIP]
> 💡 **Dica:** Escolha uma foto profissional, preferencialmente de rosto, evitando imagens com baixa qualidade, filtros excessivos ou elementos distrativos.

---

## 🤝 Contribuição
Guia para contribuições ao projeto.

1.  Faça um `fork` do projeto.
2.  Crie uma branch para sua feature (`git checkout -b feature/minha-feature`).
3. Commit suas mudanças (`git commit -m 'feat: Adiciona nova funcionalidade X'`). **(Utilize [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/))**
4.  Faça o `push` para a branch (`git push origin feature/minha-feature`).
5.  Abra um **Pull Request (PR)**.

> [!IMPORTANT]
> 📝 **Regras:** Por favor, verifique o arquivo [`CONTRIBUTING.md`](./CONTRIBUTING.md) para detalhes sobre nosso guia de estilo de código e o processo de submissão de PRs.

---

## 🙏 Agradecimentos
Em ambiente acadêmico, citar fontes e inspirações é crucial (integridade acadêmica). Em ambiente profissional, mostra humildade e conexão com a comunidade.

Gostaria de agradecer aos seguintes canais e pessoas que foram fundamentais para o desenvolvimento deste projeto:

* [**Engenharia de Software PUC Minas**](https://www.instagram.com/engsoftwarepucminas/) - Pelo apoio institucional, estrutura acadêmica e fomento à inovação e boas práticas de engenharia.
* [**Prof. Dr. João Paulo Aramuni**](https://github.com/joaopauloaramuni) - Pelos valiosos ensinamentos sobre **Arquitetura de Software** e **Padrões de Projeto**.
* [**Fernanda Kipper**](https://www.instagram.com/kipper.dev/) - Pelos valiosos ensinamentos em **Desenvolvimento Web**, **DevOps** e melhores práticas em **Front-end**.
* [**Rodrigo Branas**](https://branas.io/) - Pela didática excepcional em **Clean Architecture** e **Clean Code**.
* [**Código Fonte TV**](https://codigofonte.tv/) - Pelo vasto conteúdo e cobertura de notícias, tutoriais e apoio à comunidade de **Desenvolvimento Web**.

---

## 📄 Licença

Este projeto é distribuído sob a **[Licença MIT](https://github.com/joaopauloaramuni/laboratorio-de-desenvolvimento-de-software/blob/main/LICENSE)**.

---
