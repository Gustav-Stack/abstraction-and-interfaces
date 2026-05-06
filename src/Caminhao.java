public class Caminhao extends Veiculo implements Seguravel{
    private int rodasQtd;

    public Caminhao(String placa, int velocidadeMaxima, int rodasQtd){
        super(placa, velocidadeMaxima);
        this.rodasQtd = rodasQtd;
    }
    @Override
    public void ligar() {
        System.out.println("Ligando Caminhao");
    }
    @Override
    public void Desligar() {
        System.out.println("Desligando Caminhao");
    }

    @Override
    public double calcularSeguro() {
        return 0;
    }
}
