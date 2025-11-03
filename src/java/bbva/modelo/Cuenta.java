
package bbva.modelo;
import java.sql.Timestamp;

/**
 *
 * @author Omar Eduardo Cordero Padierna
 */
public class Cuenta {
    private String no_tarjeta;
    private Usuario id_usuario;
    private Double saldo;
    private Timestamp fecha_creacion;

    public Cuenta() {
    }

    public Cuenta(String no_tarjeta, Usuario id_usuario, Double saldo, Timestamp fecha_creacion) {
        this.no_tarjeta = no_tarjeta;
        this.id_usuario = id_usuario;
        this.saldo = saldo;
        this.fecha_creacion = fecha_creacion;
    }

    public String getNo_tarjeta() {
        return no_tarjeta;
    }

    public void setNo_tarjeta(String no_tarjeta) {
        this.no_tarjeta = no_tarjeta;
    }

    public Usuario getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Usuario id_usuario) {
        this.id_usuario = id_usuario;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Timestamp getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(Timestamp fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

}
