package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeLivros {
    List<Livro> catalogo = new ArrayList<>();


    public String adicionarLivro(Livro livro){
        if(livro == null){
            System.out.println("Livro não pode ser nulo");
            return "Erro ao adicionar livro.";
        }
        if(livro.getTitulo() == null || livro.getTitulo().trim().isEmpty()){
            System.out.println("Título do livro não pode ser nulo ou vazio");
            return "Erro ao adicionar livro.";
        }
        if(livro.getAutor() == null || livro.getAutor().trim().isEmpty()){
            System.out.println("Autor do livro não pode ser nulo ou vazio");
            return "Erro ao adicionar livro.";
        }
        catalogo.add(livro);

        return "Livro adicionado com sucesso!\n " + livro.toString();
    }


    public List<Livro> listarLivros() {
        return catalogo ;
    }

    public boolean removerLivro(int id){
        for(int i = 0; i < catalogo.size(); i++){
            if(catalogo.get(i).getId() == id){
                catalogo.remove(i);
                return true;
            }
        }
        System.out.println("Livro com ID " + id + " não encontrado.");
        return false;
    }

    public Livro buscarLivroPorTitulo(String titulo){
        for(Livro livro : catalogo){
            if(livro.getTitulo().equalsIgnoreCase(titulo)){
                return livro;
            }
        }
        System.out.println("Livro com título '" + titulo + "' não encontrado.");
        return null;
    }
}
