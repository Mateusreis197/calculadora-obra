# Calculadora de Materiais para Obra Residencial

Sistema Jakarta Faces (JSF) + JPA/Hibernate + H2 que calcula o consumo estimado
de materiais (tijolo, cimento, areia, ferro, concreto) e o orçamento de uma
obra residencial a partir dos dados da planta informados pelo usuário.

## O que já está pronto neste pacote

- Código-fonte completo (entidades JPA, repositório, serviço de cálculo, managed beans JSF, telas .xhtml)
- Script SQL de referência do banco de dados
- Teste standalone da lógica de cálculo, **já executado com sucesso** (veja `teste_standalone/evidencia_execucao.txt`)
- `Plano_de_Teste.docx` com os casos de teste e evidências

## O que você precisa instalar na sua máquina

Este projeto é uma aplicação **Jakarta EE completa**, que roda dentro de um
servidor de aplicação — não é possível "rodar" com um clique só, é preciso
montar o ambiente uma vez. Siga a ordem abaixo:

1. **JDK 17 ou superior** — [https://adoptium.net](https://adoptium.net)
   Confira com `java -version` no terminal.

2. **Apache Maven** — [https://maven.apache.org/download.cgi](https://maven.apache.org/download.cgi)
   Confira com `mvn -version`.

3. **Um servidor de aplicação Jakarta EE 10**, escolha um:
   - **Payara Server** (mais simples, recomendado): [https://www.payara.fish/downloads/](https://www.payara.fish/downloads/)
   - **WildFly**: [https://www.wildfly.org/downloads/](https://www.wildfly.org/downloads/)
   - **GlassFish**: [https://glassfish.org/download](https://glassfish.org/download)

4. **Git** — [https://git-scm.com/downloads](https://git-scm.com/downloads)

5. (Opcional) Uma IDE Java como **IntelliJ IDEA**, **Eclipse** ou **NetBeans**
   facilita bastante — todas têm integração para publicar em Payara/WildFly com um botão.

## Como rodar

```bash
# 1. Gerar o pacote .war
mvn clean package

# 2. O arquivo gerado fica em:
#    target/calculadora-materiais-obra.war

# 3. Copie esse .war para a pasta de deploy do seu servidor, por exemplo no Payara:
cp target/calculadora-materiais-obra.war <PASTA_DO_PAYARA>/glassfish/domains/domain1/autodeploy/

# 4. Inicie o servidor (exemplo Payara):
<PASTA_DO_PAYARA>/bin/asadmin start-domain

# 5. Acesse no navegador:
http://localhost:8080/calculadora-materiais-obra/index.xhtml
```

O banco de dados H2 é criado automaticamente (arquivo local `./data/orcamentos.mv.db`,
na pasta onde o servidor for iniciado) — não precisa instalar banco separado.
As tabelas são criadas sozinhas na primeira execução (`hibernate.hbm2ddl.auto=update`).
O script `sql/create_tables.sql` documenta o modelo, caso queira criar manualmente.

## Testando a lógica de cálculo sem servidor (rápido)

Se quiser só validar as fórmulas sem montar o servidor de aplicação:

```bash
cd teste_standalone
javac -encoding UTF-8 CalculoStandaloneTest.java
java -Dfile.encoding=UTF-8 CalculoStandaloneTest
```

## Publicando no Git (o que o professor pediu)

```bash
git init
git add .
git commit -m "Calculadora de Materiais para Obra Residencial - Jakarta Faces"

# adicione o repositório remoto (crie um repositório vazio no GitHub/GitLab antes)
git remote add origin <URL_DO_SEU_REPOSITORIO>
git branch -M main
git push -u origin main

# depois de qualquer alteração adicional:
git add .
git commit -m "descrição da alteração"
git pull origin main
git push origin main
```

Depois, adicione o e-mail do professor como colaborador do repositório
(GitHub: Settings → Collaborators; GitLab: Members) e poste o link do
repositório + o `Plano_de_Teste.docx` na sala de aula, como pedido no enunciado.

## Estrutura do projeto

```
src/main/java/br/com/uniceub/obra/
  model/        -> Entidades JPA (Orcamento, ItemMaterial, PlantaCasa, TipoFundacao)
  service/      -> Regras de cálculo (CalculadoraMateriaisService)
  repository/   -> Acesso a dados / ORM (OrcamentoRepository)
  bean/         -> Managed Beans JSF (OrcamentoBean, BuscaOrcamentoBean, ResultadoBean)
  util/         -> JPAUtil (EntityManagerFactory)
src/main/webapp/
  index.xhtml     -> Tela de solicitação de orçamento (Etapa 1)
  resultado.xhtml -> Tela com o orçamento calculado
  busca.xhtml     -> Tela de busca por número ou nome do usuário
sql/create_tables.sql -> Documentação do modelo de dados
teste_standalone/      -> Teste isolado da lógica de cálculo (já executado)
```
