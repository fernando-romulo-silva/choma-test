Após o deploy, o endpoint de criação começa a responder lentamente em horários de pico.

1. Quais seriam suas primeiras verificações?
   Para identificar os gargalos eu faço o tracing do codigo vendo o tempo de execucao via log ou ferramentas especializadas
   Checar as se toda memoria esta sendo usada
   Metricas do do actuator
   Metricas do container

Identificar quando e aonde fica lento

Banco de dados, servicos externos, disco

2. O que pode causar lentidão nesse tipo de API?
   Servicos externos,
   Banco de dados
   Codigos bloqueantes (chamada sync)

3. Que melhoria simples você aplicaria primeiro?
   Identificados os gargalos, proximo passo é agir neles mas sem criar outro bugs

---

Responda de forma breve:

1. Qual a diferença entre @Component, @Service e @Repository?
   -> @Component: Para componentes gericos
   -> @Service: Para regra de negocio e camada de servico
   -> @Repository: Para componentes de acesso a banco de dados, traduz automaticamente exceptions

2. Quando usaríamos @Transactional?
   -> Define limite da transacoes, e outras caracteristicas como isolamento, propagacao, etc

3. O que é um índice no banco e por que ele é importante?
   -> Agiliza o encontro de informacoes sem procurar em toda a tabela (Full Table Scan)
4. O que é uma API RESTful?
