package repositorio;

import modelo.Partida;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RepositorioDePartidas {
    private final String caminhoArquivo;
    private final AnalisadorDePartida analisador;

    public RepositorioDePartidas(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
        this.analisador = new AnalisadorDePartida();
    }

    public List<Partida> carregarPartidas() throws IOException {
        List<Partida> partidas = new ArrayList<>();

        try (BufferedReader leitor = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                if (!linha.isBlank()) {
                    Partida partida = analisador.analisar(linha);
                    if (partida.isValida()) {
                        partidas.add(partida);
                    }
                }
            }
        }

        return partidas;
    }
}
