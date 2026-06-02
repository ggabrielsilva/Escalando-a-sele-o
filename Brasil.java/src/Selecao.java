public class Selecao {
    String pais;
    String tecnico;
    Jogador j1;
    Jogador j2;
    Jogador j3;
    Jogador j4;

    public Selecao() {
    }

    public Selecao(String pais, String tecnico) {
        this.pais = pais;
        this.tecnico = tecnico;
    }

    public void adicionarJogador1(Jogador novoJogador) {
        this.j1 = novoJogador;
    }

    public void adicionarJogador2(Jogador novoJogador) {
        this.j2 = novoJogador;
    }

    public void adicionarJogador3(Jogador novoJogador) {
        this.j3 = novoJogador;
    }

    public void adicionarJogador4(Jogador novoJogador) {
        this.j4 = novoJogador;
    }

    public void exibirEscalacao() {
        System.out.println("Seleção: " + this.pais);
        System.out.println("Técnico: " + this.tecnico);
        System.out.println("Escalados");
        this.j1.exibirDados();
        this.j2.exibirDados();
        this.j3.exibirDados();
        this.j4.exibirDados();
    }
}