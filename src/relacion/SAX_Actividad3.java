package relacion;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

public class SAX_Actividad3 {
    public static void main(String[] args) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();
        GestionReceta gestor = new GestionReceta();
        saxParser.parse("RecetaDOM.xml", gestor);
    }
}

class GestionReceta extends DefaultHandler {
    private boolean titulo, ingrediente, procedimiento, tiempo;

    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        if (qName.equals("titulo")) titulo = true;
        if (qName.equals("ingrediente")) ingrediente = true;
        if (qName.equals("procedimiento")) procedimiento = true;
        if (qName.equals("tiempo")) tiempo = true;
    }

    public void characters(char[] ch, int start, int length) {
        String texto = new String(ch, start, length).trim();
        if (texto.length() > 0) {
            if (titulo) System.out.println("Titulo: " + texto);
            if (ingrediente) System.out.println("Ingrediente: " + texto);
            if (procedimiento) System.out.println("Procedimiento: " + texto);
            if (tiempo) System.out.println("Tiempo: " + texto);
        }
    }

    public void endElement(String uri, String localName, String qName) {
        if (qName.equals("titulo")) titulo = false;
        if (qName.equals("ingrediente")) ingrediente = false;
        if (qName.equals("procedimiento")) procedimiento = false;
        if (qName.equals("tiempo")) tiempo = false;
    }
}
