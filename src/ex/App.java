package ex;

public class App {
    public static void main(String[] args) throws Exception {
        Diretorio diretorio = new Diretorio();
        diretorio.setNome("teste");

        Arquivo arquivo1 = new Arquivo("arquivo1", 10);
        Arquivo arquivo2 = new Arquivo("arquivo2", 56);
        Arquivo arquivo3 = new Arquivo("arquivo3", 87);

        diretorio.adicionar(arquivo1);
        diretorio.adicionar(arquivo2);
        diretorio.adicionar(arquivo3);

        System.out.println("Tamanho total dos arquivos: " + diretorio.getTamanhoEmKB());
    }
}
