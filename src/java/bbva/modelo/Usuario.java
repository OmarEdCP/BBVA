
package bbva.modelo;

/**
 *
 * @author Omar Cordero Padierna
 */
public class Usuario {
    private int idUsuario;
    private String nombre;
    private String nip;
    private Banco id_banco;

    public Usuario() {
    }

    public Usuario(int idUsuario, String nombre, String nip, Banco id_banco) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.nip = nip;
        this.id_banco = id_banco;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public Banco getId_banco() {
        return id_banco;
    }

    public void setId_banco(Banco id_banco) {
        this.id_banco = id_banco;
    }
    
}
