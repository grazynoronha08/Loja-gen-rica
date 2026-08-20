/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loja.control;

import com.mycompany.loja.model.Produto;
import java.util.LinkedList;

/**
 *
 * @author Grazy
 */
public class GerenciamentoProdutos {
    private LinkedList<Produto> produtos;
    public static int codigo = 200;
    private static GerenciamentoProdutos instance = null; 
    private LinkedList<String> carrinho;
    private double total;

    private GerenciamentoProdutos() {
        this.produtos = new LinkedList<Produto>();
        this.carrinho = new LinkedList<String>();
        this.total = 0;
    }
    
    public static GerenciamentoProdutos getInstance(){
        if (instance == null) {
            instance = new GerenciamentoProdutos();
        }
        return instance;
    }
    
    public void adicionarProduto(Produto produto){
        this.produtos.add(produto);
    }
    
    public String listarProdutos(){    
        String conteudo = "";
        for(Produto produto : this.produtos){
            conteudo = conteudo + produto.exibirProduto() + "\n\n";
        }
        return conteudo;
    }
    
    public Produto buscarProduto(int codigo){
        for(Produto produto : this.produtos){
            if(produto.getCodigo() == codigo){
                return produto;
            }
        }
        return null;
    }
    
    public Produto excluirProduto(int codigo){
        for(Produto produto : this.produtos){
            if(produto.getCodigo() == codigo){
                this.produtos.remove(produto);
                }
            } 
        return null;
    }
    
    public void atualizarProduto(int codigo, String nome, String descricao, double preco, int quantidade, String vencimento, String categoria){
        for(Produto produto : this.produtos){
            if(codigo == produto.getCodigo()){
                produto.setNome(nome);
                produto.setPreco(preco);
                produto.setQuantidade(quantidade);
                produto.setVencimento(vencimento);
                produto.setCategoria(categoria);
                produto.setDescricao(descricao);
                return;
            }
        }
    }

    public void adicionarCarrinho(Produto produto, int quantidade){
        String conteudo = "\nCodigo:" + produto.getCodigo() + 
                "\nNome:" + produto.getNome() +
                "\nQuantidade:" + quantidade + 
                "\nPreco: " + (produto.getPreco() * quantidade) + "\n"; 
        this.total += (produto.getPreco() * quantidade);
        this.carrinho.add(conteudo);
        produto.setQuantidade(produto.getQuantidade() - quantidade);
    }
    
    public String verCarrinho(){
        String conteudo = "";
        for(String compra : this.carrinho){
            conteudo = conteudo + compra;
        }
        return conteudo + "\nTotal: " + this.total + "\n";
    }
    
    public String verificarEstoque(){
        String conteudo = "";
        if(this.carrinho.size() == 0){
            return "Nenhum produto no estoque";
        }
        for(Produto produto : this.produtos){
            if(produto.getQuantidade() == 0){
                conteudo += "Codigo:" + produto.getCodigo() +
                        "Nome:" + produto.getNome() +
                        "Descricao:" + produto.getDescricao() +
                        "Preco:" + produto.getPreco();
            }
        }
        if(conteudo.equals("")){
            return "Os produtos possuem itens";
        }
        return conteudo;
    }
    
    public String verificarEstoque(int margem){
        String conteudo = "";
        if(this.produtos.size() == 0){
            return "Nenhum produto no estoque";
        }
        for(Produto produto : this.produtos){
            if(produto.getQuantidade() <= margem){
                conteudo += "Codigo:" + produto.getCodigo() +
                        "\nNome:" + produto.getNome() +
                        "\nDescricao:" + produto.getDescricao() +
                        "\nPreco:" + produto.getPreco();
            }
        }
        if(conteudo.equals("")){
            return "Os produtos possuem itens";
        }
        return conteudo;
    }
    
    public String finalizarCompra(){
        String conteudo = "";
        for(String compra : this.carrinho){
            conteudo += conteudo + compra;
        }
        conteudo = conteudo + this.carrinho + "\nTotal: " + this.total + "\n" + "Compra concluida com sucesso";
        this.carrinho.clear();
        this.total = 0;
        return conteudo;
    }
    
}
