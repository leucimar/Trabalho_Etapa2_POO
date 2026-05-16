# 🥖 Sistema Unipão — Etapa 2

Sistema de gestão para a Padaria Unipão, desenvolvido em Java com foco em **POO**, padrão **MVC**, **DAO** e persistência em **MySQL via XAMPP**.

---

## 📋 Pré-requisitos

| Ferramenta | Versão mínima |
|------------|---------------|
| Java JDK   | 17            |
| XAMPP      | 8.x           |
| MySQL Connector/J | 8.x    |

---

## 🗂️ Estrutura do Projeto

```
src/
├── Main.java                  ← Ponto de entrada
├── db/
│   └── ConexaoDB.java         ← Singleton de conexão JDBC
├── model/                     ← Entidades de domínio (POO)
│   ├── Pessoa.java            (abstrata)
│   ├── Cliente.java
│   ├── Funcionario.java
│   ├── Fornecedor.java
│   ├── Produto.java
│   ├── ItemVenda.java
│   └── Venda.java
├── dao/                       ← Acesso ao banco (CRUD)
│   ├── ClienteDAO.java
│   ├── FuncionarioDAO.java
│   ├── FornecedorDAO.java
│   ├── ProdutoDAO.java
│   └── VendaDAO.java
├── controller/                ← Regras de negócio (MVC)
│   ├── ClienteController.java
│   ├── FuncionarioController.java
│   ├── FornecedorController.java
│   ├── ProdutoController.java
│   └── VendaController.java
├── view/                      ← Interface via console (MVC)
│   ├── MenuPrincipal.java
│   ├── ClienteView.java
│   ├── FuncionarioView.java
│   ├── FornecedorView.java
│   ├── ProdutoView.java
│   └── VendaView.java
└── payment/                   ← Formas de pagamento (polimorfismo)
    ├── FormaPagamento.java    (interface)
    ├── PagamentoDinheiro.java
    ├── PagamentoCartaoCredito.java
    └── PagamentoPix.java

sql/
├── 01_estrutura.sql           ← Cria o banco e as tabelas
└── 02_dados_ficticios.sql     ← Dados de teste
```

---

## ⚙️ Configuração do Banco de Dados

### 1. Inicie o XAMPP

Abra o **XAMPP Control Panel** e clique em **Start** nos serviços **Apache** e **MySQL**.

### 2. Crie o banco via phpMyAdmin

1. Abra o navegador e acesse: `http://localhost/phpmyadmin`
2. Clique em **SQL** (aba superior)
3. Cole o conteúdo do arquivo `sql/01_estrutura.sql` e clique em **Executar**
4. Repita para o arquivo `sql/02_dados_ficticios.sql`

> **Alternativa via terminal MySQL:**
> ```bash
> mysql -u root -p < sql/01_estrutura.sql
> mysql -u root -p < sql/02_dados_ficticios.sql
> ```

### 3. Verifique a senha do MySQL

Por padrão, o XAMPP usa o usuário `root` **sem senha**. Se você definiu uma senha, edite o arquivo `src/db/ConexaoDB.java`:

```java
private static final String SENHA = "sua_senha_aqui";
```

---

## 📦 Configuração do MySQL Connector/J

O projeto precisa do driver JDBC do MySQL para se conectar ao banco de dados. Para garantir a compatibilidade e facilitar a configuração, recomendamos o uso da versão `8.3.0`.

### Baixar o driver (Forma Rápida)

🔗 **[Baixar mysql-connector-j-8.3.0.jar (Link Direto)](https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/mysql-connector-j-8.3.0.jar)** *(O download é feito diretamente do repositório oficial Maven Central, sem necessidade de cadastro)*.

> Recomendação: Após baixar, crie uma pasta chamada `lib/` na raiz do seu projeto e coloque este arquivo `.jar` dentro dela para manter a organização.

*(Alternativa)*: Acesse a [página oficial do MySQL](https://dev.mysql.com/downloads/connector/j/), escolha **Platform Independent**, baixe o `.zip`, extraia e localize o arquivo `.jar`.

### Como adicionar ao projeto na sua IDE

#### Usando IntelliJ IDEA (Recomendado)
1. Vá em `File` → `Project Structure` → `Modules`.
2. Clique na aba `Dependencies`.
3. Clique no botão `+` → `JARs or Directories`.
4. Selecione o arquivo `mysql-connector-j-8.3.0.jar` que você baixou.
5. Clique em `OK` e depois `Apply`.

#### Usando Eclipse
1. Clique com o botão direito na pasta do projeto → `Build Path` → `Configure Build Path...`.
2. Vá para a aba `Libraries`.
3. Selecione `Classpath` e clique no botão `Add External JARs...`.
4. Selecione o arquivo `mysql-connector-j-8.3.0.jar` e clique em `Apply and Close`.

#### Usando a linha de comando (sem IDE)
Se for compilar e executar manualmente, inclua o JAR no seu classpath:

```bash
# Compilar (Linux/Mac)
javac -cp ".:lib/mysql-connector-j-8.3.0.jar" -sourcepath src -d out src/Main.java src/**/*.java

# Executar (Linux/Mac)
java -cp ".:lib/mysql-connector-j-8.3.0.jar:out" Main

### Usando a linha de comando (sem IDE)

Compile incluindo o JAR no classpath:

```bash
# Compilar
javac -cp ".:lib/mysql-connector-j-8.x.x.jar" -sourcepath src -d out \
  src/Main.java src/**/*.java

# Executar
java -cp ".:lib/mysql-connector-j-8.x.x.jar:out" Main
```

> No Windows, substitua `:` por `;` no classpath:
> ```cmd
> javac -cp ".;lib\mysql-connector-j-8.x.x.jar" ...
> java  -cp ".;lib\mysql-connector-j-8.x.x.jar;out" Main
> ```

---

## ▶️ Como Executar

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/seu-usuario/unipao-etapa2.git
   cd unipao-etapa2
   ```

2. **Configure o banco** (passos acima)

3. **Abra no IntelliJ IDEA** (recomendado):
   - `File` → `Open` → selecione a pasta do projeto
   - Adicione o MySQL Connector como dependência
   - Certifique-se de que o SDK está configurado como **Java 17**
   - Execute a classe `Main`

4. **Via terminal**, com o JAR do conector em `lib/`:
   ```bash
   javac -cp ".:lib/mysql-connector-j-8.x.x.jar" -sourcepath src -d out src/Main.java
   java  -cp ".:lib/mysql-connector-j-8.x.x.jar:out" Main
   ```

---

## 🧪 Roteiro de Testes via Console

Ao iniciar o sistema, o menu principal será exibido. Siga o roteiro abaixo para validar todas as funcionalidades:

### Teste 1 — Listar dados pré-cadastrados
```
Menu: 1 (Clientes) → 2 (Listar todos)
Menu: 2 (Funcionários) → 2 (Listar todos)
Menu: 4 (Produtos) → 2 (Listar todos)
```

### Teste 2 — Nova venda com Dinheiro
```
Menu: 5 (Vendas) → 1 (Nova venda - Dinheiro)
  ID do cliente: 1
  ID do funcionário: 1
  ID do produto: 1 | Quantidade: 2   (Pão Francês x2 = R$ 1,50)
  ID do produto: 8 | Quantidade: 1   (Café x1 = R$ 3,00)
  [Enter para finalizar itens]
  Valor pago: 10,00
```
Resultado esperado: cupom com total R$ 4,50 e troco R$ 5,50.

### Teste 3 — Nova venda com Cartão de Crédito
```
Menu: 5 → 2 (Nova venda - Cartão)
  ID do cliente: 2
  ID do funcionário: 2
  ID do produto: 4 | Quantidade: 1   (Bolo de Chocolate = R$ 25,00)
  [Enter para finalizar]
  Últimos 4 dígitos: 4321
  Parcelas: 3
```
Resultado esperado: 3x de R$ 8,33.

### Teste 4 — Verificar estoque atualizado
```
Menu: 4 → 3 (Buscar por ID) → ID: 1
```
O estoque do Pão Francês deve ter diminuído 2 unidades.

### Teste 5 — Repor estoque
```
Menu: 4 → 6 (Repor estoque)
  ID do produto: 1
  Quantidade: 50
```

### Teste 6 — Listar vendas
```
Menu: 5 → 4 (Listar todas)
Menu: 5 → 5 (Buscar venda por ID) → ID: 1
```

### Teste 7 — Validações de negócio

**CPF duplicado:**
```
Menu: 1 → 1 (Cadastrar)
  CPF: 123.456.789-00   ← já existe no banco
```
Resultado esperado: erro "CPF já cadastrado".

**Consumidor Final (sem cliente):**
```
Menu: 5 → 3 (Nova venda - Pix)
  ID do cliente: [Enter vazio]
  ID do funcionário: 1
  ...
```

---

## 🏗️ Arquitetura MVC + DAO

```
┌─────────────┐     chama      ┌────────────────┐     usa      ┌──────────┐
│    View     │ ─────────────► │   Controller   │ ────────────► │   DAO    │
│  (console)  │                │ (regras negócio)│              │  (JDBC)  │
└─────────────┘                └────────────────┘              └──────────┘
                                        │                            │
                                        ▼                            ▼
                                  ┌──────────┐              ┌──────────────┐
                                  │  Model   │              │   MySQL DB   │
                                  │ (POO/ORM)│              │  (via XAMPP) │
                                  └──────────┘              └──────────────┘
```

- **Model**: entidades com encapsulamento, herança e validações
- **DAO**: toda query SQL fica isolada; usa `PreparedStatement` para segurança
- **Controller**: orquestra regras de negócio (ex: CPF único, transação de venda)
- **View**: apenas lê entrada do usuário e exibe saída; não acessa o banco diretamente

---

## 📄 Licença

Projeto acadêmico — Centro Universitário Presidente Antônio Carlos (UNIPAC).  
Disciplina: Programação Orientada a Objetos.
