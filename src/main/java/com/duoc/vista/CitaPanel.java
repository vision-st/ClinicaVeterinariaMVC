package com.duoc.vista;


import com.duoc.dao.*;
import com.duoc.modelo.Cita;
import com.duoc.modelo.Mascota;
import com.duoc.modelo.Veterinario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

public class CitaPanel extends JPanel {

    private JComboBox<Mascota> cbMascotas;
    private JComboBox<Veterinario> cbVeterinarios;
    private JTextField txtFecha;
    private JTextField txtHora;
    private JTable tablaCitas;
    private DefaultTableModel modeloTabla;

    private CitaDAO citaDAO = new CitaDAOImpl();
    private MascotaDAO mascotaDAO = new MascotaDAOImpl();
    private VeterinarioDAO veterinarioDAO = new VeterinarioDAOImpl();

    private int idCitaSeleccionada = -1;
    // Guardamos la lista en memoria para facilitar la búsqueda al seleccionar en la tabla
    private List<Cita> listaCitasMemoria;

    public CitaPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelForm = new JPanel(new GridLayout(6, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Agendar / Editar Citas"));

        cbMascotas = new JComboBox<>();
        cbVeterinarios = new JComboBox<>();
        txtFecha = new JTextField();
        txtHora = new JTextField();

        panelForm.add(new JLabel("Mascota (Paciente):")); panelForm.add(cbMascotas);
        panelForm.add(new JLabel("Veterinario:")); panelForm.add(cbVeterinarios);
        panelForm.add(new JLabel("Fecha (YYYY-MM-DD):")); panelForm.add(txtFecha);
        panelForm.add(new JLabel("Hora (HH:MM:SS):")); panelForm.add(txtHora);

        JButton btnGuardar = new JButton("Guardar / Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar / Refrescar");

        btnGuardar.addActionListener(e -> guardarOActualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> { limpiarFormulario(); cargarCombos(); }); // Refresca combos [cite: 111]

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnGuardar);

        panelForm.add(new JLabel("Acciones:"));
        panelForm.add(panelBotones);
        add(panelForm, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Mascota", "Veterinario", "Fecha", "Hora"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaCitas = new JTable(modeloTabla);
        add(new JScrollPane(tablaCitas), BorderLayout.CENTER);

        tablaCitas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaCitas.getSelectedRow() != -1) {
                cargarDatosEnFormulario();
            }
        });

        cargarCombos();
        cargarTabla();
    }

    private void cargarCombos() {
        cbMascotas.removeAllItems();
        for (Mascota m : mascotaDAO.readAll()) cbMascotas.addItem(m);

        cbVeterinarios.removeAllItems();
        for (Veterinario v : veterinarioDAO.readAll()) cbVeterinarios.addItem(v);
    }

    private void guardarOActualizar() {
        Mascota mascotaSel = (Mascota) cbMascotas.getSelectedItem();
        Veterinario vetSel = (Veterinario) cbVeterinarios.getSelectedItem();

        if (mascotaSel == null || vetSel == null || txtFecha.getText().trim().isEmpty() || txtHora.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            return;
        }

        try {
            Date fecha = Date.valueOf(txtFecha.getText().trim());
            Time hora = Time.valueOf(txtHora.getText().trim());

            Cita cita = new Cita(mascotaSel.getId(), vetSel.getId(), fecha, hora);

            boolean exito;
            if (idCitaSeleccionada == -1) {
                exito = citaDAO.create(cita);
            } else {
                // Si es actualización, necesitamos inyectar el ID de la cita a modificar
                Cita citaAActualizar = new Cita(idCitaSeleccionada, mascotaSel.getId(), vetSel.getId(), fecha, hora, "", "");
                exito = citaDAO.update(citaAActualizar);
            }

            if (exito) {
                JOptionPane.showMessageDialog(this, "Cita guardada.");
                limpiarFormulario();
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar en BD.");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Formato incorrecto. Use YYYY-MM-DD y HH:MM:SS");
        }
    }

    private void eliminar() {
        if (idCitaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar cita?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (citaDAO.delete(idCitaSeleccionada)) {
                JOptionPane.showMessageDialog(this, "Cita eliminada.");
                limpiarFormulario();
                cargarTabla();
            }
        }
    }

    private void cargarDatosEnFormulario() {
        int fila = tablaCitas.getSelectedRow();
        idCitaSeleccionada = (int) modeloTabla.getValueAt(fila, 0);

        // Buscamos la cita completa en la memoria usando el ID
        Cita citaData = listaCitasMemoria.stream().filter(c -> c.getId() == idCitaSeleccionada).findFirst().orElse(null);

        if(citaData != null) {
            txtFecha.setText(citaData.getFecha().toString());
            txtHora.setText(citaData.getHora().toString());

            // Magia de Swing: Iterar para seleccionar el objeto correcto en el JComboBox comparando IDs
            for (int i = 0; i < cbMascotas.getItemCount(); i++) {
                if (cbMascotas.getItemAt(i).getId() == citaData.getIdMascota()) {
                    cbMascotas.setSelectedIndex(i);
                    break;
                }
            }
            for (int i = 0; i < cbVeterinarios.getItemCount(); i++) {
                if (cbVeterinarios.getItemAt(i).getId() == citaData.getIdVeterinario()) {
                    cbVeterinarios.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void limpiarFormulario() {
        idCitaSeleccionada = -1;
        txtFecha.setText("");
        txtHora.setText("");
        if(cbMascotas.getItemCount() > 0) cbMascotas.setSelectedIndex(0);
        if(cbVeterinarios.getItemCount() > 0) cbVeterinarios.setSelectedIndex(0);
        tablaCitas.clearSelection();
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        listaCitasMemoria = citaDAO.readAll(); // Guardamos en memoria para facilitar la selección
        for (Cita c : listaCitasMemoria) {
            modeloTabla.addRow(new Object[]{c.getId(), c.getNombreMascota(), c.getNombreVeterinario(), c.getFecha(), c.getHora()});
        }
    }
}