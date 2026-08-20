/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loja;
import com.mycompany.loja.view.Tela;
import javax.swing.JOptionPane;

/**
 *
 * @author Grazy
 */
public class Loja {

    static void main(String[] args) {
       Tela tela = new Tela();
       tela.setVisible(true);
 
        /* int opcao, codigo, quantidade, busca, margem;
        String nome,descricao, vencimento, categoria;
        double preco;
        Produto produto;
        GerenciamentoProdutos genProd = new GerenciamentoProdutos(5);
        boolean controle = true;
        while(controle){
           opcao = Integer.parseInt(JOptionPane.showInputDialog(null, """
                                          
                                                                      Sistema de gerenciamento
                                                                      1 - inserir produto
                                                                      2 - listar produtos
                                                                      3 - buscar produto
                                                                      4 - excluir produto
                                                                      5 - atualizar produtos
                                                                      6 - adicionar no carrinho
                                                                      7 - ver carrinho
                                                                      8 - verificar estoque
                                                                      9 - finalizar compra
                                                                      0 - Sair
                                                                      Selecionar uma opcao:"""));
            switch(opcao){
                case 1:
                    //codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o codigo do produto: "));
                    nome = JOptionPane.showInputDialog("Digite o nome do produto: ");
                    descricao = JOptionPane.showInputDialog("Digite o descricao do produto: ");
                    preco = Double.parseDouble(JOptionPane.showInputDialog("Digite o preco do produto: "));
                    vencimento = JOptionPane.showInputDialog("Digite o vencimento do produto: ");
                    quantidade = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade do produto: "));
                    categoria = JOptionPane.showInputDialog("Digite a categoria do produto: ");
                    produto = new Produto(nome, descricao, preco, quantidade, vencimento, categoria);
                    genProd.adicionarProduto(produto);
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, genProd.listarProdutos());
                    break;
                case 3:
                    busca = Integer.parseInt(JOptionPane.showInputDialog("Digite o codigo do produto: "));
                    produto = genProd.buscarProduto(busca);
                    if (produto == null){
                        JOptionPane.showMessageDialog(null, "Produto nao encontrado!");
                    }else {
                        JOptionPane.showMessageDialog(null, produto.exibirProduto());
                    }
                    break;
                case 4:
                    busca = Integer.parseInt(JOptionPane.showInputDialog("Digite o codigo do produto: "));
                    genProd.excluirProduto(busca);
                    break;
                case 5:
                    codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do produto:"));
                    nome = JOptionPane.showInputDialog("Digite o novo nome do produto:");
                    preco = Double.parseDouble(JOptionPane.showInputDialog("Digite o novo preço do produto:"));
                    descricao = JOptionPane.showInputDialog("Digite a nova descrição do produto:");
                    vencimento = JOptionPane.showInputDialog("Digite a nova data de vencimento do produto:");
                    quantidade = Integer.parseInt(JOptionPane.showInputDialog("Digite a nova quantidade do produto:"));
                    categoria = JOptionPane.showInputDialog("Digite a nova categoria do produto:");
                    genProd.atualizarProduto(codigo, nome, descricao, preco, quantidade, vencimento, categoria);
                    break;
                case 6:
                    busca = Integer.parseInt(JOptionPane.showInputDialog("Digite o codigo do produto: "));
                    produto = genProd.buscarProduto(busca);
                    if(produto == null){
                        JOptionPane.showMessageDialog(null, "Produto nao encontrado!");
                    } else{
                        quantidade = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade do produto: "));
                        if(quantidade > produto.getQuantidade()){
                            JOptionPane.showMessageDialog(null, "Quantidade indisponivel");
                        }else{
                            genProd.adicionarCarrinho(produto, quantidade);
                        }
                    }
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null, genProd.verCarrinho());
                    break;
                case 8:
                    margem = Integer.parseInt(JOptionPane.showInputDialog("Digite a margem desejada: "));
                    if (margem == 0){
                        JOptionPane.showMessageDialog(null, genProd.verificarEstoque());
                    }else {
                        JOptionPane.showMessageDialog(null, genProd.verificarEstoque(margem));
                    }
                    break;
                case 9:
                    JOptionPane.showMessageDialog(null,genProd.finalizarCompra());
                    break;
                case 0:
                    controle =  false;
                    JOptionPane.showMessageDialog(null, "Saindo...");
                    break;
            }
        }*/
       
    }
}
