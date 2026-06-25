package org.example;

import org.example.model.GerenciadorDeLivros;
import org.example.model.Livro;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        GerenciadorDeLivros gerenciador = new GerenciadorDeLivros();

        while (opcao != 5){
            System.out.println("------Gerenciador de Livros------");
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Buscar livro por título");
            System.out.println("4 - Remover livro por ID");
            System.out.println("5 - Sair");
            System.out.println("Escolha uma opção:");
            opcao = sc.nextInt();
            sc.nextLine(); // Consumir a quebra de linha

            switch (opcao) {
                case 1:
                    System.out.println("Adicionando livro...");
                    System.out.println("Digite o título do livro:");
                    String titulo = sc.nextLine();
                    System.out.println("Digite o autor do livro:");
                    String autor = sc.nextLine();
                    System.out.println("Digite o preço do livro:");
                    double preco = sc.nextDouble();
                    sc.nextLine();
                    Livro novoLivro = new Livro(titulo, autor, preco);
                    System.out.println(gerenciador.adicionarLivro(novoLivro));

                    break;
                case 2:
                    System.out.println("Listando livros...");
                    List<Livro> listaAtual = gerenciador.listarLivros();
                    if (listaAtual.isEmpty()) {
                        System.out.println("Nenhum livro cadastrado.");
                    }else{
                        for (Livro livro : listaAtual) {
                            System.out.println(livro);
                        }
                    }
                    System.out.println("Total de livros: " + gerenciador.listarLivros().size());
                    break;
                case 3:
                    System.out.println("Digite o Título do livro que deseja buscar:");
                    String tituloBusca = sc.nextLine();


                    Livro livroEncontrado = gerenciador.buscarLivroPorTitulo(tituloBusca);


                    if (livroEncontrado != null) {
                        System.out.println("--- Livro Encontrado ---");
                        System.out.println(livroEncontrado);
                    } else {
                        System.out.println("Erro: Livro com título '" + tituloBusca + "' não encontrado.");
                    }
                    break;
                case 4:
                System.out.println("Digite o ID do livro que deseja remover:");
                int idParaRemover = sc.nextInt();
                    System.out.println(gerenciador.removerLivro(idParaRemover) ? "Livro removido com sucesso!" : "Erro ao remover livro.");
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}