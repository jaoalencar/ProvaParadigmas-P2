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