package ProxyPackage;


public class Arquivo {

	public static void main(String[] args) {

        ArquivoReal arquivo1 = new ArquivoReal("./segredo.txt");
        arquivo1.criar();
        arquivo1.ler();

        System.out.println("\n----------------\n");

        ArquivoProxy arquivo2 = new ArquivoProxy("./segredo.txt", "joao");
        arquivo2.criar();
        arquivo2.ler();
        arquivo2.deletar();
        
        System.out.println("\n----------------\n");

        ArquivoProxy arquivo3 = new ArquivoProxy("./segredo.txt", "admin");
        arquivo3.ler();
        arquivo3.deletar();

        System.out.println("\n----------------\n");
	}

}
