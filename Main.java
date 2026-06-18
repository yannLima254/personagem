package trabalhoED;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	 static Scanner scanner = new Scanner(System.in);
	    static ArvoreBinaria arvore = new ArvoreBinaria();

	    public static void main(String[] args) {
	        int opcao;

	        do {
	            exibirMenu();
	            opcao = lerOpcaoMenu();

	            switch (opcao) {
	                case 1:
	                    inserirPersonagem();
	                    break;
	                case 2:
	                    buscarPersonagem();
	                    break;
	                case 3:
	                    removerPersonagem();
	                    break;
	                case 4:
	                    arvore.exibirEmOrdem();
	                    break;
	                case 5:
	                    exibirMaisForte();
	                    break;
	                case 6:
	                    exibirMaisFraco();
	                    break;
	                case 7:
	                    System.out.println("\n>> Quantidade de personagens cadastrados: "
	                            + arvore.quantidadeDePersonagens());
	                    break;
	                case 8:
	                    System.out.println("\n>> Altura da arvore: " + arvore.altura());
	                    break;
	                case 9:
	                    arvore.exibirPreOrdem();
	                    break;
	                case 10:
	                    arvore.exibirPosOrdem();
	                    break;
	                case 11:
	                    System.out.println("\nEncerrando o sistema. Ate a proxima aventura!");
	                    break;
	                default:
	                    System.out.println("\n>> Opcao invalida! Tente novamente.");
	            }

	            System.out.println();

	        } while (opcao != 11);

	        scanner.close();
	    }

	   

	    static void exibirMenu() {
	        System.out.println("=============================================");
	        System.out.println("   SISTEMA DE CADASTRO DE PERSONAGENS - RPG   ");
	        System.out.println("=============================================");
	        System.out.println("1  - Inserir personagem");
	        System.out.println("2  - Buscar personagem pelo nivel");
	        System.out.println("3  - Remover personagem");
	        System.out.println("4  - Exibir personagens em ordem crescente de nivel");
	        System.out.println("5  - Exibir personagem mais forte");
	        System.out.println("6  - Exibir personagem mais fraco");
	        System.out.println("7  - Mostrar quantidade de personagens");
	        System.out.println("8  - Mostrar altura da arvore");
	        System.out.println("9  - Exibir personagens em pre-ordem");
	        System.out.println("10 - Exibir personagens em pos-ordem");
	        System.out.println("11 - Encerrar sistema");
	        System.out.println("=============================================");
	        System.out.print("Escolha uma opcao: ");
	    }

	    static int lerOpcaoMenu() {
	        try {
	            int opcao = scanner.nextInt();
	            scanner.nextLine();
	            return opcao;
	        } catch (InputMismatchException e) {
	            scanner.nextLine();
	            return -1;
	        }
	    }

	   

	    static void inserirPersonagem() {
	        System.out.println("\n--- Inserir novo personagem ---");

	        System.out.print("Nome: ");
	        String nome = scanner.nextLine();

	        System.out.print("Classe (Guerreiro, Mago, Arqueiro...): ");
	        String classePersonagem = scanner.nextLine();

	        int nivel = lerInteiro("Nivel: ");
	        int pontosDeVida = lerInteiro("Pontos de vida: ");

	        System.out.print("Tipo de arma: ");
	        String tipoDeArma = scanner.nextLine();

	        Personagem personagem = new Personagem(nome, classePersonagem, nivel, pontosDeVida, tipoDeArma);
	        arvore.inserir(personagem);

	        System.out.println(">> Personagem inserido com sucesso!");
	    }

	    static void buscarPersonagem() {
	        int nivel = lerInteiro("\nDigite o nivel do personagem que deseja buscar: ");
	        Personagem encontrado = arvore.buscarPorNivel(nivel);

	        if (encontrado != null) {
	            System.out.println(">> Personagem encontrado:");
	            System.out.println(encontrado);
	        } else {
	            System.out.println(">> Nenhum personagem encontrado com o nivel " + nivel + ".");
	        }
	    }

	    static void removerPersonagem() {
	        int nivel = lerInteiro("\nDigite o nivel do personagem que deseja remover: ");
	        arvore.remover(nivel);
	    }

	    static void exibirMaisForte() {
	        Personagem maisForte = arvore.personagemMaisForte();
	        if (maisForte != null) {
	            System.out.println("\n>> Personagem mais forte (maior nivel):");
	            System.out.println(maisForte);
	        } else {
	            System.out.println("\n>> A arvore esta vazia.");
	        }
	    }

	    static void exibirMaisFraco() {
	        Personagem maisFraco = arvore.personagemMaisFraco();
	        if (maisFraco != null) {
	            System.out.println("\n>> Personagem mais fraco (menor nivel):");
	            System.out.println(maisFraco);
	        } else {
	            System.out.println("\n>> A arvore esta vazia.");
	        }
	    }

	  

	    static int lerInteiro(String mensagem) {
	        int valor;
	        while (true) {
	            System.out.print(mensagem);
	            try {
	                valor = scanner.nextInt();
	                scanner.nextLine();
	                return valor;
	            } catch (InputMismatchException e) {
	                System.out.println(">> Entrada invalida! Digite um numero inteiro.");
	                scanner.nextLine();
	            }
	        }
	    }

}
