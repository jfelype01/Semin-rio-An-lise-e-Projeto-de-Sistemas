package workflow.state;

public class ReviewState implements DocumentState {

    @Override
    public void editar(Document doc) {
        System.out.println("Não é possível editar. Documento em revisão.");
    }

    @Override
    public void revisar(Document doc) {
        System.out.println("Documento já está em revisão.");
    }

    @Override
    public void aprovar(Document doc) {
        System.out.println("Aprovando documento...");
        doc.setState(new ApprovedState());
    }

    @Override
    public void publicar(Document doc) {
        System.out.println("Não é possível publicar. Documento ainda não aprovado.");
    }
    
    @Override
    public void reprovar(Document doc) {
        System.out.println("Reprovando documento...");
        doc.setState(new RejectedState());
    }

}
