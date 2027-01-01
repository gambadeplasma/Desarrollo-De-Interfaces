package mansionzombiegrafica.ventanas;

import java.awt.Frame;
import mansionzombiegrafica.clases.Dificultad;
import mansionzombiegrafica.clases.Habitacion;
import mansionzombiegrafica.clases.HistoricoPartidas;
import mansionzombiegrafica.clases.PartidaGuardada;
import mansionzombiegrafica.clases.Superviviente;

public class Partida extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Partida.class.getName());

    private final Habitacion habitacion;

    public Partida(java.awt.Frame parent, boolean modal) {
        this(parent, modal, new Habitacion(Dificultad.FACIL));
    }

    public Partida(java.awt.Frame parent, boolean modal, Habitacion habitacion) {
        super(parent, modal);
        this.habitacion = habitacion;
        initComponents();
        ponerLabelsBlancos(this);
        FondoImagen.aplicar(panelFondoPartida, "/mansionzombiegrafica/imagenes/habitacion.png",
                java.awt.BorderLayout.CENTER);
        botonGuardar.addActionListener(this::botonGuardarActionPerformed);
        botonBuscar.addActionListener(this::botonBuscarActionPerformed);
        botonAvanzar.addActionListener(this::botonAvanzarActionPerformed);
        actualizarDatos();
    }

    public void actualizarDatos() {
        Superviviente superviviente = habitacion.getSuperviviente();
        labelNumHabitacion.setText("Habitación (MAX " + habitacion.getMaxHabitaciones() + "):");
        textFieldNumHabitacion.setText(String.valueOf(habitacion.getNumHabitacion()));
        textFieldNumZombies.setText(String.valueOf(habitacion.getNumZombies()));
        textFieldIntentos.setText(String.valueOf(habitacion.getIntentosBusqueda()));
        textFieldPtsVida.setText(String.valueOf(Math.max(superviviente.getPtsVida(), 0)));
        textFieldCantProtecciones.setText(String.valueOf(superviviente.getProtecciones()));
        textFieldCantArmas.setText(String.valueOf(superviviente.getArmas()));
        textFieldTieneBotiquin.setText(superviviente.tieneBotiquin() ? "Sí" : "No");
        boolean salaDespejada = habitacion.getNumZombies() == 0;
        botonLuchar.setEnabled(!salaDespejada);
        botonCurar.setEnabled(superviviente.tieneBotiquin());
        botonBuscar.setEnabled(salaDespejada && habitacion.getIntentosBusqueda() > 0);
        botonAvanzar.setEnabled(salaDespejada);
        botonAvanzar.setText(salaDespejada && habitacion.getNumHabitacion() == habitacion.getMaxHabitaciones()
                ? "Escapar" : "Avanzar");
        botonGuardar.setEnabled(habitacion.estaEnCurso());
    }

    private static void ponerLabelsBlancos(java.awt.Container contenedor) {
        for (java.awt.Component componente : contenedor.getComponents()) {
            if (componente instanceof javax.swing.JLabel label) {
                label.setForeground(java.awt.Color.WHITE);
            } else if (componente instanceof java.awt.Container hijo) {
                ponerLabelsBlancos(hijo);
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        panelFondoPartida = new javax.swing.JPanel();
        panelInferior = new javax.swing.JPanel();
        botonGuardar = new javax.swing.JButton();
        panelDcha = new javax.swing.JPanel();
        labelNumHabitacion = new javax.swing.JLabel();
        labelNumZombies = new javax.swing.JLabel();
        textFieldNumHabitacion = new javax.swing.JTextField();
        textFieldNumZombies = new javax.swing.JTextField();
        botonLuchar = new javax.swing.JButton();
        botonCurar = new javax.swing.JButton();
        botonBuscar = new javax.swing.JButton();
        botonAvanzar = new javax.swing.JButton();
        rellenoDcha = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0));
        panelIzq = new javax.swing.JPanel();
        labelPtsVida = new javax.swing.JLabel();
        labelCantProtecciones = new javax.swing.JLabel();
        labelCantArmas = new javax.swing.JLabel();
        labelTieneBotiquin = new javax.swing.JLabel();
        labelIntentos = new javax.swing.JLabel();
        textFieldPtsVida = new javax.swing.JTextField();
        textFieldCantProtecciones = new javax.swing.JTextField();
        textFieldCantArmas = new javax.swing.JTextField();
        textFieldTieneBotiquin = new javax.swing.JTextField();
        textFieldIntentos = new javax.swing.JTextField();
        rellenoIzq = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0));

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(800, 500));
        setMinimumSize(new java.awt.Dimension(800, 500));
        setPreferredSize(new java.awt.Dimension(800, 500));
        setResizable(false);

        panelFondoPartida.setLayout(new java.awt.BorderLayout());

        panelInferior.setMaximumSize(new java.awt.Dimension(800, 50));
        panelInferior.setMinimumSize(new java.awt.Dimension(800, 50));
        panelInferior.setPreferredSize(new java.awt.Dimension(800, 75));
        panelInferior.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 25, 5));

        botonGuardar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        botonGuardar.setText("GUARDAR");
        botonGuardar.setAlignmentX(0.5F);
        botonGuardar.setMaximumSize(new java.awt.Dimension(120, 50));
        botonGuardar.setMinimumSize(new java.awt.Dimension(120, 50));
        botonGuardar.setPreferredSize(new java.awt.Dimension(120, 50));
        panelInferior.add(botonGuardar);

        panelFondoPartida.add(panelInferior, java.awt.BorderLayout.PAGE_END);

        panelDcha.setLayout(new java.awt.GridBagLayout());

        labelNumHabitacion.setBackground(new java.awt.Color(204, 204, 204));
        labelNumHabitacion.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        labelNumHabitacion.setText("Habitación (MAX 5):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(30, 10, 10, 10);
        panelDcha.add(labelNumHabitacion, gridBagConstraints);

        labelNumZombies.setBackground(new java.awt.Color(204, 204, 204));
        labelNumZombies.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        labelNumZombies.setText("Zombies:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 10, 10, 10);
        panelDcha.add(labelNumZombies, gridBagConstraints);

        textFieldNumHabitacion.setEditable(false);
        textFieldNumHabitacion.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        textFieldNumHabitacion.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        textFieldNumHabitacion.setText("1");
        textFieldNumHabitacion.setToolTipText("");
        textFieldNumHabitacion.setFocusable(false);
        textFieldNumHabitacion.setMaximumSize(new java.awt.Dimension(65, 35));
        textFieldNumHabitacion.setMinimumSize(new java.awt.Dimension(65, 35));
        textFieldNumHabitacion.setPreferredSize(new java.awt.Dimension(65, 35));
        textFieldNumHabitacion.setRequestFocusEnabled(false);
        textFieldNumHabitacion.setVerifyInputWhenFocusTarget(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(30, 10, 10, 30);
        panelDcha.add(textFieldNumHabitacion, gridBagConstraints);

        textFieldNumZombies.setEditable(false);
        textFieldNumZombies.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        textFieldNumZombies.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        textFieldNumZombies.setText("1");
        textFieldNumZombies.setFocusable(false);
        textFieldNumZombies.setMaximumSize(new java.awt.Dimension(65, 35));
        textFieldNumZombies.setMinimumSize(new java.awt.Dimension(65, 35));
        textFieldNumZombies.setPreferredSize(new java.awt.Dimension(65, 35));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(10, 10, 10, 30);
        panelDcha.add(textFieldNumZombies, gridBagConstraints);

        botonLuchar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        botonLuchar.setText("Luchar");
        botonLuchar.setFocusable(false);
        botonLuchar.setMaximumSize(new java.awt.Dimension(100, 30));
        botonLuchar.setMinimumSize(new java.awt.Dimension(100, 30));
        botonLuchar.setPreferredSize(new java.awt.Dimension(100, 30));
        botonLuchar.addActionListener(this::botonLucharActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(12, 10, 12, 30);
        panelDcha.add(botonLuchar, gridBagConstraints);

        botonCurar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        botonCurar.setText("Curarse");
        botonCurar.setEnabled(false);
        botonCurar.setFocusable(false);
        botonCurar.setMaximumSize(new java.awt.Dimension(100, 30));
        botonCurar.setMinimumSize(new java.awt.Dimension(100, 30));
        botonCurar.setPreferredSize(new java.awt.Dimension(100, 30));
        botonCurar.addActionListener(this::botonCurarActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(2, 10, 12, 30);
        panelDcha.add(botonCurar, gridBagConstraints);

        botonBuscar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        botonBuscar.setText("Buscar");
        botonBuscar.setEnabled(false);
        botonBuscar.setFocusable(false);
        botonBuscar.setMaximumSize(new java.awt.Dimension(100, 30));
        botonBuscar.setMinimumSize(new java.awt.Dimension(100, 30));
        botonBuscar.setPreferredSize(new java.awt.Dimension(100, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(2, 10, 12, 30);
        panelDcha.add(botonBuscar, gridBagConstraints);

        botonAvanzar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        botonAvanzar.setText("Avanzar");
        botonAvanzar.setEnabled(false);
        botonAvanzar.setFocusable(false);
        botonAvanzar.setMaximumSize(new java.awt.Dimension(100, 30));
        botonAvanzar.setMinimumSize(new java.awt.Dimension(100, 30));
        botonAvanzar.setPreferredSize(new java.awt.Dimension(100, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(2, 10, 10, 30);
        panelDcha.add(botonAvanzar, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weighty = 1.0;
        panelDcha.add(rellenoDcha, gridBagConstraints);

        panelFondoPartida.add(panelDcha, java.awt.BorderLayout.LINE_END);

        panelIzq.setLayout(new java.awt.GridBagLayout());

        labelPtsVida.setBackground(new java.awt.Color(204, 204, 204));
        labelPtsVida.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        labelPtsVida.setText("Puntos de vida:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(30, 30, 10, 10);
        panelIzq.add(labelPtsVida, gridBagConstraints);

        labelCantProtecciones.setBackground(new java.awt.Color(204, 204, 204));
        labelCantProtecciones.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        labelCantProtecciones.setText("Cantidad protecciones:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(15, 30, 10, 10);
        panelIzq.add(labelCantProtecciones, gridBagConstraints);

        labelCantArmas.setBackground(new java.awt.Color(204, 204, 204));
        labelCantArmas.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        labelCantArmas.setText("Cantidad armas:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(15, 30, 10, 10);
        panelIzq.add(labelCantArmas, gridBagConstraints);

        labelTieneBotiquin.setBackground(new java.awt.Color(204, 204, 204));
        labelTieneBotiquin.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        labelTieneBotiquin.setText("¿Botiquín?");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(15, 30, 10, 10);
        panelIzq.add(labelTieneBotiquin, gridBagConstraints);

        labelIntentos.setBackground(new java.awt.Color(204, 204, 204));
        labelIntentos.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        labelIntentos.setText("Intentos:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(15, 30, 10, 10);
        panelIzq.add(labelIntentos, gridBagConstraints);

        textFieldPtsVida.setEditable(false);
        textFieldPtsVida.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        textFieldPtsVida.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        textFieldPtsVida.setText("20");
        textFieldPtsVida.setToolTipText("");
        textFieldPtsVida.setFocusable(false);
        textFieldPtsVida.setMaximumSize(new java.awt.Dimension(65, 35));
        textFieldPtsVida.setMinimumSize(new java.awt.Dimension(65, 35));
        textFieldPtsVida.setPreferredSize(new java.awt.Dimension(65, 35));
        textFieldPtsVida.setRequestFocusEnabled(false);
        textFieldPtsVida.setVerifyInputWhenFocusTarget(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(30, 10, 10, 10);
        panelIzq.add(textFieldPtsVida, gridBagConstraints);

        textFieldCantProtecciones.setEditable(false);
        textFieldCantProtecciones.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        textFieldCantProtecciones.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        textFieldCantProtecciones.setText("0");
        textFieldCantProtecciones.setFocusable(false);
        textFieldCantProtecciones.setMaximumSize(new java.awt.Dimension(65, 35));
        textFieldCantProtecciones.setMinimumSize(new java.awt.Dimension(65, 35));
        textFieldCantProtecciones.setPreferredSize(new java.awt.Dimension(65, 35));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(15, 10, 10, 10);
        panelIzq.add(textFieldCantProtecciones, gridBagConstraints);

        textFieldCantArmas.setEditable(false);
        textFieldCantArmas.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        textFieldCantArmas.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        textFieldCantArmas.setText("0");
        textFieldCantArmas.setFocusable(false);
        textFieldCantArmas.setMaximumSize(new java.awt.Dimension(65, 35));
        textFieldCantArmas.setMinimumSize(new java.awt.Dimension(65, 35));
        textFieldCantArmas.setPreferredSize(new java.awt.Dimension(65, 35));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(15, 10, 10, 10);
        panelIzq.add(textFieldCantArmas, gridBagConstraints);

        textFieldTieneBotiquin.setEditable(false);
        textFieldTieneBotiquin.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        textFieldTieneBotiquin.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        textFieldTieneBotiquin.setText("No");
        textFieldTieneBotiquin.setFocusable(false);
        textFieldTieneBotiquin.setMaximumSize(new java.awt.Dimension(65, 35));
        textFieldTieneBotiquin.setMinimumSize(new java.awt.Dimension(65, 35));
        textFieldTieneBotiquin.setPreferredSize(new java.awt.Dimension(65, 35));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.insets = new java.awt.Insets(15, 10, 10, 10);
        panelIzq.add(textFieldTieneBotiquin, gridBagConstraints);

        textFieldIntentos.setEditable(false);
        textFieldIntentos.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        textFieldIntentos.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        textFieldIntentos.setText("3");
        textFieldIntentos.setFocusable(false);
        textFieldIntentos.setMaximumSize(new java.awt.Dimension(65, 35));
        textFieldIntentos.setMinimumSize(new java.awt.Dimension(65, 35));
        textFieldIntentos.setPreferredSize(new java.awt.Dimension(65, 35));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(15, 10, 10, 10);
        panelIzq.add(textFieldIntentos, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weighty = 1.0;
        panelIzq.add(rellenoIzq, gridBagConstraints);

        panelFondoPartida.add(panelIzq, java.awt.BorderLayout.LINE_START);

        getContentPane().add(panelFondoPartida, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonCurarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCurarActionPerformed
        habitacion.curarse();
        actualizarDatos();
    }//GEN-LAST:event_botonCurarActionPerformed

    private void botonLucharActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonLucharActionPerformed
        new Combate(this, true, habitacion).setVisible(true);
    }//GEN-LAST:event_botonLucharActionPerformed

    private void botonBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        switch (habitacion.buscar()) {
            case RUIDO_NADA ->
                javax.swing.JOptionPane.showMessageDialog(rootPane,
                        "¡Has hecho ruido!\nNo ha pasado nada...", "Resultado Ruido", 3);
            case RUIDO_UN_ZOMBIE ->
                javax.swing.JOptionPane.showMessageDialog(rootPane,
                        "¡Has hecho ruido!\nHas llamado a 1 zombie", "Resultado Ruido", 2);
            case RUIDO_DOS_ZOMBIES ->
                javax.swing.JOptionPane.showMessageDialog(rootPane,
                        "¡Has hecho ruido!\nHas llamado a 2 zombies", "Resultado Ruido", 0);
            case BOTIQUIN ->
                javax.swing.JOptionPane.showMessageDialog(rootPane,
                        "¡Has encontrado un botiquín!", "Resultado Búsqueda", 1);
            case BOTIQUIN_DUPLICADO ->
                javax.swing.JOptionPane.showMessageDialog(rootPane,
                        "Has encontrado un botiquín pero tus débiles manos solo pueden llevar uno a la vez...",
                        "Resultado Búsqueda", 2);
            case PROTECCION ->
                javax.swing.JOptionPane.showMessageDialog(rootPane,
                        "¡Has encontrado una protección!", "Resultado Búsqueda", 1);
            case ARMA ->
                javax.swing.JOptionPane.showMessageDialog(rootPane,
                        "¡Has encontrado un nuevo arma!", "Resultado Búsqueda", 1);
            case SIN_INTENTOS -> {
            }
        }
        actualizarDatos();
    }

    private void botonGuardarActionPerformed(java.awt.event.ActionEvent evt) {
        if (PartidaGuardada.existeArchivo() && !habitacion.isCargada()) {
            int respuesta = javax.swing.JOptionPane.showConfirmDialog(rootPane,
                    "Guardar esta partida sobrescribirá la partida guardada anterior. ¿Deseas continuar?",
                    "Sobrescribir partida guardada",
                    javax.swing.JOptionPane.YES_NO_OPTION,
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            if (respuesta != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
        }
        try {
            PartidaGuardada.guardar(habitacion);
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Partida guardada.",
                    "Partida Guardada", 1);
        } catch (java.io.IOException ex) {
            logger.log(java.util.logging.Level.SEVERE, "No se pudo guardar la partida", ex);
            javax.swing.JOptionPane.showMessageDialog(rootPane,
                    "No se ha podido guardar la partida.", "Error Guardado", 0);
        }
    }

    private void botonAvanzarActionPerformed(java.awt.event.ActionEvent evt) {
        if (habitacion.getNumHabitacion() == habitacion.getMaxHabitaciones()) {
            finalizarPartida(true, null);
        } else {
            habitacion.avanzarHabitacion();
            actualizarDatos();
        }
    }

    public void finalizarPartida(boolean victoria) {
        finalizarPartida(victoria, null);
    }

    public void finalizarPartida(boolean victoria, Combate combate) {
        java.awt.Component parent = combate != null ? combate : rootPane;
        if (habitacion.isCargada()) {
            try {
                PartidaGuardada.eliminar();
            } catch (java.io.IOException ex) {
                logger.log(java.util.logging.Level.SEVERE, "No se pudo borrar el archivo de guardado", ex);
                javax.swing.JOptionPane.showMessageDialog(parent,
                        "No se ha podido borrar el archivo de guardado.", "Error al Borrar", 0);
            }
        }
        try {
            HistoricoPartidas.registrar(victoria, habitacion);
        } catch (java.io.IOException ex) {
            logger.log(java.util.logging.Level.SEVERE, "No se pudo guardar el resultado en el histórico", ex);
            javax.swing.JOptionPane.showMessageDialog(parent,
                    "No se ha podido guardar el resultado en el histórico.", "Error Histórico", 0);
        }
        javax.swing.JOptionPane.showMessageDialog(parent,
                victoria ? "¡Enhorabuena! Has escapado de la mansión."
                        : "¡Has muerto! Prueba suerte la próxima vez...",
                victoria ? "Victoria" : "Derrota",
                victoria ? javax.swing.JOptionPane.INFORMATION_MESSAGE
                        : javax.swing.JOptionPane.WARNING_MESSAGE);
        if (combate != null) {
            combate.dispose();
        }
        dispose();
        java.awt.Window owner = getOwner();
        java.awt.Frame menu = owner instanceof java.awt.Frame frame ? frame : null;
        if (menu == null || !menu.isDisplayable()) {
            new VentanaPrincipal().setVisible(true);
        } else {
            menu.setVisible(true);
            menu.toFront();
        }
    }

    public static void main(String args[]) {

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

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                Partida dialog = new Partida(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAvanzar;
    private javax.swing.JButton botonBuscar;
    private javax.swing.JButton botonCurar;
    private javax.swing.JButton botonGuardar;
    private javax.swing.JButton botonLuchar;
    private javax.swing.JLabel labelCantArmas;
    private javax.swing.JLabel labelCantProtecciones;
    private javax.swing.JLabel labelIntentos;
    private javax.swing.JLabel labelNumHabitacion;
    private javax.swing.JLabel labelNumZombies;
    private javax.swing.JLabel labelPtsVida;
    private javax.swing.JLabel labelTieneBotiquin;
    private javax.swing.JPanel panelDcha;
    private javax.swing.JPanel panelFondoPartida;
    private javax.swing.JPanel panelInferior;
    private javax.swing.JPanel panelIzq;
    private javax.swing.Box.Filler rellenoDcha;
    private javax.swing.Box.Filler rellenoIzq;
    private javax.swing.JTextField textFieldCantArmas;
    private javax.swing.JTextField textFieldCantProtecciones;
    private javax.swing.JTextField textFieldIntentos;
    private javax.swing.JTextField textFieldNumHabitacion;
    private javax.swing.JTextField textFieldNumZombies;
    private javax.swing.JTextField textFieldPtsVida;
    private javax.swing.JTextField textFieldTieneBotiquin;
    // End of variables declaration//GEN-END:variables
}
