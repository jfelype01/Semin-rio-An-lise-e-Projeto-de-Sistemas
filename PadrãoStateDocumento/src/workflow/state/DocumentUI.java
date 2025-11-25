package workflow.state;

import javax.swing.*;
import java.awt.*;
import java.io.PrintStream;

public class DocumentUI extends JFrame {

    private Document document = new Document();
    private final JLabel stateLabel = new JLabel();
    private final JTextArea logArea = new JTextArea();

    public DocumentUI() {
        super("Workflow do Documento - Padrão State");

        // configuração da janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        // topo - estado atual
        stateLabel.setHorizontalAlignment(SwingConstants.CENTER);
        stateLabel.setFont(new Font("Arial", Font.BOLD, 18));
        atualizarEstado();
        add(stateLabel, BorderLayout.NORTH);

        // centro - área de log
        logArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(logArea);
        add(scrollPane, BorderLayout.CENTER);

        // painel de botões
        JPanel buttonPanel = new JPanel(new GridLayout(1, 6, 8, 8));
        JButton editarBtn = new JButton("Editar");
        JButton revisarBtn = new JButton("Revisar");
        JButton aprovarBtn = new JButton("Aprovar");
        JButton reprovarBtn = new JButton("Reprovar");
        JButton publicarBtn = new JButton("Publicar");
        JButton limparBtn = new JButton("Limpar Log");

        buttonPanel.add(editarBtn);
        buttonPanel.add(revisarBtn);
        buttonPanel.add(aprovarBtn);
        buttonPanel.add(reprovarBtn);
        buttonPanel.add(publicarBtn);
        buttonPanel.add(limparBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // ações dos botões
        editarBtn.addActionListener(e -> capturarSaida(() -> document.editar()));
        revisarBtn.addActionListener(e -> capturarSaida(() -> document.revisar()));
        aprovarBtn.addActionListener(e -> capturarSaida(() -> document.aprovar()));
        reprovarBtn.addActionListener(e -> capturarSaida(() -> document.reprovar()));
        publicarBtn.addActionListener(e -> capturarSaida(() -> document.publicar()));

        // 🔥 NOVO: botão limpar também reinicia o estado
        limparBtn.addActionListener(e -> {
            logArea.setText("");
            document = new Document(); // recria o documento no estado inicial
            atualizarEstado();
            logArea.append("Estado reiniciado para: Em Edição\n");
        });

        setVisible(true);
    }

    private void atualizarEstado() {
        stateLabel.setText("Estado atual: " + document.getStateName());
    }

    /**
     * Captura System.out e exibe na área de log
     */
    private void capturarSaida(Runnable action) {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream oldOut = System.out;

        System.setOut(ps);

        try {
            action.run();
        } catch (Exception ex) {
            ex.printStackTrace(ps);
        }

        System.out.flush();
        System.setOut(oldOut);

        String captured = baos.toString();
        if (!captured.isEmpty()) {
            logArea.append(captured);
            if (!captured.endsWith("\n")) logArea.append("\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        }

        atualizarEstado();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DocumentUI::new);
    }
}
