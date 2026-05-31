public class ObjContratoRenting {

    private String idContrato;
    private String cedulaCliente;
    private String placaVehiculo;
    private String fechaInicio;
    private String fechaFin;
    private int totalDias;
    private float valorTotal;
    private Boolean activo;

    public ObjContratoRenting() {
        this.activo = Boolean.TRUE;
    }

    public String getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(String idContrato) {
        this.idContrato = idContrato;
    }

    public String getCedulaCliente() {
        return cedulaCliente;
    }

    public void setCedulaCliente(String cedulaCliente) {
        this.cedulaCliente = cedulaCliente;
    }

    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public int getTotalDias() {
        return totalDias;
    }

    public void setTotalDias(int totalDias) {
        this.totalDias = totalDias;
    }

    public float getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(float valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return String.format(
            "  ID Contrato  : %s,%n" +
            "  Cedula       : %s,%n" +
            "  Placa        : %s,%n" +
            "  Fecha Inicio : %s,%n" +
            "  Fecha Fin    : %s,%n" +
            "  Total Dias   : %d,%n" +
            "  Valor Total  : $%.2f,%n" +
            "  Estado       : %s",
            idContrato, cedulaCliente, placaVehiculo,
            fechaInicio, fechaFin, totalDias, valorTotal,
            activo ? "ACTIVO" : "FINALIZADO"
        );
    }

}
