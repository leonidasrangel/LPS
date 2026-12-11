# Cpoint – Sistema de Ponto Eletrônico

Sistema desktop para controlar o trabalho remoto de funcionários: registro de ponto, tarefas e projetos, relatórios de horas, comunicação interna e feedback. Ele tem login e permissões diferentes para administrador e funcionário.

Trabalho prático 2026 da disciplina **LPS**, tema 6 – *Sistema de Controle de Trabalho Remoto*.
Equipe: **Rangel Leônidas Silva** e **Erick de Paula Silva**.

---

## Funcionalidades

**Funcionário**
- Registrar o ponto com um único botão: o sistema decide se a batida é entrada ou saída e não aceita duas batidas em menos de 60 segundos
- Consultar as batidas do dia e o histórico
- Ver as próprias tarefas e projetos
- Enviar feedback ao administrador, com opção de envio anônimo
- Ler os avisos do mural
- Trocar a senha e a foto de perfil
- Lembrar o login na próxima entrada e pedir uma nova senha ao administrador

**Administrador**, além de tudo o que o funcionário faz:
- Painel com os totais do sistema, quem está trabalhando agora e as batidas do dia
- Cadastro de usuários (com carga horária semanal), equipes, tarefas e projetos
- Relatórios de horas trabalhadas no mês, de tarefas por funcionário e de projetos por situação
- Exportação das batidas do mês em **PDF** ou **CSV**
- Atendimento dos pedidos de nova senha, com geração de senha temporária
- Leitura dos feedbacks e publicação de avisos

**Em todas as tabelas:** campo de busca (por nome na maioria das telas) e paginação de 10 em 10 registros.

![Diagrama de casos de uso](Caso-de-uso/caso-de-uso-cpoint_1.png)

---

## Tecnologias

| Item | Tecnologia |
|---|---|
| Linguagem | Java 17 |
| Interface | Swing (telas montadas no NetBeans 24) |
| Tema visual | FlatLaf 3.7 com a fonte Roboto, visual inspirado no Material Dashboard (cores, sombras e cabeçalhos em `view/Theme.java`) |
| Build | Maven |
| Persistência | JPA com Hibernate 7.4 |
| Banco de dados | PostgreSQL (driver JDBC 42.7) |
| Arquivos PDF | OpenPDF 2.0.3 |
| Processo | Scrum, com versionamento no Git/GitHub |

---

## Arquitetura

O código segue os padrões **MVC**, **DAO** e **Singleton**:

- **View** (`view`): as telas. Elas só chamam a controller e nunca acessam o banco direto.
- **Controller** (`controller`): as regras de negócio, por exemplo a alternância entre entrada e saída, o cálculo das horas e as permissões.
- **Model** (`model`): as entidades JPA, que viram as tabelas do banco.
- **DAO** (`dao`): o acesso ao banco com `EntityManager`. Cada operação abre e fecha a sua conexão.
- **Singleton** (`util/JPAUtil`): uma única `EntityManagerFactory`, reaproveitada por todos os DAOs.

```
Cpoint/
├── pom.xml
├── database.properties.example   → copie para database.properties (veja "Como executar")
└── src/main/
    ├── java/com/mycompany/cpoint/
    │   ├── Cpoint.java       ponto de entrada (cria o administrador padrão e abre o login)
    │   ├── view/             telas Swing (JFrame Forms do NetBeans) e o tema visual (Theme)
    │   ├── controller/       regras de negócio
    │   ├── model/            entidades JPA e objetos dos relatórios
    │   ├── dao/              acesso ao banco (BaseDAO e um DAO por entidade)
    │   ├── validation/       validação dos formulários
    │   ├── export/           geração dos arquivos PDF e CSV
    │   ├── exception/        exceções do sistema
    │   ├── util/             JPAUtil (Singleton), sessão do usuário e formatação
    │   └── resources/        ícones das telas
    └── resources/META-INF/persistence.xml
```

![Arquitetura MVC](Diagrama-Classe/arquitetura-mvc-cpoint_1.png)

---

## Como executar

### 1. Pré-requisitos
- JDK 17
- Apache NetBeans 24, que já traz o Maven
- PostgreSQL instalado e rodando em `localhost:5432`

### 2. Criar o banco de dados
No pgAdmin (Query Tool) ou no `psql`, conectado como `postgres`, rode:

```sql
CREATE USER cpoint_app WITH PASSWORD 'escolha_uma_senha';
CREATE DATABASE cpoint OWNER cpoint_app;
```

As tabelas são criadas pelo próprio sistema na primeira execução (Hibernate com `hbm2ddl.auto = update`).

### 3. Configurar a senha do banco
Dentro da pasta `Cpoint`, copie o arquivo `database.properties.example` para `database.properties` e coloque a senha escolhida no passo 2:

```properties
db.password=escolha_uma_senha
```

O `database.properties` está no `.gitignore`, então a senha **não vai** para o GitHub.

### 4. Rodar
- **No NetBeans:** *File → Open Project*, escolha a pasta `Cpoint`, depois *Clean and Build* e *Run*. A classe principal é `com.mycompany.cpoint.Cpoint`.
- **Pelo terminal:** dentro da pasta `Cpoint`, rode `mvn clean compile exec:java`.

### 5. Primeiro acesso
Se o banco estiver vazio, o sistema cria um **administrador padrão** (usuário `admin`) e mostra a senha na tela. Entre com ele e troque a senha em *menu do perfil → Change password*. Depois, cadastre os funcionários em *Register User*.

---

## Documentação

| Documento | Arquivo |
|---|---|
| Documento de Requisitos (24 RF, 13 NF e 21 casos de uso) | [Documentos/Documento-de-Requisitos-Cpoint.docx](Documentos/Documento-de-Requisitos-Cpoint.docx) |
| Diagrama de casos de uso | [Caso-de-uso](Caso-de-uso) |
| Diagrama de classes | [Diagrama-Classe/diagrama-classes-cpoint_1.png](Diagrama-Classe/diagrama-classes-cpoint_1.png) |
| Diagrama da arquitetura MVC | [Diagrama-Classe/arquitetura-mvc-cpoint_1.png](Diagrama-Classe/arquitetura-mvc-cpoint_1.png) |
| Diagramas de sequência (login, registrar ponto e relatório de horas) | [Diagrama-Sequencia](Diagrama-Sequencia) |
| Modelo Entidade-Relacionamento | [Modelo-ER/modelo-er-cpoint.png](Modelo-ER/modelo-er-cpoint.png) |
| Product Backlog | [Scrum/5 - Product Backlog - Cpoint.docx](Scrum/5%20-%20Product%20Backlog%20-%20Cpoint.docx) |
| Sprint Backlog (planilha com todas as sprints e o burndown) | [Scrum/5 - Sprint Backlog - Cpoint.xlsx](Scrum/5%20-%20Sprint%20Backlog%20-%20Cpoint.xlsx) |
| Sprint Backlog de cada sprint | [Scrum](Scrum) |

Os arquivos `.drawio` de cada pasta são as versões editáveis dos diagramas (abrem em [diagrams.net](https://app.diagrams.net)).

---

## Sprints

| Sprint | Ponto de controle | Entregas |
|---|---|---|
| 1 | p1 | Repositório no GitHub e diagrama de caso de uso |
| 2 | p2 | Diagrama de classes e telas do sistema (views) |
| 3 | p3 | Controllers dos cadastros e padrão de tela com grid |
| 4 | p4 | Persistência com JPA/Hibernate e PostgreSQL |
| 5 | p5 | Login, perfis de acesso, sessão e administrador padrão |
| 6 | p6 | Regras de negócio: ponto, membros, painel, perfil, relatórios, exportação e recuperação de senha |
| 7 | p7 | Feedback, mural de avisos e toda a documentação |
| 8 | p8 | Acabamentos e apresentação (em andamento) |

Os commits seguem o padrão `Sprint NN - tipo: descrição`.

---

## Convenções do código

- Nomes de classes, métodos, variáveis e mensagens do sistema em inglês.
- Sem expressões lambda, referências a método e operador ternário. Os laços usam `for` com índice, uma regra combinada com o professor.
- Validações reunidas em uma única mensagem, mostrando todos os campos com problema.

---

## Limitações conhecidas

- No cálculo das horas previstas, os feriados contam como dias úteis.
- Jornadas que passam da meia-noite não são tratadas.
- A senha temporária gerada pelo administrador não obriga o funcionário a trocá-la no primeiro acesso.

---

## Equipe

- **Rangel Leônidas Silva**
- **Erick de Paula Silva**
