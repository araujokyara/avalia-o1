/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner input = new Scanner (System.in);
  
  // Entradas
		
		System.out.print ("Informe um 1 numero:");
		Double numero1 = input.nextDouble();
		               
    	System.out.print ("Informe um 2 numero:");
		Double numero2 = input.nextDouble();
		
		System.out.print ("Informe um 3 numero:");
		Double numero3 = input.nextDouble();
		 
		System.out.print ("Informe um 4 numero:");
		Double numero4 = input.nextDouble();
		
		System.out.print ("Informe um 5 numero:" );
		Double numero5 = input.nextDouble();
		
		System.out.print ("Informe um 6 numero:");
		Double numero6 = input.nextDouble();
		
		System.out.print ("Informe um 7 numero:");
		Double numero7 = input.nextDouble();
		
        System.out.print ("Informe um 8 numero:");
		Double numero8 = input.nextDouble();
		
	//processamento 1 Semestre
		
	Double media1 = numero1+numero2;
    Double media2 = numero3+numero4;
    Double result = (media1 + media2) / 2;
	Double div1 = result / 2;
	
	//processamento 2 Semestre
		
	Double media3 = numero5+numero6;
	Double media4 = numero7+numero8;
	Double result1 = (media3 + media4) / 2;
	Double div2 = result / 2;
		
	// Média final	
	double mediafinal = (div1 + div2) / 2;
	
	// saída 1 Semestre
	System.out.println ("-------------------------------");
	System.out.printf ("A saída do 1 bimestre é:%.1f\n", media1 / 2);
	System.out.printf ("A saída do 2 bimestre é:%.1f\n", media2 / 2);
	System.out.printf ("A media do 1 Semestre é:%.1f\n", div1);
	// saída do 2 semestre
	System.out.println ("-------------------------------");
	System.out.printf ("A saída do 3 bimestre é:%.1f\n", media3 / 2);
	System.out.printf ("A saída do 4 bimestre é:%.1f\n", media4 / 2);
	System.out.printf ("A media do 2 Semestre é:%.1f\n", div2);
	
	// média final
	System.out.println ("-------------------------------");
	System.out.printf ("Média final é: %.1f", mediafinal);
	
  }
}

	


    


	