import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Video v[] = new Video[3];
        v[0] = new Video("Curso completo POO!");
        v[1] = new Video("Rotina de um programador no exterior");
        v[2] = new Video("Como estudar programação da forma correta!");

        AlunoVisualizador a[] = new AlunoVisualizador[2];
        a[0] = new AlunoVisualizador("Julio", 19, "M", "jubabito");
        a[1] = new AlunoVisualizador("Lima", 18, "M", "limao");

        Visualizacao visu = new Visualizacao(a[0], v[0]);
        System.out.println(visu.toString())


        /*System.out.println(v[0].toString());
        System.out.println(v[1].toString());
        System.out.println(v[2].toString());
        System.out.println(a[0].toString());
        System.out.println(a[1].toString());
    }
}