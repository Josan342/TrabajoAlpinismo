package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Expedicion;
import com.mycompany.trabajoalpinismo.models.Guia;
import com.mycompany.trabajoalpinismo.models.Medico;
import com.mycompany.trabajoalpinismo.models.Ruta;
import com.mycompany.trabajoalpinismo.services.ExpedicionService;
import com.mycompany.trabajoalpinismo.services.RutaService;
import com.mycompany.trabajoalpinismo.services.TrabajadorService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.border.EmptyBorder;

public class ExpedicionDialog extends JDialog {

    private final ExpedicionService expedicionService = ExpedicionService.getInstance();
    private final RutaService rutaService = RutaService.getInstance();
    private final TrabajadorService trabajadorService = TrabajadorService.getInstance();
    private final Runnable onGuardado;

    private final JTextField campoId;
    private final JSpinner spinnerInicio;
    private final JSpinner spinnerFin;
    private final JComboBox<RutaItem> comboRuta;
    private final JComboBox<GuiaItem> comboGuia;
    private final JComboBox<MedicoItem> comboMedico;

    private final boolean modoEdicion;

    public ExpedicionDialog(java.awt.Frame parent, Expedicion expedicion, Runnable onGuardado) {
        super(parent, expedicion == null ? "Nueva expedicion" : "Editar expedicion", true);
        this.onGuardado = onGuardado;
        this.modoEdicion = expedicion != null;

        setMinimumSize(new java.awt.Dimension(450, 320));
        setLocationRelativeTo(parent);

        campoId = new JTextField(20);
        campoId.setEditable(!modoEdicion);

        spinnerInicio = crearSpinnerFecha(expedicion != null ? expedicion.getFecha_inicio() : new Date());
        spinnerFin = crearSpinnerFecha(expedicion != null ? expedicion.getFecha_fin() : new Date());

        comboRuta = new JComboBox<>();
        comboGuia = new JComboBox<>();
        comboMedico = new JComboBox<>();
        cargarCombos();

        if (expedicion != null) {
            campoId.setText(expedicion.getId_expedicion());
            seleccionarRuta(expedicion.getId_ruta());
            seleccionarGuia(expedicion.getId_guia());
            seleccionarMedico(expedicion.getId_medico());
        }

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(new EmptyBorder(15, 15, 5, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        int row = 0;
        agregarFila(formulario, gbc, row++, "ID:", campoId);
        agregarFila(formulario, gbc, row++, "Fecha inicio:", spinnerInicio);
        agregarFila(formulario, gbc, row++, "Fecha fin:", spinnerFin);
        agregarFila(formulario, gbc, row++, "Ruta:", comboRuta);
        agregarFila(formulario, gbc, row++, "Guia:", comboGuia);
        agregarFila(formulario, gbc, row, "Medico:", comboMedico);

        JButton guardar = new JButton("Guardar");
        guardar.addActionListener(e -> guardar());

        JButton cancelar = new JButton("Cancelar");
        cancelar.addActionListener(e -> dispose());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(guardar);
        botones.add(cancelar);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(formulario, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);
        pack();
    }

    private JSpinner crearSpinnerFecha(Date fecha) {
        SpinnerDateModel model = new SpinnerDateModel(fecha, null, null, java.util.Calendar.DAY_OF_MONTH);
        JSpinner spinner = new JSpinner(model);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spinner, "yyyy-MM-dd");
        spinner.setEditor(editor);
        return spinner;
    }

    private void agregarFila(JPanel panel, GridBagConstraints gbc, int row, String etiqueta, java.awt.Component campo) {
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel(etiqueta), gbc);
        gbc.gridx = 1;
        panel.add(campo, gbc);
    }

    private void cargarCombos() {
        for (Ruta ruta : rutaService.listar()) {
            comboRuta.addItem(new RutaItem(ruta.getId_ruta(), ruta.getName()));
        }
        for (Guia guia : trabajadorService.listarGuias()) {
            comboGuia.addItem(new GuiaItem(guia.getId_guia(), guia.getName(), guia.getLastname()));
        }
        for (Medico medico : trabajadorService.listarMedicos()) {
            comboMedico.addItem(new MedicoItem(medico.getId_medico(), medico.getName(), medico.getLastname()));
        }
    }

    private void seleccionarRuta(String id) {
        for (int i = 0; i < comboRuta.getItemCount(); i++) {
            if (comboRuta.getItemAt(i).id().equals(id)) {
                comboRuta.setSelectedIndex(i);
                return;
            }
        }
    }

    private void seleccionarGuia(String id) {
        for (int i = 0; i < comboGuia.getItemCount(); i++) {
            if (comboGuia.getItemAt(i).id().equals(id)) {
                comboGuia.setSelectedIndex(i);
                return;
            }
        }
    }

    private void seleccionarMedico(String id) {
        for (int i = 0; i < comboMedico.getItemCount(); i++) {
            if (comboMedico.getItemAt(i).id().equals(id)) {
                comboMedico.setSelectedIndex(i);
                return;
            }
        }
    }

    private void guardar() {
        String id = campoId.getText().trim();
        if (id.isBlank()) {
            GuiUtil.mostrarError(this, "El ID es obligatorio.");
            return;
        }
        RutaItem ruta = (RutaItem) comboRuta.getSelectedItem();
        GuiaItem guia = (GuiaItem) comboGuia.getSelectedItem();
        MedicoItem medico = (MedicoItem) comboMedico.getSelectedItem();
        if (ruta == null || guia == null || medico == null) {
            GuiUtil.mostrarError(this, "Seleccione ruta, guia y medico.");
            return;
        }

        Date inicio = (Date) spinnerInicio.getValue();
        Date fin = (Date) spinnerFin.getValue();
        Expedicion expedicion = new Expedicion(id, inicio, fin, ruta.id(), guia.id(), medico.id());

        boolean ok = modoEdicion ? expedicionService.actualizar(expedicion) : expedicionService.crear(expedicion);
        if (ok) {
            GuiUtil.mostrarExito(this, modoEdicion ? "Expedicion actualizada." : "Expedicion creada correctamente.");
            onGuardado.run();
            dispose();
        } else {
            GuiUtil.mostrarError(this, modoEdicion
                    ? "No se pudo actualizar."
                    : "No se pudo crear. Verifique los datos.");
        }
    }

    private record RutaItem(String id, String nombre) {
        @Override
        public String toString() {
            return id + " - " + nombre;
        }
    }

    private record GuiaItem(String id, String nombre, String apellido) {
        @Override
        public String toString() {
            return id + " - " + nombre + " " + apellido;
        }
    }

    private record MedicoItem(String id, String nombre, String apellido) {
        @Override
        public String toString() {
            return id + " - Dr. " + nombre + " " + apellido;
        }
    }
}
