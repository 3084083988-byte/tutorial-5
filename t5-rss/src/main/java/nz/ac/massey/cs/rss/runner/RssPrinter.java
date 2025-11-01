package nz.ac.massey.cs.rss.runner;

import nz.ac.massey.cs.sdc.parsers.*;
import javax.xml.bind.*;
import javax.xml.namespace.QName;
import java.io.*;
import java.util.List;


public class RssPrinter {
    public static void main(String[] args) throws Exception {


        InputStream in = new FileInputStream("media-technology.xml");

        // 1-b 网络直读（optional）***************************************
        // String url = "https://www.rnz.co.nz/rss/media-technology.xml";
        // java.net.URL u = new java.net.URL(url);
        // InputStream in = u.openStream();


        JAXBContext ctx = JAXBContext.newInstance("nz.ac.massey.cs.sdc.parsers");
        Unmarshaller um = ctx.createUnmarshaller();
        Rss rss = (Rss) um.unmarshal(in);
        RssChannel channel = rss.getChannel();


        for (RssItem item : channel.getItem()) {
            String title = "", desc = "", link = "", pubDate = "";

            for (Object raw : item.getTitleOrDescriptionOrLink()) {
                JAXBElement<?> el = (JAXBElement<?>) raw;
                String local = el.getName().getLocalPart();
                String value = String.valueOf(el.getValue());

                switch (local) {
                    case "title":       title   = value; break;
                    case "description": desc    = value; break;
                    case "link":        link    = value; break;
                    case "pubDate":     pubDate = value; break;
                }
            }

            System.out.println("title: " + title);
            System.out.println("description: " + desc);
            System.out.println("link: " + link);

            System.out.println();
        }
    }
}