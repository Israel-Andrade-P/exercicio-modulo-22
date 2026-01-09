import java.time.LocalDateTime;

void main() {
    Evento evento = new Evento("Rock em Rio", LocalDateTime.now(), DiaDaSemana.SEXTA);
    evento.setDataHora(evento.getDataHora().plusDays(5));
    System.out.println(evento.getDataHora());
    ZonedDateTime saoPauloTime = evento.getDataHora().atZone(ZoneId.of("UTC")).withZoneSameInstant(ZoneId.of("America/Sao_Paulo"));
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy").withZone(ZoneId.of("America/Sao_Paulo"));
    evento.exibirEvento(formatter.format(saoPauloTime));
}
