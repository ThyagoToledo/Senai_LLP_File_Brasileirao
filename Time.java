package modelo;

public class Time implements Comparable<Time> {
    private final String nome;
    private int pontos;
    private int golsMarcados;
    private int golsSofridos;

    public Time(String nome) {
        this.nome = nome;
        this.pontos = 0;
        this.golsMarcados = 0;
        this.golsSofridos = 0;
    }

    public void adicionarVitoria(int golsMarcados, int golsSofridos) {
        this.pontos += 3;
        this.golsMarcados += golsMarcados;
        this.golsSofridos += golsSofridos;
    }

    public void adicionarEmpate(int golsMarcados, int golsSofridos) {
        this.pontos += 1;
        this.golsMarcados += golsMarcados;
        this.golsSofridos += golsSofridos;
    }

    public void adicionarDerrota(int golsMarcados, int golsSofridos) {
        this.golsMarcados += golsMarcados;
        this.golsSofridos += golsSofridos;
    }

    public int getSaldoDeGols() {
        return golsMarcados - golsSofridos;
    }

    public String getNome() { return nome; }
    public int getPontos() { return pontos; }
    public int getGolsMarcados() { return golsMarcados; }
    public int getGolsSofridos() { return golsSofridos; }

    @Override
    public int compareTo(Time outro) {
        if (this.pontos != outro.pontos) {
            return Integer.compare(outro.pontos, this.pontos);
        }
        return Integer.compare(outro.getSaldoDeGols(), this.getSaldoDeGols());
    }
}
