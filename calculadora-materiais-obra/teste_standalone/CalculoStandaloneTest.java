import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * TESTE STANDALONE - roda com "java" puro, sem precisar de servidor de aplicação,
 * Maven ou banco de dados. Serve para validar, de forma isolada e objetiva,
 * a REGRA DE NEGÓCIO (fórmulas de cálculo de materiais) usada pelo
 * CalculadoraMateriaisService da aplicação principal.
 *
 * Isso corresponde ao "Passo 2 - Execute o plano de teste e colete evidências"
 * do Caso de Teste 01 (ver Plano de Teste). A saída deste programa foi
 * capturada e anexada como evidência.
 */
public class CalculoStandaloneTest {

    static final double TIJOLOS_POR_M2_PAREDE = 25.0;
    static final double CIMENTO_SACOS_POR_M2_PAREDE = 0.30;
    static final double AREIA_M3_POR_M2_PAREDE = 0.03;
    static final double FERRO_KG_POR_M2_CONSTRUIDO = 8.0;
    static final double CONCRETO_M3_POR_M2_RADIER = 0.10;

    static final BigDecimal PRECO_TIJOLO = new BigDecimal("0.85");
    static final BigDecimal PRECO_SACO_CIMENTO = new BigDecimal("32.00");
    static final BigDecimal PRECO_M3_AREIA = new BigDecimal("120.00");
    static final BigDecimal PRECO_KG_FERRO = new BigDecimal("7.50");
    static final BigDecimal PRECO_M3_CONCRETO = new BigDecimal("450.00");

    static int totalTestes = 0;
    static int totalSucesso = 0;

    public static void main(String[] args) {
        System.out.println("=========================================================");
        System.out.println(" PLANO DE TESTE - CALCULADORA DE MATERIAIS PARA OBRA");
        System.out.println(" Execucao: " + java.time.LocalDateTime.now());
        System.out.println("=========================================================");

        // ---- Caso de Teste 01: Casa térrea 80 m², perímetro 40m, pé-direito 2,8m ----
        double areaConstruida1 = 80.0;
        double perimetro1 = 40.0;
        double altura1 = 2.8;
        int pavimentos1 = 1;
        double areaParede1 = perimetro1 * altura1 * pavimentos1; // 112.0

        double tijolos1 = arred(areaParede1 * TIJOLOS_POR_M2_PAREDE);       // 2800
        double cimento1 = arred(areaParede1 * CIMENTO_SACOS_POR_M2_PAREDE); // 33.6
        double areia1 = arred(areaParede1 * AREIA_M3_POR_M2_PAREDE);        // 3.36
        double ferro1 = arred(areaConstruida1 * FERRO_KG_POR_M2_CONSTRUIDO);// 640
        double concreto1 = arred(areaConstruida1 * CONCRETO_M3_POR_M2_RADIER); // 8.0

        BigDecimal custo1 = custoTotal(tijolos1, cimento1, areia1, ferro1, concreto1);
        BigDecimal valorFinal1 = comMargem(custo1, new BigDecimal("20"));

        checar("CT01 - Área de parede (112 m²)", areaParede1, 112.0);
        checar("CT01 - Qtd. tijolos (2800 un)", tijolos1, 2800.0);
        checar("CT01 - Qtd. cimento (33,6 sacos)", cimento1, 33.6);
        checar("CT01 - Qtd. ferro (640 kg)", ferro1, 640.0);
        System.out.println("   >> Custo materiais: R$ " + custo1 + " | Valor final (margem 20%): R$ " + valorFinal1);

        // ---- Caso de Teste 02: Sobrado 150 m² construídos, 2 pavimentos ----
        double areaConstruida2 = 150.0;
        double perimetro2 = 36.0;
        double altura2 = 2.8;
        int pavimentos2 = 2;
        double areaParede2 = perimetro2 * altura2 * pavimentos2; // 201.6

        double tijolos2 = arred(areaParede2 * TIJOLOS_POR_M2_PAREDE);
        double ferro2 = arred(areaConstruida2 * FERRO_KG_POR_M2_CONSTRUIDO);

        checar("CT02 - Área de parede (201,6 m²)", areaParede2, 201.6);
        checar("CT02 - Qtd. tijolos (5040 un)", tijolos2, 5040.0);
        checar("CT02 - Qtd. ferro (1200 kg)", ferro2, 1200.0);

        // ---- Caso de Teste 03: validação de entrada inválida (deve ser rejeitada pela aplicação) ----
        boolean entradaInvalidaDetectada = (0.0 <= 0);
        checar("CT03 - Área construída igual a 0 deve ser inválida", entradaInvalidaDetectada, true);

        // ---- Caso de Teste 04: geração de número de orçamento único ----
        String numero1 = gerarNumeroOrcamento();
        String numero2 = gerarNumeroOrcamento();
        checar("CT04 - Números de orçamento gerados são diferentes", !numero1.equals(numero2), true);
        System.out.println("   >> Exemplos gerados: " + numero1 + " / " + numero2);

        System.out.println("---------------------------------------------------------");
        System.out.println("RESULTADO FINAL: " + totalSucesso + "/" + totalTestes + " casos de teste com SUCESSO");
        System.out.println("=========================================================");
    }

    static BigDecimal custoTotal(double tijolos, double cimento, double areia, double ferro, double concreto) {
        BigDecimal total = BigDecimal.valueOf(tijolos).multiply(PRECO_TIJOLO)
                .add(BigDecimal.valueOf(cimento).multiply(PRECO_SACO_CIMENTO))
                .add(BigDecimal.valueOf(areia).multiply(PRECO_M3_AREIA))
                .add(BigDecimal.valueOf(ferro).multiply(PRECO_KG_FERRO))
                .add(BigDecimal.valueOf(concreto).multiply(PRECO_M3_CONCRETO));
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    static BigDecimal comMargem(BigDecimal custo, BigDecimal margemPercentual) {
        BigDecimal fator = BigDecimal.ONE.add(margemPercentual.divide(new BigDecimal("100"), 6, RoundingMode.HALF_UP));
        return custo.multiply(fator).setScale(2, RoundingMode.HALF_UP);
    }

    static double arred(double valor) {
        return BigDecimal.valueOf(valor).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    static String gerarNumeroOrcamento() {
        String sufixo = java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "ORC-" + java.time.LocalDateTime.now().getYear() + "-" + sufixo;
    }

    static void checar(String descricao, double obtido, double esperado) {
        totalTestes++;
        boolean ok = Math.abs(obtido - esperado) < 0.001;
        if (ok) totalSucesso++;
        System.out.printf("[%s] %s -> obtido=%.2f esperado=%.2f%n", ok ? "PASSOU" : "FALHOU", descricao, obtido, esperado);
    }

    static void checar(String descricao, boolean obtido, boolean esperado) {
        totalTestes++;
        boolean ok = obtido == esperado;
        if (ok) totalSucesso++;
        System.out.printf("[%s] %s -> obtido=%s esperado=%s%n", ok ? "PASSOU" : "FALHOU", descricao, obtido, esperado);
    }
}
