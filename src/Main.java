//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Relatorio relatorio = new Relatorio("Clientes", 25);
        relatorio.exportar("PDF");

        Planilha planilha = new Planilha("Gastos", 10);
        planilha.exportar("CSV");

    }
}