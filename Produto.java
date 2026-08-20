/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loja.model;

import com.mycompany.loja.control.GerenciamentoProdutos;

/**
 *
 * @author Grazy
 */
public final class Produto {
    private int codigo = 200;
    private String nome;
    private String descricao;
    private double preco;
    private String vencimento;
    private int quantidade;
    private String categoria;
    
    public Produto(String nome, String descricao, double preco, int quantidade, String vencimento, String categoria){
        
        this.codigo = GerenciamentoProdutos.codigo;
        this.setNome(nome);
        this.setDescricao(descricao);
        this.setPreco(preco);
        this.setQuantidade(quantidade);
        this.setVencimento(vencimento);
        this.setCategoria(categoria);
        ++GerenciamentoProdutos.codigo;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public String getNome() {
        return this.nome;
    }
   
    public String getDescricao() {
        return this.descricao;
    }
    
    public double getPreco() {
        return this.preco;
    }

    public String getVencimento() {
        return this.vencimento;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    public String getCategoria() {
        return this.categoria;
    }
    
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPreco(double preco) {
        if(preco >= 0){
            this.preco = preco;
        }
    }

    public void setVencimento(String vencimento) {
        this.vencimento = vencimento;
    }

    public void setQuantidade(int quantidade) {
        if(quantidade >= 0){
            this.quantidade = quantidade;
        }
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public String exibirProduto(){
        String conteudo = "Codigo: " + this.codigo + 
                "\nNome: " + this.nome +
                "\nDescricao: " + this.descricao +
                "\nPreco: " + this.preco +
                "\nVencimento: " + this.vencimento +
                "\nQuantidade: " + this.quantidade +
                "\nCategoria: " + this.categoria;
        return conteudo;
    }
   
}
