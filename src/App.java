import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
           Produto p1 = new Produto("feijão", "0912", 1.0, 3.0);
        Produto p2 = new Produto("açucar", "0002", 11.0, 15.0);
        Produto p3 = new Produto("arroz", "0123", 12.0, 60.0);

        ArrayList<Produto> listarProdutos = new ArrayList<>();

        listarProdutos.add(p1);
        listarProdutos.add(p2);
        listarProdutos.add(p3);
        
        for(Produto p : listarProdutos){
            p.mostrar();
                }
            
            for(Produto p : listarProdutos){
              if(p.peso >= 10.0){
                if(p.valor <= 50.0){
                    System.out.println("PESO MAIOR QUE 10 E VALOR MENOR QUE 50.");
                    p.mostrar();
                }
            }
        }

     Double soma = 0.0 ;
     
        for(Produto p : listarProdutos){
            soma += p.valor;    
        }
        Double media = soma / listarProdutos.size();
        System.out.println("Média dos preços: R$ " + media);

        Produto maisleve = listarProdutos.get(0);

        for(Produto p : listarProdutos){
            if(p.peso < maisleve.peso){
                maisleve = p;
            }
        }
        System.out.println("Produto mais leve: " + maisleve.nome + " peso = " + maisleve.peso);

        Produto maisCaro = listarProdutos.get(0);

        for (Produto p : listarProdutos){
            if(p.valor > maisCaro.valor){
                maisCaro = p;
            }
        }
        System.out.println("Produto mais Caro: " + maisCaro.nome + " Valor = " + maisCaro.valor);

        soma = 0.0;
        int contador = 0;
        for(Produto p : listarProdutos){
            if(p.peso > 10.0){
                soma += p.valor;
                contador ++;
            }
        }

        if(contador > 0){
            media = soma / contador;
        System.out.println("Média dos preços cujo peso do produto é maior que 10: R$ " + media);
        }else{
            System.out.println("Nenhum produto com peso > 10");
        }
    }
}
