public abstract class Veiculo {

    private String placa;
    private int velocidadeMaxima;

    public Veiculo(String placa, int velocidadeMaxima){
        this.placa = placa;
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public abstract void ligar();

    public abstract void Desligar();
}
