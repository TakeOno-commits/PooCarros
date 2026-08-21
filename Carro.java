
package poocarro;


public class Carro {
    String marca;
    String modelo;
    int ano;
    double velocidadeAtual = 0;
    boolean motorLigado = false;
    
    void acelerar(){
        System.out.println("Estamos Acelerando o Carro!");
    }
    void exibirInfo(){
        System.out.println("Marca: " +marca + ", Modelo: " + modelo + ", Ano: " + ano);
    }
}
