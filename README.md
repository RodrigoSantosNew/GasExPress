# 🚀 Projeto GasExpress - Distribuidora de Gás

Este projeto foi desenvolvido como parte do curso de **Tecnologia em Sistemas para Internet (TSI)**. O objetivo foi criar um sistema de pedidos de gás funcional, integrando uma interface web com persistência em banco de dados real.

## 👨‍💻 O que aprendemos e aplicamos (Relato de Desenvolvimento)

Fizemos o projeto do zero, focando em uma estrutura organizada (MVC) e seguindo estas etapas:

### 1. Organização com Maven
Começamos configurando o projeto como **Maven Web**. Isso facilitou muito a nossa vida, porque o Maven cuidou de baixar todas as dependências (JAX-WS, JPA, MySQL Connector) automaticamente através do `pom.xml`.

### 2. O Coração do Sistema (Model e JPA)
Criamos a classe `Pedido.java` usando as anotações do **JPA (@Entity)**. 
* **O segredo:** Configuramos o `persistence.xml` para que o Java criasse as tabelas no **MySQL** sozinho. Usamos a senha do banco `@Rodrigo191291` e garantimos que o ID fosse gerado automaticamente.

### 3. O Cérebro (Servlet)
O `PedidoServlet.java` é quem faz a ponte. Ele recebe os dados que o cliente digita no formulário via `POST`, transforma em um objeto Java e manda o **EntityManager** salvar no banco. Se o banco estiver fora do ar, o Servlet trata o erro e avisa o usuário de forma amigável.

### 4. Interface e Experiência do Usuário (IHC)
No `index.html`, o formulário começa escondido. Implementamos uma função em **JavaScript** para que o formulário só apareça quando o cliente clica na imagem. Isso deixa o sistema mais limpo e intuitivo para quem está em Coxim pedindo seu gás.

### 5. Controle de Versão (Git/GitHub)
Finalizamos o projeto utilizando **Git** para versionar o código. Criamos um repositório no GitHub para garantir que o projeto esteja seguro na nuvem e disponível para deploy em qualquer máquina.

---

## 🛠️ Tecnologias Utilizadas
* **Java 11** e **Jakarta EE**
* **Apache Tomcat 10** (Servidor)
* **MySQL** (Banco de Dados Relacional)
* **JPA / EclipseLink** (Persistência)
* **JavaScript / HTML / CSS** (Front-end)

---

## 🚀 Como rodar o projeto
1. Clone o repositório.
2. Certifique-se de ter o MySQL instalado com o schema `gasexpress_db`.
3. Configure a senha do banco no `persistence.xml`.
4. Execute o **Clean and Build** no NetBeans e dê **Run** no Tomcat.
