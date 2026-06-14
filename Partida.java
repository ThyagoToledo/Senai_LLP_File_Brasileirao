package modelo;

public class Partida {
    private final int rodada;
    private final String nomeTimeCasa;
    private final String nomeTimeVisitante;
    private final int golsTimeCasa;
    private final int golsTimeVisitante;
    private final boolean valida;

    public Partida(int rodada, String nomeTimeCasa, String nomeTimeVisitante, int golsTimeCasa, int golsTimeVisitante) {
        this.rodada = rodada;
        this.nomeTimeCasa = nomeTimeCasa;
        this.nomeTimeVisitante = nomeTimeVisitante;
        this.golsTimeCasa = golsTimeCasa;
        this.golsTimeVisitante = golsTimeVisitante;
        this.valida = true;
    }

    public Partida(boolean valida) {
        this.rodada = 0;
        this.nomeTimeCasa = null;
        this.nomeTimeVisitante = null;
        this.golsTimeCasa = 0;
        this.golsTimeVisitante = 0;
        this.valida = valida;
    }

    public boolean isValida() { return valida; }
    public int getRodada() { return rodada; }
    public String getNomeTimeCasa() { return nomeTimeCasa; }
    public String getNomeTimeVisitante() { return nomeTimeVisitante; }
    public int getGolsTimeCasa() { return golsTimeCasa; }
    public int getGolsTimeVisitante() { return golsTimeVisitante; }
}
