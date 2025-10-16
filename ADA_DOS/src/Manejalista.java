import java.util.ArrayList;

import javax.swing.ImageIcon;

public class Manejalista {
	private String nombre;
    private ImageIcon imagen;
    private ArrayList<canciones> listaCanciones;

    public Manejalista(String nom) {
        nombre = nom;
        listaCanciones = new ArrayList<>();
    }
    
    public void InsertarInicio(canciones nuevaCan, ImageIcon imagen) {
        listaCanciones.add(0, nuevaCan);
    }

    public void InsertarFinal(canciones nuevaCan) {
        listaCanciones.add(nuevaCan);
    }

    public int RecorreLista(String nom) {
        int cont = 0;
        for (canciones cancion : listaCanciones) {
            if (nom.equals(cancion.getNombreCan())) {
                cont++;
            }
        }
        return cont;
    }
    
    
    
}
