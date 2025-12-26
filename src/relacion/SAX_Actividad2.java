package relacion;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

public class SAX_Actividad2 {
    public static void main(String[] args) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();
        GestionRSS gestor = new GestionRSS();
        saxParser.parse("rss.xml", gestor);
    }
}

class GestionRSS extends DefaultHandler {
    private boolean titulo, fecha;
    private boolean dentroItem;

    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        if (qName.equalsIgnoreCase("item")) dentroItem = true;
        if (dentroItem && qName.equalsIgnoreCase("title")) titulo = true;
        if (dentroItem && (qName.equalsIgnoreCase("pubDate") || qName.equalsIgnoreCase("date"))) fecha = true;
    }

    public void characters(char[] ch, int start, int length) {
        String texto = new String(ch, start, length).trim();
        if (texto.length() > 0) {
            if (titulo) System.out.println("Titulo: " + texto);
            if (fecha) System.out.println("Fecha: " + texto + "\n");
        }
    }

    public void endElement(String uri, String localName, String qName) {
        if (qName.equalsIgnoreCase("title")) titulo = false;
        if (qName.equalsIgnoreCase("pubDate") || qName.equalsIgnoreCase("date")) fecha = false;
        if (qName.equalsIgnoreCase("item")) dentroItem = false;
    }
}