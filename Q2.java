//Crie uma classe Carro com os atributos: modelo velocidade, ligado (booleano), e os métodos:
// acelerar() → aumenta a velocidade em 10 
// frear() → diminui a velocidade em 10 (mínimo 0) 
// ligar() → define ligado como True 
// desligar() → define ligado como False (só pode desligar se velocidade for 0)
// Deve retornar a mensagem "Carro Desligado ou Ligado"

class Carro{
    String modelo;
    Integer velocidade;
    Boolean EstadoMotor;
    
    void exibirInfo(){
        System.out.println("Modelo: "+ modelo);
        System.out.println("Velocidade: "+velocidade);
        System.out.println("Estado atual: "+EstadoMotor);
    }
    
    void acelerar(){
        if(EstadoMotor == true){
            velocidade += 10;
        }else{
            System.out.println("Carro Desligado, não é possível acelerar.");
        }
    }
    
    void frear(){
        if(velocidade > 0){
            velocidade -= 10;
        }
    }
    
    void ligar(){
        this.EstadoMotor = true;
        System.out.println("Carro Ligado");
    }
    
    void desligar(){
        if(velocidade == 0){
        this.EstadoMotor = false;
        System.out.println("Carro Desligado");
        }
    }
}
public class Q2{
    public static void main(String [] args){
        
        Carro Afonso = new Carro();
        
        Afonso.modelo = "Polo Track";
        Afonso.velocidade = 0;
        Afonso.EstadoMotor = false;
        
        Afonso.exibirInfo();
        
        Afonso.ligar();
        
        Afonso.exibirInfo();
        
        Afonso.acelerar();
        
        Afonso.exibirInfo();
        
        Afonso.frear();
        
        Afonso.exibirInfo();
        
        Afonso.desligar();
        
        Afonso.exibirInfo();
        
    
    }
}