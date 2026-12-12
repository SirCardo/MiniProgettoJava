import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class Giocatore{
    
    String nickname;
    int montepremi;
    
    Giocatore(String nickname, int montepremi) {
        this.nickname = (!nickname.isBlank() || nickname != null) ? nickname : "Franco";
        this.montepremi = montepremi;
    }
    
    
    
}

class Domanda{

    int macroScaglione;
    String testoDomanda;
    String[] risposte;
    int rispostaCorretta;
    boolean isUsato;
    
    Domanda(int macroScaglione, String testoDomanda, String[] risposte, int rispostaCorretta) {
        this.macroScaglione = macroScaglione;
        this.testoDomanda = (!testoDomanda.isBlank() || testoDomanda != null) ? testoDomanda : "Default";
        this.risposte = risposte != null ? risposte : new String[0];
        this.rispostaCorretta = rispostaCorretta;
    }
    
    Domanda(){
        this(0, null, null, 0);
    }
    
    /*
    mostraDomanda(){
        System.out.println(testoDomanda);
    } */

}

class GestoreDomanda{
    
    int macroScaglione; //0-2
    int cntArrayDomande; //grandezza dell'array
    int cntNumeroDomanda; //0 - 15
    Domanda[] domande;
    
    GestoreDomanda(int macroScaglione, Domanda[] domande) {
        this.macroScaglione = macroScaglione;
        this.cntArrayDomande = 0;
        
        //TODO:
            //TROVARE UN MODO PER RENDERE L'ARRAY GRANDE TANTO QUANTE RIGHE CI SONO SUL CSV
        this.domande = domande != null ? domande : new Domanda[11];
    }

    GestoreDomanda(){
        this(0, null);
    }
    
    void aggiungiDomanda(Domanda nuovaDomanda){
        
        if(nuovaDomanda == null)
            return;
        
        if(cntArrayDomande == domande.length)
            return;
        
        
        domande[cntArrayDomande] = nuovaDomanda;
        cntArrayDomande++;
    }
    
    
    static int generaNumeroRandom(int minIncluso, int maxEscluso){
        
        return (int) (Math.random() * (maxEscluso - minIncluso)) + minIncluso;
    }

    void faiDomanda(){
        
        for (int i = 0; i < cntArrayDomande; i++) {
            
            int numRandom = generaNumeroRandom(0, cntArrayDomande);
            
            switch(cntNumeroDomanda){
                case 0,1,2,3,4:
                    this.macroScaglione = 0;
                case 5,6,7,8,9:
                    this.macroScaglione = 1;
                case 10,11,12,13,14:
                    this.macroScaglione = 2;
            }
            
            if(domande[i].macroScaglione == this.macroScaglione && !domande[i].isUsato){
                
                
                
            }
        }
        //for nell'array domande
            //if(domande.)
        
        //funzione Math.random 0-5 
            //if isUsato = true
                //funziona Math.random 0-5 
                
        //switch (macroScaglione)
            //case 0:
                //Math.random 1-5 
            //case 1:
                //Math.random 6-10 
            //case 2:
                //Math.random 11-15
        
    }
    
    
}

public class MiniProgetto {       
    static void chiediNomeConcorrente(){
        
    }
    
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Presentati: ");
        //chiede input del proprio nome
        String nomeConcorrente = input.nextLine();
        System.out.println("Ciao " + nomeConcorrente + " benvenuto a chi vuole essere milionario!");
        
        int contatore = 0;
        
        GestoreDomanda gd = new GestoreDomanda();
        
        //leggere dal file le domande in maniera           
        try (Scanner fileReader = new Scanner(new File("domande.csv"))) {
            while (fileReader.hasNextLine()) {
                String linea = fileReader.nextLine();
                String[] campi = linea.split(",");
                
                //per ignorare la prima linea del file
                if(contatore++ == 0)
                    continue;
                
                String[] risposte = {campi[2],campi[3],campi[4],campi[5]};
                
                Domanda d = new Domanda(
                    Integer.parseInt(campi[0]), //scaglione
                    campi[1], //testo della domanda
                    risposte,
                    Integer.parseInt(campi[6]) //risposta corretta
                );
                
                gd.aggiungiDomanda(d);
                
                
            }
        } catch (FileNotFoundException e) {
            System.out.println("Errore nella lettura del file");
        }
        
        
        //prima domanda con 4 opzioni
                //chiedere cosa fare se aiuto bonus o rispondere
                    //if risponde
                        // swtich richiedere un unput di a,b,c,d
                        
                            //if giusta
                                //domanda se continuare o fermarsi
                            //if sbagliata
                                //prende il montepremi dello scaglione precedente 
                    //bonus
                        //chiedere quale bonus
                            //logica del bonus
        
        input.close();
        
        
    }
}
