import java.util.Scanner;
import java.util.ArrayList;

//to-do-list
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Todo> lista = new ArrayList<>();

        while(true){
            System.out.println("\n--- TO DO LIST ---");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Concluir tarefa");
            System.out.println("0 - Sair");

            int opcao = sc.nextInt();
            sc.nextLine();

            if(opcao == 1){
                System.out.println("Digite a tarefa: ");
                String desc = sc.nextLine();

                lista.add(new Todo(desc));

            }else if (opcao == 2){
                for(int i = 0; i < lista.size(); i++){
                    System.out.print(i + " - ");
                    lista.get(i).exibir();
                }
            } else if (opcao == 3) {

            System.out.print("Número da tarefa: ");
            int index = sc.nextInt();

            if (index >= 0 && index < lista.size()) {
                lista.get(index).concluir();
            } else {
                System.out.println("Tarefa inválida!");
            }

        } else if (opcao == 0) {
            break;
        }
    }

        sc.close();
}
}