package sax;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class LeerActaHandler extends DefaultHandler {

/* Sesión 1 - AADD 24-09-2025 */
	private int contadorCalificaciones;
	private double acumuladorNotas;
	private boolean isCalificacion;
	private boolean isNota;
	private double media;
	
/* Fin Sesión 1 - AADD 24-09-2025 */
	
	@Override
	public void startDocument() throws SAXException {
		System.out.println("Invoca comienzo de documento");
		
		/* Sesión 1 - AADD 24-09-2025 */
		contadorCalificaciones = 0;
		acumuladorNotas = 0d;
		isCalificacion = false;
		isNota = false;
		/* Fin Sesión 1 - AADD 24-09-2025 */
		
		
	}

	@Override
	public void endDocument() throws SAXException {
		System.out.println("Invoca el final del documento");	
		
		/* Sesión 1 - AADD 24-09-2025 */
		media = acumuladorNotas / contadorCalificaciones;
		System.out.println("Media obtenida "+media);
		/* Fin Sesión 1 - AADD 24-09-2025 */
	}

	@Override
	public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {

		System.out.println("Entra al elemento " + localName );
		// como acceder a los atributos
		for (int i = 0; i < attributes.getLength(); i++) {
			String valor = attributes.getValue(i);
			String nombreAtributo = attributes.getQName(i);
			System.out.println("atributo " + nombreAtributo + " del elemento " + qName + " con valor " + valor);
		}

		if(qName.equals("acta")) {
			// se puede acceder a los atributos directamente por nombre
			String cursoValor = attributes.getValue("curso");
			System.out.println("cursoValor2 "+cursoValor);	
		}
			

		/* Sesión 1 - AADD 24-09-2025 */
		if (qName.equals("calificacion")) {
			isCalificacion = true;		
		}
		if (isCalificacion && qName.equals("nota")) {
			isNota = true;		
		}
		/* Fin Sesión 1 - AADD 24-09-2025 */
		
		
	}

	@Override
	public void endElement(String uri, String localName, String qName) throws SAXException {		
		/* Sesión 1 - AADD 24-09-2025 */		
		if (qName.equals("calificacion")) {
			isCalificacion = false;
		}
		if (qName.equals("nota")) {
			isNota = false;
		}
		/* Fin Sesión 1 - AADD 24-09-2025 */
		
		
	}

	@Override
	public void characters(char[] ch, int start, int length) throws SAXException {

		/* Sesión 1 - AADD 24-09-2025 */	
		if (isCalificacion && isNota) {
			String texto = new String(ch, start, length);
			Double d = Double.parseDouble(texto);
			acumuladorNotas += d;
		}
		/* Fin Sesión 1 - AADD 24-09-2025 */		
			
		
		String texto = new String(ch, start, length);
		if(!texto.trim().isEmpty())
			System.out.println("Contenido textual "+texto);

	}

}
