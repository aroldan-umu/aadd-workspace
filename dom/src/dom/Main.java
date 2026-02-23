package dom;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class Main {


	public static void main(String[] args) throws Exception {

		// 1. Obtener una factoría
		DocumentBuilderFactory factoria = DocumentBuilderFactory.newInstance();

		// 2. Pedir a la factoría la construcción del analizador
		DocumentBuilder analizador = factoria.newDocumentBuilder();

		// 3. Analizar el documento
		Document documento = analizador.parse("xml/acta.xml");
		
		// 4. Obtenemos la raiz del documento
		Element raiz = documento.getDocumentElement(); // Elemento raíz
		

		
		// 5. Obtenemos los atributos del elemento raíz
		
		// ---A--- Si sabemos el nombre de los atributos:
		String convocatoria = raiz.getAttribute("convocatoria");
		String curso = raiz.getAttribute("curso");
		String asignatura = raiz.getAttribute("asignatura");
		
		System.out.println("Acta de la asignatura "+asignatura+" del curso "+curso
				+" de la convocatoria "+convocatoria);

		// ---B--- Si no sabemos el nombre de los atributos:
		NamedNodeMap atributoList = raiz.getAttributes();
		for(int i=0;i<atributoList.getLength();i++) {
			Node atributo = atributoList.item(i);
			System.out.println("atributo "+atributo.getNodeName()+" : "+atributo.getNodeValue());
		}
		
		System.out.println("CONTENIDO DEL RAIZ: "+raiz.getTextContent());
		
		
		
		// 6. Obtener los hijos del elemento raíz, distinguiendo entre ELEMENTO y TEXTO
		
		NodeList hijosDeRaiz = raiz.getChildNodes();
		for(int i=0;i<hijosDeRaiz.getLength();i++) {
			Node nodoItem = hijosDeRaiz.item(i);
			if(nodoItem.getNodeType() == Node.ELEMENT_NODE) {
				Element elemento = (Element)nodoItem;
				System.out.println("Encontrado elemento "+elemento.getTagName());
			}
			else if(nodoItem.getNodeType() == Node.TEXT_NODE) {
				System.out.println("Encontrado texto");
			}			
		}
		
		
		
		// 7. Obtener todos los elementos de tipo "nota", independientemente de donde estén	
		
		NodeList notasList = documento.getElementsByTagName("nota");
		for(int i=0;i<notasList.getLength();i++) {
			Node nota = notasList.item(i);
			System.out.println("Nota encontrada "+nota.getTextContent());
		}
		
		

		// 8. Obtener todos los elementos de tipo "calificacion", y de estas sus hijos
		// Se comprueba si los hijos son de tipo "nota" y se imprime su contenido

		NodeList calificacionList = documento.getElementsByTagName("calificacion");
		for(int i=0;i<calificacionList.getLength();i++) {
			Node calificacion = calificacionList.item(i);
			NodeList hijos = calificacion.getChildNodes();
			for(int j=0;j<hijos.getLength();j++) {
				Node hijo = hijos.item(j);
				if(hijo.getNodeType() == Node.ELEMENT_NODE) {
					Element h=(Element)hijo;
					if(h.getTagName().equals("nota")) {
						System.out.println("Nota de la calificacion "+h.getTextContent());
					}
				}
			}			
		}
		
		
		
		// 9. Obtener todos los elementos de tipo "nota", independientemente de donde estén	
		// y comprobar que el padre es un elemento de tipo "calificacion"
		
		for(int i=0;i<notasList.getLength();i++) {
			Node nota = notasList.item(i);
			Node padre = nota.getParentNode();
			if(padre.getNodeName().equals("calificacion")) {
				System.out.println("Nota encontrada por padre "+nota.getTextContent());
			}			
		}

		
		// ---EJERCICIOS PROPUESTOS EN CLASE---
		/* Sesión 1 - AADD 24-09-2025 */
		/*
			Ejercicio 1 - Procesamiento DOM - Contar diligencias
			Utilizando el modelo de procesamiento DOM, cuenta el número de diligencias realizadas en el último mes (septiembre).
		*/
		NodeList diligenciasList = documento.getElementsByTagName("diligencia");
		int contDiliSept = 0;
		for (int i = 0; i < diligenciasList.getLength(); i++) {	
			Node diligencia = diligenciasList.item(i);
			NamedNodeMap atributoDiligenciaList = diligencia.getAttributes();	
			for(int j = 0; j < atributoDiligenciaList.getLength(); j++) {
				Node atributoDiligencia = atributoDiligenciaList.item(j);
				if (atributoDiligencia.getNodeName() == "fecha") {
					if (atributoDiligencia.getNodeValue().substring(5, 7).equals("09")) {
						contDiliSept++;
					}		
				}
			}	
			System.out.println("Ejercicio 1: En septiembre ocurrieron " + contDiliSept + " diligencias.");	
		}	
		
		/*
			Ejercicio 2 - Procesamiento DOM - Nota media
				Utilizando el modelo de procesamiento DOM, calcula la nota media del acta. Ten en cuenta que deben quedar excluidas las diligencias.
		*/
		int totalCalificaciones = 0;
		int sumaCalificaciones = 0;
		NodeList calificacionesList = documento.getElementsByTagName("calificacion");
		for (int i = 0; i < calificacionesList.getLength(); i++) {
			Node calificacion = calificacionesList.item(i);
			NodeList hijos = calificacion.getChildNodes();
			for (int j = 0; j < hijos.getLength(); j++) {
				Node hijo = hijos.item(j);
				if (hijo.getNodeType() == Node.ELEMENT_NODE) {
					Element h = (Element)hijo;
					if (h.getTagName().equals("nota")) {
						totalCalificaciones++;
						sumaCalificaciones += Integer.parseInt(h.getTextContent());
					}
				}
			}
		}
		System.out.println("Ejercicio 2: Promedio calificaciones " + sumaCalificaciones/totalCalificaciones);	
		
		
		/*
			Ejercicio 3 - Procesamiento DOM - Modificar el acta
				Modifica el acta para incrementar 0,5 puntos la nota (calificación) de todos los alumnos (la nota no debe superar 10).
		*/
		NodeList califList = documento.getElementsByTagName("calificacion");
		for (int i = 0; i < calificacionesList.getLength(); i++) {
			Node calificacion = califList.item(i);
			NodeList hijos = calificacion.getChildNodes();
			for (int j = 0; j < hijos.getLength(); j++) {
				Node hijo = hijos.item(j);
				if (hijo.getNodeType() == Node.ELEMENT_NODE) {
					Element h = (Element)hijo;
					if (h.getTagName().equals("nota")) {	
						double nota = Double.parseDouble(h.getTextContent());
						double nuevaNota = nota + 0.5;
						if (nuevaNota > 10) {
							nuevaNota = 10;
						}
						System.out.println("subimos la nota de "+nota+ " a "+nuevaNota);
						h.setTextContent(Double.toString(nuevaNota));
					}
				}
			}
		}
		System.out.println("Ejercicio 3: Calificaciones +0.5 puntos");		
		/* Fin Sesión 1 - AADD 24-09-2025 */	
		
		
		
		// Ejemplo 2: creación de una diligencia

		Element diligencia = documento.createElement("diligencia");
		diligencia.setAttribute("fecha", "2023-09-02");

		Element nif = documento.createElement("nif");
		nif.setTextContent("22334312C");

		Element nota = documento.createElement("nota");
		nota.setTextContent("10");

		diligencia.appendChild(nif);
		diligencia.appendChild(nota);

		// Situarla en el árbol como último elemento del documento
		documento.getDocumentElement().appendChild(diligencia);

		
		
		
		
		
		// Ejemplo 1, creación de una calificación

		Element calificacion = documento.createElement("calificacion");
		nif = documento.createElement("nif");
		nif.setTextContent("22334312C");

		nota = documento.createElement("nota");
		nota.setTextContent("9");

		calificacion.appendChild(nif);
		calificacion.appendChild(nota);

		// La situamos en el documento antes de las diligencias.
		NodeList diligencias = documento.getElementsByTagName("diligencia");
		
		// Si no hay diligencias, se puede colocar al final del documento
		if (diligencias.getLength() == 0) {
			documento.getDocumentElement().appendChild(calificacion);
		} else {
			// Obtener como referencia la primera diligencia
			Element diligenciaReferencia = (Element) diligencias.item(0);
			Element padre = (Element) diligenciaReferencia.getParentNode();
			padre.insertBefore(calificacion, diligenciaReferencia);
		}
		
		
		
		
		
		// Guardar los cambios
		
		// 1. Construye la factoría de transformación y obtiene un 
		// transformador
		TransformerFactory tFactoria = TransformerFactory.newInstance(); 
		Transformer transformacion = tFactoria.newTransformer();
		
		// 2. Establece la entrada, como un árbol DOM 
		
		Source input = new DOMSource(documento);
		
		// 3. Establece la salida, un fichero en disco 
		Result output = new StreamResult("xml/acta-output.xml");
		// 4. Aplica la transformación 
		
		transformacion.transform(input, output);
			
		System.out.println("fin.");
	}
}
