public class Produto {
        public String nome;
    public String codigo;
    public Double peso;
    public Double valor;

    public Produto (String nome,String codigo,Double peso,Double valor){
        this.nome = nome;
        this.codigo = codigo;
        this.peso = peso;
        this.valor = valor;
    }

    public void mostrar(){
        System.out.println("O produto é = " + nome);
        System.out.println("o código do produto é = " + codigo);
        System.out.println("o peso do produto é = " + peso);
        System.out.println("o valor do produto é = " + valor);
        System.out.println("--------------------------------");
    }
}
