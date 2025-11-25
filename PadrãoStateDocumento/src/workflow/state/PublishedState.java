package workflow.state;

public class PublishedState implements DocumentState {

    @Override
    public void editar(Document doc) {
        System.out.println("Documento publicado não pode ser editado.");
    }

    @Override
    public void revisar(Document doc) {
        System.out.println("Documento publicado não pode ser revisado.");
    }

    @Override
    public void aprovar(Document doc) {
        System.out.println("Documento já publicado não precisa de aprovação.");
    }

    @Override
    public void publicar(Document doc) {
        System.out.println("Documento já está publicado.");
    }
    
    @Override
    public void reprovar(Document doc) {
        System.out.println("Não é possível reprovar. Documento já publicado.");
    }

}

