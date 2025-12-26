package relacion;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class DOM_Actividad1 {
    public static void main(String[] args) throws Exception {
        File xmlFile = new File("peliculas.xml");
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.parse(xmlFile);
        doc.getDocumentElement().normalize();

        NodeList listaPeliculas = doc.getElementsByTagName("Pelicula");
        for (int i = 0; i < listaPeliculas.getLength(); i++) {
            Element pelicula = (Element) listaPeliculas.item(i);

            String titulo = getTagValue(pelicula, "Titulo");
            String fecha = getTagValue(pelicula, "Fecha");
            String director = getTagValue(pelicula, "Director");

            System.out.println("Titulo: " + titulo);
            System.out.println("Año: " + fecha);
            System.out.println("Director: " + director);
            System.out.print("Actores: ");

            NodeList actores = pelicula.getElementsByTagName("Actor");
            for (int j = 0; j < actores.getLength(); j++) {
                System.out.print(actores.item(j).getTextContent().trim());
                if (j < actores.getLength() - 1) System.out.print(", ");
            }
            System.out.println("\n");
        }
    }

    private static String getTagValue(Element parent, String tagName) {
        NodeList nl = parent.getElementsByTagName(tagName);
        if (nl == null || nl.getLength() == 0) return "";
        return nl.item(0).getTextContent().trim();
    }
}
