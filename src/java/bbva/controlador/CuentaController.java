package bbva.controlador;

import bbva.dao.CuentaDAO;
import bbva.modelo.Cajero;
import bbva.modelo.Cuenta;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Omar Eduardo Cordero Padierna
 */
public class CuentaController {

    public List<Cuenta> getAllCuentas() throws SQLException {
        return CuentaDAO.getAccounts();
    }

    public List<Cajero> getAllCajero() throws SQLException {
        return CuentaDAO.getATM();
    }
    
    public void retirarDinero(String tarjeta, String nip, Double monto) throws SQLException {
        CuentaDAO.withDrawMoney(tarjeta, nip, monto);
    }
}
