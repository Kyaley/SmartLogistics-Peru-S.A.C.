package com.smartlogistics.repository;

import java.io.File;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;

final class XmlArchivo {
    private XmlArchivo() { }

    static Document leer(File archivo) throws Exception {
        return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(archivo);
    }

    static Document nuevo() throws Exception {
        return DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
    }

    static void guardar(Document doc, File archivo) throws Exception {
        File carpeta = archivo.getParentFile();
        if (carpeta != null && !carpeta.exists()) carpeta.mkdirs();
        Transformer t = TransformerFactory.newInstance().newTransformer();
        t.setOutputProperty(OutputKeys.INDENT, "yes");
        t.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        t.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        t.transform(new DOMSource(doc), new StreamResult(archivo));
    }
}
