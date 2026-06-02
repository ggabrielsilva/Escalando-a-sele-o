public class Jogador {
    String nome;
    int camisa;
    String posicao;
    int golsMarcados;

    public Jogador() {
    }

    public Jogador(String nome, int camisa, String posicao, int golsMarcados) {
        this.nome = nome;
        this.camisa = camisa;
        this.posicao = posicao;
        this.golsMarcados = golsMarcados;
    }

    public void marcarGol() {
        this.golsMarcados = this.golsMarcados + 1;
    }

    public void exibirDados() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Camisa: " + this.camisa);
        System.out.println("Posição: " + this.posicao);
        System.out.println("Gols: " + this.golsMarcados);
    }
}