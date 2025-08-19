 package negocio;

 public class Estante {
	 //porpriedades da classe
	 private int numero = 0;
	 
	 //mteodos construtores de classe		 
	 public Estante() {
		 
	 }
	 
	 public Estante(int numero) {
		 this.numero = numero;
	 }
	 
	 //metodos de acesso de classe
	 public int getNumero() {
		 return numero;
	 }
	 
	 public void setNumero (int numero) {
		 this.numero = numero;
	 }
}
