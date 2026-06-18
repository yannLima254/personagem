package trabalhoED;

public class Personagem {
	
	    private String nome;
	    private String classePersonagem;
	    private int nivel;
	    private int pontosDeVida;
	    private String tipoDeArma;

	    public Personagem(String nome, String classePersonagem, int nivel, int pontosDeVida, String tipoDeArma) {
	        this.nome = nome;
	        this.classePersonagem = classePersonagem;
	        this.nivel = nivel;
	        this.pontosDeVida = pontosDeVida;
	        this.tipoDeArma = tipoDeArma;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public String getClassePersonagem() {
	        return classePersonagem;
	    }

	    public int getNivel() {
	        return nivel;
	    }

	    public int getPontosDeVida() {
	        return pontosDeVida;
	    }

	    public String getTipoDeArma() {
	        return tipoDeArma;
	    }

	    @Override
	    public String toString() {
	        return "Nivel: " + nivel +
	                " | Nome: " + nome +
	                " | Classe: " + classePersonagem +
	                " | PV: " + pontosDeVida +
	                " | Arma: " + tipoDeArma;
	    }
	}



