# Academia API - Projeto LP2

Descrição:
API REST desenvolvida em Java puro (OpenJDK 17) para CRUD de Aluno e Treino (relacionamento 1:N). Projeto da disciplina LP2 - Fatec.

Tecnologias:
- Java 17
- Maven
- H2 (embedded)
- Gson (JSON)
- Lombok (opcional)

Pré-requisitos:
- OpenJDK 17+
- Maven
- Git

Como compilar e executar:
1. Clonar:
   git clone https://github.com/seu-usuario/academia-api.git
   cd academia-api

2. Compilar:
   mvn clean compile

3. Executar:
   mvn exec:java

A aplicação inicia em: http://localhost:8080

Endpoints:
- POST /alunos
- GET /alunos
- GET /alunos/{id}/treinos
- POST /alunos/{id}/treinos
- GET /treinos

Exemplos de requisição:
(cole aqui os JSONs para teste com Postman)

Observações de implementação:
- Persistência via H2 embedded (arquivo local `./data/academia_db.mv.db`)
- Acesso ao DB via JDBC puro (DAO)
- Utilizado Gson para serializar/deserializar JSON
- Projeto demonstrando POO: Abstração (modelos), Encapsulamento (get/set), Herança/Polimorfismo (pode ser demonstrado adicionando uma hierarquia de treinos, ex: TreinoForca extends Treino), separação de responsabilidades (DAO vs. server vs. model).

