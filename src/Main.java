import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Relatorio relatorio = new Relatorio("Clientes", 25);
        relatorio.exportar("PDF");

        Planilha planilha = new Planilha("Gastos", 10);
        planilha.exportar("CSV");






        List<Veiculo> veiculos = new ArrayList<>();
        veiculos.add(new Caminhao("BAT-4521", 90, 8));
        veiculos.add(new Carro("XAG-3452",150,4));
        veiculos.add(new Moto("BAG-4563", 250, true));


        for (Veiculo v : veiculos){
            v.ligar();
            if (v instanceof Seguravel s) {  // Java 16+ — pattern matching
                System.out.println("Valor Seguro: "+s.calcularSeguro());
            }else{
                System.out.println("Não há seguro disponivel.");
            }
        }

    }
}