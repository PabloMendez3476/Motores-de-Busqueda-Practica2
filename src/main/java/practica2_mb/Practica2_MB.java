package practica2_mb;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


import java.io.IOException;
import org.apache.solr.client.solrj.SolrServerException;

/**
 *
 * @author Pablo
 */
public class Practica2_MB {

    public static void main(String[] args) throws SolrServerException, IOException {
        System.out.println("Working dir: " + System.getProperty("user.dir"));
        String file = "..\\corpus\\MED.QRY";
        
        
        Parser parser = new Parser(file);
        
        try {
            parser.addCorpus();
        } catch (IOException ex) {
            System.out.println("An error occurred: ");
            ex.printStackTrace();
        }
    }
}
