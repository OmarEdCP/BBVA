
package bbva.modelo;

/**
 *
 * @author Omar Eduardo Cordero Padierna
 */
public class Cajero {
    private int idCajero;
    private Banco id_banco;
    private Double monto_disponible;
    private String ubicacion;

    public Cajero() {
    }

    public Cajero(int idCajero, Banco id_banco, Double monto_disponible, String ubicacion) {
        this.idCajero = idCajero;
        this.id_banco = id_banco;
        this.monto_disponible = monto_disponible;
        this.ubicacion = ubicacion;
    }

    public int getIdCajero() {
        return idCajero;
    }

    public void setIdCajero(int idCajero) {
        this.idCajero = idCajero;
    }

    public Banco getId_banco() {
        return id_banco;
    }

    public void setId_banco(Banco id_banco) {
        this.id_banco = id_banco;
    }

    public Double getMonto_disponible() {
        return monto_disponible;
    }

    public void setMonto_disponible(Double monto_disponible) {
        this.monto_disponible = monto_disponible;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
    
}
