package workflow.state;
public interface DocumentState {
    void editar(Document doc);
    void revisar(Document doc);
    void aprovar(Document doc);
    void publicar(Document doc);
    void reprovar(Document doc);
}
