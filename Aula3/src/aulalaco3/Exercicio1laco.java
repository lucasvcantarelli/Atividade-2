package aulalaco3;



public class Exercicio1laco {

	

	public static void main(String[] args) {
		
	
		
		int [] numeros = {1,2,3,4,5};
		int maior = numeros [0];
		//leitura menos para maior
		for (int i = 0; i < numeros.length; i++) {
            System.out.println("" + (i + 1) + "º número inteiro: ");
         
        }

		
		//leitura maior para menor       
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.println("Numeros em ordem inversa: "+numeros[i]+"º");
            
		
	}


      
}
	
}
