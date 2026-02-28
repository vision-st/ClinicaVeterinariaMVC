package com.duoc.vista;



import com.duoc.dao.VeterinarioDAO;
import com.duoc.dao.VeterinarioDAOImpl;
import com.duoc.modelo.Veterinario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VeterinarioPanel extends JPanel {

    private JTextField txtNombre;
    private JTextField txtEspecialidad;
    private JTable tablaVeterinarios;
    private DefaultTableModel modeloTabla;
    private VeterinarioDAO veterinarioDAO;

    private int idVeterinarioSeleccionado = -1; // Bandera para Update/Insert

    public VeterinarioPanel() {
        veterinarioDAO = new VeterinarioDAOImpl();
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- FORMULARIO ---
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Gestión de Veterinarios"));

        panelForm.add(new JLabel("Nombre del Veterinario:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("Especialidad:"));
        txtEspecialidad = new JTextField();
        panelForm.add(txtEspecialidad);

        JButton btnGuardar = new JButton("Guardar / Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnGuardar.addActionListener(e -> guardarOActualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnGuardar);

        panelForm.add(new JLabel("Acciones:"));
        panelForm.add(panelBotones);
        add(panelForm, BorderLayout.NORTH);

        // --- TABLA ---
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Especialidad"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaVeterinarios = new JTable(modeloTabla);
        add(new JScrollPane(tablaVeterinarios), BorderLayout.CENTER);

        // --- EVENTO DE SELECCIÓN ---
        tablaVeterinarios.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaVeterinarios.getSelectedRow() != -1) {
                cargarDatosEnFormulario();
            }
        });

        cargarTabla();
    }

    private void guardarOActualizar() {
        String nombre = txtNombre.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();

        if (nombre.isEmpty() || especialidad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE); // Validación antes de acción [cite: 12, 38]
            return;
        }

        Veterinario vet = new Veterinario(idVeterinarioSeleccionado == -1 ? 0 : idVeterinarioSeleccionado, nombre, especialidad);
        boolean exito = (idVeterinarioSeleccionado == -1) ? veterinarioDAO.create(vet) : veterinarioDAO.update(vet);

        if (exito) {
            JOptionPane.showMessageDialog(this, "Operación exitosa."); // Mensaje visual [cite: 39]
            limpiarFormulario();
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error en la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (idVeterinarioSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar veterinario?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (veterinarioDAO.delete(idVeterinarioSeleccionado)) {
                JOptionPane.showMessageDialog(this, "Eliminado.");
                limpiarFormulario();
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error. Puede que tenga citas asignadas.");
            }
        }
    }

    private void cargarDatosEnFormulario() {
        int fila = tablaVeterinarios.getSelectedRow();
        idVeterinarioSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        txtNombre.setText((String) modeloTabla.getValueAt(fila, 1));
        txtEspecialidad.setText((String) modeloTabla.getValueAt(fila, 2));
    }

    private void limpiarFormulario() {
        idVeterinarioSeleccionado = -1;
        txtNombre.setText("");
        txtEspecialidad.setText("");
        tablaVeterinarios.clearSelection();
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Veterinario v : veterinarioDAO.readAll()) {
            modeloTabla.addRow(new Object[]{v.getId(), v.getNombre(), v.getEspecialidad()});
        }
    }
}