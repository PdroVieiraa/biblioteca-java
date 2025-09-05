import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private final List<Livro> livros = new ArrayList<>(); //lista de livros
    Scanner scanner = new Scanner(System.in);


    public void adicionarLivro(Livro livro){
        livros.add(livro);
    }

    public void removerLivro(String titulo){
        livros.remove(titulo);
    }

    public void emprestarLivro(String titulo){
        for (int i =0; i<livros.size(); i++){
            if (livros.get(i).getTitulo().equals(titulo)){
                livros.get(i).setDisponivel(false);
                System.out.println("Livro emprestado com sucesso!");
            }
            else {
                System.out.println("Livro não encontrado ou já emprestado");
        }}

    }

    public void devolverLivro(String titulo){
          for (int i =0; i<livros.size(); i++){
            if (livros.get(i).getTitulo().equals(titulo)){
                livros.get(i).setDisponivel(true);
                System.out.println("Livro devolvido com sucesso!");
            }
            else {
                System.out.println("Livro não encontrado!");
        }}
    }

    public void listarLivrosDisponiveis(){
        System.out.println("Livros disponíveis:");
        for (int i =0; i < livros.size(); i++){
            if(livros.get(i).getDisponivel() == true){
                System.out.println(livros.get(i).toString());
        }
    }   
}
}
