
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class main { 
    public static void main (String[] args){
       
    Scanner scanner = new Scanner (System.in);
    Biblioteca biblioteca = new Biblioteca();

    System.err.println("---------------------------\n");
    System.err.println("-----Biblioteca Estadual-----\n");
    System.err.println("---------------------------\n");

    int Opcao = 0;
    
    while (Opcao != 6){
    System.out.println("Escolha uma opção:\n");
    System.out.println("1 - Adicionar livro\n");
    System.out.println("2 - Remover livro\n");
    System.out.println("3 - Emprestar livro\n");
    System.out.println("4 - Devolver livro\n");
    System.out.println("5 - Listar livros disponíveis\n");
    System.out.println("6 - Sair\n");
    System.err.println("---------------------------\n");   

    Opcao = scanner.nextInt();{
    
        switch (Opcao){
            case 1:
                  
                System.out.println("------Adicionar Livro------\n");
                System.out.println("Titulo: ");
                String titulo = scanner.nextLine();
                System.out.println("Autor: ");
                String autor = scanner.nextLine();
                System.out.println("Ano de Publicacao: ");
                int anoPublicacao = scanner.nextInt();
                System.out.println("O livro está disponível para emprestimo por padrão, caso ele não esteja, mude a disponibilidade do mesmo!");

                Livro livro = new Livro(titulo, autor, anoPublicacao, false);

                biblioteca.adicionarLivro(livro);

                System.out.println("Livro adicionado com sucesso!");
                System.out.println("---------------------------\n");
            break;
            case 2:

                System.out.println("------Remover Livro------\n");
                System.out.println("Digite o título do livro que deseja remover: ");
                String tituloRemover = scanner.nextLine();
                biblioteca.removerLivro(tituloRemover);
            break;
            case 3:
                System.out.println("------Emprestar Livro------\n");
                System.out.println("Digite o título do livro que deseja remover: ");
            break;
            case 4:
           
            break;
            case 5:
            
            break;
            default:
            System.out.println("Opção inválida\n");
            break;
        }
    }
}
}
}

