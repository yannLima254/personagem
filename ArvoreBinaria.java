package trabalhoED;

public class ArvoreBinaria {
	private No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    

    public void inserir(Personagem personagem) {
        raiz = inserirRecursivo(raiz, personagem);
    }

    private No inserirRecursivo(No atual, Personagem personagem) {
        if (atual == null) {
            return new No(personagem);
        }

        if (personagem.getNivel() < atual.getPersonagem().getNivel()) {
            atual.setEsquerda(inserirRecursivo(atual.getEsquerda(), personagem));
        } else if (personagem.getNivel() > atual.getPersonagem().getNivel()) {
            atual.setDireita(inserirRecursivo(atual.getDireita(), personagem));
        } else {
            System.out.println(">> Ja existe um personagem cadastrado com o nivel "
                    + personagem.getNivel() + ". Insercao nao realizada.");
        }

        return atual;
    }

    

    public Personagem buscarPorNivel(int nivel) {
        return buscarRecursivo(raiz, nivel);
    }

    private Personagem buscarRecursivo(No atual, int nivel) {
        if (atual == null) {
            return null;
        }

        if (nivel == atual.getPersonagem().getNivel()) {
            return atual.getPersonagem();
        } else if (nivel < atual.getPersonagem().getNivel()) {
            return buscarRecursivo(atual.getEsquerda(), nivel);
        } else {
            return buscarRecursivo(atual.getDireita(), nivel);
        }
    }

    

    public void remover(int nivel) {
        if (buscarPorNivel(nivel) == null) {
            System.out.println(">> Nenhum personagem encontrado com o nivel " + nivel + ".");
            return;
        }
        raiz = removerRecursivo(raiz, nivel);
        System.out.println(">> Personagem de nivel " + nivel + " removido com sucesso.");
    }

    private No removerRecursivo(No atual, int nivel) {
        if (atual == null) {
            return null;
        }

        if (nivel < atual.getPersonagem().getNivel()) {
            atual.setEsquerda(removerRecursivo(atual.getEsquerda(), nivel));
        } else if (nivel > atual.getPersonagem().getNivel()) {
            atual.setDireita(removerRecursivo(atual.getDireita(), nivel));
        } else {
            

           
            if (atual.getEsquerda() == null && atual.getDireita() == null) {
                return null;
            }

            
            if (atual.getEsquerda() == null) {
                return atual.getDireita();
            }
            if (atual.getDireita() == null) {
                return atual.getEsquerda();
            }

            
            Personagem sucessor = encontrarMenor(atual.getDireita());
            atual.setPersonagem(sucessor);
            atual.setDireita(removerRecursivo(atual.getDireita(), sucessor.getNivel()));
        }

        return atual;
    }

    private Personagem encontrarMenor(No atual) {
        if (atual.getEsquerda() == null) {
            return atual.getPersonagem();
        }
        return encontrarMenor(atual.getEsquerda());
    }

   
    public void exibirEmOrdem() {
        if (raiz == null) {
            System.out.println(">> A arvore esta vazia.");
            return;
        }
        System.out.println("\n--- Personagens em ordem crescente de nivel ---");
        emOrdemRecursivo(raiz);
    }

    private void emOrdemRecursivo(No atual) {
        if (atual != null) {
            emOrdemRecursivo(atual.getEsquerda());
            System.out.println(atual.getPersonagem());
            emOrdemRecursivo(atual.getDireita());
        }
    }

    public void exibirPreOrdem() {
        if (raiz == null) {
            System.out.println(">> A arvore esta vazia.");
            return;
        }
        System.out.println("\n--- Personagens em pre-ordem ---");
        preOrdemRecursivo(raiz);
    }

    private void preOrdemRecursivo(No atual) {
        if (atual != null) {
            System.out.println(atual.getPersonagem());
            preOrdemRecursivo(atual.getEsquerda());
            preOrdemRecursivo(atual.getDireita());
        }
    }

    public void exibirPosOrdem() {
        if (raiz == null) {
            System.out.println(">> A arvore esta vazia.");
            return;
        }
        System.out.println("\n--- Personagens em pos-ordem ---");
        posOrdemRecursivo(raiz);
    }

    private void posOrdemRecursivo(No atual) {
        if (atual != null) {
            posOrdemRecursivo(atual.getEsquerda());
            posOrdemRecursivo(atual.getDireita());
            System.out.println(atual.getPersonagem());
        }
    }

    

    public Personagem personagemMaisForte() {
        if (raiz == null) {
            return null;
        }
        return maiorRecursivo(raiz);
    }

    private Personagem maiorRecursivo(No atual) {
        if (atual.getDireita() == null) {
            return atual.getPersonagem();
        }
        return maiorRecursivo(atual.getDireita());
    }

    public Personagem personagemMaisFraco() {
        if (raiz == null) {
            return null;
        }
        return menorRecursivo(raiz);
    }

    private Personagem menorRecursivo(No atual) {
        if (atual.getEsquerda() == null) {
            return atual.getPersonagem();
        }
        return menorRecursivo(atual.getEsquerda());
    }

    

    public int quantidadeDePersonagens() {
        return contarRecursivo(raiz);
    }

    private int contarRecursivo(No atual) {
        if (atual == null) {
            return 0;
        }
        return 1 + contarRecursivo(atual.getEsquerda()) + contarRecursivo(atual.getDireita());
    }

    

    public int altura() {
        return alturaRecursiva(raiz);
    }

    private int alturaRecursiva(No atual) {
        if (atual == null) {
            return -1; 
        }
        int alturaEsquerda = alturaRecursiva(atual.getEsquerda());
        int alturaDireita = alturaRecursiva(atual.getDireita());
        return 1 + Math.max(alturaEsquerda, alturaDireita);
    }

    public boolean estaVazia() {
        return raiz == null;
    }
}
