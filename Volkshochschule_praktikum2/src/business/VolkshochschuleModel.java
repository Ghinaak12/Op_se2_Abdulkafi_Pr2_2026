package business;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import fileCreatorsAbdulkafi.ConcreteCreatorAB;
import fileCreatorsAbdulkafi.ReaderCreatorAbdulkafi;
import fileCreatorsAbdulkafi.ReaderProductAbdulkafi;

public class VolkshochschuleModel {

    private Volkshochschulkurs volkshochschulkurs;

    public void leseAusDatei(String typ) throws IOException {

    	ReaderCreatorAbdulkafi cr = new ConcreteCreatorAB();
        ReaderProductAbdulkafi pr = cr.factoryMethod(typ); 

   
            String[] zeile = pr.leseAusDatei(); 

            this.volkshochschulkurs = new Volkshochschulkurs(
                zeile[0],
                Integer.parseInt(zeile[1]),
                zeile[2],
                Float.parseFloat(zeile[3]),
                zeile[4].split("_"));

           pr.schliesseDatei();
           
        }

    public void schreibeVolkshochschulkurseInCsvDatei() throws IOException {

        BufferedWriter aus = new BufferedWriter(new FileWriter("VolkshochschulkurseAusgabe.csv", true));
        aus.write(volkshochschulkurs.gibVolkshochschuleZurueck(';'));
        aus.close();
    }

    public Volkshochschulkurs getVolkshochschulkurs() {
        return volkshochschulkurs;
    }

    public void setVolkshochschulkurs(Volkshochschulkurs volkshochschulkurs) {
        this.volkshochschulkurs = volkshochschulkurs;
    }

}