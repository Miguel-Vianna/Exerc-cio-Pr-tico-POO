public class Visualizacao {
    private AlunoVisualizador espectador;
    private Video filme;

    public Visualizacao(AlunoVisualizador espectador, Video filme) {
        this.espectador = espectador;
        this.filme = filme;
    }

    public AlunoVisualizador getEspectador() {
        return espectador;
    }

    public void setEspectador(AlunoVisualizador espectador) {
        this.espectador = espectador;
    }

    public Video getFilme() {
        return filme;
    }

    public void setFilme(Video filme) {
        this.filme = filme;
    }

    @Override
    public String toString() {
        return "Visualizacao{" +
                "espectador=" + espectador +
                ", filme=" + filme +
                '}';
    }
}
