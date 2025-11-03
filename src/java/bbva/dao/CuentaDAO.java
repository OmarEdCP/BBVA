
package bbva.dao;

import bbva.db.MySQL;
import bbva.modelo.Banco;
import bbva.modelo.Cajero;
import bbva.modelo.Cuenta;
import bbva.modelo.Usuario;
import com.mysql.cj.jdbc.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author swagc
 */
public class CuentaDAO {
public static List<Cuenta> getAccounts() throws SQLException {
        String sql = "select * from vw_getAllCuenta";
        MySQL connMysql = new MySQL();
        Connection conn = connMysql.open();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        List<Cuenta> listaCuenta = new ArrayList<>();
        while (rs.next()) {
            listaCuenta.add(fill(rs));
        }
        rs.close();
        connMysql.close();
        return listaCuenta;
}    

    public static List<Cajero> getATM() throws SQLException {
        String sql = "select * from vw_saldo_cajeros";
        MySQL connMysql = new MySQL();
        Connection conn = connMysql.open();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        List<Cajero> listaCajero = new ArrayList<>();
        while (rs.next()) {
            listaCajero.add(fillCajero(rs));
        }
        rs.close();
        connMysql.close();
        return listaCajero;
    }
    
     public static void withDrawMoney(String tarjeta, String nip, Double monto) throws SQLException {
        String query = "CALL sp_retirar_dinero(?,?,?,?)";
        Connection conn = null;
        CallableStatement cstm = null;
        MySQL connMysql = new MySQL();
        conn = connMysql.open();
        cstm = (CallableStatement) conn.prepareCall(query);
        cstm.setString(1, tarjeta);
        cstm.setString(2, nip);
        cstm.setDouble(3, monto);
        cstm.setInt(4, 1);

        cstm.execute();
        cstm.close();
        connMysql.close();
        conn.close();
    }

    public static Cajero fillCajero(ResultSet rs) throws SQLException {
        Banco b = new Banco();
        b.setNombre(rs.getString("banco"));
        Cajero c = new Cajero();
        c.setIdCajero(rs.getInt("idCajero"));
        c.setUbicacion(rs.getString("ubicacion"));
        c.setMonto_disponible(rs.getDouble("monto_disponible"));
        c.setId_banco(b);
        return c;
    }

    public static Cuenta fill(ResultSet rs) throws SQLException {
        Banco b = new Banco();
        b.setNombre(rs.getString("nombre_banco"));
        Usuario u = new Usuario();
        u.setNombre(rs.getString("nombre_usuario"));
        u.setId_banco(b);
        Cuenta c = new Cuenta();
        c.setNo_tarjeta(rs.getString("no_tarjeta"));
        c.setId_usuario(u);
        c.setSaldo(rs.getDouble("saldo"));
        c.setFecha_creacion(rs.getTimestamp("fecha_creacion"));
        return c;
    }
}
