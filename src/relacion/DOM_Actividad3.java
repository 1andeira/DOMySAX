package relacion;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import java.io.File;

public class DOM_Actividad3 {
	public static void main(String[] args) throws Exception {
		DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
		DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
		Document doc = dBuilder.newDocument();

		Element receta = doc.createElement("Receta");
		doc.appendChild(receta);

		Element titulo = doc.createElement("titulo");
		titulo.setTextContent("Pollo al chilindrón");
		receta.appendChild(titulo);

		Element ingredientes = doc.createElement("ingredientes");
		receta.appendChild(ingredientes);

		Element ing1 = doc.createElement("ingrediente");
		ing1.setAttribute("cantidad", "750gr");
		ing1.setTextContent("Pollo");
		ingredientes.appendChild(ing1);

		Element ing2 = doc.createElement("ingrediente");
		ing2.setAttribute("cantidad", "una pizca");
		ing2.setTextContent("Especias");
		ingredientes.appendChild(ing2);

		Element procedimiento = doc.createElement("procedimiento");
		procedimiento.setTextContent("Asar el pollo y echarle especias");
		receta.appendChild(procedimiento);

		Element tiempo = doc.createElement("tiempo");
		tiempo.setTextContent("30 min");
		receta.appendChild(tiempo);

		TransformerFactory transformerFactory = TransformerFactory.newInstance();
		Transformer transformer = transformerFactory.newTransformer();
		transformer.setOutputProperty(OutputKeys.INDENT, "yes");
		DOMSource source = new DOMSource(doc);
		StreamResult result = new StreamResult(new File("RecetaDOM.xml"));
		transformer.transform(source, result);
	}
}
