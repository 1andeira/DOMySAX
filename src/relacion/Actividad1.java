package relacion;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import java.io.File;

public class Actividad1{
    public static void main(String[] args) {
        try {
            // 1. Crear el DocumentBuilderFactory para construir el parser
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            
            // 2. Crear DocumentBuilder
            DocumentBuilder builder = factory.newDocumentBuilder();
            
            // 3. Parsear el archivo XML
            Document document = builder.parse(new File("peliculas.xml"));
            document.getDocumentElement().normalize();
            
            // 4. Obtener lista de nodos "Pelicula"
            NodeList peliculas = document.getElementsByTagName("Pelicula");
            System.out.println("Número de películas: " + peliculas.getLength());
            
            // 5. Recorrer cada película
            for (int i = 0; i < peliculas.getLength(); i++) {
                Node pelicula = peliculas.item(i);
                
                if (pelicula.getNodeType() == Node.ELEMENT_NODE) {
                    Element elemento = (Element) pelicula;
                    
                    // Obtener los datos de cada película
                    String titulo = elemento.getElementsByTagName("Titulo").item(0).getTextContent();
                    String año = elemento.getElementsByTagName("Fecha").item(0).getTextContent();
                    String director = elemento.getElementsByTagName("Director").item(0).getTextContent();
                    
                    // Obtener los actores
                    NodeList actores = elemento.getElementsByTagName("Actor");
                    System.out.println("\nPelícula: " + titulo);
                    System.out.println("Año: " + año);
                    System.out.println("Director: " + director);
                    System.out.print("Actores: ");
                    
                    for (int j = 0; j < actores.getLength(); j++) {
                        System.out.print(actores.item(j).getTextContent());
                        if (j < actores.getLength() - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.println("\n-------------------");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}