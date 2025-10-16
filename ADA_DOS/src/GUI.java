import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.ListModel;
import javax.swing.JLabel;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;


public class GUI extends JFrame {
	

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtArtistaQueLa;
    private canciones actual;
    private JList<String> list;
    int i = 0;
    ArrayList<canciones>arrcanciones = new ArrayList<>();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUI frame = new GUI();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GUI() {
		
		
		arrcanciones.add(new canciones("El camino","-DELLAFUENTE, Ralphie Choo, Rusowsky", new ImageIcon("C:\\Users\\betzb\\Pictures\\IMGADALISTA\\WhatsApp Image 2025-08-24 at 20.30.50.jpeg")));
		arrcanciones.add(new canciones("Más humano", "-LATIN MAFIA", new ImageIcon("C:\\Users\\betzb\\Pictures\\IMGADALISTA\\WhatsApp Image 2025-08-24 at 20.31.06.jpeg")));
	    arrcanciones.add(new  canciones("00:00", "-Siddharta", new ImageIcon("C:\\Users\\betzb\\Pictures\\IMGADALISTA\\WhatsApp Image 2025-08-24 at 20.31.43.jpeg")));
	     arrcanciones.add(new canciones("NHF", "-Ralphie Choo", new ImageIcon("C:\\Users\\betzb\\Pictures\\IMGADALISTA\\WhatsApp Image 2025-08-24 at 20.32.09.jpeg")));
	     arrcanciones.add(new canciones("REM", "-Humbe", new ImageIcon("C:\\Users\\betzb\\Pictures\\IMGADALISTA\\WhatsApp Image 2025-08-29 at 20.41.39.jpeg")));
	     arrcanciones.add(new canciones("Love On The Brain", "-Rihanna", new ImageIcon("C:\\Users\\betzb\\Pictures\\IMGADALISTA\\WhatsApp Image 2025-08-29 at 20.42.06.jpeg")));
	   
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 882, 745);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtArtistaQueLa = new JTextField();
		txtArtistaQueLa.setText("Nombre del artista que la interpreta");
		txtArtistaQueLa.setBounds(192, 236, 464, 51);
		contentPane.add(txtArtistaQueLa);
		txtArtistaQueLa.setColumns(10);
		
		JLabel lblNomcan = new JLabel("Nombre de la cancioón");
		lblNomcan.setBounds(289, 298, 352, 26);
		contentPane.add(lblNomcan);
		
		JLabel lblcan = new JLabel("");
		lblcan.setBounds(289, 11, 258, 214);
		contentPane.add(lblcan);
		
		JButton btnNewButton = new JButton("Siguiente canción");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
		btnNewButton.setBackground(new Color(204, 255, 153));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (i < arrcanciones.size()) {
					canciones actual = arrcanciones.get(i);
					lblNomcan.setText(actual.getNombreCan());
					txtArtistaQueLa.setText(actual.getLetra());
				    lblcan.setIcon(actual.getImagenCan());
					i++;
				}
			}
		
		});
		
		btnNewButton.setBounds(613, 98, 177, 75);
		contentPane.add(btnNewButton);
			
		JButton btnCancinAnterior = new JButton("Canción anterior");
		btnCancinAnterior.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
		btnCancinAnterior.setBackground(new Color(204, 255, 153));
		btnCancinAnterior.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (i > 0) {
					
					i--;
					 canciones actual = arrcanciones.get(i);
					 lblNomcan.setText(actual.getNombreCan());
					 txtArtistaQueLa.setText(actual.getLetra());
					lblcan.setIcon(actual.getImagenCan());
				 } else {
				JOptionPane.showMessageDialog(null, "Ya estás en la primera canción");
					
				 }
				
			
			}
		});
		btnCancinAnterior.setBounds(78, 98, 152, 75);
		contentPane.add(btnCancinAnterior);
		
		JLabel lblNewLabel_1 = new JLabel("Lista de Reproducción ");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 12));
		lblNewLabel_1.setBounds(119, 347, 177, 35);
		contentPane.add(lblNewLabel_1);
	    
	    list = new JList<>(new DefaultListModel<>());
	    list.setBounds(67, 393, 755, 115);
	    contentPane.add(list);
	    
	    JButton btnNewButton_2 = new JButton("Número de reproducciones");
	    btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
	    btnNewButton_2.setBackground(new Color(204, 255, 153));
	    btnNewButton_2.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	  	    				  	
	    	}
	    });
	    btnNewButton_2.setBounds(289, 511, 269, 85);
	    contentPane.add(btnNewButton_2);
			
	}
	;

}
