/*AEV1_T3_PSP Hecho por Patricio Mora Sicard 2ºDAM 25/26*/

package fabrica;

import java.awt.EventQueue;
import javax.swing.JFrame;
import java.awt.Font;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Insets;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import java.awt.Rectangle;

public class Lanzadora {

	private JFrame frmFabricaCroquetas;
	private JTextField textFieldCantidad;
	private JTextArea textAreaInformacion;
	private ArrayList<String[]> ListaPedidos;
	private String tipo, cantidad;
	private int total = 0;
	private int control = 0;
	private long duracion = 0;
	private long tempo = 0;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Lanzadora window = new Lanzadora();
					window.frmFabricaCroquetas.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	
	public Lanzadora() {
		ListaPedidos = new ArrayList<>();
		initialize();
	}
	
	// =================================== Parte gráfica ===========================================================================

	/**
	 * Initialize the contents of the frame.
	 */
	
	private void initialize() {
		frmFabricaCroquetas = new JFrame();
		frmFabricaCroquetas.getContentPane().setFont(new Font("Arial", Font.BOLD, 14));
		frmFabricaCroquetas.setFont(new Font("Arial", Font.BOLD, 16));
		frmFabricaCroquetas.setTitle("Fabrica Croquetas");
		frmFabricaCroquetas.setBounds(100, 100, 449, 550);
		frmFabricaCroquetas.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmFabricaCroquetas.getContentPane().setLayout(null);
		
		JPanel panel_Pedidos = new JPanel();
		panel_Pedidos.setBackground(new Color(0, 255, 255));
		panel_Pedidos.setBounds(0, 0, 433, 500);
		frmFabricaCroquetas.getContentPane().add(panel_Pedidos);
		panel_Pedidos.setLayout(null);
		
		JButton btnPollo = new JButton("Pollo");
		btnPollo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tipo = btnPollo.getText();				
			}
		});
		btnPollo.setBorderPainted(false);
		btnPollo.setOpaque(false);
		btnPollo.setMargin(new Insets(2, 20, 2, 14));
		btnPollo.setForeground(new Color(192, 192, 192));
		btnPollo.setBackground(new Color(192, 192, 192));
		btnPollo.setIcon(new ImageIcon("C:\\Users\\keras\\eclipse-workspace_25-26\\AEV1_T3_PSP\\src\\fabrica\\Iconos\\Pollo 3.png"));
		btnPollo.setBounds(58, 33, 48, 43);
		panel_Pedidos.add(btnPollo);
		
		JButton btnJamon = new JButton("Jamon");
		btnJamon.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tipo = btnJamon.getText();
			}
		});
		btnJamon.setOpaque(false);
		btnJamon.setBorderPainted(false);
		btnJamon.setMargin(new Insets(2, 25, 2, 14));
		btnJamon.setIcon(new ImageIcon("C:\\Users\\keras\\eclipse-workspace_25-26\\AEV1_T3_PSP\\src\\fabrica\\Iconos\\icons8-jamón-40.png"));
		btnJamon.setForeground(Color.LIGHT_GRAY);
		btnJamon.setBackground(new Color(255, 255, 255));
		btnJamon.setBounds(137, 33, 46, 43);
		panel_Pedidos.add(btnJamon);
		
		JButton btnBacalao = new JButton("Bacalao");
		btnBacalao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tipo = btnBacalao.getText();
			}
		});
		btnBacalao.setOpaque(false);
		btnBacalao.setBorderPainted(false);
		btnBacalao.setMargin(new Insets(2, 25, 2, 14));
		btnBacalao.setIcon(new ImageIcon("C:\\Users\\keras\\eclipse-workspace_25-26\\AEV1_T3_PSP\\src\\fabrica\\Iconos\\1_Fish_30707.png"));
		btnBacalao.setForeground(Color.LIGHT_GRAY);
		btnBacalao.setBackground(new Color(255, 255, 255));
		btnBacalao.setBounds(302, 33, 46, 43);
		panel_Pedidos.add(btnBacalao);
		
		JButton btnQueso = new JButton("Queso");
		btnQueso.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tipo = btnQueso.getText();
			}
		});
		btnQueso.setOpaque(false);
		btnQueso.setBorderPainted(false);
		btnQueso.setMargin(new Insets(1, 30, 6, 14));
		btnQueso.setIcon(new ImageIcon("C:\\Users\\keras\\eclipse-workspace_25-26\\AEV1_T3_PSP\\src\\fabrica\\Iconos\\32377cheesewedge_98913.png"));
		btnQueso.setForeground(Color.LIGHT_GRAY);
		btnQueso.setBackground(Color.WHITE);
		btnQueso.setBounds(217, 33, 46, 43);
		panel_Pedidos.add(btnQueso);
		
		JLabel lblTipo = new JLabel("Tipos Croquetas");
		lblTipo.setFont(new Font("Arial", Font.BOLD, 14));
		lblTipo.setBounds(148, 0, 115, 30);
		panel_Pedidos.add(lblTipo);
		
		JLabel lblCantidad = new JLabel("Cantidad");
		lblCantidad.setFont(new Font("Arial", Font.BOLD, 14));
		lblCantidad.setBounds(93, 89, 65, 30);
		panel_Pedidos.add(lblCantidad);
		
		textFieldCantidad = new JTextField();
		textFieldCantidad.setBounds(182, 93, 40, 20);
		panel_Pedidos.add(textFieldCantidad);
		textFieldCantidad.setColumns(10);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setBackground(new Color(0, 255, 255));
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {				
				cantidad = textFieldCantidad.getText().trim();
				textFieldCantidad.setText("");
				encargoPedido(tipo, cantidad);
			}
		});
		btnAgregar.setBorderPainted(false);
		btnAgregar.setOpaque(false);
		btnAgregar.setMargin(new Insets(2, 30, 2, 14));
		btnAgregar.setIcon(new ImageIcon("C:\\Users\\keras\\eclipse-workspace_25-26\\AEV1_T3_PSP\\src\\fabrica\\Iconos\\plus_Red.png"));
		btnAgregar.setBounds(259, 87, 32, 32);
		panel_Pedidos.add(btnAgregar);
		
		textAreaInformacion = new JTextArea();
		textAreaInformacion.setBounds(new Rectangle(0, 245, 433, 255));
		textAreaInformacion.setFont(new Font("Arial", Font.BOLD, 14));
		textAreaInformacion.setBackground(new Color(0, 255, 0));
		textAreaInformacion.setBounds(0, 245, 433, 255);

		
		JScrollPane scrollPane = new JScrollPane(textAreaInformacion);
		scrollPane.setBounds(0, 245, 433, 250);
        
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);      
        panel_Pedidos.add(scrollPane);
		
		JLabel lblInformacion = new JLabel("Informacion del Pedido");
		lblInformacion.setFont(new Font("Arial", Font.BOLD, 14));
		lblInformacion.setBounds(10, 220, 200, 30);
		panel_Pedidos.add(lblInformacion);
		
		JButton btnLimpiar = new JButton("Limpiar Pedido");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				    ListaPedidos.clear();
	                textAreaInformacion.setText("");
	                total = 0;	
	                tempo = 0;
	                control =0;
			}
		});
		btnLimpiar.setBorderPainted(false);
		btnLimpiar.setBackground(new Color(0, 255, 255));
		btnLimpiar.setOpaque(false);
		btnLimpiar.setMargin(new Insets(2, 25, 2, 14));
		btnLimpiar.setIcon(new ImageIcon("C:\\Users\\keras\\eclipse-workspace_25-26\\AEV1_T3_PSP\\src\\fabrica\\Iconos\\brush_paint_icon_231542.png"));
		btnLimpiar.setBounds(312, 87, 32, 32);
		panel_Pedidos.add(btnLimpiar);
		
		JButton btnFabricar = new JButton("Fabricar Pedidos");
		btnFabricar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					aFabricar();
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

			
		});
		btnFabricar.setBorderPainted(false);
		btnFabricar.setBackground(new Color(255, 0, 0));
		btnFabricar.setFont(new Font("Arial", Font.BOLD, 14));
		btnFabricar.setBounds(124, 146, 158, 30);
		panel_Pedidos.add(btnFabricar);
		
	}
	
	
//	=============================== Parte Métodos =================================================================================
	
	/**
	 * @param tipo
	 * @param cantidad
	 * Metodo que regula la entrada de elementos al pedido,
	 * manda información al textArea
	 * y genera la lista de pedidos.
	 */
	public void encargoPedido(String tipo, String cantidad) {
		
		
		// Comprobar que hay croquetas
		 if (cantidad.isEmpty()) {
	            JOptionPane.showMessageDialog(frmFabricaCroquetas, "Escribe una cantidad");
	            return;
		 }
		 
		 try {
	            int cantidadCroquetas = Integer.parseInt(cantidad);
	            
	            // Verificar que sea múltiplo de 6
	            if (cantidadCroquetas % 6 != 0) {
	                JOptionPane.showMessageDialog(frmFabricaCroquetas, 
	                    "La cantidad debe ser múltiplo de 6\nEjemplo: 6, 12, 18, 24...");
	                return;
	            }
	            
	            // Calcular total actual	           
	            total += cantidadCroquetas;
	            

	            
	       
	            
	            // Agregar a la lista            
	            ListaPedidos.add(new String[] {tipo, cantidad});
	            
	            textAreaInformacion.append("Pedido de " + cantidad + " croquetas de " + tipo + " | Total Pedido " + total + "\n"); 
	            
	            
	        } catch (NumberFormatException e) {
	            JOptionPane.showMessageDialog(frmFabricaCroquetas, "La cantidad debe ser un número");
	        }	
	}	
	
	
	/**
	 * @throws IOException
	 * Metodo que lanza a fabricar el pedido
	 */
	private void aFabricar() throws IOException {
		 if (ListaPedidos.isEmpty()) {
	            JOptionPane.showMessageDialog(frmFabricaCroquetas, "No hay pedidos para fabricar");
	            return;
	        }
		 
		 for (String[] valores : ListaPedidos) {			
			String v0 = valores[0];			
			String v1 = valores[1];
			lanzaPedido(v0, v1);			
		}
		 ListaPedidos.clear();		
		 total = 0;
		
	}
	
	/**
	 * @param a
	 * @param b
	 * @throws IOException
	 * Metodo que realiza la llamada a la clase Procesadora
	 */
	public void lanzaPedido(String a, String b) throws IOException {
		String javaHome = System.getProperty("java.home");
		String javaBin = javaHome + File.separator + "bin" + File.separator + "java";
		String classpath = System.getProperty("java.class.path");
		String clase = "fabrica.Procesadora";
		
		List<String> command = new ArrayList<>();
		command.add(javaBin);
		command.add("-cp");
		command.add(classpath);
		command.add(clase);
		command.add(a);
		command.add(b);

		ProcessBuilder builder = new ProcessBuilder(command);      
		Process lectorDatos = builder.start();
		
		try(BufferedReader br = new BufferedReader(new InputStreamReader(lectorDatos.getInputStream()))){
			
			 String line;
	            while ((line = br.readLine()) != null) {
	                textAreaInformacion.append(line + "\n");
	                
	                if (line.contains("TIEMPO_TOTAL")) {
	                	String[] words = line.split(" ");
	                	duracion = Long.parseLong(words[1]);	                	
	                    tempo = tempo + duracion;
	                    control++;
	                	
					}	                
	            }
	            if (control == ListaPedidos.size()) {
	            	JOptionPane.showMessageDialog(frmFabricaCroquetas, 
	            	" Todas las croquetas se hicieron en " + tempo + " ms");
				}
		}
	}
}
