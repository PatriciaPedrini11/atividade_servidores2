##application.properties

- `spring.application.name=catalogo`  
Define o nome da aplicação dentro do Spring.

- `spring.datasource.url=jdbc:postgresql://localhost:5432/catalogoDB`  
Informa onde o banco está rodando (local, porta 5432 e banco catalogoDB).

- `spring.datasource.username=postgres`  
Usuário usado para acessar o banco.

- `spring.datasource.password=123456`  
Senha do banco de dados.

- `spring.datasource.driver-class-name=org.postgresql.Driver`  
Driver que permite o Java se conectar ao PostgreSQL.

- `spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect`  
Define o padrão SQL usado pelo Hibernate (PostgreSQL).

- `spring.jpa.hibernate.ddl-auto=update`  
Atualiza automaticamente o banco com base nas entidades (cria e ajusta tabelas sem apagar dados).

- `spring.jpa.show-sql=true`  
Mostra no console as consultas SQL que o sistema está executando.
