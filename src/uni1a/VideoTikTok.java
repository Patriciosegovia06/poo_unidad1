package uni1a;

import java.util.ArrayList;

public class VideoTikTok extends ContenidoAudiovisual {
    private String usuario;
    private int likes;
    private ArrayList<Actor> participantes = new ArrayList<>();

    public VideoTikTok(String titulo, int duracionEnMinutos, String genero, String usuario, int likes) {
        super(titulo, duracionEnMinutos, genero);
        this.usuario = usuario;
        this.likes = likes;
    }

    public void agregarParticipante(Actor a) {
        participantes.add(a);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Video TikTok:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Usuario: " + usuario);
        System.out.println("Likes: " + likes);

        for (Actor a : participantes) {
            a.mostrarDetalles();
        }

        System.out.println();
    }
}