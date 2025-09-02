package edu.ifba;

import java.time.LocalDateTime;
import java.util.UUID;

public class Jogo {
    private UUID id;
    private LocalDateTime data;
    private Time timeMandante;
    private Time timeVisitante;
    private Arbitro arbitro;
    private Estadio estadio;

    public Jogo() {
    }
    public Jogo(UUID id, LocalDateTime data) {
        this.id = id;
        this.data = data;

}
    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public LocalDateTime getData() {
        return data;
    }
    public void setData(LocalDateTime data) {
        this.data = data;
    }
    public Time getTimeMandante() {
        return timeMandante;
    }
    public void setTimeMandante(Time timeMandante) {
        this.timeMandante = timeMandante;
    }
    public Time getTimeVisitante() {
        return timeVisitante;
    }
    public void setTimeVisitante(Time timeVisitante) {
        this.timeVisitante = timeVisitante;
    }
    public Arbitro getArbitro() {
        return arbitro;
    }
    public void setArbitro(Arbitro arbitro) {
        this.arbitro = arbitro;
    }
    public Estadio getEstadio() {
        return estadio;
    }
    public void setEstadio(Estadio estadio) {
        this.estadio = estadio;
    }
}
