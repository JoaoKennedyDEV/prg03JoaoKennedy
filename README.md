# Sistema de Caixa para Pequenos Comércios

Sistema desktop para o caixa de um pequeno comércio: cadastra os produtos, monta a venda, calcula o total e o troco e guarda tudo no histórico.

**Autor:** João Kennedy Santos Marcelino
**Disciplina:** PRG03 – Programação Orientada a Objetos
**Instituição:** IFBA

## O que o sistema faz

É um caixa para pequeno comércio. O operador entra com login e senha, cadastra os produtos e registra as vendas, e cada venda fica guardada no banco com os itens, o pagamento e quem a fez.

### Login e usuários

- **Login:** o operador entra com login e senha. Se o usuário não existe ou a senha está errada, o sistema avisa na própria tela.
- **Cadastro:** qualquer pessoa pode criar um usuário pela tela de login, informando nome, CPF, data de nascimento, telefone, login e senha. Os dados são validados antes de gravar, e login e CPF não podem repetir.
- **Perfis:** todo usuário novo começa com o perfil OPERADOR. O perfil ADMIN também existe no banco.
- **Gerenciar usuários:** pelo menu é possível listar, buscar pelo nome, editar e remover usuários.

### Produtos (RF01 e RF02)

- **Cadastrar:** código, nome, preço e categoria (a categoria é opcional). O código não pode repetir e o preço precisa ser maior que zero.
- **Consultar:** lista com código, nome, categoria e preço, com busca pelo nome.
- **Editar:** muda nome, preço e categoria. O código não muda depois de cadastrado.
- **Remover:** apaga o produto, mas o sistema recusa se ele já foi usado em alguma venda, para não perder o histórico.

### Vendas (RF03 a RF08)

As regras de venda já estão feitas e testadas, e os dados são gravados no banco. As telas de venda e de histórico ainda vão ser feitas.

1. **Iniciar venda:** a venda nasce "em andamento", ligada ao operador que a abriu.
2. **Adicionar produto:** informa o produto e a quantidade. Se o mesmo produto entra duas vezes, a quantidade é somada. Cada item guarda o preço do momento da venda.
3. **Calcular total:** o total é a soma dos itens (preço x quantidade) e é recalculado a cada item.
4. **Pagamento:** escolhe a forma (dinheiro, Pix, cartão de débito ou crédito). No dinheiro, o valor pago pode ser maior que o total e o sistema calcula o troco. Nas outras formas, o valor pago é o próprio total. Pagar menos que o total é recusado.
5. **Finalizar:** só finaliza se houver pagamento. Depois disso a venda não aceita mais alterações.
6. **Histórico:** as vendas finalizadas ficam registradas no banco, com itens, valores e forma de pagamento.


### Antes de começar

- JDK 21 ou mais novo
- Apache NetBeans
- PostgreSQL instalado e ligado
- Internet na primeira vez, para o Maven baixar as bibliotecas

### Passo a passo

1. Crie um banco **vazio** no PostgreSQL. O sistema cria as tabelas, mas não cria o banco.
2. No NetBeans, abra a pasta `prg03JoaoKennedy` (File → Open Project).
3. Em `src/main/resources`, crie o arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/caixa
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA
spring.jpa.hibernate.ddl-auto=validate
```

4. Clique com o botão direito no projeto, escolha **Clean and Build** e depois **Run**. A tela de login abre.

Na primeira execução o Flyway cria as tabelas e já deixa cadastrados os perfis, 5 categorias e 4 formas de pagamento. O `application.properties` tem a senha do banco, então não vai para o Git.

### Primeiro acesso

O banco começa sem usuários. Na tela de login, use o link de cadastro e preencha:

- nome com pelo menos 8 caracteres;
- CPF com 11 números, data de nascimento e telefone com DDD (a tela já coloca a máscara);
- login com pelo menos 5 caracteres, que não pode ser exatamente `senha`, `senha123`, `login`, `admin` ou `teste`;
- senha com pelo menos 8 caracteres, igual à confirmação.

Depois do cadastro, entre com o login e a senha criados.

### Testes

Botão direito no projeto → **Test** (ou `./mvnw test`). Devem passar 76 testes. Não precisa do PostgreSQL ligado, porque os testes de banco usam o H2 em memória.

## Tecnologias

Java 21, Java Swing, Spring Boot 3.5, Spring Data JPA, PostgreSQL, Flyway, Lombok, SLF4J, JUnit 5, H2 (nos testes) e Maven.

## Estrutura

```
prg03JoaoKennedySMarcelino
├── README.md
├── docs                        diagrama de classes
└── prg03JoaoKennedy            projeto Maven
    └── src
        ├── main
        │   ├── java/br/com/ifba
        │   │   ├── ProjetoApplication.java   início do sistema
        │   │   ├── usuario                   usuário, pessoa e perfil
        │   │   ├── produto                   produto e categoria
        │   │   ├── venda                     venda, item, pagamento e forma de pagamento
        │   │   ├── login                     telas de login, menu e usuários
        │   │   └── infrastructure            entidade base e exceções
        │   └── resources/db/migration        criação das tabelas (V1 a V6)
        └── test                              testes automatizados
```

Cada módulo segue as mesmas camadas: a tela chama o controller, que chama o service, que usa o DAO (implementado pelo repository do Spring Data) para chegar ao banco. As regras de negócio ficam no service e, no caso da venda, dentro da própria classe `Venda`.

## Diagrama de classes

<img width="3260" height="1588" alt="image" src="https://github.com/user-attachments/assets/8d803dbd-0633-426c-9ac6-012f7cd41cdf" />

O diagrama foi feito no draw.io

São 8 relações entre entidades.

| Nº | Relação | Tipo |
|---|---|---|
| 1 | Usuario e Pessoa | 1—1 |
| 2 | Usuario e Perfil (perfis) | N—N |
| 3 | Venda e Usuario | N—1 |
| 4 | Venda e ItemVenda | 1—N |
| 5 | ItemVenda e Produto | N—1 |
| 6 | Produto e Categoria | N—1 |
| 7 | Venda e Pagamento | 1—1 |
| 8 | Pagamento e FormaPagamento | N—1 |

## Decisões do projeto

### Sobrecarga: construtores de Usuario

- `Usuario()`: usuário em branco, que o Hibernate e os testes preenchem aos poucos.
- `Usuario(pessoa, login, senha)`: usado no cadastro, quando os dados já chegam da tela.
- `Usuario(pessoa, login, senha, perfilInicial)`: igual ao anterior, já com um perfil.

### Polimorfismo: UsuarioAdmin e UsuarioBasico

Os dois herdam de `Usuario` e sobrescrevem `getNivelAcesso()`. Servem de exemplo de herança e polimorfismo e não são gravados no banco. A permissão de verdade é o `Perfil`, que é uma entidade.

### Dinheiro em BigDecimal

Preço, total, valor pago e troco usam `BigDecimal`. Com `double` somas como 0,1 + 0,2 dão resultado com erro de arredondamento, o que não serve para um caixa.

### Preço copiado no item da venda

O `ItemVenda` guarda o `precoUnitario` do momento da venda. Se o preço do produto mudar depois, o histórico continua igual.

### Troco só no dinheiro

A `FormaPagamento` tem o campo `aceitaTroco`. Só o dinheiro aceita pagar mais que o total. Nas outras formas o valor pago é sempre o total da venda.
