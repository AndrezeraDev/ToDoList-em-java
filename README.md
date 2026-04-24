# To-Do List Application

Olá! vou explicar como funciona essa aplicação simples de lista de tarefas (to-do list) que criei em Java. É bem básica, mas mostra conceitos fundamentais como classes, loops e entrada de usuário. Vamos lá!

## O que a aplicação faz?
Essa é uma aplicação de console que permite ao usuário gerenciar uma lista de tarefas. Você pode:
- Adicionar novas tarefas.
- Listar todas as tarefas com seus status (pendente ou concluída).
- Marcar uma tarefa como concluída.
- Sair do programa.

Tudo roda no terminal, sem interface gráfica. É perfeita para aprender Java básico!

## Como executar
1. Certifique-se de ter o Java instalado (versão 8 ou superior).
2. Abra o terminal na pasta do projeto (`ia-java`).
3. Compile os arquivos: `javac src/*.java`
4. Execute: `java -cp src Main`

O menu aparecerá no console. Digite os números para navegar!

## Estrutura do código
O projeto tem dois arquivos principais na pasta `src/`:
- `Main.java`: A classe principal que roda o programa e gerencia o menu.
- `Todo.java`: Uma classe simples que representa uma tarefa.

### Explicando a classe Todo
Essa classe é como uma "caixa" para armazenar informações sobre cada tarefa. Pense nela como um cartão de tarefa.

- **Atributos** (as informações que guardamos):
  - `descricao`: Um texto descrevendo a tarefa (ex.: "Comprar pão").
  - `concluida`: Um valor booleano (`true` ou `false`) que diz se a tarefa foi feita.

- **Construtor**: Quando criamos uma nova tarefa com `new Todo("Comprar pão")`, ele define a descrição e marca como não concluída (`false`).

- **Métodos**:
  - `getDescricao()`: Devolve a descrição da tarefa.
  - `isConcluida()`: Diz se está concluída.
  - `concluir()`: Marca a tarefa como feita (muda `concluida` para `true`).
  - `exibir()`: Mostra a tarefa no console, com um símbolo: `[ ]` para pendente ou `[✓]` para concluída. Exemplo: `[ ] Comprar pão`.

Essa classe usa encapsulamento: os atributos são privados, e só acessamos por métodos públicos. É uma boa prática para proteger os dados!

### Explicando a classe Main
Essa é onde a "mágica" acontece. Ela tem o método `main` que inicia tudo.

- **Importações**: Usamos `Scanner` para ler entrada do usuário e `ArrayList` para armazenar a lista de tarefas.

- **Loop principal**: Um `while(true)` que mostra o menu repetidamente até o usuário sair.
  - Menu de opções:
    1. **Adicionar tarefa**: Pede uma descrição e cria um novo `Todo`, adicionando à lista.
    2. **Listar tarefas**: Percorre a lista com um `for` e chama `exibir()` em cada tarefa, mostrando o índice (ex.: "0 - [ ] Comprar pão").
    3. **Concluir tarefa**: Pede o número da tarefa, verifica se é válido, e chama `concluir()` nela.
    0. **Sair**: Sai do loop.

- **Tratamento de entrada**: Usa `sc.nextInt()` para opções e `sc.nextLine()` para textos (para evitar bugs com o Enter).

Se o usuário digitar um índice inválido na opção 3, mostra "Tarefa inválida!".

## Como funciona na prática
1. O programa começa mostrando o menu.
2. Você adiciona tarefas digitando 1 e a descrição.
3. Lista elas com 2 para ver.
4. Marca como feita com 3, escolhendo o número.
5. Sai com 0.

É simples, mas ensina sobre orientação a objetos (classes e objetos), coleções (`ArrayList`), controle de fluxo (if/else, loops) e entrada/saída.

## Possíveis melhorias
penso em adicionar:
- Remover tarefas.
- Editar descrições.
- Salvar em arquivo para persistir dados.
- Usar uma interface gráfica com Swing.
