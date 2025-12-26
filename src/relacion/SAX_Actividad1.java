package relacion;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

public class SAX_Actividad1 {
	public static void main(String[] args) throws Exception {
		SAXParserFactory factory = SAXParserFactory.newInstance();
		SAXParser saxParser = factory.newSAXParser();
		GestionContenido gestor = new GestionContenido();
		saxParser.parse("Peliculas.xml", gestor);
	}
}

class GestionContenido extends DefaultHandler {
	private boolean titulo, fecha, director, actor;

	public void startElement(String uri, String localName, String qName, Attributes attributes) {
		if (qName.equals("Titulo"))
			titulo = true;
		if (qName.equals("Fecha"))
			fecha = true;
		if (qName.equals("Director"))
			director = true;
		if (qName.equals("Actor"))
			actor = true;
	}

	public void characters(char[] ch, int start, int length) {
		String texto = new String(ch, start, length).trim();
		if (texto.length() > 0) {
			if (titulo)
				System.out.println("Titulo: " + texto);
			if (fecha)
				System.out.println("Año: " + texto);
			if (director)
				System.out.println("Director: " + texto);
			if (actor)
				System.out.println("Actor: " + texto);
		}
	}

	public void endElement(String uri, String localName, String qName) {
		if (qName.equals("Titulo"))
			titulo = false;
		if (qName.equals("Fecha"))
			fecha = false;
		if (qName.equals("Director"))
			director = false;
		if (qName.equals("Actor"))
			actor = false;
	}
}
