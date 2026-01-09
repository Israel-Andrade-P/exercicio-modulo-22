import java.time.LocalDateTime;

public class Evento {
    private String nome;
    private LocalDateTime dataHora;
    private DiaDaSemana diaDaSemana;

    public Evento(String nome, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.nome = nome;
        this.dataHora = dataHora;
        this.diaDaSemana = diaDaSemana;
    }

    public void exibirEvento() {
        System.out.printf("Nome: %s\nData e Hora: %s\nDia da semana: %s\n", nome, dataHora, diaDaSemana );
    }

    public void exibirEvento(String formattedDate) {
        System.out.printf("Nome: %s\nData e Hora: %s\nDia da semana: %s\n", nome, formattedDate, diaDaSemana );
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public DiaDaSemana getDiaDaSemana() {
        return diaDaSemana;
    }

    public void setDiaDaSemana(DiaDaSemana diaDaSemana) {
        this.diaDaSemana = diaDaSemana;
    }
}
