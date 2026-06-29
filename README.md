# Campo Minado💣

## 📌 Descrição
Desenvolvi um  mini projeto   feito em java para fins de estudos  e aprimoramento   com o uso do  **POO(Programação Orientada a Objetos )** e **Streams Apis** .No qual, o objetivo foi recriar o  jogo clássico  *campo minado*, que perimitir  o usuário interaja para  revelar um campo cheio de minas sem que uma das mesmas seja detonada, a cada vez que  foi abir ou desmarcar o que for exibido no terminal.
 
## 📥 Pré-requisitos

* Java JDK (versão 25)
* IDE de sua preferência (ex: IntelliJ IDEA ou Eclipse)

## 🛠️ Tecnologias e Ferramentase  Utilizada

* java: Versão 25
* Gerenciador de Dependências: Maven
* Outras Ferramentas:  JUnit5

## 🏗️Arquitetura e  Funcionalidades


```
campo-minado/
└── src/
    └── main/
        └── java/
            └── brcod3/
                ├── excecao/
                │   ├── ExplosaoException.java
                │   └── SairException.java
                ├── modelo/
                │   ├── Campo.java
                │   └── Tabuleiro.java
                ├── view/
                │   └── TabuleiroConsole.java
                └── Aplicacao.java



```

O projeto foi desenvolvido seguindo os princípios da Programação Orientada a Objetos (POO), dividindo as responsabilidades do jogo em componentes e classes específicas:

### Classe `Campo`
Representa cada célula ("quadrado") individual do tabuleiro.
* **Atributos principais:** `linha`, `coluna`, `aberto`, `minado` e `marcado`.
* **Responsabilidades:** Controla autonomamente o seu próprio estado e possui métodos encapsulados para gerenciar suas minas vizinhas, alterar marcações (colocar/remover bandeiras) e realizar a abertura de campos de forma segura ou encadeada (recursiva).

###  Classe `Tabuleiro`
Responsável por gerenciar a matriz global e toda a lógica de negócios do jogo.
* Instancia e organiza os objetos da classe `Campo` utilizando uma estrutura de `ArrayList`.
* Utiliza recursos modernos do Java, como **Stream API** e **Predicates**, para automatizar processos complexos no construtor e em seus métodos, tais como: a geração inicial do cenário, a distribuição aleatória de minas e a verificação reativa das condições de vitória.

###  Classe `TabuleiroConsole`
Gerencia a interface de usuário e a interação direta através do terminal/console.
* Instancia a classe `Tabuleiro` e dita o fluxo completo de turnos do jogo.
* Captura de forma resiliente as entradas do usuário e lida com o fluxo de interrupção ou fim de jogo através do tratamento de exceções customizadas do pacote `excecao` (`ExplosaoException` e `SairException`).

###   Classe `Aplicacao`
O ponto de entrada principal (`main`) do programa. É a classe responsável por inicializar o `TabuleiroConsole` e rodar o loop principal que mantém o jogo ativo.

 # 📦 Como Rodar o Projeto

### Pelo IntelliJ IDEA
1. Abra o IntelliJ e importe o projeto como um projeto Maven.
2. Aguarde carregar o arquivo `pom.xml`.
3. Abra a classe `Aplicacao.java` dentro de `src/main/java/brcod3/`.
4. Clique no botão de **Play verde (▶️)** para iniciar o jogo.

### Pelo Terminal (Via Maven)
Se preferir rodar por comandos:
```bash
# Compilar o projeto
mvn clean package

# Executar o jogo
mvn exec:java -Dexec.mainClass="brcod3.Aplicacao"
```

## 🧪 Testes
Para rodar os testes unitários criados:
```
campo-minado/
└── src/
    └── main/
        └── java/
         │  └──brcod3/
         └──────test/
                    └──java/
                        └──brdco3
                            └──cod3Test.java
```

---

