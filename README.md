# ProvaParadigmas-P2
Prova 2 de paradigmas da programação, UCDB 4° semestre. 
---
1 - (2) Considere o código:

    ArrayList<String> nomes = new ArrayList&lt<>();
    nomes.add("Ana");
    nomes.add("Bruno");
    nomes.add("Carla");
    System.out.println(nomes.get(1));

O que será impresso?

:x: a) Ana

:white_check_mark: b) Bruno

:x: c) Carla

:x: d) O código não compila.

---
2 - (2) Sobre a classe ArrayList em Java, assinale a alternativa
CORRETA:

:x: a) ArrayList possui tamanho fixo.

:x: b) ArrayList pertence ao pacote java.lang.

:white_check_mark: c) ArrayList é uma estrutura de dados dinâmica que permite adicionar e
remover elementos.

:x: d) ArrayList só pode armazenar Strings.

---
3 - (2) Qual método remove um elemento pelo índice?

:x: a) delete(int index)

:white_check_mark: b) remove(int index)

:x: c) pop(int index)

:x: d) erase(int index)

---
4 - (4) Crie um ArrayList<Integer> de 1 a 100 e remova todos os
números ímpares.

```java
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //4 - (4) Crie um ArrayList<Integer> de 1 a 100 e remova todos os
        //números ímpares.
        ArrayList<Integer> numeros = new ArrayList<>(1); //Criar array

        //Adiciona numeros até 100
        for(int i =0; i<100; i++){
           numeros.add(i+1);
        }
        int i = 0;
        do {
            if(numeros.get(i) % 2  != 0){
                numeros.remove(i);
                continue;
            }
            else {
                i++;
            }
        }while (i<numeros.size());

        showarray(numeros);
    }
    public static void showarray(ArrayList <Integer> array){
        System.out.println("Array: ");
        for(int i=0; i<array.size(); i++){
            System.out.print(array.get(i) + " ");
        }
        System.out.println();
    }
}
