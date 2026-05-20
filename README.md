# LNPG - Capítulo 9: Subprogramas
 
**Nome:** Emily Cecília  
**Turma:** BSI - 2º Semestre - IFAL Maceió  
**Disciplina:** Linguagens de Programação
 
## Descrição do Projeto
 
Este repositório contém as atividades práticas sobre subprogramas, modularização e passagem de parâmetros, baseadas no Capítulo 9 do livro "Conceitos de Linguagens de Programação" de Robert W. Sebesta.
 
---

### Tarefa 1 - Modularização em Java
Nessa tarefa foi desenvolvido um sistema acadêmico que solicita o nome do aluno e suas 3 notas, calcula a média e retorna a situação: Aprovado, Recuperação ou Reprovado, dependendo da media
Ao utilizar a versão modularizada, percebe-se que a legibilidade do código ficou mais clara e organizada, pois cada função foi definida com poucas linhas e com uma responsabilidade específica, facilitando futuras alterações e manutenções. Além disso, a função `calcularMedia()` poderá ser reutilizada futuramente em outros sistemas ou funcionalidades. Já na versão com todo o código concentrado no `main`, essa reutilização seria praticamente impossível, reduzindo o reaproveitamento do código.



### Tarefa 2 - Modularização em Python
Sim, está coeso, mas pode ficar mais fluido e natural. Aqui está a versão melhorada:

---

Nesta tarefa foi criado um programa de vendas em Python que coleta do usuário as informações de cada produto, como nome, quantidade e valor unitário. Com esses dados, o sistema realiza os cálculos necessários, determina se a compra se enquadra em alguma faixa de desconto e apresenta ao cliente o valor final a ser pago.

Durante o desenvolvimento, percebeu-se que a função `main()` da versão monolítica apresentava baixa legibilidade, pois misturava entrada de dados, processamento e saída em um mesmo bloco, o que tornava qualquer alteração mais arriscada e trabalhosa.
As partes que se tornaram mais reutilizáveis após a modularização foram os cálculos de subtotal por produto, desconto individual, desconto total e a impressão do cupom. Um exemplo relevante foi a criação da função `calcular_desconto()`, que eliminou a necessidade de repetir a mesma estrutura de `if` e `elif` sempre que o desconto precisava ser calculado.
Com essa organização, qualquer alteração futura pode ser feita diretamente na função responsável por aquela tarefa, sem impactar o restante do código, o que melhora a manutenção, a legibilidade e a organização geral do sistema.

### Tarefa 3 - Passagem de Parâmetros por Valor em Java
Nesta tarefa foi desenvolvido um programa em Java para demonstrar o conceito de passagem de parâmetros por valor em tipos primitivos. O programa mostra que, ao passar uma variável para um método, Java cria uma cópia independente daquele valor, de modo que qualquer alteração feita dentro do método afeta apenas essa cópia local, sem modificar a variável original.
Durante a execução, percebe-se que mesmo após o método dobrar o valor recebido, a variável original permanece inalterada no método `main()`. Isso ocorre porque Java aloca dois espaços de memória distintos: um para a variável original e outro para o parâmetro do método. As operações realizadas dentro do método afetam somente o segundo espaço, sem qualquer ligação com o primeiro.
Essa regra se aplica a todos os tipos primitivos do Java, como `int`, `double`, `char` e `boolean`. Uma conclusão importante é que, quando se deseja que um método efetivamente modifique um valor, a abordagem correta é retorná-lo com `return`, atribuindo o resultado de volta à variável original. Para casos mais complexos que envolvem múltiplos valores ou alterações diretas, Java utiliza objetos, conceito que será explorado na tarefa seguinte.