package bbva.modelo;

/**
 *
 * @author Omar Eduardo Cordero Padierna
 */
public class Banco {

    private int idBanco;
    private String nombre;
    private String codigo_banco;

    public Banco() {
    }

    public Banco(int idBanco, String nombre, String codigo_banco) {
        this.idBanco = idBanco;
        this.nombre = nombre;
        this.codigo_banco = codigo_banco;
    }

    public int getIdBanco() {
        return idBanco;
    }

    public void setIdBanco(int idBanco) {
        this.idBanco = idBanco;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo_banco() {
        return codigo_banco;
    }

    public void setCodigo_banco(String codigo_banco) {
        this.codigo_banco = codigo_banco;
    }

}
