package com.duoc.vista;



import com.duoc.controller.MascotaController;
import com.duoc.dao.MascotaDAO;
import com.duoc.dao.MascotaDAOImpl;
import com.duoc.enumeraciones.EstadoMascota;
import com.duoc.modelo.Mascota;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MascotaPanel extends JPanel {

    private JTextField txtNombre;
    private JComboBox<String> cbEspecie;
    private JComboBox<String> cbEstado;
    private JTable tablaMascotas;
    private DefaultTableModel modeloTabla;
    private MascotaDAO mascotaDAO;
    private MascotaController mascotaController;
    private int idSeleccionado = -1;

    public MascotaPanel() {
        mascotaDAO = new MascotaDAOImpl();
        mascotaController = new MascotaController();
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- ZONA NORTE CON LAYOUT CORREGIDO ---
        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.setBorder(BorderFactory.createTitledBorder("Gestión de Mascotas"));

        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 10, 10));
        panelCampos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelCampos.add(txtNombre);

        panelCampos.add(new JLabel("Especie:"));
        cbEspecie = new JComboBox<>(new String[]{"PERRO", "GATO", "EXOTICO"});
        panelCampos.add(cbEspecie);

        panelCampos.add(new JLabel("Estado:"));
        cbEstado = new JComboBox<>(new String[]{"EN_TRATAMIENTO", "ALTA", "OBSERVACION"});
        panelCampos.add(cbEstado);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar / Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar Formulario");

        btnGuardar.addActionListener(e -> guardarOActualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panelBotones.add(btnLimpiar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnGuardar);

        panelNorte.add(panelCampos, BorderLayout.CENTER);
        panelNorte.add(panelBotones, BorderLayout.SOUTH);
        add(panelNorte, BorderLayout.NORTH);

        // --- ZONA CENTRO ---
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Especie", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaMascotas = new JTable(modeloTabla);
        add(new JScrollPane(tablaMascotas), BorderLayout.CENTER);

        tablaMascotas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaMascotas.getSelectedRow() != -1) {
                cargarDatosEnFormulario();
            }
        });

        cargarTabla();
    }

    private void guardarOActualizar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Mascota m = new Mascota(idSeleccionado == -1 ? 0 : idSeleccionado, nombre, cbEspecie.getSelectedItem().toString(), EstadoMascota.valueOf(cbEstado.getSelectedItem().toString()));
        boolean exito = (idSeleccionado == -1) ? mascotaController.regustrarMascota(txtNombre.getText(), cbEspecie.getSelectedItem().toString(), cbEstado.getSelectedItem()) : mascotaDAO.update(m);

        if (exito) {
            JOptionPane.showMessageDialog(this, "Operación exitosa.");
            limpiarFormulario();
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error en BD.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (idSeleccionado == -1) return;
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar mascota?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (mascotaDAO.delete(idSeleccionado)) {
                JOptionPane.showMessageDialog(this, "Eliminada.");
                limpiarFormulario();
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error. Verifique dependencias (Citas).");
            }
        }
    }

    private void cargarDatosEnFormulario() {
        int fila = tablaMascotas.getSelectedRow();
        idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        txtNombre.setText((String) modeloTabla.getValueAt(fila, 1));
        cbEspecie.setSelectedItem(modeloTabla.getValueAt(fila, 2));
        cbEstado.setSelectedItem(modeloTabla.getValueAt(fila, 3));
    }

    private void limpiarFormulario() {
        idSeleccionado = -1;
        txtNombre.setText("");
        cbEspecie.setSelectedIndex(0);
        cbEstado.setSelectedIndex(0);
        tablaMascotas.clearSelection();
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Mascota m : mascotaDAO.readAll()) {
            modeloTabla.addRow(new Object[]{m.getId(), m.getNombre(), m.getEspecie(), m.getEstado()});
        }
    }
}