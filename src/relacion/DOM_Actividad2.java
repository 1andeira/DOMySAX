package relacion;
import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class DOM_Actividad2 {
    public static void main(String[] args) throws Exception {
        File xmlFile = new File("Productos.xml");
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.parse(xmlFile);
        doc.getDocumentElement().normalize();

        NodeList productos = doc.getElementsByTagName("Producto");
        for (int i = 0; i < productos.getLength(); i++) {
            Element producto = (Element) productos.item(i);
            int stock = Integer.parseInt(producto.getElementsByTagName("Stock").item(0).getTextContent().trim());
            if (stock < 5) {
                producto.setAttribute("aLaVenta", "false");
            }
        }

        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File("NuevoDoc.xml"));
        transformer.transform(source, result);
    }
}
