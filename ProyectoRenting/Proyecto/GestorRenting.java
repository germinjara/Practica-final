import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class GestorRenting {

    private final ArrayList<ObjCliente> vectorClientes;
    private final ArrayList<ObjVehiculo> vectorVehiculos;
    private final ArrayList<ObjContratoRenting>  vectorContratos;

    private final Stack<ObjContratoRenting> pilaHistorial;
    private final Queue<ObjVehiculo> colaVehiculos;

    private int contadorContrato;

    public GestorRenting() {
        vectorClientes   = new ArrayList<>();
        vectorVehiculos  = new ArrayList<>();
        vectorContratos  = new ArrayList<>();
        pilaHistorial    = new Stack<>();
        colaVehiculos    = new LinkedList<>();
        contadorContrato = 1;
    }

    public boolean registrarCliente(ObjCliente cliente) {
        try {
            if (buscarClientePorCedula(cliente.getCedula()) != null) {
                System.out.println("***Ya existe un cliente con cedula " + cliente.getCedula());
                return false;
            }
            vectorClientes.add(cliente);
            System.out.println("Cliente registrado exitosamente");
            return true;
        } catch (Exception e) {
            System.out.println("***No se pudo registrar el cliente: " + e.getMessage());
            return false;
        }
    }

    public boolean modificarCliente(String cedula, String nuevoTelefono, String nuevaDireccion, String nuevaLicencia) {
        try {
            ObjCliente c = buscarClientePorCedula(cedula);
            if (c == null) {
                System.out.println("***No se encontro cliente con cedula: " + cedula);
                return false;
            }
            c.setTelefono(nuevoTelefono);
            c.setDireccion(nuevaDireccion);
            c.setLicenciaConduccion(nuevaLicencia);
            System.out.println("Cliente actualizado");
            return true;
        } catch (Exception e) {
            System.out.println("***No se pudo modificar el cliente: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarCliente(String cedula) {
        try {
            ObjCliente c = buscarClientePorCedula(cedula);
            if (c == null) {
                System.out.println("***No se encontro cliente con cedula: " + cedula);
                return false;
            }
            if (clienteTieneContratoActivo(cedula)) {
                System.out.println("***El cliente tiene un contrato activo, finalicelo primero");
                return false;
            }
            vectorClientes.remove(c);
            vectorContratos.removeIf(ct -> ct.getCedulaCliente().equals(cedula));
            pilaHistorial.removeIf(ct -> ct.getCedulaCliente().equals(cedula));
            System.out.println("Cliente eliminado y datos sincronizados");
            return true;
        } catch (Exception e) {
            System.out.println("***No se pudo eliminar el cliente: " + e.getMessage());
            return false;
        }
    }

    public ObjCliente buscarClientePorCedula(String cedula) {
        for (ObjCliente c : vectorClientes) {
            if (c.getCedula().equalsIgnoreCase(cedula)) return c;
        }
        return null;
    }

    public ObjCliente buscarClientePorLicencia(String licencia) {
        for (ObjCliente c : vectorClientes) {
            if (c.getLicenciaConduccion().equalsIgnoreCase(licencia)) return c;
        }
        return null;
    }

    public ArrayList<ObjCliente> getVectorClientes() {
        return vectorClientes;
    }

    public boolean registrarVehiculo(ObjVehiculo v) {
        try {
            if (buscarVehiculoPorPlaca(v.getPlaca()) != null) {
                System.out.println("***Ya existe un vehiculo con placa " + v.getPlaca());
                return false;
            }
            vectorVehiculos.add(v);
            colaVehiculos.offer(v);
            System.out.println("Vehiculo registrado exitosamente");
            return true;
        } catch (Exception e) {
            System.out.println("***No se pudo registrar el vehiculo: " + e.getMessage());
            return false;
        }
    }

    public boolean modificarVehiculo(String placa, float nuevoPrecio, String nuevoEstado) {
        try {
            ObjVehiculo v = buscarVehiculoPorPlaca(placa);
            if (v == null) {
                System.out.println("***No se encontro vehiculo con placa: " + placa);
                return false;
            }
            if (v.getEstado().equals("alquilado")) {
                System.out.println("***El vehiculo esta actualmente alquilado y no se puede modificar");
                return false;
            }
            v.setPrecioDiario(nuevoPrecio);
            v.setEstado(nuevoEstado);
            System.out.println("Vehiculo actualizado");
            return true;
        } catch (Exception e) {
            System.out.println("***No se pudo modificar el vehiculo: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarVehiculo(String placa) {
        try {
            ObjVehiculo v = buscarVehiculoPorPlaca(placa);
            if (v == null) {
                System.out.println("***No se encontro vehiculo con placa: " + placa);
                return false;
            }
            if (v.getEstado().equals("alquilado")) {
                System.out.println("***No se puede eliminar un vehiculo alquilado");
                return false;
            }
            vectorVehiculos.remove(v);
            colaVehiculos.removeIf(cv -> cv.getPlaca().equals(placa));
            vectorContratos.removeIf(ct -> ct.getPlacaVehiculo().equals(placa));
            pilaHistorial.removeIf(ct -> ct.getPlacaVehiculo().equals(placa));
            System.out.println("Vehiculo eliminado y datos sincronizados");
            return true;
        } catch (Exception e) {
            System.out.println("***No se pudo eliminar el vehiculo: " + e.getMessage());
            return false;
        }
    }

    public ObjVehiculo buscarVehiculoPorPlaca(String placa) {
        for (ObjVehiculo v : vectorVehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) return v;
        }
        return null;
    }

    public ArrayList<ObjVehiculo> getVectorVehiculos() {
        return vectorVehiculos;
    }

    public boolean registrarContrato(ObjContratoRenting contrato) {
        try {
            ObjCliente cliente = buscarClientePorCedula(contrato.getCedulaCliente());
            if (cliente == null) {
                System.out.println("***No existe cliente con cedula: " + contrato.getCedulaCliente());
                return false;
            }

            if (clienteTieneContratoActivo(contrato.getCedulaCliente())) {
                System.out.println("***El cliente ya tiene un contrato activo");
                System.out.println("Debe finalizar el contrato actual antes de registrar uno nuevo");
                return false;
            }

            ObjVehiculo vehiculo = buscarVehiculoPorPlaca(contrato.getPlacaVehiculo());
            if (vehiculo == null) {
                System.out.println("***No existe vehiculo con placa: " + contrato.getPlacaVehiculo());
                return false;
            }
            if (vehiculo.getEstado().equals("alquilado")) {
                System.out.println("***El vehiculo esta actualmente alquilado");
                return false;
            }

            contrato.setIdContrato("CAR" + String.format("%02d", contadorContrato++));
            float valorTotal = vehiculo.getPrecioDiario() * contrato.getTotalDias();
            contrato.setValorTotal(valorTotal);
            vehiculo.setEstado("alquilado");
            vectorContratos.add(contrato);
            System.out.println("Contrato registrado: " + contrato.getIdContrato());
            System.out.printf(" Valor total calculado: $%.2f%n", valorTotal);
            return true;
        } catch (Exception e) {
            System.out.println("***No se pudo registrar el contrato: " + e.getMessage());
            return false;
        }
    }

    public boolean modificarContrato(String idContrato, String nuevaFechaInicio, String nuevaFechaFin, int nuevosDias) {
        try {
            ObjContratoRenting ct = buscarContratoPorId(idContrato);
            if (ct == null) {
                System.out.println("***No se encontro contrato: " + idContrato);
                return false;
            }
            if (!ct.getActivo()) {
                System.out.println("***El contrato ya fue finalizado y no puede modificarse");
                return false;
            }
            ObjVehiculo v = buscarVehiculoPorPlaca(ct.getPlacaVehiculo());
            ct.setFechaInicio(nuevaFechaInicio);
            ct.setFechaFin(nuevaFechaFin);
            ct.setTotalDias(nuevosDias);
            if (v != null) {
                ct.setValorTotal(v.getPrecioDiario() * nuevosDias);
            }
            System.out.println("Contrato actualizado");
            return true;
        } catch (Exception e) {
            System.out.println("***No se pudo modificar el contrato: " + e.getMessage());
            return false;
        }
    }

    public boolean finalizarContrato(String idContrato) {
        try {
            ObjContratoRenting ct = buscarContratoPorId(idContrato);
            if (ct == null) {
                System.out.println("***No se encontro contrato: " + idContrato);
                return false;
            }
            if (!ct.getActivo()) {
                System.out.println("***Este contrato ya fue finalizado anteriormente");
                return false;
            }
            ObjVehiculo v = buscarVehiculoPorPlaca(ct.getPlacaVehiculo());
            if (v != null) v.setEstado("disponible");
            ct.setActivo(false);
            pilaHistorial.push(ct);
            System.out.println("Contrato finalizado, vehiculo " + ct.getPlacaVehiculo() + " disponible");
            return true;
        } catch (Exception e) {
            System.out.println("***No se pudo finalizar el contrato: " + e.getMessage());
            return false;
        }
    }

    public ObjContratoRenting buscarContratoPorId(String idContrato) {
        for (ObjContratoRenting ct : vectorContratos) {
            if (ct.getIdContrato().equalsIgnoreCase(idContrato)) return ct;
        }
        return null;
    }

    public boolean hayContratosActivos() {
        for (ObjContratoRenting ct : vectorContratos) {
            if (ct.getActivo()) return true;
        }
        return false;
    }

    public void listarContratosActivos() {
        System.out.println(" [Contratos activos:]");
        for (ObjContratoRenting ct : vectorContratos) {
            if (ct.getActivo()) {
                System.out.println("    -> " + ct.getIdContrato()
                    + " | Cliente: " + ct.getCedulaCliente()
                    + " | Placa: " + ct.getPlacaVehiculo()
                    + " | Dias: " + ct.getTotalDias());
            }
        }
    }

    private boolean clienteTieneContratoActivo(String cedula) {
        for (ObjContratoRenting ct : vectorContratos) {
            if (ct.getCedulaCliente().equals(cedula) && ct.getActivo()) return true;
        }
        return false;
    }

    public void imprimirInforme() {
        System.out.println("INFORME GENERAL DEL SISTEMA");
        System.out.println("==========================================");
        imprimirInforme(vectorClientes);
        imprimirInformeVehiculos(vectorVehiculos);
        imprimirColaVehiculos();
        imprimirInformeContratos();
        imprimirResumenFinanciero();
    }

    public void imprimirInforme(ArrayList<ObjCliente> clientes) {
        System.out.println("\n=== CLIENTES REGISTRADOS (" + clientes.size() + ") ===");
        if (clientes.isEmpty()) {
            System.out.println("(Sin clientes registrados)");
            return;
        }
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println("\n  [" + (i + 1) + "]");
            System.out.println(clientes.get(i));
        }
    }

    public void imprimirInformeVehiculos(ArrayList<ObjVehiculo> vehiculos) {
        System.out.println("\n=== VEHICULOS REGISTRADOS (" + vehiculos.size() + ") ===");
        if (vehiculos.isEmpty()) {
            System.out.println(" (Sin vehiculos registrados)");
            return;
        }
        for (int i = 0; i < vehiculos.size(); i++) {
            System.out.println("\n  [" + (i + 1) + "]");
            System.out.println(vehiculos.get(i));
        }
    }

    public void imprimirInforme(ObjCliente cliente) {
        System.out.println("\n--- DETALLE CLIENTE ---");
        System.out.println(cliente);
    }

    public void imprimirInforme(ObjVehiculo vehiculo) {
        System.out.println("\n--- DETALLE VEHICULO ---");
        System.out.println(vehiculo);
    }

    public void imprimirInforme(ObjContratoRenting contrato) {
        System.out.println("\n--- DETALLE CONTRATO ---");
        System.out.println(contrato);
    }

    private void imprimirInformeContratos() {
        System.out.println("\n=== CONTRATOS ACTIVOS ===");
        boolean hayActivos = false;
        for (ObjContratoRenting ct : vectorContratos) {
            if (ct.getActivo()) {
                System.out.println(ct);
                System.out.println("==========================================");
                hayActivos = true;
            }
        }
        if (!hayActivos) System.out.println(" (Sin contratos activos)");

        System.out.println("\n===CONTRATOS FINALIZADOS===");
        if (pilaHistorial.isEmpty()) {
            System.out.println(" (Sin contratos finalizados aun)");
        } else {
            Stack<ObjContratoRenting> copia = new Stack<>();
            copia.addAll(pilaHistorial);
            int num = copia.size();
            while (!copia.isEmpty()) {
                System.out.println("\n [Historial " + num-- + "]");
                System.out.println(copia.pop());
            }
        }
    }

    private void imprimirResumenFinanciero() {
        float totalGenerado = 0;
        float totalActivo   = 0;
        for (ObjContratoRenting ct : vectorContratos) {
            if (ct.getActivo()) totalActivo += ct.getValorTotal();
        }
        for (ObjContratoRenting ct : pilaHistorial) {
            totalGenerado += ct.getValorTotal();
        }
        System.out.println("\n=== RESUMEN FINANCIERO ===");
        System.out.printf(" Ingresos por contratos activos    : $%.2f%n", totalActivo);
        System.out.printf(" Ingresos por contratos finalizados: $%.2f%n", totalGenerado);
        System.out.printf(" Total generado                    : $%.2f%n", totalActivo + totalGenerado);
    }

    private void imprimirColaVehiculos() {
        System.out.println("\n=== COLA DE VEHICULOS===");
        if (colaVehiculos.isEmpty()) {
            System.out.println(" (Sin vehiculos en el sistema)");
            return;
        }
        int pos = 1;
        for (ObjVehiculo v : colaVehiculos) {
            System.out.println("  [" + pos++ + "] Placa: " + v.getPlaca()
                + " | " + v.getTipoVehiculo()
                + " " + v.getMarca()
                + " | Estado: " + v.getEstado());
        }
    }
}
