import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class Giocatore{
    
    String nickname;
    int montepremi;
    
    Giocatore(String nickname) {
        this.nickname = (!nickname.isBlank() || nickname != null) ? nickname : "Franco";
        this.montepremi = 0;
    }
    
    void mostraMontepremi(){
        System.out.println("Il montepremi è salito a " + this.montepremi);
    }
}

class Domanda{

    int macroScaglione;
    String testoDomanda;
    String suggerimento;
    String[] risposte;
    int rispostaCorretta;
    boolean isUsato;
    
    
    Domanda(int macroScaglione, String testoDomanda, String[] risposte, int rispostaCorretta, String suggerimento) {
        this.macroScaglione = macroScaglione;
        this.testoDomanda = (testoDomanda != null || !testoDomanda.isBlank()) ? testoDomanda : "Domanda mancante";
        this.risposte = risposte != null ? risposte : new String[0];
        this.rispostaCorretta = rispostaCorretta;
        this.suggerimento = (suggerimento != null || !suggerimento.isBlank()) ? suggerimento : "Suggerimento mancante";
    }
    
    Domanda(){
        this(0, null, null, 0, null);
    }
}

class GestoreDomanda{
    
    int macroScaglione; //0-2
    int cntArrayDomande; //grandezza dell'array
    int cntNumeroDomanda; //0 - 15
    
    //TODO: TROVARE LORO UNO SCOPO OLTRE A CONTARE QUANDE DOMANDE CI SONO PER OGNI SCAGLIONE (PROBABILMENTE SI POSSONO TOGLIERE)
    int cntScaglioneZero;
    int cntScaglioneUno;
    int cntScaglioneDue;
    
    int numRandom;
    Domanda[] domande;
    int[] montepremi = {100,200,300,400,500,1000,1500,2000,2500,10000,20000,30000,50000,70000,100000};
    
    //TODO: IMPLEMENTARE IL FATTO CHE SE SI ARRENDE PRENDE IL MONTEPREMI DELLO SCAGLIONE PRECEDENTE
    int montepremiDelloScaglionePrecedente = 0; 
    
    GestoreDomanda(int macroScaglione, Domanda[] domande) {
        
        this.macroScaglione = macroScaglione;
        
        //TODO: TROVARE UN MODO DI RENDERE L'ARRAY DI DOMANDE PROPORZIONATO AL NUMERO DI RIGHE NEL FILE DOMANDE.CSV
        this.domande = domande != null ? domande : new Domanda[16]; 
        this.leggiDomandeDaCSV();
        
    }

    GestoreDomanda(){
        this(0, null);
    }
    
    //UTILITIES
    void leggiDomandeDaCSV(){
        int contatore = -1;
        //leggere dal file le domande in maniera randomica
        try (Scanner fileReader = new Scanner(new File("domande.csv"))) {
            while (fileReader.hasNextLine()) {
                
                String linea = fileReader.nextLine();
                String[] campo = linea.split(",");
                
                //per ignorare la prima linea del file
                if(contatore == -1){
                    contatore++;
                    continue;
                }
                
                String[] risposte = {campo[2],campo[3],campo[4],campo[5]};
                
                Domanda domanda = new Domanda(
                    Integer.parseInt(campo[0]), //scaglione
                    campo[1], //testo della domanda
                    risposte,
                    Integer.parseInt(campo[6]), //risposta corretta
                    campo[7] //suggerimento per il bonus "chiamata a casa"
                );
                
                switch (domanda.macroScaglione) {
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
            
                domande[cntArrayDomande] = domanda;
                cntArrayDomande++;
                
            }
        } catch (FileNotFoundException e) {
            System.out.println("Errore nella lettura del file");
        }
        
    }
 
    String attendiInputUtente(Scanner input){
        
        return input.nextLine();
    }
    
    String inputRisposte(String inputUtente){
        
        //TODO: C'E FORSE UN BUG QUI QUANDO CHIEDO QUALE BONUS VUOLE E METTO QUALCOSA CHE NON è A,B,C 
        if(inputUtente == null || inputUtente.isBlank()){
            System.out.println("MI DISPIACE HAI BARATO! FUORI DAL MIO CASINO");
            return "";
        }
        
        switch (inputUtente.toLowerCase().trim()) {
            case "a","1":
                return inputUtente = String.valueOf(0);
            case "b","2":
                return inputUtente = String.valueOf(1);
            case "c","3":
                return inputUtente = String.valueOf(2);
            case "d","4":
                return inputUtente = String.valueOf(3);
            default:
                return "";
        }
        
        
    }
    
    void generaNumeroRandom(int minIncluso, int maxEscluso){
        this.numRandom = (int) (Math.random() * (maxEscluso - minIncluso)) + minIncluso;
    }
     
    int generaNumeroRandomBonusFiftyFifty(int minIncluso, int maxEscluso){
        //TODO: TROVARE UN MODO DI UNIFORMARE I METODI GENERA NUMERO RANDOM
        return (int) (Math.random() * (maxEscluso - minIncluso)) + minIncluso;
    }
    
    
    //CHECK METHOD
    boolean isContinuare(Scanner inputFermarsiContinuare){
        
        if(inputFermarsiContinuare == null)
            return false;
        
        System.out.println("Vuoi continuare (y/n)");
        
        if(!inputFermarsiContinuare.nextLine().trim().toLowerCase().equals("y")){
            System.out.println("Grazie per aver partecipato");
            return false;
        }
        
        return true;
        
    
    }
    
    boolean isBonusAccettato(Scanner inputFermarsiContinuare){
                
        System.out.println("Vuoi usare un bonus (y/n)");
        
        if(!inputFermarsiContinuare.nextLine().trim().toLowerCase().equals("y")){
            System.out.println("Va bene, rispondi alla domanda!");
            return false;
        }
        return true;
    }
    
    boolean isGiusto(String inputUtente){
        
        inputUtente = inputRisposte(inputUtente);
        
        if(!String.valueOf(domande[numRandom].rispostaCorretta).equals(inputUtente)){
            System.out.println("Hai sbagliato mi dispiace!");
            return false;
        }
        return true;
    }
    
    //FREQUENTY CALLED METHOD
    void faiDomanda(){
        
        
        //in base a quale domanda sono calcolo lo scaglione
        switch(cntNumeroDomanda){
            case 0,1,2,3,4:
                this.montepremiDelloScaglionePrecedente = 0;
                this.macroScaglione = 0;
                break;
            case 5,6,7,8,9:
                this.montepremiDelloScaglionePrecedente = montepremi[4];
                this.macroScaglione = 1;
                break;
            case 10,11,12,13,14:
                
                this.montepremiDelloScaglionePrecedente = montepremi[9];
                this.macroScaglione = 2;
                break;
        }
        
        //ciclo su tutto l'array per fare una domanda random all'infinito
        do{
            //Genera un numero random da 0 a quante domande esistono nell'array 
            generaNumeroRandom(0, cntArrayDomande);
            
            //controllo se la domanda random appartiene allo scaglione attuale e se non è stata già fatta
            
        }while(domande[numRandom].macroScaglione != this.macroScaglione || domande[numRandom].isUsato);
        
        domande[numRandom].isUsato = true; //la flaggo che è stata fatta
                
        System.out.println("\n****** [DEBUG] siamo a domanda " + (cntNumeroDomanda + 1) + " e allo scaglione: " + macroScaglione + " ******");
        
        System.out.println("Scegli una risposta digitando (a,b,c,d): ");
        System.out.println(domande[numRandom].testoDomanda);
        return;
    }
  
    //BONUS METHOD
    void scegliBonus(Scanner input){
        
        stampaBonus();
        
        switch (inputRisposte(this.attendiInputUtente(input))) {
            case "0":
                //bonus 1
                bonusFiftyFifty();
                break;
            case "1":
                //bonus 2
                bonusChiamaCasa();
                break;
            case "2":
                //bonus 3
                bonusChiamaPubblico();
                break;
        
            default:
                break;
        }
        
        
    }
       
    void bonusFiftyFifty(){
        
        int rispostaSbagliataRandom = 0;
        do{
            rispostaSbagliataRandom = this.generaNumeroRandomBonusFiftyFifty(0, 4);
        }while(rispostaSbagliataRandom == this.domande[numRandom].rispostaCorretta);
        
        //TODO SISTEMARE MEGLIO LA VISUALIZZAZIONE
        System.out.println(domande[numRandom].risposte[this.domande[numRandom].rispostaCorretta] 
            + "\n"+domande[numRandom].risposte[rispostaSbagliataRandom] );
        
    }
    
    void bonusChiamaCasa(){
        //TODO: IMPLEMENTARE QUESTO METODO
        //NEL DOCUMENTO CSV ABBIAMO MESSO UNA COLONNA IN PIU CHE DA UN SUGGERIMENTO FAR STAMPARE QUEL SUGGERIMENTO
    }
    
    void bonusChiamaPubblico(){
        //TODO: IMPLEMENTARE QUESTO METODO
        //CREARE UN CALCOLO PROBABILISTICO CHE DA UNA PERCENTUALE ALTA ALLA RISPOSTA CORRETTA E TUTTE LE ALTRE RISPOSTE DARE UNA PERCENTUALE
        //BASSA
    }
    
    //PRINT METHOD
    void stampaBonus(){
        
        System.out.println("""
        =======
        a) 50/50
        b) Chiama a casa
        c) Aiuto dal Pubblico
        =======
        """);
        
    }  
    
    void stampaRisposte(){
        
        System.out.println(
                "a) " + domande[numRandom].risposte[0] +
                "\nb) " + domande[numRandom].risposte[1] +
                "\nc) " + domande[numRandom].risposte[2] +
                "\nd) " + domande[numRandom].risposte[3]
            );
        
    }
    

    
}

public class ChiVuoleEssereMilionario { 
    
    public static void main(String[] args) {
        
        final int FIRST_QUESTION = 0;
        
        Scanner input = new Scanner(System.in);
        GestoreDomanda gestoreDomanda = new GestoreDomanda();
        
        System.out.print("Presentati: ");
        
        Giocatore concorrente = new Giocatore(gestoreDomanda.attendiInputUtente(input));
        
        System.out.println("Ciao " + concorrente.nickname + " benvenuto a chi vuole essere milionario!");
        
        boolean isAnsweredWell = true;
        
        //continua finchè non sbaglia
        while(isAnsweredWell == true){
            
            boolean iscontinuare = gestoreDomanda.cntNumeroDomanda == FIRST_QUESTION ? iscontinuare = true : gestoreDomanda.isContinuare(input); 
            
            if(!iscontinuare){
                concorrente.mostraMontepremi();
                break;
            }
            
            gestoreDomanda.faiDomanda(); 
            gestoreDomanda.stampaRisposte();
            
            if(gestoreDomanda.isBonusAccettato(input)){
                gestoreDomanda.scegliBonus(input);
            }
            
            isAnsweredWell = gestoreDomanda.isGiusto(gestoreDomanda.attendiInputUtente(input));
            
            if(isAnsweredWell){
                concorrente.montepremi = gestoreDomanda.montepremi[gestoreDomanda.cntNumeroDomanda];
                gestoreDomanda.cntNumeroDomanda++;
            }
            
            concorrente.mostraMontepremi();
            
            
        }
        
        input.close();
        
        
    }
}
