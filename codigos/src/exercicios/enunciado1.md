# Exercícios de Programação Orientada a Objetos (POO)

## 1. Hierarquia de classes para ingressos de cinema

Crie uma hierarquia de classes para representar os diferentes tipos de ingressos comercializados por um cinema.

A classe principal, `Ingresso`, deve possuir os seguintes atributos:

- Valor do ingresso;
- Nome do filme;
- Idioma do filme (dublado ou legendado).

A partir dessa classe, devem ser criadas as seguintes subclasses:

- `MeiaEntrada`;
- `Familia`.

Cada tipo de ingresso deve implementar um método que retorne seu valor real, considerando o valor informado durante a criação do ingresso.

**Regras de negócio:**

- **Meia-entrada:** o valor do ingresso deve corresponder à metade do valor original.
- **Ingresso família:** o valor deve ser multiplicado pela quantidade de pessoas. Quando a quantidade de pessoas for superior a 3, deve ser aplicado um desconto de 5% sobre o valor total.

---

## 2. Hierarquia de classes para usuários de um sistema

Crie uma hierarquia de classes para representar os diferentes tipos de usuários de um sistema, considerando os seguintes requisitos:

### Classe Gerente

Deve possuir os seguintes atributos:

- Nome;
- Email;
- Senha;
- Administrador (deve ser sempre `true`).

**Métodos:**

- Gerar relatório financeiro;
- Consultar vendas;
- Realizar login;
- Realizar logoff;
- Alterar dados;
- Alterar senha.

### Classe Vendedor

Deve possuir os seguintes atributos:

- Nome;
- Email;
- Senha;
- Quantidade de vendas;
- Administrador (deve ser sempre `false`).

**Métodos:**

- Realizar venda (incrementar a quantidade de vendas a cada operação);
- Consultar vendas;
- Realizar login;
- Realizar logoff;
- Alterar dados;
- Alterar senha.

### Classe Atendente

Deve possuir os seguintes atributos:

- Nome;
- Email;
- Senha;
- Valor em caixa;
- Administrador (deve ser sempre `false`).

**Métodos:**

- Receber pagamentos (receber um valor como parâmetro e adicioná-lo ao valor em caixa);
- Fechar caixa;
- Realizar login;
- Realizar logoff;
- Alterar dados;
- Alterar senha.

### Requisitos gerais

- Cada classe deve possuir seus respectivos getters e setters, quando fizer sentido disponibilizá-los.
- Os atributos que determinam permissões ou informações operacionais devem respeitar as regras de negócio estabelecidas.
- A hierarquia deve utilizar os conceitos de herança e orientação a objetos para evitar duplicação desnecessária de código.
