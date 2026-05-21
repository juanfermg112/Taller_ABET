import java.util.ArrayList;

public class GestorAvenger {

    private ArrayList<Avenger> listaAvengers;

    public GestorAvenger() {
        this.listaAvengers = new ArrayList<>();
    }


    public boolean registrarAvenger(Avenger nuevo) {
        if (buscarPorId(nuevo.getId()) != null) {
            return false;
        }
        listaAvengers.add(nuevo);
        return true; // Registro exitoso
    }

    public void ordenarPorIdBurbuja() {
        int n = listaAvengers.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (listaAvengers.get(j).getId().compareToIgnoreCase(listaAvengers.get(j + 1).getId()) > 0) {
                    Avenger temporal = listaAvengers.get(j);
                    listaAvengers.set(j, listaAvengers.get(j + 1));
                    listaAvengers.set(j + 1, temporal);
                }
            }
        }
    }

    public Avenger buscarPorId(String id) {
        ordenarPorIdBurbuja();

        int inicio = 0;
        int fin = listaAvengers.size() - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            Avenger avengerMedio = listaAvengers.get(medio);

            int comparacion = avengerMedio.getId().compareToIgnoreCase(id);

            if (comparacion == 0) {
                return avengerMedio; // ¡Lo encontró!
            }

            if (comparacion < 0) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return null;
    }


    public boolean modificarAvenger(String id, String nuevoNombre, String nuevaMision, int nuevaPeligrosidad, double nuevoPago) {
        Avenger encontrado = buscarPorId(id);
        if (encontrado != null) {
            encontrado.setNombre(nuevoNombre);
            encontrado.setMision(nuevaMision);
            encontrado.setPeligrosidad(nuevaPeligrosidad);
            encontrado.setPagoMensual(nuevoPago);
            return true;
        }
        return false;
    }


    public ArrayList<Avenger> getListaAvengers() {
        return this.listaAvengers;
    }



    public double calcularFondoHeroes(Avenger avenger) {
        return avenger.getPagoMensual() * 0.08;
    }


    public double calcularImpuestoMensual(Avenger avenger) {
        double pagoAnual = avenger.getPagoMensual() * 12;
        double impuestoAnual = 0.0;

        if (pagoAnual > 200000) {
            impuestoAnual = (pagoAnual - 200000) * 0.30;
        } else if (pagoAnual > 100000) {
            impuestoAnual = (pagoAnual - 100000) * 0.20;
        } else if (pagoAnual > 50000) {
            impuestoAnual = (pagoAnual - 50000) * 0.10;
        } else {
            impuestoAnual = 0.0;
        }

        return impuestoAnual / 12;
    }

    public double calcularPagoNeto(Avenger avenger) {
        double fondo = calcularFondoHeroes(avenger);
        double impuesto = calcularImpuestoMensual(avenger);
        return avenger.getPagoMensual() - fondo - impuesto;
    }


    public void cargarDatosPrueba() {
        registrarAvenger(new Avenger("A01", "Steve Rogers", "Liderazgo Tactico", 4, 8000));
        registrarAvenger(new Avenger("A02", "Peter Parker", "Patrullaje Urbano", 3, 4000));
        registrarAvenger(new Avenger("A03", "Tony Stark", "Innovacion y Combate", 5, 25000));
    }

    public boolean modificarAvenger(String idViejo, String idNuevo, String nuevoNombre, String nuevaMision, int nuevaPeligrosidad, double nuevoPago) {
        Avenger encontrado = buscarPorId(idViejo);

        if (encontrado != null) {
            if (!idViejo.equalsIgnoreCase(idNuevo) && buscarPorId(idNuevo) != null) {
                return false; // Conflicto de IDs, se rechaza la edición
            }

            encontrado = buscarPorId(idViejo);

            encontrado.setId(idNuevo);
            encontrado.setNombre(nuevoNombre);
            encontrado.setMision(nuevaMision);
            encontrado.setPeligrosidad(nuevaPeligrosidad);
            encontrado.setPagoMensual(nuevoPago);
            return true;
        }
        return false;
    }
}