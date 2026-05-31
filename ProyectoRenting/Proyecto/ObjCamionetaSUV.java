public class ObjCamionetaSUV extends ObjVehiculo {

    private String traccion;
    private float capacidadMaletero;

    public ObjCamionetaSUV() {
        super();
    }

    @Override
    public String getTipoVehiculo() {
        return "Camioneta SUV";
    }

    public String getTraccion() {
        return traccion;
    }

    public void setTraccion(String traccion) {
        this.traccion = traccion;
    }

    public float getCapacidadMaletero() {
        return capacidadMaletero;
    }

    public void setCapacidadMaletero(float capacidadMaletero) {
        this.capacidadMaletero = capacidadMaletero;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            ",%n  Traccion     : %s,%n" +
            "  Maletero     : %.1f L",
            traccion, capacidadMaletero
        );
    }

}
