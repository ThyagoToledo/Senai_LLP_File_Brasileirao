import apresentacao.FormataTabela;
import modelo.Partida;
import modelo.Time;
import repositorio.RepositorioDePartidas;
import servico.ServicoDeClassificacao;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String caminhoArquivo = args.length > 0 ? args[0] : "jogos.txt";

        RepositorioDePartidas repositorio = new RepositorioDePartidas(caminhoArquivo);
        ServicoDeClassificacao servico = new ServicoDeClassificacao();
        FormataTabela formatador = new FormataTabela();

        try {
            List<Partida> partidas = repositorio.carregarPartidas();
            List<Time> classificacao = servico.calcularClassificacao(partidas);
            formatador.exibir(classificacao);
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}
