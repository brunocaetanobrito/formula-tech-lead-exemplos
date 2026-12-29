import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

/**
 * Confere a coerência entre os documentos de uma demanda. Java 21, sem dependências.
 *
 *   java tools/ValidaDemanda.java                      todas as pastas de demandas/
 *   java tools/ValidaDemanda.java demandas/DEM-001-x   uma pasta
 *
 * Sai com código 1 quando encontra erro. Ele confere os códigos (CA, T, TS), não a qualidade do texto.
 */
public class ValidaDemanda {

    private static final Pattern CRITERIO = Pattern.compile("CA-\\d+");
    private static final Pattern CRITERIO_DEFINIDO = Pattern.compile("(?m)^### (CA-\\d+)");
    private static final Pattern PERGUNTA_ABERTA = Pattern.compile("(?m)^- \\[ \\] (P-\\d+)");
    private static final Pattern CONTRATO = Pattern.compile("\\b[A-Z]\\w+\\.v\\d+\\b");
    private static final Pattern REPO_CATALOGO = Pattern.compile("(?m)^\\| ([a-z][a-z0-9-]+) \\|");
    private static final Pattern TAREFA = Pattern.compile("(?m)^\\| (T-\\d+) \\| ([^|]+) \\|(.*)$");
    private static final Pattern TESTE = Pattern.compile("(?m)^\\| (TS-\\d+) \\|([^|]*)\\|");

    public static void main(String[] args) throws IOException {
        List<Path> pastas = args.length > 0 ? List.of(Path.of(args[0])) : todasAsDemandas();
        if (pastas.isEmpty()) {
            System.out.println("Nenhuma demanda encontrada.");
            return;
        }
        int total = 0;
        for (Path pasta : pastas) {
            List<String> erros = valida(pasta);
            System.out.println(pasta.getFileName() + ": " + (erros.isEmpty() ? "ok" : erros.size() + " erro(s)")
                    + " (aprovações: " + aprovacoesMarcadas(pasta) + " de 3)");
            erros.forEach(e -> System.out.println("  - " + e));
            total += erros.size();
        }
        if (total > 0) System.exit(1);
    }

    static List<String> valida(Path pasta) throws IOException {
        List<String> erros = new ArrayList<>();
        if (!Files.isDirectory(pasta)) return List.of("pasta não encontrada: " + pasta);

        String aprovacoes = le(pasta, "aprovacoes.md", erros);
        boolean a1 = aprovada(aprovacoes, 1);
        boolean a2 = aprovada(aprovacoes, 2);
        boolean a3 = aprovada(aprovacoes, 3);
        if (a2 && !a1) erros.add("aprovação 2 marcada sem a aprovação 1");
        if (a3 && !a2) erros.add("aprovação 3 marcada sem a aprovação 2");

        Set<String> criterios = new TreeSet<>();
        if (a1) {
            criterios = acha(CRITERIO_DEFINIDO, le(pasta, "01-historia.md", erros));
            if (criterios.isEmpty()) erros.add("história sem critério de aceite (### CA-01)");
            for (String p : acha(PERGUNTA_ABERTA, le(pasta, "02-gap.md", erros)))
                erros.add(p + " está sem resposta e a aprovação 1 já foi marcada");
        }
        if (a2) {
            for (String c : acha(CONTRATO, le(pasta, "03-arquitetura.md", erros)))
                if (!Files.exists(Path.of("catalogo/contratos", c + ".json")))
                    erros.add("contrato " + c + " não existe em catalogo/contratos");
            le(pasta, "04-dados.md", erros);
        }
        if (a3) {
            Set<String> repos = acha(REPO_CATALOGO, Files.readString(Path.of("catalogo/sistema.md")));
            Set<String> comTarefa = new TreeSet<>();
            String plano = le(pasta, "05-plano.md", erros);
            if (!plano.isEmpty() && !secaoPreenchida(plano, "O que muda no catálogo"))
                erros.add("05-plano.md não diz o que muda no catálogo (se nada muda, escreva \"Nada\")");
            var tarefas = TAREFA.matcher(plano);
            while (tarefas.find()) {
                String repo = tarefas.group(2).trim();
                if (!repos.contains(repo)) erros.add(tarefas.group(1) + " usa repositório fora do catálogo: " + repo);
                comTarefa.addAll(acha(CRITERIO, tarefas.group(3)));
            }
            Set<String> comTeste = new TreeSet<>();
            var testes = TESTE.matcher(le(pasta, "06-testes.md", erros));
            while (testes.find()) comTeste.addAll(acha(CRITERIO, testes.group(2)));

            for (String ca : criterios) {
                if (!comTarefa.contains(ca)) erros.add(ca + " não tem tarefa no plano");
                if (!comTeste.contains(ca)) erros.add(ca + " não tem teste");
            }
        }
        return erros;
    }

    private static boolean secaoPreenchida(String texto, String titulo) {
        var m = Pattern.compile("(?ms)^## " + Pattern.quote(titulo) + "\\s*$(.*?)(?=^## |\\z)").matcher(texto);
        return m.find() && !m.group(1).isBlank();
    }

    private static long aprovacoesMarcadas(Path pasta) throws IOException {
        Path arquivo = pasta.resolve("aprovacoes.md");
        if (!Files.exists(arquivo)) return 0;
        String texto = Files.readString(arquivo);
        return IntStream.rangeClosed(1, 3).filter(n -> aprovada(texto, n)).count();
    }

    private static boolean aprovada(String texto, int numero) {
        return Pattern.compile("(?mi)^- \\[x\\] Aprovação " + numero + ":").matcher(texto).find();
    }

    private static Set<String> acha(Pattern padrao, String texto) {
        Set<String> achados = new TreeSet<>();
        var m = padrao.matcher(texto);
        while (m.find()) achados.add(m.groupCount() > 0 ? m.group(1) : m.group());
        return achados;
    }

    private static String le(Path pasta, String arquivo, List<String> erros) throws IOException {
        Path caminho = pasta.resolve(arquivo);
        if (Files.exists(caminho)) return Files.readString(caminho);
        erros.add("falta o arquivo " + arquivo);
        return "";
    }

    private static List<Path> todasAsDemandas() throws IOException {
        Path raiz = Path.of("demandas");
        if (!Files.isDirectory(raiz)) return List.of();
        try (var itens = Files.list(raiz)) {
            return itens.filter(Files::isDirectory).sorted().toList();
        }
    }
}
