package ProxyPackage;

import java.util.Arrays;
import java.util.List;

public class ArquivoProxy implements ArquivoInterface {

    private ArquivoReal arquivoReal;
    private String usuario;
    List<String> autorizadosCriar = Arrays.asList("admin", "maria", "ana", "felipe"),
    		autorizadosLer = Arrays.asList("admin", "maria", "ana"),
    		autorizadosDeletar = Arrays.asList("admin", "maria", "ana");

    public ArquivoProxy(String caminhoArquivo, String usuario) {
        this.usuario = usuario;
        this.arquivoReal = new ArquivoReal(caminhoArquivo);
    }

    @Override
    public void criar() {
    	if (temPermissaoCriar(usuario)) {
    		System.out.println("Acesso permitido para: " + usuario + "\n");
    		arquivoReal.criar();
    	} else {
            System.out.println("Acesso negado para: " + usuario);
        }
    }
    
    public void ler() {
        if (temPermissaoLer(usuario)) {
            System.out.println("Acesso permitido para: " + usuario + "\n");
            arquivoReal.ler();
        } else {
            System.out.println("Acesso negado para: " + usuario);
        }
    }
    
    public void deletar() {
    	if (temPermissaoDeletar(usuario)) {
    		System.out.println("Acesso Permitido para: " + usuario + "\n");
    		arquivoReal.deletar();
    	} else {
            System.out.println("Acesso negado para: " + usuario);
        }
    }

    private boolean temPermissaoCriar(String usuario) {
        return autorizadosCriar.contains(usuario.toLowerCase());
    }
    
    private boolean temPermissaoLer(String usuario) {
        return autorizadosLer.contains(usuario.toLowerCase());
    }
    
    private boolean temPermissaoDeletar(String usuario) {
        return autorizadosDeletar.contains(usuario.toLowerCase());
    }
}
