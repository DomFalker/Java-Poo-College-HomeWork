// Crie uma classe Produto com os atributos [nome, preço, estoque] e os métodos [aplicarDesconto -> reduzir 10 R$ no preço do produto; reduzirEstoque -> -1]
class Produto{
    String nome;
    Double preco;
    Integer estoque;
    
    public void exibirInfo(){
    System.out.println("Produto: "+nome);
    System.out.println("Preco: "+preco);
    System.out.println("Estoque: "+estoque);
    } 
    
    
    void aplicarDesconto(){
        preco -= 10;
        System.out.println(preco);
    }


    void reduzirEstoque(){
        estoque -= 1; 
        System.out.println(estoque);
    }
}
       
    public class Q1{
    public static void main(String [] args){
    
    Produto Arroz = new Produto();
    
    Arroz.nome = "Arroz";
    Arroz.preco = 20.00;
    Arroz.estoque = 15;
    
    Arroz.exibirInfo();
    Arroz.aplicarDesconto();
    Arroz.exibirInfo();
    Arroz.reduzirEstoque();
    Arroz.exibirInfo();

    }
}