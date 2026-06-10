# Calculadora de IMC Profissional 🚀

<p align="center">
  <img src="imc.png" alt="Tela da Calculadora de IMC" width="800">
</p>

Aplicação desktop em Java para cálculo do Índice de Massa Corporal (IMC), com interface gráfica em Swing, tabela de referência e escala visual colorida para destacar automaticamente a classificação do usuário.

## 📋 Sobre o Projeto

O sistema permite informar peso e altura, calcula o IMC e apresenta o resultado em uma janela visual. A interface foi inspirada em tabelas de IMC nas cores azul e cinza, com uma escala ilustrativa que diferencia cada categoria por cor.

A imagem da escala não depende de arquivos externos: ela é desenhada diretamente em Java pelo componente `PainelEscalaIMC`, o que facilita executar o projeto sem precisar configurar uma pasta de imagens.

## ✨ Funcionalidades

- Entrada de peso e altura em uma interface gráfica Swing.
- Aceita números com ponto ou vírgula, como `1.75` ou `1,75`.
- Validação de campos vazios, valores inválidos, peso negativo e altura negativa.
- Cálculo automático do IMC.
- Exibição do valor calculado com duas casas decimais.
- Classificação conforme a faixa de IMC.
- Tabela de referência nas cores azul e cinza.
- Escala visual colorida com destaque para a categoria calculada.

## 🧠 Exemplo de Uso

Entrada:

```text
Peso: 70
Altura: 1,75
```

Resultado esperado:

```text
IMC: 22,86
Classificação: Peso ideal (parabéns)
```

## 🏗️ Estrutura do Projeto

```text
ProjetoIMC/
├── src/
│   └── programa/
│       ├── Main.java
│       ├── CalculadoraIMCService.java
│       ├── CategoriaIMC.java
│       └── PainelEscalaIMC.java
├── README.md
└── .gitignore
```

## 🧩 Organização do Código

### `Main.java`

Classe responsável pela interface principal da aplicação. Ela monta a janela, os campos de entrada, o botão de cálculo, a tabela de referência e o rodapé com o resultado.

### `CalculadoraIMCService.java`

Classe de serviço responsável pela regra de negócio do cálculo. Ela valida peso e altura, calcula o IMC e obtém a classificação correspondente.

### `CategoriaIMC.java`

Enum que centraliza as faixas de IMC. Ele guarda os limites de cada categoria, o título exibido na escala, a faixa textual e a descrição do resultado.

### `PainelEscalaIMC.java`

Componente visual personalizado que desenha a escala de IMC com silhuetas coloridas. Também destaca a categoria calculada após o usuário clicar em `Calcular IMC`.

## ⚖️ Regras de Classificação

| IMC | Classificação |
| :--- | :--- |
| 18,5 ou menos | Abaixo do peso |
| Entre 18,6 e 24,9 | Peso ideal (parabéns) |
| Entre 25,0 e 29,9 | Levemente acima do peso |
| Entre 30,0 e 34,9 | Obesidade grau I |
| Entre 35,0 e 39,9 | Obesidade grau II (severa) |
| Acima de 40,0 | Obesidade III (mórbida) |

## 🛠️ Tecnologias Utilizadas

- **Java 21**
- **Swing** para construção da interface gráfica
- **Java 2D** para desenhar a escala visual
- **Enum** para organizar as categorias de IMC

## ✅ Pré-requisitos

Antes de executar o projeto, verifique se o JDK está instalado:

```bash
java -version
javac -version
```

O projeto foi descrito usando Java 21, mas também pode funcionar em versões recentes do Java que tenham suporte completo ao Swing.

## 🚀 Como Executar

Na pasta raiz do projeto, compile os arquivos:

```bash
javac -d out src/programa/*.java
```

Depois execute a classe principal:

```bash
java -cp out programa.Main
```

## 🔍 Boas Práticas Aplicadas

- Separação entre interface gráfica, regra de cálculo e domínio.
- Validação de entrada antes do cálculo.
- Uso de `enum` para evitar regras espalhadas no código.
- Componente visual próprio para manter a interface organizada.
- Código sem dependências externas, facilitando compilação e execução.

---

Desenvolvido com foco em organização, clareza e boas práticas de desenvolvimento. ✨
