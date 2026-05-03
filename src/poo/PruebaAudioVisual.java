package poo;
import uni1a.*;

public class PruebaAudioVisual {
	public static void main(String[] args) {
        System.out.println("Hola profe Gustavo Navas !");

        // Crear instancias de las subclases
        ContenidoAudiovisual[] contenidos = new ContenidoAudiovisual[3];
     // Película
        Pelicula p = new Pelicula("Avatar", 125, "Accion", "20th Century Studios");

        Actor a1 = new Actor("Sam Worthington", 40);
        Actor a2 = new Actor("Zoe Saldana", 45);

        p.agregarActor(a1);
        p.agregarActor(a2);

        contenidos[0] = p;


        // Serie
        SerieDeTV s = new SerieDeTV("Game of Thrones", 60, "Fantasia", 8);

        Temporada t1 = new Temporada(1, 10);
        Temporada t2 = new Temporada(2, 10);

        s.agregarTemporada(t1);
        s.agregarTemporada(t2);

        contenidos[1] = s;


        // Documental
        Documental d = new Documental("Cosmos", 45, "ciencia", "Astronomia");

        Investigador i1 = new Investigador("Carl Sagan", "Astronomia");

        d.agregarInvestigador(i1);

        contenidos[2] = d;
        // Mostrar los detalles de cada contenido audiovisual
        for (ContenidoAudiovisual contenido : contenidos) {
            contenido.mostrarDetalles();
            VideoTikTok t = new VideoTikTok("Baile", 1, "Entretenimiento", "@patricio", 5000);
            t.agregarParticipante(new Actor("Patricio", 20));

            VideoInstagram ig = new VideoInstagram("Viaje", 2, "Vlog", "5 viajes", 10000);
            ig.agregarColaborador(new Investigador("Patricio", "Turismo"));

            t.mostrarDetalles();
            ig.mostrarDetalles();
        }
    }
}
