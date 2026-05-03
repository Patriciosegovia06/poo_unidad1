package uni1a;

import java.util.ArrayList;

public class VideoInstagram extends ContenidoAudiovisual {
    private String cuenta;
    private int vistas;
    private ArrayList<Investigador> colaboradores = new ArrayList<>();

    public VideoInstagram(String titulo, int duracionEnMinutos, String genero, String cuenta, int vistas) {
        super(titulo, duracionEnMinutos, genero);
        this.cuenta = cuenta;
        this.vistas = vistas;
    }

    public void agregarColaborador(Investigador i) {
        colaboradores.add(i);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Video Instagram:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Cuenta: " + cuenta);
        System.out.println("Vistas: " + vistas);

        for (Investigador i : colaboradores) {
            i.mostrarDetalles();
        }

        System.out.println();
    }
}