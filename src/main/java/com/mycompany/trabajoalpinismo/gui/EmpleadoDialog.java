package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Enums.Especialidad;
import com.mycompany.trabajoalpinismo.models.Enums.EspecialidadMedica;
import com.mycompany.trabajoalpinismo.models.Enums.Genero;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import com.mycompany.trabajoalpinismo.models.Guia;
import com.mycompany.trabajoalpinismo.models.Medico;
import com.mycompany.trabajoalpinismo.models.Trabajador;
import com.mycompany.trabajoalpinismo.services.PersonaService;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Date;
import java.util.Optional;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

public class EmpleadoDialog extends JDialog {

    public enum TipoEmpleado { GUIA, MEDICO }

    private final PersonaService personaService = PersonaService.getInstance();
    private final Runnable onGuardado;
    private final boolean modoEdicion;
    private final Trabajador empleadoEdicion;
    private final TipoEmpleado tipoEdicion;

    private final JTextField campoIdTrabajador;
    private final JTextField campoNumSS;
    private final JSpinner spinnerContrato;
    private final JComboBox<Especialidad> comboEspecialidad;
    private final PersonaFormPanel formPersona;

    private final JRadioButton radioGuia;
    private final JRadioButton radioMedico;
    private final JPanel panelCamposEspecificos;
    private final CardLayout cardLayout;

    private final JTextField campoIdGuia;
    private final JTextField campoTitulacion;
    private final JCheckBox checkFormador;

    private final JTextField campoIdMedico;
    private final JTextField campoColegiado;
    private final JComboBox<EspecialidadMedica> comboEspecialidadMedica;

    public EmpleadoDialog(java.awt.Frame parent, Trabajador empleado, Runnable onGuardado) {
        this(parent, empleado, onGuardado, empleado instanceof Medico ? TipoEmpleado.MEDICO : TipoEmpleado.GUIA);
    }

    public EmpleadoDialog(java.awt.Frame parent, Trabajador empleado, Runnable onGuardado, TipoEmpleado tipoInicial) {
        super(parent, empleado == null ? "Nuevo empleado" : "Editar empleado", true);
        this.onGuardado = onGuardado;
        this.modoEdicion = empleado != null;
        this.empleadoEdicion = empleado;
        this.tipoEdicion = empleado instanceof Guia ? TipoEmpleado.GUIA
                : empleado instanceof Medico ? TipoEmpleado.MEDICO : TipoEmpleado.GUIA;

        setMinimumSize(new java.awt.Dimension(480, 520));
        setLocationRelativeTo(parent);

        campoIdTrabajador = new JTextField(20);
        campoIdTrabajador.setEditable(!modoEdicion);
        campoNumSS = new JTextField(20);
        spinnerContrato = crearSpinnerFecha(new Date());
        comboEspecialidad = new JComboBox<>(Especialidad.values());
        formPersona = new PersonaFormPanel();

        radioGuia = new JRadioButton("Guia", true);
        radioMedico = new JRadioButton("Medico");
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(radioGuia);
        grupo.add(radioMedico);
        radioGuia.setEnabled(!modoEdicion);
        radioMedico.setEnabled(!modoEdicion);

        campoIdGuia = new JTextField(20);
        campoTitulacion = new JTextField(20);
        checkFormador = new JCheckBox("Formador");

        campoIdMedico = new JTextField(20);
        campoColegiado = new JTextField(20);
        comboEspecialidadMedica = new JComboBox<>(EspecialidadMedica.values());

        cardLayout = new CardLayout();
        panelCamposEspecificos = new JPanel(cardLayout);
        panelCamposEspecificos.add(crearPanelGuia(), TipoEmpleado.GUIA.name());
        panelCamposEspecificos.add(crearPanelMedico(), TipoEmpleado.MEDICO.name());

        radioGuia.addActionListener(e -> cardLayout.show(panelCamposEspecificos, TipoEmpleado.GUIA.name()));
        radioMedico.addActionListener(e -> cardLayout.show(panelCamposEspecificos, TipoEmpleado.MEDICO.name()));

        if (empleado != null) {
            cargarEmpleado(empleado);
        } else if (tipoInicial == TipoEmpleado.MEDICO) {
            radioMedico.setSelected(true);
            cardLayout.show(panelCamposEspecificos, TipoEmpleado.MEDICO.name());
        }

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(new EmptyBorder(15, 15, 5, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        int row = 0;
        if (!modoEdicion) {
            JPanel panelTipo = new JPanel(new FlowLayout(FlowLayout.LEFT));
            panelTipo.add(radioGuia);
            panelTipo.add(radioMedico);
            gbc.gridx = 0;
            gbc.gridy = row;
            gbc.gridwidth = 2;
            formulario.add(panelTipo, gbc);
            row++;
        }

        gbc.gridwidth = 1;
        agregarFila(formulario, gbc, row++, "ID trabajador:", campoIdTrabajador);
        agregarFila(formulario, gbc, row++, "N. Seg. Social:", campoNumSS);
        agregarFila(formulario, gbc, row++, "Inicio contrato:", spinnerContrato);
        agregarFila(formulario, gbc, row++, "Especialidad:", comboEspecialidad);

        gbc.gridx = 0;
        gbc.gridy = row++;
        gbc.gridwidth = 2;
        formulario.add(formPersona, gbc);

        gbc.gridy = row;
        gbc.gridwidth = 2;
        panelCamposEspecificos.setBorder(new TitledBorder("Datos especificos"));
        formulario.add(panelCamposEspecificos, gbc);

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

    private JPanel crearPanelGuia() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        agregarFila(panel, gbc, 0, "ID guia:", campoIdGuia);
        agregarFila(panel, gbc, 1, "Titulacion:", campoTitulacion);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(checkFormador, gbc);
        return panel;
    }

    private JPanel crearPanelMedico() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        agregarFila(panel, gbc, 0, "ID medico:", campoIdMedico);
        agregarFila(panel, gbc, 1, "N. colegiado:", campoColegiado);
        agregarFila(panel, gbc, 2, "Esp. medica:", comboEspecialidadMedica);
        return panel;
    }

    private void cargarEmpleado(Trabajador empleado) {
        campoIdTrabajador.setText(empleado.getId_trabajador());
        campoNumSS.setText(empleado.getNum_seguridad_social());
        if (empleado.getStart_contract() != null) {
            spinnerContrato.setValue(empleado.getStart_contract());
        }
        comboEspecialidad.setSelectedItem(empleado.getSpecility());
        formPersona.cargarDesde(empleado);

        if (empleado instanceof Guia guia) {
            radioGuia.setSelected(true);
            cardLayout.show(panelCamposEspecificos, TipoEmpleado.GUIA.name());
            campoIdGuia.setText(guia.getId_guia());
            campoIdGuia.setEditable(false);
            campoTitulacion.setText(guia.getTitulacion());
            checkFormador.setSelected(guia.isTeacher());
        } else if (empleado instanceof Medico medico) {
            radioMedico.setSelected(true);
            cardLayout.show(panelCamposEspecificos, TipoEmpleado.MEDICO.name());
            campoIdMedico.setText(medico.getId_medico());
            campoIdMedico.setEditable(false);
            campoColegiado.setText(medico.getMedical_license_number());
            comboEspecialidadMedica.setSelectedItem(medico.getMedical_speciality());
        }
    }

    private void guardar() {
        String idTrabajador = campoIdTrabajador.getText().trim();
        if (idTrabajador.isBlank()) {
            GuiUtil.mostrarError(this, "El ID de trabajador es obligatorio.");
            return;
        }
        if (!formPersona.validar()) {
            GuiUtil.mostrarError(this, "Complete nombre, apellido y telefono.");
            return;
        }

        TipoEmpleado tipo = modoEdicion ? tipoEdicion
                : (radioGuia.isSelected() ? TipoEmpleado.GUIA : TipoEmpleado.MEDICO);

        Date inicioContrato = (Date) spinnerContrato.getValue();
        Especialidad especialidad = (Especialidad) comboEspecialidad.getSelectedItem();
        String numSS = campoNumSS.getText().trim();

        Trabajador trabajador;
        if (tipo == TipoEmpleado.GUIA) {
            String idGuia = campoIdGuia.getText().trim();
            if (idGuia.isBlank()) {
                GuiUtil.mostrarError(this, "El ID de guia es obligatorio.");
                return;
            }
            Guia guia = modoEdicion && empleadoEdicion instanceof Guia g
                    ? g
                    : new Guia(idTrabajador, idGuia, campoTitulacion.getText().trim(), numSS,
                            inicioContrato, Optional.empty(), especialidad,
                            "", "", Genero.MASCULINO, "", 18, Nivel.BASICO);
            formPersona.aplicarA(guia);
            guia.setId_trabajador(idTrabajador);
            guia.setNum_seguridad_social(numSS);
            guia.setStart_contract(inicioContrato);
            guia.setSpecility(especialidad);
            guia.setTitulacion(campoTitulacion.getText().trim());
            guia.setTeacher(checkFormador.isSelected());
            if (!modoEdicion) {
                guia.setId_guia(idGuia);
            }
            trabajador = guia;
        } else {
            String idMedico = campoIdMedico.getText().trim();
            if (idMedico.isBlank()) {
                GuiUtil.mostrarError(this, "El ID de medico es obligatorio.");
                return;
            }
            Medico medico = modoEdicion && empleadoEdicion instanceof Medico m
                    ? m
                    : new Medico(idTrabajador, idMedico, campoColegiado.getText().trim(),
                            (EspecialidadMedica) comboEspecialidadMedica.getSelectedItem(),
                            numSS, inicioContrato, Optional.empty(), especialidad,
                            "", "", Genero.MASCULINO, "", 18, Nivel.BASICO);
            formPersona.aplicarA(medico);
            medico.setId_trabajador(idTrabajador);
            medico.setNum_seguridad_social(numSS);
            medico.setStart_contract(inicioContrato);
            medico.setSpecility(especialidad);
            medico.setMedical_license_number(campoColegiado.getText().trim());
            medico.setMedical_speciality((EspecialidadMedica) comboEspecialidadMedica.getSelectedItem());
            if (!modoEdicion) {
                medico.setId_medico(idMedico);
            }
            trabajador = medico;
        }

        boolean ok = modoEdicion ? personaService.actualizar(trabajador) : personaService.crear(trabajador);
        if (ok) {
            GuiUtil.mostrarExito(this, modoEdicion ? "Empleado actualizado." : "Empleado creado correctamente.");
            onGuardado.run();
            dispose();
        } else {
            GuiUtil.mostrarError(this, modoEdicion
                    ? "No se pudo actualizar."
                    : "No se pudo crear. Verifique que los IDs no existan.");
        }
    }

    private JSpinner crearSpinnerFecha(Date fecha) {
        SpinnerDateModel model = new SpinnerDateModel(fecha, null, null, java.util.Calendar.DAY_OF_MONTH);
        JSpinner spinner = new JSpinner(model);
        spinner.setEditor(new JSpinner.DateEditor(spinner, "yyyy-MM-dd"));
        return spinner;
    }

    private void agregarFila(JPanel panel, GridBagConstraints gbc, int row, String etiqueta, java.awt.Component campo) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        panel.add(new JLabel(etiqueta), gbc);
        gbc.gridx = 1;
        panel.add(campo, gbc);
    }
}
