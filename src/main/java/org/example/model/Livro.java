package org.example.model;

public class Livro {
    private String titulo;
    private String autor;
    private double preco;
    private static int contadorID = 0;
    private int id;

    public Livro(String titulo, String autor, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.id = ++contadorID;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public double getPreco() {
        return preco;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Livro: ID:"  + id + " - " + titulo + " - " + autor + " ( Preço: R$ " + String.format("%.2f", preco) + ")";
    }
}
