import javax.swing.ImageIcon;

public class canciones {
	private String nombreCan;
	private String letra;
	private ImageIcon imagen;
	
	public canciones(String nombreCan, String letra, ImageIcon imagen) {
		super();
		this.nombreCan = nombreCan;
		this.letra = letra;
		this.imagen = imagen;
	}

	public String getNombreCan() {
		return nombreCan;
	}

	public void setNombreCan(String nombreCan) {
		this.nombreCan = nombreCan;
	}

	public String getLetra() {
		return letra;
	}

	public void setLetra(String letra) {
		this.letra = letra;
	}
	
	public ImageIcon getImagenCan() {
		return imagen;
	}
	
	
	
	

}
