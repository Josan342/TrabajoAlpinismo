package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Enums.Genero;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import com.mycompany.trabajoalpinismo.models.Persona;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

public class PersonaFormPanel extends JPanel {

    private final JTextField campoNombre;
    private final JTextField campoApellido;
    private final JComboBox<Genero> comboGenero;
    private final JTextField campoTelefono;
    private final JSpinner spinnerEdad;
    private final JComboBox<Nivel> comboNivel;

    public PersonaFormPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        campoNombre = new JTextField(20);
        campoApellido = new JTextField(20);
        comboGenero = new JComboBox<>(Genero.values());
        campoTelefono = new JTextField(20);
        spinnerEdad = new JSpinner(new SpinnerNumberModel(25, 1, 120, 1));
        comboNivel = new JComboBox<>(Nivel.values());

        int row = 0;
        agregarFila(gbc, row++, "Nombre:", campoNombre);
        agregarFila(gbc, row++, "Apellido:", campoApellido);
        agregarFila(gbc, row++, "Genero:", comboGenero);
        agregarFila(gbc, row++, "Telefono:", campoTelefono);
        agregarFila(gbc, row++, "Edad:", spinnerEdad);
        agregarFila(gbc, row, "Nivel:", comboNivel);
    }

    private void agregarFila(GridBagConstraints gbc, int row, String etiqueta, java.awt.Component campo) {
        gbc.gridx = 0;
        gbc.gridy = row;
        add(new JLabel(etiqueta), gbc);
        gbc.gridx = 1;
        add(campo, gbc);
    }

    public void cargarDesde(Persona persona) {
        if (persona == null) {
            return;
        }
        campoNombre.setText(persona.getName());
        campoApellido.setText(persona.getLastname());
        comboGenero.setSelectedItem(persona.getGenero());
        campoTelefono.setText(persona.getPhone_numer());
        spinnerEdad.setValue(persona.getAge());
        comboNivel.setSelectedItem(persona.getLevel());
    }

    public void aplicarA(Persona persona) {
        persona.setName(campoNombre.getText().trim());
        persona.setLastname(campoApellido.getText().trim());
        persona.setGenero((Genero) comboGenero.getSelectedItem());
        persona.setPhone_numer(campoTelefono.getText().trim());
        persona.setAge((Integer) spinnerEdad.getValue());
        persona.setLevel((Nivel) comboNivel.getSelectedItem());
    }

    public boolean validar() {
        return !campoNombre.getText().trim().isBlank()
                && !campoApellido.getText().trim().isBlank()
                && !campoTelefono.getText().trim().isBlank();
    }
}
