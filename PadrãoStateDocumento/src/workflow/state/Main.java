package workflow.state;

public class Main {
    public static void main(String[] args) {
        Document doc = new Document();

        System.out.println("Estado atual: " + doc.getStateName());
        doc.editar();
        doc.revisar();

        System.out.println("Estado atual: " + doc.getStateName());
        doc.aprovar();

        System.out.println("Estado atual: " + doc.getStateName());
        doc.publicar();

        System.out.println("Estado final: " + doc.getStateName());
    }
}

