package com.example.eurorates_rm;

import android.util.Log;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import java.io.InputStream;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
public class Parser {
    public ArrayList<String> parseData(InputStream data) {

        Log.d("Parser", "parseData method called");

        ArrayList<String> currencies = new ArrayList<>();

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(data);

            NodeList nodes = document.getElementsByTagName("Cube");

            for (int i = 0; i < nodes.getLength(); i++) {
                Element element = (Element) nodes.item(i);
                if (element.hasAttribute("currency")) {
                    String currency = element.getAttribute("currency");
                    String rate = element.getAttribute("rate");

                    currencies.add(currency + " - " + rate);
                }
            }
        } catch (Exception e) {
            Log.e("Parser", "Error parsing data", e);
        }
        return currencies;
    }
}
