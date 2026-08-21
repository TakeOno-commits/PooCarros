
package poocarro;


public class POOCarro {

    
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        
        carro01.marca="Vw";
        carro01.modelo="Fusca";
        carro01.ano=1964;
        carro01.acelerar();
        carro01.exibirInfo();
        
        Carro carro02 = new Carro();
        carro02.marca="Fiat";
        carro02.modelo="Uno";
        carro02.ano=1985;
        carro02.exibirInfo();
        
        
    }
    
}
