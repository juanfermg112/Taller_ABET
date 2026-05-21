import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ventana {
    private JPanel principal;
    private JTabbedPane tabbedPane1;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtMision;
    private JSpinner spnNivel;
    private JTextField textField1;
    private JButton btnAgregar;
    private JButton btnBuscar;
    private JButton btnEditar;
    private JPanel Editar;
    private JButton btnCalculo;
    private JTextArea txtListado;
    private JTextField txtBid;
    private JButton txtListarHeroes;

    private GestorAvenger gestor;

    public ventana() {
        gestor = new GestorAvenger();
        gestor.cargarDatosPrueba();

        SpinnerNumberModel modeloSpinner = new SpinnerNumberModel(1, 1, 5, 1);
        spnNivel.setModel(modeloSpinner);

        actualizarListado();


        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String id     = txtId.getText().trim();
                    String nombre = txtNombre.getText().trim();
                    String mision = txtMision.getText().trim();
                    int peligrosidad = (int) spnNivel.getValue();
                    double pago   = Double.parseDouble(textField1.getText().trim());

                    if (id.isEmpty() || nombre.isEmpty()) {
                        JOptionPane.showMessageDialog(null,
                                "El ID y el Nombre son obligatorios.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    Avenger nuevo = new Avenger(id, nombre, mision, peligrosidad, pago);

                    if (gestor.registrarAvenger(nuevo)) {
                        JOptionPane.showMessageDialog(null, "¡Avenger registrado!");
                        limpiarCampos();
                        actualizarListado();
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "El ID ya existe.", "ID Duplicado",
                                JOptionPane.WARNING_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Error: El pago debe ser numérico.", "Error de Formato",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idBusqueda = txtBid.getText().trim();

                if (idBusqueda.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingrese un ID en el campo de búsqueda.");
                    return;
                }

                Avenger encontrado = gestor.buscarPorId(idBusqueda);

                if (encontrado != null) {

                    txtListado.setText("");
                    txtListado.append("ID\tNombre\t\tMisión\t\tNivel\tPago\n");
                    txtListado.append("----------------------------------------------------------------------------------------------------\n");
                    double neto = gestor.calcularPagoNeto(encontrado);
                    txtListado.append(encontrado.getId() + "\t" + encontrado.getNombre() + "\t"
                            + encontrado.getMision() + "\t" + encontrado.getPeligrosidad()
                            + "\t$" + encontrado.getPagoMensual()
                            + "\t$" + String.format("%.2f", neto) + "\n");

                    //btnEditar.setEnabled(true);
                    //btnAgregar.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Avenger no encontrado.", "No existe",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String idViejo = txtBid.getText().trim();
                if (idViejo.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Primero busca un Avenger para poder editarlo.");
                    return;
                }

                // Recuperar valores actuales como referencia visual para el usuario
                Avenger actual = gestor.buscarPorId(idViejo);
                if (actual == null) {
                    JOptionPane.showMessageDialog(null, "Avenger no encontrado.");
                    return;
                }

                JTextField campoId     = new JTextField(actual.getId(), 15);
                JTextField campoNombre = new JTextField(actual.getNombre(), 15);
                JTextField campoMision = new JTextField(actual.getMision(), 15);

                SpinnerNumberModel modeloEditar =
                        new SpinnerNumberModel(actual.getPeligrosidad(), 1, 5, 1);
                JSpinner campoPeligrosidad = new JSpinner(modeloEditar);

                JTextField campoPago = new JTextField(
                        String.valueOf(actual.getPagoMensual()), 15);

                JPanel panelEditar = new JPanel(new GridLayout(5, 2, 8, 8));
                panelEditar.add(new JLabel("Nuevo ID:"));
                panelEditar.add(campoId);
                panelEditar.add(new JLabel("Nuevo Nombre:"));
                panelEditar.add(campoNombre);
                panelEditar.add(new JLabel("Nueva Misión:"));
                panelEditar.add(campoMision);
                panelEditar.add(new JLabel("Nivel de Peligrosidad (1-5):"));
                panelEditar.add(campoPeligrosidad);
                panelEditar.add(new JLabel("Nuevo Pago Mensual ($):"));
                panelEditar.add(campoPago);

                int opcion = JOptionPane.showConfirmDialog(
                        null,
                        panelEditar,
                        "Editar Avenger: " + actual.getNombre(),
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE);

                if (opcion != JOptionPane.OK_OPTION) {
                    return; // El usuario canceló
                }

                try {
                    String idNuevo    = campoId.getText().trim();
                    String nombre     = campoNombre.getText().trim();
                    String mision     = campoMision.getText().trim();
                    int peligrosidad  = (int) campoPeligrosidad.getValue();
                    double pago       = Double.parseDouble(campoPago.getText().trim());

                    if (idNuevo.isEmpty() || nombre.isEmpty()) {
                        JOptionPane.showMessageDialog(null,
                                "El ID y el Nombre no pueden estar vacíos.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (gestor.modificarAvenger(idViejo, idNuevo, nombre, mision,
                            peligrosidad, pago)) {
                        JOptionPane.showMessageDialog(null,
                                "Datos actualizados correctamente.");
                        limpiarCampos();
                        actualizarListado();
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Error: el nuevo ID ya está en uso por otro Avenger.",
                                "Conflicto de ID", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Error: El pago debe ser un valor numérico.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCalculo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = txtBid.getText().trim();

                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Ingrese un ID en el campo de búsqueda para calcular.",
                            "ID requerido", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Avenger encontrado = gestor.buscarPorId(id);

                if (encontrado == null) {
                    JOptionPane.showMessageDialog(null,
                            "No se encontró un Avenger con ese ID.",
                            "No encontrado", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double fondo    = gestor.calcularFondoHeroes(encontrado);
                double impuesto = gestor.calcularImpuestoMensual(encontrado);
                double neto     = gestor.calcularPagoNeto(encontrado);

                String reporte = String.format(
                        "--- CÁLCULO FINANCIERO ---\n" +
                                "Avenger:               %s\n" +
                                "Salario Base:          $%.2f\n" +
                                "Fondo Héroes (8%%):  -$%.2f\n" +
                                "Impuesto Gob.:        -$%.2f\n" +
                                "======================\n" +
                                "SALDO NETO:            $%.2f",
                        encontrado.getNombre(),
                        encontrado.getPagoMensual(), fondo, impuesto, neto);

                JOptionPane.showMessageDialog(null, reporte,
                        "Reporte de " + encontrado.getNombre(),
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        txtListarHeroes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarListado();
                //btnAgregar.setEnabled(true);
                //btnEditar.setEnabled(false);
            }
        });
    }


    private void actualizarListado() {
        txtListado.setText("");
        txtListado.append("ID\tNombre\t\tMisión\t\tNivel\tPago\n");
        txtListado.append("----------------------------------------------------------------------------------------------------\n");

        for (Avenger av : gestor.getListaAvengers()) {
            double neto = gestor.calcularPagoNeto(av);
            txtListado.append(av.getId() + "\t" + av.getNombre() + "\t"
                    + av.getMision() + "\t" + av.getPeligrosidad()
                    + "\t$" + av.getPagoMensual()
                    + "\t$" + String.format("%.2f", neto) + "\n");
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtMision.setText("");
        spnNivel.setValue(1);
        textField1.setText("");
        txtBid.setText("");

        //btnEditar.setEnabled(false);
        //btnAgregar.setEnabled(true);
        txtId.requestFocus();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Gestión de Misiones - S.H.I.E.L.D.");
        frame.setContentPane(new ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}