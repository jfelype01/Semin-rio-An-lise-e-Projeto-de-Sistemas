package workflow.state;

public class ApprovedState implements DocumentState {

    @Override
    public void editar(Document doc) {
        System.out.println("Não é possível editar. Documento já aprovado.");
    }

    @Override
    public void revisar(Document doc) {
        System.out.println("Documento já foi aprovado. Revisão não é mais necessária.");
    }

    @Override
    public void aprovar(Document doc) {
        System.out.println("Documento já está aprovado.");
    }

    @Override
    public void publicar(Document doc) {
        System.out.println("Publicando documento...");
        doc.setState(new PublishedState());
    }
    
    @Override
    public void reprovar(Document doc) {
        System.out.println("Não é possível reprovar. Documento já foi aprovado.");
    }

}

