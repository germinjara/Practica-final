public abstract class ObjVehiculo {

    private String placa;
    private String marca;
    private int modelo;
    private float  precioDiario;
    private String estado;

    public ObjVehiculo() {
        this.estado = "disponible";
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public float getPrecioDiario() {
        return precioDiario;
    }

    public void setPrecioDiario(float precioDiario) {
        this.precioDiario = precioDiario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public abstract String getTipoVehiculo();

    @Override
    public String toString() {
        return String.format(
            "  Placa        : %s,%n" +
            "  Marca        : %s,%n" +
            "  Modelo       : %d,%n" +
            "  Precio/Dia   : $%.2f,%n" +
            "  Estado       : %s,%n" +
            "  Tipo         : %s",
            placa, marca, modelo, precioDiario, estado, getTipoVehiculo()
        );
    }
}
