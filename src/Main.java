
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Main {

    public static void main(String[] args) {


        LocalDateTime dataAtual = LocalDateTime.now();


        DiaDaSemana dia = DiaDaSemana.values()[
                dataAtual.getDayOfWeek().getValue() - 1
                ];

        Evento evento = new Evento(
                "Reunião de equipe",
                dataAtual,
                dia
        );


        System.out.println("=== DADOS DO EVENTO ===");
        evento.exibirEvento();


        LocalDateTime novaData = evento.getDataHora().plusDays(5);

        System.out.println("\n=== DATA APÓS 5 DIAS ===");
        System.out.println(novaData);


        ZonedDateTime horarioSaoPaulo = evento.getDataHora()
                .atZone(ZoneId.systemDefault())
                .withZoneSameInstant(ZoneId.of("America/Sao_Paulo"));

        System.out.println("\n=== HORÁRIO DE SÃO PAULO ===");
        System.out.println(horarioSaoPaulo);


        ZonedDateTime horarioGMT = evento.getDataHora()
                .atZone(ZoneId.systemDefault())
                .withZoneSameInstant(ZoneId.of("GMT"));

        System.out.println("\n=== HORÁRIO GMT ===");
        System.out.println(horarioGMT);
    }
}
