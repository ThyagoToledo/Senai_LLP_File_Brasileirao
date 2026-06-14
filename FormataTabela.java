package apresentacao;

import modelo.Time;

import java.util.List;

public class FormataTabela {

    public void exibir(List<Time> classificacao) {
        int larguraNome = classificacao.stream()
                .mapToInt(t -> t.getNome().length())
                .max()
                .orElse(10);
        larguraNome = Math.max(larguraNome, 4);

        String separador = "+" + "-".repeat(5) + "+" + "-".repeat(larguraNome + 2) + "+" + "-".repeat(8) + "+" + "-".repeat(8) + "+";
        String formatoLinha = "| %-3s | %-" + larguraNome + "s | %-6s | %-6s |";

        System.out.println(separador);
        System.out.printf(formatoLinha + "%n", "#", "Time", "Pontos", "Saldo");
        System.out.println(separador);

        for (int i = 0; i < classificacao.size(); i++) {
            Time time = classificacao.get(i);
            String posicao = (i + 1) + "º";
            System.out.printf(formatoLinha + "%n",
                    posicao,
                    time.getNome(),
                    time.getPontos(),
                    time.getSaldoDeGols());
        }

        System.out.println(separador);
    }
}
