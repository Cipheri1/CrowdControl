
package br.com.crowdcontrol.view;


import br.com.crowdcontrol.controller.ChamadosController;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import br.com.crowdcontrol.controller.UsuarioController;
import br.com.crowdcontrol.controller.OrdensController;
import br.com.crowdcontrol.model.Chamado;
import br.com.crowdcontrol.model.OrdensServico;
import br.com.crowdcontrol.model.StatusChamado;
import br.com.crowdcontrol.model.StatusOs;
import static br.com.crowdcontrol.model.StatusOs.EM_ANDAMENTO;
import static br.com.crowdcontrol.model.StatusOs.PENDENTE;
import br.com.crowdcontrol.model.TipoUsuario;
import br.com.crowdcontrol.model.Usuario;
import br.com.crowdcontrol.view.CardPanel;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import java.util.logging.Logger;
import java.util.logging.Level;

public class TelaPrincipal extends javax.swing.JFrame {

    private static final Logger logger =
            Logger.getLogger(TelaPrincipal.class.getName());

    private final UsuarioController usuarioController;
    private final OrdensController ordensController;
    private final ChamadosController chamadosController;

    private TableRowSorter<javax.swing.table.DefaultTableModel> sorter;
    private javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> sorterOrdens;
    private javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> sorterChamados;
    private Usuario usuarioLogado;
    
    public TelaPrincipal(UsuarioController usuarioController,
                     OrdensController ordensController,
                     ChamadosController chamadosController,
                     Usuario usuarioLogado) {

    this.usuarioController = usuarioController;
    this.ordensController = ordensController;
    this.chamadosController = chamadosController;
    this.usuarioLogado = usuarioLogado;

    configurarLookAndFeel();
    initComponents();
    configurarLayout();
    configurarTabelas();

    configurarTabelaFuncionarios();
    carregarTabelaFuncionarios();
    configurarFiltroBusca();

    carregarTodasOrdens();
    configurarFiltroOrdens();

    configurarTabelaChamados();
    carregarTabelaChamados();
    configurarFiltroChamados();

    carregarCards();
    carregarDashboard();

    configurarUsuarioLogado();
    }
    private void atualizarDashboard() {
        carregarDashboard();
        carregarCards();
    }
    private void configurarUsuarioLogado() {

        if (usuarioLogado != null) {
            lblNomeUsuario.setText(usuarioLogado.getNome());
            lblTipoUsuario.setText(usuarioLogado.getTipo().toString());
        }
    }
    private void carregarTabelaChamados() {

        var chamados = chamadosController.listarChamados();

        String[] colunas = {
            "ID", "Título", "Solicitante", "Categoria", "Atribuído", "Prioridade", "Status"
        };

        javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(colunas, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        for (Chamado c : chamados) {
            model.addRow(new Object[]{
                c.getId(),
                c.getTitulo(),
                c.getSolicitante(),
                c.getCategoria(),
                c.getAtribuidaPara(),
                c.getPrioridade(),
                c.getStatus()
            });
        }

        jTableChamados.setModel(model);

        sorterChamados = new javax.swing.table.TableRowSorter<>(model);
        jTableChamados.setRowSorter(sorterChamados);

        jTableChamados.revalidate();
        jTableChamados.repaint();
    }

    private void configurarTabelaChamados() {

        jTableChamados.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION
        );

        // começa desabilitado
        btnEditarChamado.setEnabled(false);
        btnExcluirChamado.setEnabled(false);

        jTableChamados.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                boolean selecionado = jTableChamados.getSelectedRow() != -1;

                btnEditarChamado.setEnabled(selecionado);
                btnExcluirChamado.setEnabled(selecionado);
            }
        });
    }

    private void configurarFiltroChamados() {
        fieldFiltrarChamado.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {

            private void filtrar() {

                if (sorterChamados == null) return;

                String texto = fieldFiltrarChamado.getText();

                if (texto.trim().isEmpty()) {
                    sorterChamados.setRowFilter(null);
                } else {
                    sorterChamados.setRowFilter(
                        javax.swing.RowFilter.regexFilter("(?i)" + texto)
                    );
                }
            }

            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });
    }

    private void carregarTabelaOrdens(java.util.List<OrdensServico> ordens) {

        String[] colunas = {
            "ID", "Título", "Solicitante", "Categoria", "Atribuído", "Prioridade", "Status"
        };

        javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(colunas, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        for (OrdensServico os : ordens) {
            model.addRow(new Object[]{
                os.getId(),
                os.getTitulo(),
                os.getSolicitante(),
                os.getCategoria(),
                os.getAtribuidaPara(),
                os.getPrioridade(),
                os.getStatus()
            });
        }

        jTableOrdens.setModel(model);

        sorterOrdens = new javax.swing.table.TableRowSorter<>(model);
        jTableOrdens.setRowSorter(sorterOrdens);
    }

    private void carregarTodasOrdens() {
        carregarTabelaOrdens(ordensController.listarOrdens());
    }

    private void configurarFiltroOrdens() {

        fieldBuscarOrdens.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {

            private void filtrar() {

                if (sorterOrdens == null) return;

                String texto = fieldBuscarOrdens.getText();

                if (texto.trim().isEmpty()) {
                    sorterOrdens.setRowFilter(null);
                } else {
                    sorterOrdens.setRowFilter(
                        javax.swing.RowFilter.regexFilter("(?i)" + texto)
                    );
                }
            }

            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });
    }

    private void carregarTabelaFuncionarios() {

        var usuarios = usuarioController.listarUsuarios();

        String[] colunas = {
            "Nome", "Email", "Telefone", "Cargo", "Departamento", "Status", "Tipo"
        };

        javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(colunas, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        for (Usuario u : usuarios) {
            model.addRow(new Object[]{
                u.getNome(),
                u.getEmail(),
                u.getTelefone(),
                u.getCargo(),
                u.getDepartamento(),
                u.getStatus(),
                u.getTipo()
            });
        }

        tableFuncionarios.setModel(model);

        sorter = new javax.swing.table.TableRowSorter<>(model);
        tableFuncionarios.setRowSorter(sorter);

        tableFuncionarios.revalidate();
        tableFuncionarios.repaint();
    }

    private void configurarTabelaFuncionarios() {

        tableFuncionarios.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION
        );

        btnEditarFuncionario.setEnabled(false);
        btnExcluirFuncionario.setEnabled(false);

        tableFuncionarios.getSelectionModel().addListSelectionListener(e -> {
            boolean selecionado = tableFuncionarios.getSelectedRow() != -1;
            btnEditarFuncionario.setEnabled(selecionado);
            btnExcluirFuncionario.setEnabled(selecionado);
            
        });
    }

    private void configurarFiltroBusca() {

        fieldBuscarFuncionario.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {

            private void filtrar() {

                if (sorter == null) return;

                String texto = fieldBuscarFuncionario.getText();

                if (texto.trim().isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(
                        javax.swing.RowFilter.regexFilter("(?i)" + texto, 0)
                    );
                }
            }

            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });
    }
    private void configurarLookAndFeel() {
    try {
        UIManager.setLookAndFeel(new FlatLightLaf());
    } catch (UnsupportedLookAndFeelException ex) {
        logger.log(Level.SEVERE, null, ex);
    }
}

    private void configurarLayout() {

        jPanel3.setLayout(
            new javax.swing.BoxLayout(jPanel3, javax.swing.BoxLayout.Y_AXIS)
        );

        Parent.add(dashboard, "dashboard");
        Parent.add(funcionarios, "funcionarios");
        Parent.add(ordensServico, "ordensServico");
        Parent.add(callCenter, "callCenter");
    }

    private void configurarTabelas() {
        estilizarTabela(tableFuncionarios, jScrollPane1);
        estilizarTabela(jTableOrdens, jScrollPaneOrdens);
        estilizarTabela(jTableChamados, jScrollPaneChamados);
    }

    private void estilizarTabela(javax.swing.JTable tabela,
                                javax.swing.JScrollPane scroll) {

        tabela.setShowVerticalLines(false);
        tabela.setShowHorizontalLines(true);
        tabela.setRowHeight(35);
        tabela.setIntercellSpacing(new java.awt.Dimension(0, 10));

        tabela.getTableHeader().setBorder(null);
        tabela.getTableHeader().setFont(
            new java.awt.Font("Dialog", java.awt.Font.BOLD, 14)
        );
        tabela.getTableHeader().setPreferredSize(
            new java.awt.Dimension(100, 40)
        );

        tabela.setGridColor(new java.awt.Color(230, 230, 230));
        tabela.setBackground(java.awt.Color.WHITE);
        tabela.setSelectionBackground(new java.awt.Color(240, 240, 240));

        tabela.setBorder(null);
        scroll.setBorder(null);
    }

    private void carregarDashboard() {

        var usuarios = usuarioController.listarUsuarios();
        var ordens = ordensController.listarOrdens();

        int totalUsuarios = usuarios.size();
        int ativos = 0;

        for (Usuario u : usuarios) {
            if (u.getStatus().equalsIgnoreCase("Ativo")) {
                ativos++;
            }
        }

        int totalOS = ordens.size();
        int emAndamento = 0;
        int concluidas = 0;

        for (OrdensServico os : ordens) {

            if (os.getStatus() == StatusOs.EM_ANDAMENTO) {
                emAndamento++;
            }

            if (os.getStatus() == StatusOs.CONCLUIDA) {
                concluidas++;
            }
        }

        lblNumeroFuncionarios.setText(String.valueOf(ativos));
        lblFuncionariosAtivos.setText("de " + totalUsuarios + " cadastrados");
        lblNumeroOS.setText(String.valueOf(totalOS));
        lblNumeroAndamento.setText(String.valueOf(emAndamento));
        lblNumeroConcluidas.setText(String.valueOf(concluidas));

        int pendentes = 0;

        for (OrdensServico os : ordens) {
            if (os.getStatus() == StatusOs.PENDENTE) {
                pendentes++;
            }
        }

        if (pendentes > 0) {

            panelPendentes.setBackground(new java.awt.Color(255, 235, 210));

            lblPendentes1.setForeground(new java.awt.Color(120, 70, 0));
            lblPendentes2.setForeground(new java.awt.Color(150, 90, 0));

            lblPendentes1.setText("Você tem " + pendentes + " ordem(ns) de serviço pendente(s)");
            lblPendentes2.setText("Atribua essas ordens aos funcionários para iniciar o trabalho");

        } else {

            panelPendentes.setBackground(new java.awt.Color(220, 255, 220));

            lblPendentes1.setForeground(new java.awt.Color(0, 100, 0));
            lblPendentes2.setForeground(new java.awt.Color(0, 130, 0));

            lblPendentes1.setText("Nenhuma ordem pendente 🎉");
            lblPendentes2.setText("Sistema operando normalmente, ótimo trabalho!");
        }
    }

    private void carregarCards() {

        jPanel3.removeAll();

        var ordens = ordensController.listarOrdens();

        java.time.format.DateTimeFormatter formatter =
            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (OrdensServico os : ordens) {

            CardPanel card = new CardPanel();

            card.setPreferredSize(new java.awt.Dimension(700, 100));

            card.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                new javax.swing.border.LineBorder(new java.awt.Color(220,220,220), 1, true),
                javax.swing.BorderFactory.createEmptyBorder(10, 15, 10, 15)
            ));

            card.setLayout(new java.awt.BorderLayout());

            javax.swing.JLabel topo = new javax.swing.JLabel(
                "OS-" + os.getId() + " | " +
                os.getStatus().toString().replace("_", " ") +
                " | " + os.getPrioridade().toUpperCase()
            );

            topo.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 12));

            javax.swing.JLabel titulo = new javax.swing.JLabel(os.getTitulo());
            titulo.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 14));

            String desc = os.getDescricao();
            if (desc == null) desc = "";
            if (desc.length() > 50) desc = desc.substring(0, 50) + "...";

            javax.swing.JLabel descricao = new javax.swing.JLabel(desc);
            descricao.setForeground(new java.awt.Color(120,120,120));

            String prazoFormatado = (os.getPrazo() != null)
                ? os.getPrazo().format(formatter)
                : "Sem prazo";

            javax.swing.JLabel rodape = new javax.swing.JLabel(
                "👤 " + (os.getAtribuidaPara() != null ? os.getAtribuidaPara() : "N/A") +
                "   |   📍 " + (os.getLocal() != null ? os.getLocal() : "N/A") +
                "   |   📅 " + prazoFormatado
            );

            rodape.setForeground(new java.awt.Color(120,120,120));

            javax.swing.JPanel centro = new javax.swing.JPanel();
            centro.setLayout(new javax.swing.BoxLayout(centro, javax.swing.BoxLayout.Y_AXIS));
            centro.setOpaque(false);

            centro.add(titulo);
            centro.add(descricao);

            card.add(topo, java.awt.BorderLayout.NORTH);
            card.add(centro, java.awt.BorderLayout.CENTER);
            card.add(rodape, java.awt.BorderLayout.SOUTH);

            jPanel3.add(card);
        }

        jPanel3.revalidate();
        jPanel3.repaint();
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        btnDashboard = new javax.swing.JButton();
        btnFuncionarios = new javax.swing.JButton();
        btnOrdens = new javax.swing.JButton();
        btnCallCenter = new javax.swing.JButton();
        jPanel14 = new javax.swing.JPanel();
        lblNomeUsuario = new javax.swing.JLabel();
        lblTipoUsuario = new javax.swing.JLabel();
        btnSair = new javax.swing.JButton();
        Parent = new javax.swing.JPanel();
        dashboard = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        lblNumeroFuncionarios = new javax.swing.JLabel();
        lblFuncionariosAtivos = new javax.swing.JLabel();
        panelPendentes = new javax.swing.JPanel();
        lblPendentes2 = new javax.swing.JLabel();
        lblPendentes1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        lblNumeroOS = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        lblNumeroAndamento = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        lblNumeroConcluidas = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        funcionarios = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        btnEditarFuncionario = new javax.swing.JButton();
        btnExcluirFuncionario = new javax.swing.JButton();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableFuncionarios = new javax.swing.JTable();
        fieldBuscarFuncionario = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        btnNovoFuncionario = new javax.swing.JButton();
        ordensServico = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        btnEditarOrdem = new javax.swing.JButton();
        btnExcluirOrdem = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jScrollPaneOrdens = new javax.swing.JScrollPane();
        jTableOrdens = new javax.swing.JTable();
        jPanel11 = new javax.swing.JPanel();
        btnTodas = new javax.swing.JButton();
        btnPendentes = new javax.swing.JButton();
        btnEmAndamento = new javax.swing.JButton();
        btnConcluidas = new javax.swing.JButton();
        btnFinalizadas = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        fieldBuscarOrdens = new javax.swing.JTextField();
        btnNovaOrdem = new javax.swing.JButton();
        callCenter = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jScrollPaneChamados = new javax.swing.JScrollPane();
        jTableChamados = new javax.swing.JTable();
        jPanel13 = new javax.swing.JPanel();
        btnTodos = new javax.swing.JButton();
        btnAbertos = new javax.swing.JButton();
        btnEmAndamento1 = new javax.swing.JButton();
        btnResolvidos = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        fieldFiltrarChamado = new javax.swing.JTextField();
        btnEditarChamado = new javax.swing.JButton();
        btnExcluirChamado = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        btnNovoChamado = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("CC");

        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Crowd Control");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addContainerGap(104, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, -10, 200, 90);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        btnDashboard.setBackground(new java.awt.Color(255, 255, 255));
        btnDashboard.setText("Dashboard");
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnFuncionarios.setBackground(new java.awt.Color(255, 255, 255));
        btnFuncionarios.setText("Funcionários");
        btnFuncionarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFuncionariosActionPerformed(evt);
            }
        });

        btnOrdens.setBackground(new java.awt.Color(255, 255, 255));
        btnOrdens.setText("Ordens de Serviço");
        btnOrdens.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdensActionPerformed(evt);
            }
        });

        btnCallCenter.setBackground(new java.awt.Color(255, 255, 255));
        btnCallCenter.setText("Call Center");
        btnCallCenter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCallCenterActionPerformed(evt);
            }
        });

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        lblNomeUsuario.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblNomeUsuario.setForeground(new java.awt.Color(0, 0, 0));
        lblNomeUsuario.setText("Usuário");

        lblTipoUsuario.setForeground(new java.awt.Color(102, 102, 102));
        lblTipoUsuario.setText("Crowd Control");

        btnSair.setText("Sair");
        btnSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSairActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNomeUsuario)
                    .addComponent(lblTipoUsuario)
                    .addComponent(btnSair, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblNomeUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTipoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSair, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnFuncionarios, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnOrdens, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCallCenter, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(104, 104, 104)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnFuncionarios, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btnOrdens, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCallCenter, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 324, Short.MAX_VALUE)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, -10, 200, 720);

        Parent.setBackground(new java.awt.Color(204, 204, 204));
        Parent.setForeground(new java.awt.Color(204, 204, 204));
        Parent.setLayout(new java.awt.CardLayout());

        dashboard.setBackground(new java.awt.Color(204, 204, 204));
        dashboard.setForeground(new java.awt.Color(0, 0, 0));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        jLabel14.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(102, 102, 102));
        jLabel14.setText("Funcionarios Ativos");

        lblNumeroFuncionarios.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        lblNumeroFuncionarios.setForeground(new java.awt.Color(0, 0, 0));
        lblNumeroFuncionarios.setText("0");

        lblFuncionariosAtivos.setFont(new java.awt.Font("Dialog", 0, 10)); // NOI18N
        lblFuncionariosAtivos.setForeground(new java.awt.Color(102, 102, 102));
        lblFuncionariosAtivos.setText("Funcionarios Ativos");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFuncionariosAtivos)
                    .addComponent(lblNumeroFuncionarios)
                    .addComponent(jLabel14))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14)
                .addGap(30, 30, 30)
                .addComponent(lblNumeroFuncionarios, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblFuncionariosAtivos)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelPendentes.setBackground(new java.awt.Color(255, 255, 255));

        lblPendentes2.setText("Ordens pendentes");

        lblPendentes1.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblPendentes1.setText("Ordens pendentes");

        javax.swing.GroupLayout panelPendentesLayout = new javax.swing.GroupLayout(panelPendentes);
        panelPendentes.setLayout(panelPendentesLayout);
        panelPendentesLayout.setHorizontalGroup(
            panelPendentesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPendentesLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(panelPendentesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPendentes1)
                    .addComponent(lblPendentes2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelPendentesLayout.setVerticalGroup(
            panelPendentesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPendentesLayout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(lblPendentes1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblPendentes2)
                .addGap(18, 18, 18))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new javax.swing.BoxLayout(jPanel3, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane2.setViewportView(jPanel3);

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 30)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Dashboard");

        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Visão geral do sistema de gestão de ordens de serviço");

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(183, 131));

        jLabel16.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("Total de OS");

        lblNumeroOS.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        lblNumeroOS.setForeground(new java.awt.Color(0, 0, 0));
        lblNumeroOS.setText("0");

        jLabel17.setFont(new java.awt.Font("Dialog", 0, 10)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("ordens de Serviço");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel17)
                    .addComponent(lblNumeroOS)
                    .addComponent(jLabel16))
                .addContainerGap(84, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel16)
                .addGap(30, 30, 30)
                .addComponent(lblNumeroOS, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel17)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setPreferredSize(new java.awt.Dimension(183, 131));

        jLabel18.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(102, 102, 102));
        jLabel18.setText("Em Andamento");

        lblNumeroAndamento.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        lblNumeroAndamento.setForeground(new java.awt.Color(0, 0, 0));
        lblNumeroAndamento.setText("0");

        jLabel19.setFont(new java.awt.Font("Dialog", 0, 10)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(102, 102, 102));
        jLabel19.setText("ordens ativas");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19)
                    .addComponent(lblNumeroAndamento)
                    .addComponent(jLabel18))
                .addContainerGap(65, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18)
                .addGap(30, 30, 30)
                .addComponent(lblNumeroAndamento, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel19)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setPreferredSize(new java.awt.Dimension(183, 131));

        jLabel20.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(102, 102, 102));
        jLabel20.setText("Concluídas");

        lblNumeroConcluidas.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        lblNumeroConcluidas.setForeground(new java.awt.Color(0, 0, 0));
        lblNumeroConcluidas.setText("0");

        jLabel21.setFont(new java.awt.Font("Dialog", 0, 10)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(102, 102, 102));
        jLabel21.setText("finalizadas com sucesso");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21)
                    .addComponent(lblNumeroConcluidas)
                    .addComponent(jLabel20))
                .addContainerGap(55, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel20)
                .addGap(30, 30, 30)
                .addComponent(lblNumeroConcluidas, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel21)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout dashboardLayout = new javax.swing.GroupLayout(dashboard);
        dashboard.setLayout(dashboardLayout);
        dashboardLayout.setHorizontalGroup(
            dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dashboardLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(panelPendentes, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(dashboardLayout.createSequentialGroup()
                        .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(dashboardLayout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel5)))
                            .addGroup(dashboardLayout.createSequentialGroup()
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        dashboardLayout.setVerticalGroup(
            dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dashboardLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(dashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(panelPendentes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 368, Short.MAX_VALUE))
        );

        Parent.add(dashboard, "card2");

        funcionarios.setBackground(new java.awt.Color(204, 204, 204));

        jLabel7.setFont(new java.awt.Font("Dialog", 1, 30)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Funcionários");

        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("Gerencie os funcionários da sua empresa");

        btnEditarFuncionario.setText("Editar");
        btnEditarFuncionario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarFuncionarioActionPerformed(evt);
            }
        });

        btnExcluirFuncionario.setText("Excluir");
        btnExcluirFuncionario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirFuncionarioActionPerformed(evt);
            }
        });

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane1.setBorder(null);

        tableFuncionarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nome", "E-mail", "Telefone", "Cargo", "Departamento", "Status"
            }
        ));
        tableFuncionarios.setShowVerticalLines(false);
        jScrollPane1.setViewportView(tableFuncionarios);

        fieldBuscarFuncionario.setBackground(new java.awt.Color(204, 204, 204));

        jLabel3.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Lista de Funcionários");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(14, 14, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 729, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(326, 326, 326)
                        .addComponent(fieldBuscarFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fieldBuscarFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 354, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        btnNovoFuncionario.setText("Adicionar Funcionário");
        btnNovoFuncionario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoFuncionarioActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout funcionariosLayout = new javax.swing.GroupLayout(funcionarios);
        funcionarios.setLayout(funcionariosLayout);
        funcionariosLayout.setHorizontalGroup(
            funcionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(funcionariosLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(funcionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(funcionariosLayout.createSequentialGroup()
                        .addGroup(funcionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnNovoFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31))
                    .addGroup(funcionariosLayout.createSequentialGroup()
                        .addGroup(funcionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(funcionariosLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(btnEditarFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnExcluirFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(19, Short.MAX_VALUE))))
        );
        funcionariosLayout.setVerticalGroup(
            funcionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(funcionariosLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(funcionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(funcionariosLayout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8))
                    .addComponent(btnNovoFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(funcionariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExcluirFuncionario, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(101, Short.MAX_VALUE))
        );

        Parent.add(funcionarios, "card3");

        ordensServico.setBackground(new java.awt.Color(204, 204, 204));

        jLabel9.setFont(new java.awt.Font("Dialog", 1, 30)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Ordens de Serviço");

        jLabel10.setForeground(new java.awt.Color(102, 102, 102));
        jLabel10.setText("Gerencie todas as ordens de serviço da empresa");

        btnEditarOrdem.setText("Editar");
        btnEditarOrdem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarOrdemActionPerformed(evt);
            }
        });

        btnExcluirOrdem.setText("Excluir");
        btnExcluirOrdem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirOrdemActionPerformed(evt);
            }
        });

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPaneOrdens.setBorder(null);

        jTableOrdens.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Título", "Solicitante", "Categoria", "Atribuído a ", "Prioridade", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableOrdens.setShowVerticalLines(false);
        jScrollPaneOrdens.setViewportView(jTableOrdens);
        if (jTableOrdens.getColumnModel().getColumnCount() > 0) {
            jTableOrdens.getColumnModel().getColumn(0).setResizable(false);
            jTableOrdens.getColumnModel().getColumn(1).setResizable(false);
            jTableOrdens.getColumnModel().getColumn(2).setResizable(false);
            jTableOrdens.getColumnModel().getColumn(3).setResizable(false);
            jTableOrdens.getColumnModel().getColumn(4).setResizable(false);
            jTableOrdens.getColumnModel().getColumn(5).setResizable(false);
            jTableOrdens.getColumnModel().getColumn(6).setResizable(false);
        }

        jPanel11.setBackground(new java.awt.Color(204, 204, 204));

        btnTodas.setText("Todas");
        btnTodas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTodasActionPerformed(evt);
            }
        });

        btnPendentes.setText("Pendentes");
        btnPendentes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPendentesActionPerformed(evt);
            }
        });

        btnEmAndamento.setText("Em Andamento");
        btnEmAndamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmAndamentoActionPerformed(evt);
            }
        });

        btnConcluidas.setText("Concluídas");
        btnConcluidas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConcluidasActionPerformed(evt);
            }
        });

        btnFinalizadas.setText("Finalizadas");
        btnFinalizadas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizadasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnTodas)
                .addGap(18, 18, 18)
                .addComponent(btnPendentes)
                .addGap(18, 18, 18)
                .addComponent(btnEmAndamento)
                .addGap(18, 18, 18)
                .addComponent(btnConcluidas)
                .addGap(18, 18, 18)
                .addComponent(btnFinalizadas)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTodas)
                    .addComponent(btnPendentes)
                    .addComponent(btnConcluidas)
                    .addComponent(btnFinalizadas)
                    .addComponent(btnEmAndamento))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Lista de Ordens de Serviço");

        fieldBuscarOrdens.setBackground(new java.awt.Color(204, 204, 204));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(269, 269, 269)
                        .addComponent(fieldBuscarOrdens, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPaneOrdens, javax.swing.GroupLayout.PREFERRED_SIZE, 714, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(fieldBuscarOrdens, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(jScrollPaneOrdens, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        btnNovaOrdem.setText("Nova Ordem de Serviço");
        btnNovaOrdem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovaOrdemActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout ordensServicoLayout = new javax.swing.GroupLayout(ordensServico);
        ordensServico.setLayout(ordensServicoLayout);
        ordensServicoLayout.setHorizontalGroup(
            ordensServicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ordensServicoLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(ordensServicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(ordensServicoLayout.createSequentialGroup()
                        .addGroup(ordensServicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel9))
                        .addGap(293, 293, 293)
                        .addComponent(btnNovaOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, ordensServicoLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(btnEditarOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnExcluirOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        ordensServicoLayout.setVerticalGroup(
            ordensServicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ordensServicoLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(ordensServicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(ordensServicoLayout.createSequentialGroup()
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel10))
                    .addComponent(btnNovaOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(ordensServicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExcluirOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, 54))
        );

        Parent.add(ordensServico, "card4");

        callCenter.setBackground(new java.awt.Color(204, 204, 204));

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPaneChamados.setBorder(null);

        jTableChamados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Título", "Solicitante", "Categoria", "Atribuído a", "Prioridade", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableChamados.setShowVerticalLines(false);
        jScrollPaneChamados.setViewportView(jTableChamados);
        if (jTableChamados.getColumnModel().getColumnCount() > 0) {
            jTableChamados.getColumnModel().getColumn(0).setResizable(false);
            jTableChamados.getColumnModel().getColumn(1).setResizable(false);
            jTableChamados.getColumnModel().getColumn(2).setResizable(false);
            jTableChamados.getColumnModel().getColumn(3).setResizable(false);
            jTableChamados.getColumnModel().getColumn(4).setResizable(false);
            jTableChamados.getColumnModel().getColumn(5).setResizable(false);
            jTableChamados.getColumnModel().getColumn(6).setResizable(false);
        }

        jPanel13.setBackground(new java.awt.Color(204, 204, 204));

        btnTodos.setText("Todas");
        btnTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTodosActionPerformed(evt);
            }
        });

        btnAbertos.setText("Abertos");
        btnAbertos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbertosActionPerformed(evt);
            }
        });

        btnEmAndamento1.setText("Em Andamento");
        btnEmAndamento1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmAndamento1ActionPerformed(evt);
            }
        });

        btnResolvidos.setText("Resolvidos");
        btnResolvidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResolvidosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnTodos)
                .addGap(18, 18, 18)
                .addComponent(btnAbertos)
                .addGap(18, 18, 18)
                .addComponent(btnEmAndamento1)
                .addGap(18, 18, 18)
                .addComponent(btnResolvidos)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTodos)
                    .addComponent(btnAbertos)
                    .addComponent(btnResolvidos)
                    .addComponent(btnEmAndamento1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel11.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Lista de Ordens de Serviço");

        fieldFiltrarChamado.setBackground(new java.awt.Color(204, 204, 204));

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(269, 269, 269)
                        .addComponent(fieldFiltrarChamado, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPaneChamados, javax.swing.GroupLayout.PREFERRED_SIZE, 714, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel12Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(fieldFiltrarChamado, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(jScrollPaneChamados, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        btnEditarChamado.setText("Editar");
        btnEditarChamado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarChamadoActionPerformed(evt);
            }
        });

        btnExcluirChamado.setText("Excluir");
        btnExcluirChamado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirChamadoActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Dialog", 1, 30)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Call Center");

        jLabel13.setForeground(new java.awt.Color(102, 102, 102));
        jLabel13.setText("Gerencie todas as ordens de serviço da empresa");

        btnNovoChamado.setText("Novo Chamado");
        btnNovoChamado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoChamadoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout callCenterLayout = new javax.swing.GroupLayout(callCenter);
        callCenter.setLayout(callCenterLayout);
        callCenterLayout.setHorizontalGroup(
            callCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(callCenterLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(callCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(callCenterLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnEditarChamado, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnExcluirChamado, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(callCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(callCenterLayout.createSequentialGroup()
                            .addGroup(callCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel13)
                                .addComponent(jLabel12))
                            .addGap(296, 296, 296)
                            .addComponent(btnNovoChamado, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        callCenterLayout.setVerticalGroup(
            callCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(callCenterLayout.createSequentialGroup()
                .addGroup(callCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(callCenterLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, callCenterLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnNovoChamado, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(callCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarChamado, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExcluirChamado, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, 54))
        );

        Parent.add(callCenter, "card5");

        getContentPane().add(Parent);
        Parent.setBounds(200, 0, 800, 700);

        setSize(new java.awt.Dimension(1016, 739));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnFuncionariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFuncionariosActionPerformed
       java.awt.CardLayout layout = (java.awt.CardLayout) Parent.getLayout();
       layout.show(Parent, "funcionarios");
    }//GEN-LAST:event_btnFuncionariosActionPerformed

    private void btnEditarFuncionarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarFuncionarioActionPerformed
        int linha = tableFuncionarios.getSelectedRow();

        if (linha == -1) return;

        String emailSelecionado = tableFuncionarios.getValueAt(linha, 1).toString();

        Usuario u = usuarioController.buscarPorEmail(emailSelecionado);


        javax.swing.JDialog dialog = new javax.swing.JDialog(this, "Editar Funcionário", true);
        dialog.setSize(450, 550);
        dialog.setLocationRelativeTo(this);


        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new javax.swing.BoxLayout(panel, javax.swing.BoxLayout.Y_AXIS));
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));


        javax.swing.JTextField nome = new javax.swing.JTextField(u.getNome());
        javax.swing.JTextField email = new javax.swing.JTextField(u.getEmail());
        javax.swing.JTextField telefone = new javax.swing.JTextField(u.getTelefone());
        javax.swing.JTextField cargo = new javax.swing.JTextField(u.getCargo());
        javax.swing.JTextField departamento = new javax.swing.JTextField(u.getDepartamento());

        javax.swing.JPasswordField senha = new javax.swing.JPasswordField(u.getSenha());


        java.awt.Dimension tamanho = new java.awt.Dimension(200, 30);

        nome.setMaximumSize(tamanho);
        email.setMaximumSize(tamanho);
        senha.setMaximumSize(tamanho);
        telefone.setMaximumSize(tamanho);
        cargo.setMaximumSize(tamanho);
        departamento.setMaximumSize(tamanho);


        javax.swing.JComboBox<String> status = new javax.swing.JComboBox<>(
            new String[]{"Ativo", "Inativo"}
        );
        status.setSelectedItem(u.getStatus());
        status.setMaximumSize(tamanho);

        javax.swing.JComboBox<TipoUsuario> tipo = new javax.swing.JComboBox<>(TipoUsuario.values());
        tipo.setSelectedItem(u.getTipo());
        tipo.setMaximumSize(tamanho);


        javax.swing.JCheckBox mostrarSenha = new javax.swing.JCheckBox("Mostrar senha");

        mostrarSenha.addActionListener(e -> {
            if (mostrarSenha.isSelected()) {
                senha.setEchoChar((char) 0);
            } else {
                senha.setEchoChar('•');
            }
        });


        javax.swing.JButton salvar = new javax.swing.JButton("Salvar");


        java.util.function.BiConsumer<String, javax.swing.JComponent> addCampo = (label, comp) -> {
            panel.add(new javax.swing.JLabel(label));
            panel.add(comp);
            panel.add(javax.swing.Box.createVerticalStrut(10));
        };


        addCampo.accept("Nome", nome);
        addCampo.accept("Email", email);
        addCampo.accept("Senha", senha);

        panel.add(mostrarSenha);
        panel.add(javax.swing.Box.createVerticalStrut(10));

        addCampo.accept("Telefone", telefone);
        addCampo.accept("Cargo", cargo);
        addCampo.accept("Departamento", departamento);
        addCampo.accept("Status", status);
        addCampo.accept("Tipo", tipo);


        salvar.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        panel.add(salvar);

        dialog.add(panel);


        salvar.addActionListener(e -> {

            u.setNome(nome.getText());
            u.setEmail(email.getText());
            u.setSenha(new String(senha.getPassword()));
            u.setTelefone(telefone.getText());
            u.setCargo(cargo.getText());
            u.setDepartamento(departamento.getText());
            u.setStatus(status.getSelectedItem().toString());
            u.setTipo((TipoUsuario) tipo.getSelectedItem());

            usuarioController.atualizarUsuario(u);
            carregarTabelaFuncionarios();
            atualizarDashboard();

            dialog.dispose();
        });

        dialog.setVisible(true);
    }//GEN-LAST:event_btnEditarFuncionarioActionPerformed

    private void btnExcluirFuncionarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirFuncionarioActionPerformed
    int linha = tableFuncionarios.getSelectedRow();

    if (linha == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Selecione um funcionário!");
        return;
    }

    String email = tableFuncionarios.getValueAt(linha, 1).toString();

    int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Deseja excluir este funcionário?",
        "Confirmar",
        javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (confirm == javax.swing.JOptionPane.YES_OPTION) {
        usuarioController.excluirUsuario(email);
        carregarTabelaFuncionarios();
        atualizarDashboard();
    }
    }//GEN-LAST:event_btnExcluirFuncionarioActionPerformed

    private void btnEditarOrdemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarOrdemActionPerformed
    int linha = jTableOrdens.getSelectedRow();
    if (linha == -1) return;

    String tituloSelecionado = jTableOrdens.getValueAt(linha, 1).toString();

    OrdensServico os = ordensController.buscarPorTitulo(tituloSelecionado);

    javax.swing.JDialog dialog = new javax.swing.JDialog(this, "Editar Ordem", true);
    dialog.setSize(450, 550);
    dialog.setLocationRelativeTo(this);

    javax.swing.JPanel panel = new javax.swing.JPanel();
    panel.setLayout(new javax.swing.BoxLayout(panel, javax.swing.BoxLayout.Y_AXIS));
    panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15,15,15,15));

    javax.swing.JTextField titulo = new javax.swing.JTextField(os.getTitulo());
    javax.swing.JTextField descricao = new javax.swing.JTextField(os.getDescricao());
    javax.swing.JTextField solicitante = new javax.swing.JTextField(os.getSolicitante());
    javax.swing.JTextField categoria = new javax.swing.JTextField(os.getCategoria());
    javax.swing.JTextField local = new javax.swing.JTextField(os.getLocal());

    javax.swing.JComboBox<StatusOs> status = new javax.swing.JComboBox<>(StatusOs.values());
    status.setSelectedItem(os.getStatus());

    javax.swing.JComboBox<String> prioridade = new javax.swing.JComboBox<>(
        new String[]{"baixa","media","alta","critica"}
    );
    prioridade.setSelectedItem(os.getPrioridade());

    javax.swing.JButton salvar = new javax.swing.JButton("Salvar");

    java.util.function.BiConsumer<String, javax.swing.JComponent> addCampo = (label, comp) -> {
        panel.add(new javax.swing.JLabel(label));
        panel.add(comp);
        panel.add(javax.swing.Box.createVerticalStrut(10));
    };

    addCampo.accept("Título", titulo);
    addCampo.accept("Descrição", descricao);
    addCampo.accept("Solicitante", solicitante);
    addCampo.accept("Categoria", categoria);
    addCampo.accept("Local", local);
    addCampo.accept("Status", status);
    addCampo.accept("Prioridade", prioridade);

    panel.add(salvar);
    dialog.add(panel);

    salvar.addActionListener(e -> {

        os.setTitulo(titulo.getText());
        os.setDescricao(descricao.getText());
        os.setSolicitante(solicitante.getText());
        os.setCategoria(categoria.getText());
        os.setLocal(local.getText());
        os.setStatus((StatusOs) status.getSelectedItem());
        os.setPrioridade(prioridade.getSelectedItem().toString());

        ordensController.atualizarOrdem(os);
        carregarTodasOrdens();
        atualizarDashboard();
        dialog.dispose();
    });

    dialog.setVisible(true);
    }//GEN-LAST:event_btnEditarOrdemActionPerformed

    private void btnExcluirOrdemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirOrdemActionPerformed
        int linha = jTableOrdens.getSelectedRow();

        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma ordem!");
            return;
        }

        String titulo = jTableOrdens.getValueAt(linha, 1).toString();

        int confirm = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Deseja excluir esta ordem?",
            "Confirmar",
            javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            ordensController.excluirOrdem(titulo);
            carregarTodasOrdens();
            atualizarDashboard();
}
    }//GEN-LAST:event_btnExcluirOrdemActionPerformed

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        java.awt.CardLayout layout = (java.awt.CardLayout) Parent.getLayout();
       layout.show(Parent, "dashboard");
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnOrdensActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdensActionPerformed
       java.awt.CardLayout layout = (java.awt.CardLayout) Parent.getLayout();
       layout.show(Parent, "ordensServico");
    }//GEN-LAST:event_btnOrdensActionPerformed

    private void btnCallCenterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCallCenterActionPerformed
        java.awt.CardLayout layout = (java.awt.CardLayout) Parent.getLayout();
       layout.show(Parent, "callCenter");
    }//GEN-LAST:event_btnCallCenterActionPerformed

    private void btnTodasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodasActionPerformed
         carregarTodasOrdens();
    }//GEN-LAST:event_btnTodasActionPerformed

    private void btnPendentesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPendentesActionPerformed
        carregarTabelaOrdens(ordensController.listarPorStatus(StatusOs.PENDENTE));
    }//GEN-LAST:event_btnPendentesActionPerformed

    private void btnEmAndamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmAndamentoActionPerformed
         carregarTabelaOrdens(ordensController.listarPorStatus(StatusOs.EM_ANDAMENTO));
    }//GEN-LAST:event_btnEmAndamentoActionPerformed

    private void btnConcluidasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConcluidasActionPerformed
        carregarTabelaOrdens(ordensController.listarPorStatus(StatusOs.CONCLUIDA));
    }//GEN-LAST:event_btnConcluidasActionPerformed

    private void btnFinalizadasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizadasActionPerformed
        carregarTabelaOrdens(ordensController.listarPorStatus(StatusOs.FINALIZADA));
    }//GEN-LAST:event_btnFinalizadasActionPerformed

    private void btnTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosActionPerformed
    if (sorterChamados != null) {
        sorterChamados.setRowFilter(null);
    }
    }//GEN-LAST:event_btnTodosActionPerformed

    private void btnAbertosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbertosActionPerformed
            if (sorterChamados != null) {
            sorterChamados.setRowFilter(
                javax.swing.RowFilter.regexFilter("ABERTO", 6)
            );
        }
    }//GEN-LAST:event_btnAbertosActionPerformed

    private void btnEmAndamento1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmAndamento1ActionPerformed
            if (sorterChamados != null) {
            sorterChamados.setRowFilter(
                javax.swing.RowFilter.regexFilter("EM_ANDAMENTO", 6)
            );
        }
    }//GEN-LAST:event_btnEmAndamento1ActionPerformed

    private void btnEditarChamadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarChamadoActionPerformed
        int linha = jTableChamados.getSelectedRow();
        if (linha == -1) return;

        int id = Integer.parseInt(jTableChamados.getValueAt(linha, 0).toString());

        Chamado c = chamadosController.listarChamados()
            .stream()
            .filter(ch -> ch.getId() == id)
            .findFirst()
            .orElse(null);

        if (c == null) return;

        javax.swing.JDialog dialog = new javax.swing.JDialog(this, "Editar Chamado", true);
        dialog.setSize(450, 550);
        dialog.setLocationRelativeTo(this);

        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new javax.swing.BoxLayout(panel, javax.swing.BoxLayout.Y_AXIS));
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15,15,15,15));

        javax.swing.JTextField titulo = new javax.swing.JTextField(c.getTitulo());
        javax.swing.JTextField descricao = new javax.swing.JTextField(c.getDescricao());
        javax.swing.JTextField solicitante = new javax.swing.JTextField(c.getSolicitante());
        javax.swing.JTextField categoria = new javax.swing.JTextField(c.getCategoria());
        javax.swing.JTextField atribuido = new javax.swing.JTextField(c.getAtribuidaPara());

        javax.swing.JComboBox<StatusChamado> status = new javax.swing.JComboBox<>(StatusChamado.values());
        status.setSelectedItem(c.getStatus());

        javax.swing.JComboBox<String> prioridade = new javax.swing.JComboBox<>(
            new String[]{"baixa","media","alta","critica"}
        );
        prioridade.setSelectedItem(c.getPrioridade());

        javax.swing.JButton salvar = new javax.swing.JButton("Salvar");

        java.util.function.BiConsumer<String, javax.swing.JComponent> add = (l, comp) -> {
            panel.add(new javax.swing.JLabel(l));
            panel.add(comp);
            panel.add(javax.swing.Box.createVerticalStrut(10));
        };

        add.accept("Título", titulo);
        add.accept("Descrição", descricao);
        add.accept("Solicitante", solicitante);
        add.accept("Categoria", categoria);
        add.accept("Atribuído para", atribuido);
        add.accept("Status", status);
        add.accept("Prioridade", prioridade);

        panel.add(salvar);
        dialog.add(panel);

        salvar.addActionListener(e -> {

            c.setTitulo(titulo.getText());
            c.setDescricao(descricao.getText());
            c.setSolicitante(solicitante.getText());
            c.setCategoria(categoria.getText());
            c.setAtribuidaPara(atribuido.getText());
            c.setStatus((StatusChamado) status.getSelectedItem());
            c.setPrioridade(prioridade.getSelectedItem().toString());

            chamadosController.atualizarChamado(c);
            carregarTabelaChamados();

            dialog.dispose();
        });

        dialog.setVisible(true);
    }//GEN-LAST:event_btnEditarChamadoActionPerformed

    private void btnExcluirChamadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirChamadoActionPerformed
    int linha = jTableChamados.getSelectedRow();

    if (linha == -1) return;

    int id = Integer.parseInt(jTableChamados.getValueAt(linha, 0).toString());

    int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Deseja excluir este chamado?",
        "Confirmar",
        javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (confirm == javax.swing.JOptionPane.YES_OPTION) {
        chamadosController.excluirChamado(id);
        carregarTabelaChamados();
    }
    }//GEN-LAST:event_btnExcluirChamadoActionPerformed

    private void btnResolvidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResolvidosActionPerformed
         if (sorterChamados != null) {
        sorterChamados.setRowFilter(
            javax.swing.RowFilter.regexFilter("RESOLVIDO", 6)
        );
    }
    }//GEN-LAST:event_btnResolvidosActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        TelaLogin login = new TelaLogin(
        usuarioController,
        ordensController,
        chamadosController
    );

    login.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnSairActionPerformed

    private void btnNovoFuncionarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoFuncionarioActionPerformed
    javax.swing.JDialog dialog = new javax.swing.JDialog(this, "Novo Funcionário", true);
    dialog.setSize(450, 550);
    dialog.setLocationRelativeTo(this);


    javax.swing.JPanel panel = new javax.swing.JPanel();
    panel.setLayout(new javax.swing.BoxLayout(panel, javax.swing.BoxLayout.Y_AXIS));
    panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));


    javax.swing.JTextField nome = new javax.swing.JTextField();
    javax.swing.JTextField email = new javax.swing.JTextField();
    javax.swing.JTextField telefone = new javax.swing.JTextField();
    javax.swing.JTextField cargo = new javax.swing.JTextField();
    javax.swing.JTextField departamento = new javax.swing.JTextField();

    javax.swing.JPasswordField senha = new javax.swing.JPasswordField();


    java.awt.Dimension tamanho = new java.awt.Dimension(200, 30);

    nome.setMaximumSize(tamanho);
    email.setMaximumSize(tamanho);
    senha.setMaximumSize(tamanho);
    telefone.setMaximumSize(tamanho);
    cargo.setMaximumSize(tamanho);
    departamento.setMaximumSize(tamanho);


    javax.swing.JComboBox<String> status = new javax.swing.JComboBox<>(
        new String[]{"Ativo", "Inativo"}
    );
    status.setMaximumSize(tamanho);

    javax.swing.JComboBox<TipoUsuario> tipo = new javax.swing.JComboBox<>(TipoUsuario.values());
    tipo.setMaximumSize(tamanho);


    javax.swing.JCheckBox mostrarSenha = new javax.swing.JCheckBox("Mostrar senha");

    mostrarSenha.addActionListener(e -> {
        if (mostrarSenha.isSelected()) {
            senha.setEchoChar((char) 0);
        } else {
            senha.setEchoChar('•');
        }
    });


    javax.swing.JButton salvar = new javax.swing.JButton("Salvar");


    java.util.function.BiConsumer<String, javax.swing.JComponent> addCampo = (label, comp) -> {
        panel.add(new javax.swing.JLabel(label));
        panel.add(comp);
        panel.add(javax.swing.Box.createVerticalStrut(10));
    };


    addCampo.accept("Nome", nome);
    addCampo.accept("Email", email);
    addCampo.accept("Senha", senha);
    panel.add(mostrarSenha);
    panel.add(javax.swing.Box.createVerticalStrut(10));

    addCampo.accept("Telefone", telefone);
    addCampo.accept("Cargo", cargo);
    addCampo.accept("Departamento", departamento);
    addCampo.accept("Status", status);
    addCampo.accept("Tipo de Usuário", tipo);


    salvar.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
    panel.add(salvar);

    dialog.add(panel);


    salvar.addActionListener(e -> {

        if (nome.getText().isEmpty() || email.getText().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(dialog, "Preencha nome e email!");
            return;
        }

        Usuario novo = new Usuario(
            nome.getText(),
            new String(senha.getPassword()),
            email.getText(),
            cargo.getText(),
            departamento.getText(),
            status.getSelectedItem().toString(),
            telefone.getText(),
            (TipoUsuario) tipo.getSelectedItem()
        );

        usuarioController.criarUsuario(novo);
        carregarTabelaFuncionarios();
        atualizarDashboard();

        dialog.dispose();
    });

    dialog.setVisible(true);
    }//GEN-LAST:event_btnNovoFuncionarioActionPerformed

    private void btnNovaOrdemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovaOrdemActionPerformed
       javax.swing.JDialog dialog = new javax.swing.JDialog(this, "Nova Ordem", true);
       dialog.setSize(450, 550);
       dialog.setLocationRelativeTo(this);

       javax.swing.JPanel panel = new javax.swing.JPanel();
       panel.setLayout(new javax.swing.BoxLayout(panel, javax.swing.BoxLayout.Y_AXIS));
       panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15,15,15,15));


       javax.swing.JTextField titulo = new javax.swing.JTextField();
       javax.swing.JTextField descricao = new javax.swing.JTextField();
       javax.swing.JTextField solicitante = new javax.swing.JTextField();
       javax.swing.JTextField categoria = new javax.swing.JTextField();
       javax.swing.JTextField local = new javax.swing.JTextField();

       javax.swing.JComboBox<StatusOs> status = new javax.swing.JComboBox<>(StatusOs.values());
       javax.swing.JComboBox<String> prioridade = new javax.swing.JComboBox<>(
           new String[]{"baixa","media","alta","critica"}
       );

       javax.swing.JButton salvar = new javax.swing.JButton("Salvar");

       java.util.function.BiConsumer<String, javax.swing.JComponent> addCampo = (label, comp) -> {
           panel.add(new javax.swing.JLabel(label));
           panel.add(comp);
           panel.add(javax.swing.Box.createVerticalStrut(10));
       };

       addCampo.accept("Título", titulo);
       addCampo.accept("Descrição", descricao);
       addCampo.accept("Solicitante", solicitante);
       addCampo.accept("Categoria", categoria);
       addCampo.accept("Local", local);
       addCampo.accept("Status", status);
       addCampo.accept("Prioridade", prioridade);

       panel.add(salvar);
       dialog.add(panel);

       salvar.addActionListener(e -> {

        OrdensServico os = new OrdensServico(
            titulo.getText(),
            descricao.getText(),
            StatusOs.valueOf(status.getSelectedItem().toString()),
            prioridade.getSelectedItem().toString(),
            solicitante.getText(),
            categoria.getText()
        );

           os.setLocal(local.getText());

           ordensController.criarOrdem(os);
           carregarTodasOrdens();
           atualizarDashboard();
           dialog.dispose();
       });

       dialog.setVisible(true);
    }//GEN-LAST:event_btnNovaOrdemActionPerformed

    private void btnNovoChamadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoChamadoActionPerformed
        javax.swing.JDialog dialog = new javax.swing.JDialog(this, "Novo Chamado", true);
        dialog.setSize(450, 550);
        dialog.setLocationRelativeTo(this);

        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new javax.swing.BoxLayout(panel, javax.swing.BoxLayout.Y_AXIS));
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15,15,15,15));

        javax.swing.JTextField titulo = new javax.swing.JTextField();
        javax.swing.JTextField descricao = new javax.swing.JTextField();
        javax.swing.JTextField solicitante = new javax.swing.JTextField();
        javax.swing.JTextField categoria = new javax.swing.JTextField();
        javax.swing.JTextField atribuido = new javax.swing.JTextField();

        javax.swing.JComboBox<StatusChamado> status = new javax.swing.JComboBox<>(StatusChamado.values());
        javax.swing.JComboBox<String> prioridade = new javax.swing.JComboBox<>(
            new String[]{"baixa","media","alta","critica"}
        );

        javax.swing.JButton salvar = new javax.swing.JButton("Salvar");

        java.util.function.BiConsumer<String, javax.swing.JComponent> add = (l, c) -> {
            panel.add(new javax.swing.JLabel(l));
            panel.add(c);
            panel.add(javax.swing.Box.createVerticalStrut(10));
        };

        add.accept("Título", titulo);
        add.accept("Descrição", descricao);
        add.accept("Solicitante", solicitante);
        add.accept("Categoria", categoria);
        add.accept("Atribuído para", atribuido);
        add.accept("Status", status);
        add.accept("Prioridade", prioridade);

        panel.add(salvar);
        dialog.add(panel);

        salvar.addActionListener(e -> {

            Chamado c = new Chamado(
                titulo.getText(),
                descricao.getText(),
                solicitante.getText(),
                categoria.getText(),
                prioridade.getSelectedItem().toString(),
                (StatusChamado) status.getSelectedItem()
            );

            c.setAtribuidaPara(atribuido.getText());

            chamadosController.criarChamado(c);
            carregarTabelaChamados();

            dialog.dispose();
        });

        dialog.setVisible(true);
    }//GEN-LAST:event_btnNovoChamadoActionPerformed


    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Parent;
    private javax.swing.JButton btnAbertos;
    private javax.swing.JButton btnCallCenter;
    private javax.swing.JButton btnConcluidas;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnEditarChamado;
    private javax.swing.JButton btnEditarFuncionario;
    private javax.swing.JButton btnEditarOrdem;
    private javax.swing.JButton btnEmAndamento;
    private javax.swing.JButton btnEmAndamento1;
    private javax.swing.JButton btnExcluirChamado;
    private javax.swing.JButton btnExcluirFuncionario;
    private javax.swing.JButton btnExcluirOrdem;
    private javax.swing.JButton btnFinalizadas;
    private javax.swing.JButton btnFuncionarios;
    private javax.swing.JButton btnNovaOrdem;
    private javax.swing.JButton btnNovoChamado;
    private javax.swing.JButton btnNovoFuncionario;
    private javax.swing.JButton btnOrdens;
    private javax.swing.JButton btnPendentes;
    private javax.swing.JButton btnResolvidos;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnTodas;
    private javax.swing.JButton btnTodos;
    private javax.swing.JPanel callCenter;
    private javax.swing.JPanel dashboard;
    private javax.swing.JTextField fieldBuscarFuncionario;
    private javax.swing.JTextField fieldBuscarOrdens;
    private javax.swing.JTextField fieldFiltrarChamado;
    private javax.swing.JPanel funcionarios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPaneChamados;
    private javax.swing.JScrollPane jScrollPaneOrdens;
    private javax.swing.JTable jTableChamados;
    private javax.swing.JTable jTableOrdens;
    private javax.swing.JLabel lblFuncionariosAtivos;
    private javax.swing.JLabel lblNomeUsuario;
    private javax.swing.JLabel lblNumeroAndamento;
    private javax.swing.JLabel lblNumeroConcluidas;
    private javax.swing.JLabel lblNumeroFuncionarios;
    private javax.swing.JLabel lblNumeroOS;
    private javax.swing.JLabel lblPendentes1;
    private javax.swing.JLabel lblPendentes2;
    private javax.swing.JLabel lblTipoUsuario;
    private javax.swing.JPanel ordensServico;
    private javax.swing.JPanel panelPendentes;
    private javax.swing.JTable tableFuncionarios;
    // End of variables declaration//GEN-END:variables
}
