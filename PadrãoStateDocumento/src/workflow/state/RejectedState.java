package workflow.state;

public class RejectedState implements DocumentState {

    @Override
    public void editar(Document doc) {
        System.out.println("Documento reprovado. Voltando para rascunho para edição...");
        doc.setState(new DraftState());
    }

    @Override
    public void revisar(Document doc) {
        System.out.println("Enviando documento reprovado para nova revisão...");
        doc.setState(new ReviewState());
    }

    @Override
    public void aprovar(Document doc) {
        System.out.println("Não é possível aprovar. Documento está reprovado.");
    }

    @Override
    public void publicar(Document doc) {
        System.out.println("Documento reprovado não pode ser publicado.");
    }
    
    @Override
    public void reprovar(Document doc) {
        System.out.println("Documento reprovado não pode ser publicado.");
    }
}


