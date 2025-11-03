# sistema-de-livraria

Projeto Java 21 - estrutura mínima (Maven).

Arquivos criados:
- `pom.xml` - configuração Maven com Java 21
- `src/main/java/...` - código fonte de exemplo
- `src/test/java/...` - teste JUnit 5

Como buildar e executar:

1. Build e rodar testes:

```bash
mvn -q test
```

2. Gerar o JAR executável:

```bash
mvn -q package
java -jar target/sistema-de-livraria-0.1.0-SNAPSHOT.jar
```

Observações:
- Requer JDK 21 instalado e variável `JAVA_HOME` apontando para ele.
- Se preferir Gradle em vez de Maven, eu posso converter o projeto.

