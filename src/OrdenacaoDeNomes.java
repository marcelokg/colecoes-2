import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class OrdenacaoDeNomes {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        List<String> nomesList = new ArrayList<>();

        System.out.println("---Ordenação de Nomes em Ordem Alfabética---");
        System.out.print("Digite os nomes separados por vírgula: ");
        String nomesEntrada = scanner.nextLine();

        String[] nomesArray = nomesEntrada.split(",");

        for(String nome : nomesArray){
            nomesList.add(nome.trim());
        }

        Collections.sort(nomesList);

        System.out.println("\nLista Ordenada (Alfabética):");
        for(String nome : nomesList){
            System.out.println(" - " + nome);
        }
    }
}
