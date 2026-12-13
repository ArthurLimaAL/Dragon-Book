# Dragon-Book

Aplicação Spring Boot conectada ao banco PostgreSQL do Supabase.

## Como conectar no Supabase

1. Copie o arquivo `.env.example` para um arquivo chamado `.env` na raiz do projeto.
2. Abra o [projeto no Supabase](https://supabase.com/dashboard/project/mhpopcjdxkbvdbtcacyj) e clique em **Connect**.
3. Escolha **Session pooler** (porta `5432`) e a aba **JDBC**. Não use o Transaction pooler (porta `6543`), porque o Hibernate precisa de prepared statements.
4. No seu `.env`, troque `SUA-REGIAO` pela região que aparece na URL do Supabase e `SUA-SENHA-DO-BANCO` pela senha do banco.
   - Se você não lembra a senha, dá para redefinir em **Project Settings > Database** no Supabase.
5. Rode a aplicação:

```bash
./mvnw spring-boot:run
```

O `application.properties` lê a variável `SUPABASE_DB_URL` do `.env`, então a senha nunca entra no GitHub. O arquivo `.env` já está no `.gitignore`.

Quando for publicar o app em algum serviço, cadastre a mesma variável `SUPABASE_DB_URL` nas variáveis de ambiente de lá, em vez de enviar o `.env`.
