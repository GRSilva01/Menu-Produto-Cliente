package br.com.devsdoagi.OrientacaoObjetos.Exerc02;

import java.util.*;

public class Main {

    public static int buscarProdutoPorNome(List<Produto> produtos, String nomeBuscado) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getNome().equalsIgnoreCase(nomeBuscado)) {
                return i;
            }
        }
        return -1;
    }
    public static int buscarClientePorNomeCpf(List<Cliente> clientes, String nomeBuscado, String cpfBuscado) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getNomeCliente().equalsIgnoreCase(nomeBuscado) || clientes.get(i).getCpf().equalsIgnoreCase(cpfBuscado)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int opcao, opcCliente;
        String selectProd;
        List<Produto> produtos = new ArrayList<>();

        List<Cliente> clientes = new ArrayList<>();


            do {
                System.out.println("=====Menu do sistema===== " +
                        "\n1- Realizar compra." +
                        "\n2- Adicionar produto." +
                        "\n3- Alterar nome do produto." +
                        "\n4- Alterar preço do produto." +
                        "\n5- Adicionar/remover do estoque." +
                        "\n6- Exibir informação do estoque de um produto." +
                        "\n6- Menu de Clientes." +
                        "\n0- Sair do sistema.");
                opcao = ler.nextInt();
                switch (opcao) {

                    case 1:{
                        System.out.println("Cpf do cliente: ");
                        String clienteBusca = ler.nextLine();
                        int cliente = buscarClientePorNomeCpf(clientes, "", clienteBusca);
                        List<Produto> produtosComprados = new ArrayList<>();
                        System.out.println("Produto comprado: ");
                        String prodComprado = ler.nextLine();
                        int prodIndex = buscarProdutoPorNome(produtos, prodComprado);

                        break;
                    }

                    case 2: {
                        ler.nextLine();
                        System.out.println("Digite o nome do produto: ");
                        String nome = ler.nextLine();
                        if(buscarProdutoPorNome(produtos, nome) != -1){
                            System.out.println("Produto ja cadastrado.\n");
                            break;
                        }else{
                            double preco;
                            do {
                                System.out.println("Digite preço do produto: R$");
                                preco = ler.nextDouble();
                                if(preco >=0){
                                    System.out.println("valor adicionado ao produto.");
                                }else{
                                    System.out.println("Valor invalido.");
                                }
                            }while (preco <= 0);
                            System.out.println("Digite a quantidade do produto: ");
                            int quantidade = ler.nextInt();
                            ler.nextLine();
                            produtos.add(new Produto(nome, preco, quantidade));
                            break;
                        }
                    }

                    case 3: {
                        ler.nextLine();
                        System.out.println("Digite o nome do produto que deseja:");
                        selectProd = ler.nextLine();
                        int indexProduto = buscarProdutoPorNome(produtos, selectProd);
                        if(indexProduto != -1){
                            System.out.println("Digite o a ser alterado no estoque: ");
                            String nomeAlterar = ler.nextLine();
                            produtos.get(indexProduto).setNome(nomeAlterar);
                        }else {
                            System.out.println("Produto nao encontrado.");
                        }
                        break;
                    }

                    case 4: {
                        ler.nextLine();
                        System.out.println("Digite o nome do produto que deseja:");
                        selectProd = ler.nextLine();
                        int indexProduto = buscarProdutoPorNome(produtos, selectProd);
                        if(indexProduto != -1){
                            System.out.println("Digite o preço a ser alterado no estoque: ");
                            double precoAlterar = ler.nextDouble();
                            produtos.get(indexProduto).setPreco(precoAlterar);
                        }else {
                            System.out.println("Produto nao encontrado.");
                        }
                        break;
                    }

                    case 5: {
                        int valor;
                        ler.nextLine();
                        System.out.println("Digite o nome do produto que deseja:");
                        selectProd = ler.nextLine();
                        int indexProduto = buscarProdutoPorNome(produtos, selectProd);
                        if(indexProduto != -1){
                            System.out.println("Adicionar ou remover: \n1- Adicionar \n2- Remover");
                            int opc = ler.nextInt();
                            if(opc == 1){
                                System.out.println("Digite o valor a ser adicionado:");
                                valor = ler.nextInt();
                                produtos.get(indexProduto).adicionarEstoque(valor);
                            }else if(opc == 2){
                                System.out.println("Digite o valor a ser adicionado:");
                                valor = ler.nextInt();
                                produtos.get(indexProduto).removerEstoque(valor);
                            }else{
                                System.out.println("Valor invalido.");
                            }
                        }else {
                            System.out.println("Produto nao encontrado.");
                        }
                        break;
                    }

                    case 6:{
                        ler.nextLine();
                        System.out.println("Digite o nome do produto que deseja:");
                        selectProd = ler.nextLine();
                        int indexProduto = buscarProdutoPorNome(produtos, selectProd);
                        if(indexProduto != -1){
                            System.out.printf("Nome cadastrado: %S" +
                                    "\nPreço: R$:%.2f" +
                                    "\nQuantidade: %d \n", produtos.get(indexProduto).getNome(), produtos.get(indexProduto).getPreco(), produtos.get(indexProduto).getQuantidade());
                        }else {
                            System.out.println("Produto nao encontrado.");
                        }
                        break;
                    }

                    case 7:{
                        do {
                            System.out.println("=====Menu do Cliente===== " +
                                    "\n1- Cadastrar cliente." +
                                    "\n2- Alterar nome do cliente." +
                                    "\n3- Alterar telefone do cliente." +
                                    "\n4- Alterar email do cliente." +
                                    "\n0- Sair do sistema.");

                            opcCliente = ler.nextInt();
                            switch (opcCliente){
                                case 1:{
                                    ler.nextLine();
                                    System.out.println("Digite o nome do cliente: ");
                                    String nome = ler.nextLine();
                                    System.out.println("Digite seu cpf do cliente: ");
                                    String cpf = ler.nextLine();
                                    if(buscarClientePorNomeCpf(clientes, nome, cpf) != -1){
                                        System.out.println("Cliente ja cadastrado.\n");
                                        break;
                                    }else{
                                        System.out.println("Digite o email do cliente: ");
                                        String email = ler.nextLine();
                                        clientes.add(new Cliente(nome, email, cpf));
                                        break;
                                    }
                                }
                            }
                        }while(opcCliente !=0);
                        break;
                    }

                    case 0: {
                        System.out.println("Saindo do sistema...");
                        break;
                    }

                    default: {
                        System.out.println("numero invalido!!");
                        break;
                    }
                }
            } while (opcao != 0);

    }
}
