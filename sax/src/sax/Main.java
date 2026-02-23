package sax;

import java.io.File;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

public class Main {
	
	public static void main(String[] args) throws Exception {

		SAXParserFactory factory = SAXParserFactory.newInstance();
		factory.setNamespaceAware(true);
		SAXParser parser = factory.newSAXParser();

		LeerActaHandler handler = new LeerActaHandler();

		// recuerda que SAX es solo de lectura --> para modificaciones se usa StAX
		parser.parse(new File("xml/acta.xml"), handler);

	}	

}
