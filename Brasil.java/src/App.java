public class App {
    public static void main(String[] args) {

        Jogador jogador1 = new Jogador("Neymar", 10, "Meia Atacante", 0);
        Jogador jogador2 = new Jogador("Vinicius Jr", 7, "Ponta Esquerda", 0);
        Jogador jogador3 = new Jogador("Alisson", 1, "Goleiro", 0);

        Jogador jogador4 = new Jogador();
        jogador4.nome = "Endrick";
        jogador4.camisa = 9;
        jogador4.posicao = "Centroavante";
        jogador4.golsMarcados = 0;

        jogador4.marcarGol();
        jogador4.marcarGol();

        jogador2.marcarGol();

        System.out.println("Dadosdos Jogadores");
        jogador1.exibirDados();
        jogador2.exibirDados();
        jogador3.exibirDados();
        jogador4.exibirDados();

        Selecao brasil = new Selecao("Brasil", "Dorival Júnior");

        brasil.adicionarJogador1(jogador1);
        brasil.adicionarJogador2(jogador2);
        brasil.adicionarJogador3(jogador3);
        brasil.adicionarJogador4(jogador4);

        System.out.println("Dados da Seleção");
        brasil.exibirEscalacao();
    }
}