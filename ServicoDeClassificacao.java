package servico;

import modelo.Partida;
import modelo.Time;

import java.util.*;

public class ServicoDeClassificacao {

    public List<Time> calcularClassificacao(List<Partida> partidas) {
        Map<String, Time> times = new LinkedHashMap<>();

        for (Partida partida : partidas) {
            times.putIfAbsent(partida.getNomeTimeCasa(), new Time(partida.getNomeTimeCasa()));
            times.putIfAbsent(partida.getNomeTimeVisitante(), new Time(partida.getNomeTimeVisitante()));

            Time timeCasa = times.get(partida.getNomeTimeCasa());
            Time timeVisitante = times.get(partida.getNomeTimeVisitante());

            int golsCasa = partida.getGolsTimeCasa();
            int golsVisitante = partida.getGolsTimeVisitante();

            if (golsCasa > golsVisitante) {
                timeCasa.adicionarVitoria(golsCasa, golsVisitante);
                timeVisitante.adicionarDerrota(golsVisitante, golsCasa);
            } else if (golsVisitante > golsCasa) {
                timeVisitante.adicionarVitoria(golsVisitante, golsCasa);
                timeCasa.adicionarDerrota(golsCasa, golsVisitante);
            } else {
                timeCasa.adicionarEmpate(golsCasa, golsVisitante);
                timeVisitante.adicionarEmpate(golsVisitante, golsCasa);
            }
        }

        List<Time> classificacao = new ArrayList<>(times.values());
        Collections.sort(classificacao);
        return classificacao;
    }
}
