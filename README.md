# Astéria Sell-Out · Coleta de dados de vendas entre varejo e indústria

Aplicação **full stack** feita para o **Challenge FIAP 2025 (Astéria)**: o varejista registra suas vendas (*sell-out*) em um formulário web e a indústria acompanha esses dados em um dashboard. Front-end em **React**, API REST em **Java** e banco **Oracle**.

## Sobre o projeto

A **Astéria** trouxe um problema real do mercado: a indústria tem dificuldade de saber **o que o varejo realmente vende** ao consumidor final (*sell-out*). Sem esses dados, campanhas, reposição de estoque e previsões de demanda ficam no escuro.

Este projeto resolve a coleta de forma simples:

| Parte | O que faz |
|---|---|
| **Formulário do Varejista** | O varejista escolhe o produto, informa a data, a quantidade e (opcionalmente) o valor da venda. Os produtos vêm da API. |
| **Dashboard da Indústria** | Mostra os indicadores (registros, unidades e valor total vendido) e os últimos registros de sell-out. |
| **API REST** | Recebe e lista os dados de sell-out e o catálogo de produtos, gravando tudo no Oracle. |

---

## Arquitetura

```mermaid
flowchart LR
    U([Navegador]) --> WEB[asteria-web<br/>React + Vite<br/>localhost:5173]
    WEB -- "fetch (JSON)<br/>GET /produtos<br/>GET e POST /dados-sellout" --> API[asteria-api<br/>Java 17 + Jersey JAX-RS<br/>localhost:8080]
    API -- "JDBC" --> DB[(Oracle)]
```

**Tecnologias:** React 19 · Vite · React Router · Bootstrap 5 · Java 17 · Jersey (JAX-RS) com Grizzly · JDBC · Oracle · Maven

### Como o front-end foi organizado

| Decisão | Como ficou | Por quê |
|---|---|---|
| **Rotas** | `createBrowserRouter` com um layout (`App`: Navbar fixa + `Outlet`) e duas rotas filhas | Navegação sem recarregar a página e um só lugar para o layout comum |
| **Estado** | `useState` em cada página: dados do servidor, campos do formulário e um objeto `status` (`loading`, `error`, `success`) | Os dados não são compartilhados entre telas, então Context/Redux seriam complexidade sem ganho |
| **Dados derivados** | Totais do dashboard calculados com `reduce` na renderização e um `Map` id → nome do produto | Evita estado duplicado ou desatualizado |
| **Chamadas assíncronas** | `useEffect` + `async/await` ao abrir a página; `POST` no envio do formulário | Fluxo simples e previsível |
| **Erros** | Confere `response.ok` (o `fetch` não falha sozinho em 4xx/5xx), mostra alerta de erro/sucesso e desabilita o botão durante o envio | O usuário sempre sabe o que aconteceu e não envia duas vezes |
| **Endereço da API** | Centralizado em `src/utils/api.ts` | Trocar o servidor muda um arquivo só |

No back-end, um filtro de **CORS** responde ao *preflight* (`OPTIONS`) para o front em `localhost:5173` conseguir chamar a API.

---

## Endpoints da API

| Método | Rota | O que faz | Respostas |
|---|---|---|---|
| `GET` | `/produtos` | Lista os produtos | **200** · 500 |
| `GET` | `/produtos/{id}` | Busca um produto | **200** · 404 · 500 |
| `GET` | `/dados-sellout` | Lista as vendas (mais recentes primeiro) | **200** · 500 |
| `POST` | `/dados-sellout` | Registra uma venda | **201** · 500 |

Exemplo de `POST /dados-sellout`:
```json
{
  "idVarejista": 1,
  "idProduto": 1,
  "quantidadeVendida": 12,
  "valorTotalVenda": 120.50,
  "dataVenda": "2025-10-31"
}
```
`valorTotalVenda` é opcional e, sem `dataVenda`, a API usa a data de hoje. O registro é gravado com `metodoColeta = FORMULARIO_WEB`.

---

## Pré-requisitos

- **Java 17** ou mais recente e **Maven** (ou IntelliJ IDEA, que já traz o Maven)
- **Node.js 18** ou mais recente
- Acesso a um banco **Oracle** (o da FIAP ou um local) e o **Oracle SQL Developer**

---

## Como rodar

**1. Baixe o projeto**
```powershell
git clone https://github.com/alefaria577/asteria-sellout.git
cd asteria-sellout
```

**2. Crie o banco**

No Oracle SQL Developer, abra uma conexão com o seu usuário e execute o script [`database/integracao_banco.sql`](database/integracao_banco.sql) inteiro (F5). Ele cria as tabelas, as sequences e os dados de teste (indústria, varejista e produto com ID 1).

**3. Informe o acesso ao banco** (no mesmo terminal em que vai rodar a API)
```powershell
$env:DB_USER = "seu_usuario"
$env:DB_PASSWORD = "sua_senha"
# Opcional: outro banco (o padrão é o Oracle da FIAP)
# $env:DB_URL = "jdbc:oracle:thin:@localhost:1521:xe"
```

| Variável | Para que serve |
|---|---|
| `DB_USER` | Usuário do Oracle |
| `DB_PASSWORD` | Senha do Oracle |
| `DB_URL` | Endereço JDBC (opcional; padrão `jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl`) |

> As credenciais ficam só na sua máquina e nunca vão para o Git. No IntelliJ, coloque as variáveis em *Run* → *Edit Configurations* → *Environment variables*.

**4. Suba a API**
```powershell
cd asteria-api
mvn compile exec:java
```
Ou abra a pasta `asteria-api` no IntelliJ e rode `Main.java`. A API fica em **http://localhost:8080** (teste: http://localhost:8080/produtos).

**5. Suba o front-end** (em outro terminal)
```powershell
cd asteria-web
npm install
npm run dev
```
Abra **http://localhost:5173**.

### Testando o fluxo

1. Em **Formulário Varejista**, escolha o produto, preencha a quantidade e clique em **Enviar Dados**.
2. Abra **Dashboard Indústria**: o registro aparece na tabela e os totais são atualizados.

---

## Estrutura

```
asteria-api/          API REST em Java (Maven)
  src/main/java/br/com/asteria/sellout/
    Main.java         sobe o servidor Grizzly em localhost:8080
    config/           filtro de CORS
    resource/         endpoints (DadoSelloutResource, ProdutoResource)
    dao/              acesso ao banco com JDBC
    dto/              objetos de entrada e saída da API
    model/            entidades (Produto, DadoSellout, Varejista, Industria, Usuario)
    factory/          conexão com o Oracle (lida das variáveis de ambiente)
    exception/        exceções da aplicação
asteria-web/          front-end React + Vite
  src/
    main.jsx          rotas (createBrowserRouter)
    App.jsx           layout: Navbar + Outlet
    components/       Navbar
    pages/            formulario-varejista.jsx e dashboard-industria.jsx
    utils/api.ts      endereço da API
database/
  integracao_banco.sql   tabelas, sequences e dados de teste
```

---

## Observações

| Sintoma | Solução |
|---|---|
| Tela mostra **"Erro: Failed to fetch"** | A API não está rodando: faça o passo 4 e atualize a página |
| Erro de **CORS** no console do navegador | Rode o front em `localhost:5173` (porta padrão do Vite), que é a origem liberada no `CORSFilter` |
| API responde **500** com `ORA-01017` | Usuário ou senha do Oracle errados: confira `DB_USER` e `DB_PASSWORD` |
| API responde **500** com tabela inexistente (`ORA-00942`) | O script do passo 2 não foi executado com esse usuário |
| Formulário sem produtos | Rode a seção de dados iniciais do script SQL |
| `port 8080 already in use` | Outro programa usa a porta 8080: feche-o ou troque `BASE_URI` em `Main.java` e `API_URL` em `src/utils/api.ts` |

---

## Integrantes

Projeto desenvolvido em grupo para o Challenge FIAP 2025 (Engenharia de Software, 2º ano):

| Integrante |
|---|
| Alexandre Silva de Faria |
| Arthur Tavares Arraes |
| Luiz Guilherme Pereira |
| Vinicius Monteiro Pina |
| Vitor Calandrim Lima |

🎥 **Vídeo do pitch:** https://youtu.be/swujzsGfqbE
