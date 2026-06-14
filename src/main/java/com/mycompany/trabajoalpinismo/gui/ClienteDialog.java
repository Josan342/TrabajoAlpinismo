package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Cliente;
import com.mycompany.trabajoalpinismo.models.Enums.Genero;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import com.mycompany.trabajoalpinismo.services.PersonaService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class ClienteDialog extends JDialog {

    private final PersonaService personaService = PersonaService.getInstance();
    private final Runnable onGuardado;
    private final boolean modoEdicion;

    private final JTextField campoId;
    private final PersonaFormPanel formPersona;
    private final Cliente clienteEdicion;

    public ClienteDialog(java.awt.Frame parent, Cliente cliente, Runnable onGuardado) {
        super(parent, cliente == null ? "Nuevo cliente" : "Editar cliente", true);
        this.onGuardado = onGuardado;
        this.modoEdicion = cliente != null;
        this.clienteEdicion = cliente;

        setMinimumSize(new java.awt.Dimension(420, 360));
        setLocationRelativeTo(parent);

        campoId = new JTextField(20);
        campoId.setEditable(!modoEdicion);
        formPersona = new PersonaFormPanel();

        if (cliente != null) {
            campoId.setText(cliente.getId_cliente());
            formPersona.cargarDesde(cliente);
        }

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(new EmptyBorder(15, 15, 5, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formulario.add(new JLabel("ID cliente:"), gbc);
        gbc.gridx = 1;
        formulario.add(campoId, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        formulario.add(formPersona, gbc);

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

    private void guardar() {
        String id = campoId.getText().trim();
        if (id.isBlank()) {
            GuiUtil.mostrarError(this, "El ID es obligatorio.");
            return;
        }
        if (!formPersona.validar()) {
            GuiUtil.mostrarError(this, "Complete nombre, apellido y telefono.");
            return;
        }

        Cliente cliente;
        if (modoEdicion) {
            cliente = clienteEdicion;
        } else {
            cliente = new Cliente(id, "", "", Genero.MASCULINO, "", 18, Nivel.BASICO);
        }
        formPersona.aplicarA(cliente);
        if (!modoEdicion) {
            cliente.setId_cliente(id);
        }

        boolean ok = modoEdicion ? personaService.actualizar(cliente) : personaService.crear(cliente);
        if (ok) {
            GuiUtil.mostrarExito(this, modoEdicion ? "Cliente actualizado." : "Cliente creado correctamente.");
            onGuardado.run();
            dispose();
        } else {
            GuiUtil.mostrarError(this, modoEdicion
                    ? "No se pudo actualizar."
                    : "No se pudo crear. Verifique que el ID no exista.");
        }
    }
}
