# Fase 2 - Aplicação dos Padrões de Desenho

## 1. Estado do projeto

| Estado | Funcionalidade / Componente |
|---|---|
| **Concluído** | Modelo de domínio: `Tension`, `ElectricalComponent`, `Generator`, `Substation`, `Customer`, `PowerLine` |
| **Concluído** | Testes unitários de `Generator`, `Substation` e `Customer` |
| **Em desenvolvimento** | Testes de `PowerLine` |
| **Em desenvolvimento** | `ElectricalNetwork` e ligação à SmartGraph |
| **Por iniciar** | `NetworkValidator` e `NetworkManager` |
| **Por iniciar** | Undo multinível (Memento) |
| **Por iniciar** | Persistência JSON e YAML (Strategy) |
| **Por iniciar** | Análises: caminhos, conectividade, falha, pontes e fornecimento |
| **Por iniciar** | Interface gráfica e edição manual (MVP) |

### 1.1 Alterações face à Fase 1

- A `PowerLine` guarda apenas os seus dados (id, comprimento, tensão, capacidade e estado). Os extremos são representados pelo grafo.
- Os ids dos componentes são inteiros e nome junta o prefixo (`G`, `S`, `C`) ao ID, isto é gerado pelo `getName()` de cada subclasse. 
- O `NetworkManager` passa a ser coordenado por um `NetworkPresenter` (padrão MVP), que faz a ponte com a interface gráfica.
- O undo passa a basear-se no padrão Memento, o que responde à dúvida em aberto da Fase 1.
- Foi identificado um problema em `ElectricalComponent.equals`: compara apenas o número do id, pelo que `G1` e `S1` seriam considerados iguais, e falta o `hashCode`, isto será corrigido antes de os componentes serem usados como chaves de mapas.

## 2. Padrões selecionados

### 2.1 MVP (Model-View-Presenter) - Separação entre interface e lógica

**Problema:** o enunciado exige separação entre modelo de domínio, grafo, lógica de negócio, interface gráfica e persistência, e que a lógica de negócio seja independente da interface. 
A interface (JavaFX sem FXML, com SmartGraph) tem de apresentar mensagens de erro, pedir ficheiros e redesenhar o grafo após cada operação, sem que essa lógica contamine o modelo.

**Solução:**

- **Model:** `ElectricalNetwork`, componentes, linhas, `NetworkValidator`, `NetworkManager` e serviços de análise. Não tem qualquer dependência de JavaFX.
- **View:** classes JavaFX (painel do grafo, formulários, diálogos). É passiva: mostra dados e encaminha os eventos do utilizador para o Presenter.
- **Presenter:** `NetworkPresenter` recebe os eventos da View, invoca o modelo, apanha as exceções de validação e indica à View o que mostrar (mensagem de erro, caminho a destacar, grafo a redesenhar).

A View é definida pela interface `NetworkView`, pelo que o Presenter pode ser testado com uma View simulada, sem JavaFX.

**Porquê MVP e não MVC:** em MVP a View não comunica diretamente com o Model. Toda a lógica de apresentação fica no Presenter, que é testável sem interface gráfica, o que serve o requisito de testes unitários e de independência da lógica de negócio.

```mermaid
classDiagram
    class NetworkView {
        <<interface>>
        +showError(String) void
        +showNetwork(ElectricalNetwork) void
        +highlightPath(List) void
        +askFile() File
    }
    class NetworkPresenter {
        -view: NetworkView
        -manager: NetworkManager
        +onAddComponent(...) void
        +onRemoveComponent(...) void
        +onUndo() void
        +onImport(File) void
        +onFindPath(...) void
    }
    class NetworkManager
    class MainView
    NetworkView <|.. MainView
    NetworkPresenter --> NetworkView
    NetworkPresenter --> NetworkManager
```

### 2.2 Memento - Undo multinível

**Problema:** todas as edições manuais têm de poder ser anuladas sucessivamente, pela ordem inversa à sua execução. O undo deve recuperar o estado anterior completo, incluindo as linhas incidentes quando um componente é removido, e a edição deve poder continuar depois.

**Solução:**

- **Originator:** `ElectricalNetwork` cria um `NetworkMemento` com um instantâneo do seu estado (componentes, linhas, ligações e estado de cada linha) e sabe restaurar-se a partir dele.
- **Memento:** `NetworkMemento` é imutável e opaco; só a rede consegue interpretar o seu conteúdo.
- **Caretaker:** `UndoHistory` guarda a pilha de mementos. Antes de cada edição, o `NetworkManager` pede um memento à rede e guarda-o; no undo, repõe o último.

**Porquê Memento:** restaura o estado completo de forma uniforme, sem implementar a lógica inversa de cada operação. É especialmente vantajoso na remoção de componentes, em que é preciso repor as linhas incidentes. Uma operação nova implica apenas guardar o estado antes de a executar.

**Decisões e cuidados de implementação:**

- O instantâneo é uma **cópia profunda**: componentes e linhas são mutáveis (`setMWValue`, `setActive`, tensões de uma subestação...), pelo que guardar apenas referências não restauraria o estado anterior.
- A **análise de falha** não usa o Memento nem o histórico: trabalha sobre uma vista temporária que ignora a linha simulada, sem alterar a rede.
- Uma **importação válida limpa o histórico** (secção 4.3 do enunciado).


```mermaid
classDiagram
    class ElectricalNetwork {
        +createMemento() NetworkMemento
        +restore(NetworkMemento) void
    }
    class NetworkMemento {
        -components
        -lines
        -connections
    }
    class UndoHistory {
        -stack: Deque~NetworkMemento~
        +save(NetworkMemento) void
        +pop() NetworkMemento
        +clear() void
    }
    class NetworkManager
    ElectricalNetwork ..> NetworkMemento : cria
    UndoHistory o--> NetworkMemento
    NetworkManager --> UndoHistory
    NetworkManager --> ElectricalNetwork
```

### 2.3 Strategy - Persistência e algoritmos de procura

#### a) Formatos de ficheiro

**Problema:** a rede tem de ser importada em JSON e YAML (e exportada em pelo menos um), com a mesma informação e a mesma validação "tudo ou nada". A lógica de leitura e escrita varia com o formato, mas o resto da aplicação não deve depender dele.

**Solução:** a interface `NetworkConverter` define `read(...)` e `write(...)`, com as implementações `JsonConverter` e `YamlConverter`. O `NetworkManager` escolhe a estratégia pela extensão do ficheiro e usa-a sem conhecer os detalhes de cada formato.

#### b) Algoritmos de procura de caminhos

**Problema:** o caminho entre dois componentes e a análise de fornecimento podem ser calculados com algoritmos diferentes (por exemplo, pesquisa em largura ou caminho de menor comprimento), e o serviço de análises não deve ficar preso a nenhum.

**Solução:** a interface `PathFindingStrategy` com implementações intercambiáveis.

**Porquê Strategy:** acrescentar um formato ou um algoritmo novo não obriga a alterar código existente, e cada variante fica isolada e testável.

```mermaid
classDiagram
    class NetworkConverter {
        <<interface>>
        +read(File) ElectricalNetwork
        +write(ElectricalNetwork, File) void
    }
    class JsonConverter
    class YamlConverter
    class PathFindingStrategy {
        <<interface>>
        +findPath(network, from, to) List
    }
    class BfsStrategy
    class ShortestLengthStrategy
    NetworkConverter <|.. JsonConverter
    NetworkConverter <|.. YamlConverter
    PathFindingStrategy <|.. BfsStrategy
    PathFindingStrategy <|.. ShortestLengthStrategy
```

### 2.4 Visão de conjunto

```mermaid
flowchart LR
    V[View JavaFX + SmartGraph] <--> P[NetworkPresenter]
    P --> M[NetworkManager]
    M --> N[ElectricalNetwork]
    M --> H[UndoHistory - Memento]
    M --> C[NetworkConverter - Strategy]
    P --> S[Serviço de análises - Strategy]
    S --> N
```

## 3. Estado de aplicação

| Padrão | Estado | Observações |
|---|---|---|
| MVP | Planeado | Faltam `NetworkView` e `NetworkPresenter` |
| Memento | Planeado | Depende de `ElectricalNetwork` e `NetworkManager` |
| Strategy (conversores) | Planeado | Interface já prevista no UML da Fase 1 |
| Strategy (procura) | Planeado | Depende do serviço de análises |

Nesta fase, os padrões estão ainda em fase de desenho. O modelo de domínio já implementado fornece a base sobre a qual serão aplicados. 

## 4. Atualização do plano

### 4.1 Respostas às dúvidas da Fase 1

- **Como implementar o undo multinível:** padrão Memento, com `UndoHistory` como caretaker e `ElectricalNetwork` como originator.
- **Tratamento de erros de validação:** o modelo lança exceções próprias com mensagens legíveis.

### 4.2 Tarefas seguintes

| Prioridade | Tarefa | Responsável |
|---|---|---|
| 1 | Corrigir `equals` e `hashCode` dos componentes | João Rodrigues |
| 2 | `ElectricalNetwork`, `NetworkValidator` e respetivos testes | João Rodrigues |
| 3 | `NetworkManager`, Memento e `UndoHistory` | João Rodrigues |
| 4 | Conversores JSON e YAML com validação tudo ou nada | Fábio Cruz |
| 5 | `NetworkView`, `NetworkPresenter` e interface com SmartGraph | Guilherme Mestre (com apoio do Fábio Cruz) |
| 6 | Análises: caminhos, conectividade, falha, pontes e fornecimento | João Rodrigues |
| 7 | Exemplos JSON/YAML (Anexo) e entradas inválidas | Fábio Cruz |
| 8 | Testes dos padrões (Presenter com View simulada, undo, conversores) | Fábio Cruz |
| 9 | README, JavaDoc e preparação da Fase 3 | Guilherme Mestre |


### 4.3 Próximos marcos

- **Milestone 3** (code smells e refatoração): 8 de janeiro de 2027
- **Entrega final:** 19 de janeiro de 2027
