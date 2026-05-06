public class Moto extends Veiculo{
    private boolean abs;

    public Moto(String placa, int velocidadeMaxima, boolean abs){
        super(placa, velocidadeMaxima);
        this.abs = abs;
    }
    @Override
    public void ligar() {
        System.out.println("Ligando Moto");
    }
    @Override
    public void Desligar() {
        System.out.println("Desligando Moto");
    }

}
