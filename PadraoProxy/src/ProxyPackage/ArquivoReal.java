package ProxyPackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ArquivoReal implements ArquivoInterface {

    private String caminho;
    private File arquivo;

    public ArquivoReal(String caminho) {
        this.caminho = caminho;
    	arquivo = new File(caminho);
    }

    @Override
    public void criar() {

        // Garante que o arquivo existe
        try {
            if (!arquivo.exists()) {
                arquivo.createNewFile();
                System.out.println("Arquivo criado: " + caminho);
            }
        } catch (IOException e) {
            System.out.println("Erro ao criar arquivo: " + e.getMessage());
        }
    }
    
    public void ler() {
    	if (!arquivo.exists()) {
    		System.out.println("O arquivo não existe\n");
    	}
        System.out.println("Lendo conteúdo do arquivo:\n");

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
            
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
    
    public void deletar() {
    	if (!arquivo.exists()) {
    		System.out.println("O arquivo não existe\n");
    	}
    	
    	try {
    		if(arquivo.delete()) {
    			System.out.println("Arquivo deletado\n");
    		} else {
    			System.out.println("Não foi possível deletar o arquivo\n");
    		}
        } catch (Exception e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
}
