# Gestão de funcionários em Java

Solução de um desafio técnico: cadastrar funcionários e calcular aumento, idade, aniversários, agrupamentos e salários. Java 17, sem bibliotecas externas.

## O que o programa faz

1. Cadastra 10 funcionários e remove o João.
2. Mostra todos com data e valores no formato brasileiro.
3. Aplica 10% de aumento.
4. Agrupa por função.
5. Lista quem faz aniversário em outubro e dezembro.
6. Encontra o funcionário mais velho e calcula a idade.
7. Ordena por nome, soma os salários e calcula quantos salários mínimos cada um ganha.

```text
=== Após aumento de 10% ===
Maria | 10/10/2000 | R$ 2.210,38 | Operador
Caio | 02/05/1961 | R$ 10.819,75 | Coordenador
Miguel | 14/10/1988 | R$ 21.031,87 | Diretor
Alice | 03/01/1995 | R$ 2.458,15 | Recepcionista
Heitor | 19/11/1999 | R$ 1.718,99 | Operador
Arthur | 31/03/1993 | R$ 4.479,02 | Contador
Laura | 08/07/1994 | R$ 3.312,60 | Gerente
Heloísa | 24/05/2003 | R$ 1.767,54 | Eletricista
Helena | 02/09/1996 | R$ 3.068,92 | Gerente

=== Total dos salários ===
R$ 50.867,22
```

## Decisões no código

- **`BigDecimal` para dinheiro:** `double` acumula erro de centavos. Todo cálculo usa `BigDecimal`, com arredondamento definido.
- **`Period` para idade:** subtrair só os anos erra para quem ainda não fez aniversário.
- **`Stream` e `groupingBy`:** filtros, soma e agrupamento sem laços repetidos.
- **Herança:** `Funcionario` estende `Pessoa`, como pedia o enunciado.

## Como rodar

Precisa do JDK 17 ou mais novo.

```bash
git clone https://github.com/Cor4l92/desafio-java-projedata-funcionarios.git
cd desafio-java-projedata-funcionarios
javac -encoding UTF-8 -d saida ProjetoFuncionarios/src/main/*.java
java -cp saida main.Principal
```

No Windows, se os acentos saírem trocados, rode `chcp 65001` antes e use `java "-Dstdout.encoding=UTF-8" -cp saida main.Principal`.

## Arquivos

| Caminho | Conteúdo |
| --- | --- |
| `ProjetoFuncionarios/src/main/` | Código: `Pessoa`, `Funcionario` e `Principal` |
| `Relatorio-Desafio-Java.pdf` e `Relatorio_2.html` | Relatórios da primeira versão, entregues no desafio |
