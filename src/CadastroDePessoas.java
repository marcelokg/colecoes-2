import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CadastroDePessoas {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        List<Pessoa> grupoFeminino = new ArrayList<>();
        List<Pessoa> grupoMasculino = new ArrayList<>();

        System.out.println("---Cadastro e Separação de Pessoas---");
        System.out.println("Digite 'sair' para finalizar o cadastro.");
        System.out.print("Digite o nome e o gênero [Nome - Gênero (F ou M)]: ");

        while(true){
            String linha = scanner.nextLine().trim();

            if(linha.equalsIgnoreCase("sair"))
                break;

            String[] partes = linha.split("-");

            if(partes.length != 2){
                System.out.print("Formato inválido. Use (NOME - F ou M): ");
                continue;
            }

            String nome = partes[0].trim();
            String genero = partes[1].trim().toUpperCase();

            if(genero.equals("F") || genero.equals("M")){
                Pessoa novaPessoa = new Pessoa(nome, genero);

                if(genero.equals("F"))
                    grupoFeminino.add(novaPessoa);
                else
                    grupoMasculino.add(novaPessoa);

                System.out.print(nome + " foi cadastrado com sucesso!. Digite os dados de outra pessoa ou 'sair': ");
            } else {
                System.out.print("ERRO. Gênero inválido, por favor digite apenas 'F' ou 'M': ");
            }


        }

        scanner.close();

        System.out.println("\n=========================");
        System.out.println("Grupo Feminino (" + grupoFeminino.size() + " pessoas):" );
        System.out.println("\n=========================");

        grupoFeminino.forEach(System.out::println);

        System.out.println("\n=========================");
        System.out.println("Grupo Masculino (" + grupoMasculino.size() + " pessoas):" );
        System.out.println("\n=========================");

        grupoMasculino.forEach(System.out::println);
    }
}
