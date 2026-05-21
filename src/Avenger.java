public class Avenger {

    private String id;
    private String nombre;
    private String mision;
    private int peligrosidad;
    private double pagoMensual;


    public Avenger() {
    }

    public Avenger(String id, String nombre, String mision, int peligrosidad, double pagoMensual) {
        this.id = id;
        this.nombre = nombre;
        this.mision = mision;
        this.peligrosidad = peligrosidad;
        this.pagoMensual = pagoMensual;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMision() {
        return mision;
    }

    public void setMision(String mision) {
        this.mision = mision;
    }

    public int getPeligrosidad() {
        return peligrosidad;
    }

    public void setPeligrosidad(int peligrosidad) {
        this.peligrosidad = peligrosidad;
    }

    public double getPagoMensual() {
        return pagoMensual;
    }

    public void setPagoMensual(double pagoMensual) {
        this.pagoMensual = pagoMensual;
    }

    @Override
    public String toString() {
        return "Avenger{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", mision='" + mision + '\'' +
                ", peligrosidad=" + peligrosidad +
                ", pagoMensual=" + pagoMensual +
                '}';
    }

}