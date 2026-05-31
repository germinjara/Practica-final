public class ObjCarroSedan extends ObjVehiculo {

    private String tipoCombustible;
    private String transmision;

    public ObjCarroSedan() {
        super();
    }

    @Override
    public String getTipoVehiculo() {
        return "Carro Sedan";
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public String getTransmision() {
        return transmision;
    }

    public void setTransmision(String transmision) {
        this.transmision = transmision;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            ",%n  Combustible  : %s,%n" +
            "  Transmision  : %s",
            tipoCombustible, transmision
        );
    }

}
