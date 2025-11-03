package bbva.rest;

import bbva.controlador.CuentaController;
import bbva.modelo.Cajero;
import bbva.modelo.Cuenta;
import com.google.gson.Gson;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 *
 * @author Omar Eduardo Cordero Padierna
 */
@Path("cuenta")
public class CuentaRest extends Application {

    @Path("getAllCuenta")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllCuenta(@QueryParam("id") @DefaultValue("0") int id) {
        List<Cuenta> lista = null;
        Gson gson = new Gson();
        String out = null;
        CuentaController uc = null;
        try {
            uc = new CuentaController();
            lista = uc.getAllCuentas();

            out = gson.toJson(lista);
        } catch (Exception e) {
            e.printStackTrace();
            out = """
              {"result":"Error de servidor"}
              """;
        }
        return Response.ok(out).build();
    }
    
    @Path("getSaldoCajero")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSaldoCajero(@QueryParam("id") @DefaultValue("0") int id) {
        List<Cajero> lista = null;
        Gson gson = new Gson();
        String out = null;
        CuentaController uc = null;
        try {
            uc = new CuentaController();
            lista = uc.getAllCajero();

            out = gson.toJson(lista);
        } catch (Exception e) {
            e.printStackTrace();
            out = """
              {"result":"Error de servidor"}
              """;
        }
        return Response.ok(out).build();
    }
    
@Path("retiroCuenta")
@POST
@Produces(MediaType.APPLICATION_JSON)
public Response updateCuenta(
    @FormParam("tarjeta") @DefaultValue("") String tarjeta,
    @FormParam("monto") @DefaultValue("0") double monto,
    @FormParam("nip") @DefaultValue("") String nip
) {
    Gson gson = new Gson();
    CuentaController cuentaController = new CuentaController();
    String out;

    try {
        // Ejecutar lógica de retiro (no retorna nada)
        cuentaController.retirarDinero(tarjeta, nip, monto);

        out = """
            {"result": "Retiro exitoso"}
        """;

    } catch (Exception e) {
        e.printStackTrace();
        out = """
            {"result": "Error al realizar el retiro: %s"}
        """.formatted(e.getMessage().replace("\"", "\\\""));
    }

    return Response.ok(out, MediaType.APPLICATION_JSON).build();
}

}
