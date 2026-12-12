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
}

class GestoreDomanda{
    
    int macroScaglione; //0-2
    int cntArrayDomande; //grandezza dell'array
    int cntNumeroDomanda; //0 - 15
    int cntScaglioneZero;
    int cntScaglioneUno;
    int cntScaglioneDue;
    int numRandom;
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
        
        if(nuovaDomanda == null) //controllo se mi passano null come parametro
            return;
        
        if(cntArrayDomande == domande.length) //controllo se ha raggiunto il massimo spazio: non faccio più aggiungere domande
            return;
        
        //TODO: DEBUGGARE QUESTA PARTE DI CODICE PER VEDERE SE FUNZIONA
        switch (nuovaDomanda.macroScaglione) {
            case 0:
                cntScaglioneZero++;
                break;
            case 1:
                cntScaglioneUno++;
                break;
            case 2:
                cntScaglioneDue++;
                break;
        
            default:
                break;
        }
        
        domande[cntArrayDomande] = nuovaDomanda;
        cntArrayDomande++;
    }
    
    
    void generaNumeroRandom(int minIncluso, int maxEscluso){
        this.numRandom = (int) (Math.random() * (maxEscluso - minIncluso)) + minIncluso;
    }

    void faiDomanda(){
        
        //in base a quale domanda sono calcolo lo scaglione
        switch(cntNumeroDomanda){
            case 0,1,2,3,4:
                this.macroScaglione = 0;
                break;
            case 5,6,7,8,9:
                this.macroScaglione = 1;
                break;
            case 10,11,12,13,14:
                this.macroScaglione = 2;
                break;
        }
        
        //ciclo su tutto l'array per fare una domanda random all'infinito
        //TODO: TROVARE UN MODO PER USCIRE DAL WHILE SE NON CI SONO PIù DOMANDE DA FARE (forse un controllo veloce a tutto l'array sull'attributo 
            // isUsato? )
        while(true){
            //Genera un numero random da 0 a quante domande esistono nell'array 
            generaNumeroRandom(0, cntArrayDomande);
            
            //controllo se la domanda random appartiene allo scaglione attuale e se non è stata già fatta
            if(domande[numRandom].macroScaglione == this.macroScaglione && !domande[numRandom].isUsato){
                
                domande[numRandom].isUsato = true; //la flaggo che è stata fatta
                
                System.out.println("siamo a domanda " + cntNumeroDomanda + " e allo scaglione: " + macroScaglione);
                System.out.println(domande[numRandom].testoDomanda);
                return;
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
    
    void mostraRisposte(){
        
        System.out.println(
                "a) " + domande[numRandom].risposte[0] +
                "\nb) " + domande[numRandom].risposte[1] +
                "\nc) " + domande[numRandom].risposte[2] +
                "\nd) " + domande[numRandom].risposte[3]
            );
        
    }
    
}

public class ChiVuoleEssereMilionario { 
    //TODO: SPOSTARE QUESTA COME METODO DELLA CLASSE GIOCATORE    
    static String attendiInputUtente(Scanner input){
        
        return input.nextLine();
    }
    
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Presentati: ");
        //chiede input del proprio nome
        String nomeConcorrente = attendiInputUtente(input);
        System.out.println("Ciao " + nomeConcorrente + " benvenuto a chi vuole essere milionario!");
        
        int contatore = 0;
        
        GestoreDomanda gd = new GestoreDomanda();
        
        
        //TODO: INSERIRE QUESTO BLOCCO DENTRO LA CLASSE GESTOREDOMANDE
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
        
        while(gd.cntNumeroDomanda != 15){
            gd.faiDomanda(); 
            System.out.println("Scegli una risposta digitando (a,b,c,d): ");
            gd.mostraRisposte();
            String risposta = attendiInputUtente(input);
            System.out.println("la risposta data è: " +risposta);
            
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
