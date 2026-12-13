# Dragon-Book

Aplicacao Spring Boot conectada ao banco PostgreSQL do Supabase.

## Como conectar no Supabase

1. Copie o arquivo `.env.example` para um arquivo chamado `.env` na raiz do projeto.
2. Abra o [projeto no Supabase](https://supabase.com/dashboard/project/mhpopcjdxkbvdbtcacyj) e clique em **Connect**.
3. Escolha **Session pooler** (porta `5432`) e a aba **JDBC**. Nao use o Transaction pooler (porta `6543`), porque o Hibernate precisa de prepared statements.
4. No seu `.env`, troque `SUA-REGIAO` pela regiao que aparece na URL do Supabase e `SUA-SENHA-DO-BANCO` pela senha do banco.
   - Se voce nao lembra a senha, da para redefinir em **Project Settings > Database** no Supabase.
5. Rode a aplicacao:

```bash
./mvnw spring-boot:run
```

O `application.properties` le a variavel `SUPABASE_DB_URL` do `.env`, entao a senha nunca entra no GitHub. O arquivo `.env` ja esta no `.gitignore`.

Quando for publicar o app em algum servico, cadastre a mesma variavel `SUPABASE_DB_URL` nas variaveis de ambiente de la, em vez de enviar o `.env`.
