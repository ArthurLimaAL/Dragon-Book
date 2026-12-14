# Dragon-Book

API Spring Boot (back-end) conectada ao banco PostgreSQL do Supabase.

O usuário pesquisa por **nome**, **elemento**, **raridade**, **número** e **fonte** (loja,
evento ou procriação), e a API devolve o dragão com **nome, elementos, fontes, raridade,
foto de perfil e descrição**.

## Como conectar no Supabase

1. Copie o arquivo `.env.example` para um arquivo chamado `.env` na raiz do projeto (`demo/`).
2. Abra o [projeto no Supabase](https://supabase.com/dashboard/project/mhpopcjdxkbvdbtcacyj) e clique em **Connect**.
3. Escolha **Session pooler** (porta `5432`) e a aba **JDBC**. Não use o Transaction pooler (porta `6543`), porque o Hibernate precisa de prepared statements.
4. Copie a URL JDBC **inteira** que o Supabase mostra e cole no seu `.env`, no lugar da linha de exemplo. Não monte a URL na mão trocando pedaços: o host muda de projeto para projeto (pode ser `aws-0-...`, `aws-1-...`, outra região...). Substitua só a senha e acrescente `&sslmode=require` no final, se a URL copiada ainda não tiver isso.
   - Se você não lembra a senha, dá para redefinir em **Project Settings > Database** no Supabase.
   - Confira que o arquivo se chama exatamente `.env` (não `.env.txt`) e está na pasta `demo/`, ao lado do `pom.xml`.
5. Rode a aplicação:

```powershell
# Windows (PowerShell)
.\mvnw.cmd spring-boot:run
```

```bash
# Linux/macOS
./mvnw spring-boot:run
```

Se a conexão com o Supabase não estiver configurada, a aplicação para na hora e explica o que corrigir, em vez de mostrar só o erro genérico do Maven.

### Rodar sem o Supabase (perfil local)

Para testar a API sem depender do banco, suba com o perfil `local`: ele usa um banco H2 em memória, já com os dragões de exemplo. Os dados somem quando a aplicação para.

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
```

O `application.properties` lê a variável `SUPABASE_DB_URL` do `.env`, então a senha nunca entra no GitHub. O arquivo `.env` já está no `.gitignore`.

Quando for publicar o app em algum serviço, cadastre a mesma variável `SUPABASE_DB_URL` nas variáveis de ambiente de lá, em vez de enviar o `.env`.

## Endpoints

Base: `http://localhost:8080/api/dragons`

| Método | Caminho | O que faz |
| --- | --- | --- |
| `GET` | `/api/dragons` | Busca dragões. Todos os filtros são opcionais e combináveis. |
| `GET` | `/api/dragons/opcoes` | Lista os elementos, raridades e fontes aceitos (para montar os filtros no front). |
| `GET` | `/api/dragons/{id}` | Busca um dragão pelo id. |
| `POST` | `/api/dragons` | Cadastra um dragão. |
| `PUT` | `/api/dragons/{id}` | Atualiza um dragão. |
| `DELETE` | `/api/dragons/{id}` | Remove um dragão. |

### Filtros da busca

| Parâmetro | Exemplo | Observação |
| --- | --- | --- |
| `nome` | `?nome=ign` | Procura o trecho no nome, ignorando maiúsculas/minúsculas. |
| `elemento` | `?elemento=fogo` | Aceita `fogo`, `Fogo`, `FOGO` ou `agua` (sem acento). |
| `raridade` | `?raridade=lendario` | Aceita `lendario`, `Lendário`, `LENDARIO`... |
| `fonte` | `?fonte=loja` | Aceita `loja`, `evento`, `procriacao` (sem acento)... |
| `numero` | `?numero=3` | Número exato do dragão no livro. |

```bash
# todos os dragões
curl http://localhost:8080/api/dragons

# busca combinando filtros
curl "http://localhost:8080/api/dragons?elemento=agua&raridade=raro"

# cadastro
curl -X POST http://localhost:8080/api/dragons \
  -H "Content-Type: application/json" \
  -d '{"nome":"Fumarel","elementos":["FOGO","AR"],"fontes":["LOJA","PROCRIACAO"],"raridade":"epico","numero":10, "fotoPerfil":"https://exemplo.com/fumarel.png","descricao":"Dragão feito de fumaça."}'
```

Resposta da busca (lista, na ordem do número):

```json
[
  {
    "id": 1,
    "nome": "Ignis",
    "elementos": ["FOGO"],
    "fontes": ["LOJA"],
    "raridade": "COMUM",
    "numero": 1,
    "fotoPerfil": "https://exemplo.com/ignis.png",
    "descricao": "Filhote agitado que vive perto de vulcões."
  }
]
```

Erros seguem sempre o mesmo formato, com mensagens em português:

```json
{
  "momento": "2026-12-13T13:00:02Z",
  "status": 400,
  "mensagem": "Elemento inválido: 'fumaca'. Valores aceitos: Fogo, Água, Terra, Ar, Gelo, Metal, Natureza, Magia, Luz, Trevas, Guerra, Sonho, Felicidade, Beleza, Caos.",
  "caminho": "/api/dragons"
}
```

- `400` dados inválidos (campos vazios, elemento/raridade/fonte desconhecidos)
- `404` dragão não encontrado
- `409` número de dragão repetido

## Tabelas criadas no Supabase

O `spring.jpa.hibernate.ddl-auto=update` cria (e mantém) tudo automaticamente:

- `dragons` — `id`, `nome`, `raridade`, `numero` (único), `foto_perfil`, `descricao`
- `dragon_elementos` — uma linha por dragão: `dragon_id` + `elemento` + `elemento_2` (segundo elemento, se houver)
- `dragon_fontes` — uma linha por dragão: `dragon_id` + `fonte` + `fonte_2` (segunda fonte, se houver)

## Elementos, raridades e fontes

Os valores ficam em `Elemento.java`, `Raridade.java` e `Fonte.java`. Para acrescentar um elemento
novo (ex.: `VENENO("Veneno")`), basta adicionar a constante: a validação, a busca e o
endpoint `/opcoes` passam a aceitá-lo automaticamente.

## Dados de exemplo

Para já ver a API com dados, suba com o seed ligado (só roda se a tabela estiver vazia):

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments=--app.seed.enabled=true
```

## Testes

Os testes usam H2 em memória (não tocam no Supabase):

```bash
./mvnw test
```

## Front-end (wiki-dragoes)

A pasta `wiki-dragoes/` é o front-end (HTML, CSS e JavaScript puros, sem
build). Ela busca os dragões e as opções de filtro direto na API
(`GET /api/dragons` e `GET /api/dragons/opcoes`), então não há lista de
dragões escrita no código do front: cadastrou no banco, aparece na wiki.

Para usar:

1. Suba o back-end (passos acima) e deixe ele rodando na porta 8080.
2. Abra `wiki-dragoes/index.html` no navegador (ou use a extensão Live
   Server do VS Code na pasta `wiki-dragoes/`).
3. Clique em COMEÇAR: a busca carrega os dragões do Supabase via API.

Se a página disser que não conseguiu falar com a API, quase sempre é o
back-end parado. A foto de cada dragão é procurada em
`wiki-dragoes/imagens/` pelo nome guardado em `fotoPerfil` (ou usa a URL,
se `fotoPerfil` for um endereço completo); enquanto a imagem não existir,
a wiki mostra um desenho colorido no lugar.
