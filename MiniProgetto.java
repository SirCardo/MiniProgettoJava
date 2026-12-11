import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MiniProgetto {       
        
    
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);
        
        //chiede input del proprio nome
        
        //leggere dal file le domande in maniera random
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
        
        int contatore = 0;
                    
        try (Scanner fileReader = new Scanner(new File("domande.csv"))) {
            while (fileReader.hasNextLine()) {
                String linea = fileReader.nextLine();
                String[] campi = linea.split(",");
                
                //per ignorare la prima linea del file
                if(contatore++ == 0)
                    continue;
                

                int macroScaglione = Integer.parseInt(campi[0]);
                String domanda = campi[1];
                String risposta1 = campi[2];
                String risposta2 = campi[3];
                String risposta3 = campi[4];
                String risposta4 = campi[5];
                int rispostaCorretta = Integer.parseInt(campi[6]);
                
                
            }
        } catch (FileNotFoundException e) {
            System.out.println("Errore nella lettura del file");
        }
        
        
        input.close();
        
        
    }
}
