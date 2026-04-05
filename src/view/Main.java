package view;
import controller.RedesController;
import javax.swing.JOptionPane;
//import java.util.Scanner;
//import java.util.Random;

public class Main {

	public static void main(String[] args) {
		RedesController rc = new RedesController();
		//Scanner ler = new Scanner (System.in);
		
		int opc = 0;
		do {
		    //System.out.println("Escolha uma opção: \n"+"1 - teste  \n"+"2 - Ping \n"+"9 - Finalizar");
		    //opc = ler.nextInt();
			opc = Integer.parseInt(JOptionPane.showInputDialog("Escolha uma opção: \n"+"1 - Ip  \n"+"2 - Ping \n"+"9 - Finalizar"));
		    
		    switch(opc){
		    case 1: rc.ip();
		    break;
		    
		    case 2: rc.ping();
		    break;
		    
		    case 9: System.out.println("Processo finalizado!"); 
		    break;
		    
		    default: System.out.println("Inválido!");
		    }
		}while(opc != 9);
		
		
		//ler.close();
	}

}
