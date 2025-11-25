package workflow.state;

public class DraftState implements DocumentState {

    @Override
    public void editar(Document doc) {
        System.out.println("Editando o documento no rascunho...");
    }

    @Override
    public void revisar(Document doc) {
        System.out.println("Enviando documento para revisão...");
        doc.setState(new ReviewState());
    }

    @Override
    public void aprovar(Document doc) {
        System.out.println("Não é possível aprovar. Documento ainda está no rascunho.");
    }

    @Override
    public void publicar(Document doc) {
        System.out.println("Não é possível publicar. Documento não revisado.");
    }
    
    @Override
    public void reprovar(Document doc) {
        System.out.println("Não é possível reprovar. Documento ainda está no rascunho.");
    }

}

