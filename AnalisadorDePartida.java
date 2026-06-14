package repositorio;

import modelo.Partida;

public class AnalisadorDePartida {

    public Partida analisar(String linha) {
        String[] partes = linha.trim().split(",");
        if (partes.length != 4) {
            return new Partida(false);
        }

        String resultado = partes[3].trim();
        if (!resultado.matches("\\d+x\\d+")) {
            return new Partida(false);
        }

        try {
            int rodada = Integer.parseInt(partes[0].trim());
            String timeCasa = partes[1].trim().replace("_", " ");
            String timeVisitante = partes[2].trim().replace("_", " ");
            String[] gols = resultado.split("x");
            int golsCasa = Integer.parseInt(gols[0]);
            int golsVisitante = Integer.parseInt(gols[1]);

            return new Partida(rodada, timeCasa, timeVisitante, golsCasa, golsVisitante);
        } catch (NumberFormatException e) {
            return new Partida(false);
        }
    }
}
