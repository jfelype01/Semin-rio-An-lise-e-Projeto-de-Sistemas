package workflow.state;

public class Document {
    private DocumentState state;

    public Document() {
        this.state = new DraftState(); // começa como rascunho
    }

    public void setState(DocumentState state) {
        this.state = state;
    }

    public void editar() { state.editar(this); }
    public void revisar() { state.revisar(this); }
    public void aprovar() { state.aprovar(this); }
    public void publicar() { state.publicar(this); }

    public String getStateName() {
        return state.getClass().getSimpleName();
    }
    
    public void reprovar() { state.reprovar(this); }

}

