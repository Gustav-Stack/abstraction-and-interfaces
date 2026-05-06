public class Carro extends Veiculo implements Seguravel{
    private int portasQtd;

    public Carro(String placa, int velocidadeMaxima, int portasQtd){
        super(placa, velocidadeMaxima);
        this.portasQtd = portasQtd;
    }
    @Override
    public void ligar() {
        System.out.println("Ligando Carro");
    }
    @Override
    public void Desligar() {
        System.out.println("Desligando Carro");
    }

    @Override
    public double calcularSeguro() {
        return 0;
    }
}
