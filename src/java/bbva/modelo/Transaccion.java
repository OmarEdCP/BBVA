
package bbva.modelo;
import java.sql.Timestamp;

/**
 *
 * @author Omar Eduardo Cordero Padierna
 */
public class Transaccion {
    private int idTransaccion;
    private Cuenta no_tarjeta;
    private Cajero id_cajero;
    private int tipo;
    private Double monto;
    private Timestamp fecha_hora;
    private int estado;
    private Banco banco_origen;
    private Banco banco_destino;

    public Transaccion() {
    }

    public Transaccion(int idTransaccion, Cuenta no_tarjeta, Cajero id_cajero, int tipo, Double monto, Timestamp fecha_hora, int estado, Banco banco_origen, Banco banco_destino) {
        this.idTransaccion = idTransaccion;
        this.no_tarjeta = no_tarjeta;
        this.id_cajero = id_cajero;
        this.tipo = tipo;
        this.monto = monto;
        this.fecha_hora = fecha_hora;
        this.estado = estado;
        this.banco_origen = banco_origen;
        this.banco_destino = banco_destino;
    }

    public int getIdTransaccion() {
        return idTransaccion;
    }

    public void setIdTransaccion(int idTransaccion) {
        this.idTransaccion = idTransaccion;
    }

    public Cuenta getNo_tarjeta() {
        return no_tarjeta;
    }

    public void setNo_tarjeta(Cuenta no_tarjeta) {
        this.no_tarjeta = no_tarjeta;
    }

    public Cajero getId_cajero() {
        return id_cajero;
    }

    public void setId_cajero(Cajero id_cajero) {
        this.id_cajero = id_cajero;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public Timestamp getFecha_hora() {
        return fecha_hora;
    }

    public void setFecha_hora(Timestamp fecha_hora) {
        this.fecha_hora = fecha_hora;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public Banco getBanco_origen() {
        return banco_origen;
    }

    public void setBanco_origen(Banco banco_origen) {
        this.banco_origen = banco_origen;
    }

    public Banco getBanco_destino() {
        return banco_destino;
    }

    public void setBanco_destino(Banco banco_destino) {
        this.banco_destino = banco_destino;
    }

}
