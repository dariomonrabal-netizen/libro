package libro;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;

import libro.Libro.Genero;

public class LibroAppGUI {

	private JFrame frame;
	private JTextField txtTitulo, txtAutor, txtAño, txtPaginas;
	private JComboBox<Genero> comboGenero;
	private JTextArea txtArea;
	private ArrayList<Libro> lista;

	public static void main(String[] args) {
		LibroAppGUI window = new LibroAppGUI();
		window.frame.setVisible(true);
	}

	public LibroAppGUI() {
		lista = new ArrayList<>();
		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 600, 400);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		// Campos de texto
		txtTitulo = new JTextField();
		txtTitulo.setBounds(100, 10, 200, 25);
		frame.getContentPane().add(txtTitulo);

		txtAutor = new JTextField();
		txtAutor.setBounds(100, 40, 200, 25);
		frame.getContentPane().add(txtAutor);

		txtAño = new JTextField();
		txtAño.setBounds(100, 70, 100, 25);
		frame.getContentPane().add(txtAño);

		txtPaginas = new JTextField();
		txtPaginas.setBounds(100, 100, 100, 25);
		frame.getContentPane().add(txtPaginas);

		// ComboBox para géneros
		comboGenero = new JComboBox<>(Genero.values());
		comboGenero.setBounds(100, 130, 150, 25);
		frame.getContentPane().add(comboGenero);

		// Labels
		frame.getContentPane().add(new JLabel("Título")).setBounds(20, 10, 70, 25);
		frame.getContentPane().add(new JLabel("Autor")).setBounds(20, 40, 70, 25);
		frame.getContentPane().add(new JLabel("Año")).setBounds(20, 70, 70, 25);
		frame.getContentPane().add(new JLabel("Páginas")).setBounds(20, 100, 70, 25);
		frame.getContentPane().add(new JLabel("Género")).setBounds(20, 130, 70, 25);

		// Área de texto
		txtArea = new JTextArea();
		txtArea.setBounds(320, 10, 250, 300);
		frame.getContentPane().add(txtArea);

		// Botón Crear libro
		JButton btnCrear = new JButton("Crear Libro");
		btnCrear.setBounds(20, 180, 150, 30);
		frame.getContentPane().add(btnCrear);
		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String titulo = txtTitulo.getText();
					String autor = txtAutor.getText();
					int año = Integer.parseInt(txtAño.getText());
					int paginas = Integer.parseInt(txtPaginas.getText());
					Genero genero = (Genero) comboGenero.getSelectedItem();

					Libro libro = new Libro(titulo, autor, año, paginas, genero);
					lista.add(libro);

					txtArea.setText("Libro creado: " + titulo);
				} catch (Exception ex) {
					txtArea.setText("Error: revisa los datos ingresados.");
				}
			}
		});

		// Botón Mostrar todos
		JButton btnMostrar = new JButton("Mostrar Todos");
		btnMostrar.setBounds(20, 220, 150, 30);
		frame.getContentPane().add(btnMostrar);
		btnMostrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtArea.setText("");
				for (Libro libro : lista) {
					txtArea.append(libro.getTitulo() + " - " + libro.getAutor() + " - " + libro.getGenero() + "\n");
				}
			}
		});

		// Botón Buscar por género
		JButton btnBuscarGenero = new JButton("Buscar Género");
		btnBuscarGenero.setBounds(20, 260, 150, 30);
		frame.getContentPane().add(btnBuscarGenero);
		btnBuscarGenero.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Genero generoBuscar = (Genero) comboGenero.getSelectedItem();
				txtArea.setText("");
				for (Libro libro : lista) {
					if (libro.getGenero() == generoBuscar) {
						txtArea.append(libro.getTitulo() + " - " + libro.getAutor() + "\n");
					}
				}
			}
		});

		// Botón Eliminar por título
		JButton btnEliminar = new JButton("Eliminar Libro");
		btnEliminar.setBounds(180, 180, 130, 30);
		frame.getContentPane().add(btnEliminar);
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String eliminar = txtTitulo.getText();
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).getTitulo().equalsIgnoreCase(eliminar)) {
						lista.remove(i);
						txtArea.setText("Libro eliminado: " + eliminar);
						break;
					}
				}
			}
		});
	}
}
