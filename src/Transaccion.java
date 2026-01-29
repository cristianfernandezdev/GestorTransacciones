import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaccion {
    private String id;
    private LocalDateTime fecha;
    private String origen;
    private String destino;
    private BigDecimal monto;
    private String firma;

    public Transaccion(String id, LocalDateTime fecha, String origen,String destino, BigDecimal monto, String firma) {
        this.id = id;
        this.fecha = fecha;
        this.destino = destino;
        this.origen = origen;
        this.monto = monto;
        this.firma = firma;
    }


    public String getId() {
        return id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public String getFirma() {
        return firma;
    }

    @Override
    public String toString() {
        return "Transaccion{" +
                "id='" + id + '\'' +
                ", fecha=" + fecha +
                ", origen='" + origen + '\'' +
                ", destino='" + destino + '\'' +
                ", monto=" + monto +
                ", firma='" + firma + '\'' +
                "\n-----------------------------------------------";
    }
}