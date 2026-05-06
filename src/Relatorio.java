public class Relatorio implements Exportavel{

    private String name;
    private String type;
    private int pages;

    public Relatorio(String name, int pages){
        this.name = name;
        this.pages = pages;
        this.type = "Relatório";
    }
    @Override
    public void exportar(String formato) {
        System.out.println("Nome: "+ name);
        System.out.println("Paginas: "+ pages);
        System.out.println("Tipo: "+ type);
        System.out.println("Formato: "+ formato);
    }
}
