import java.util.Scanner;

public class Menu {

    private final GestorRenting gestor;
    private final Validaciones val;
    private final Scanner sc;

    public Menu(GestorRenting gestor, Validaciones validaciones, Scanner sc) {
        this.gestor = gestor;
        this.val    = validaciones;
        this.sc     = sc;
    }

    public static void iniciar() {
        Scanner sc = null;
        try {
            sc = new Scanner(System.in);
            Validaciones val = new Validaciones(sc);
            GestorRenting gestor = new GestorRenting();
            Menu vista = new Menu(gestor, val, sc);
            vista.menuPrincipal();
        } catch (IllegalStateException e) {
            System.out.println("***El flujo de entrada fue cerrado inesperadamente: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("***Fallodel sistema: " + e.getMessage());
        } finally {
            if (sc != null) {
                try { sc.close(); } catch (Exception ignored) {}
            }
        }
    }

    public void menuPrincipal() {
        while (true) {
            System.out.println(" SISTEMA DE RENTING DE CARRITOS ");
            System.out.println("==========================================");
            System.out.println(" 1. Gestion de clientes");
            System.out.println(" 2. Gestion de vehiculos");
            System.out.println(" 3. Gestion de contratos de renting");
            System.out.println(" 4. Imprimir informe general");
            System.out.println(" 5. Salir del sistema");
            System.out.println("==========================================");

            int opcion = val.leerOpcionMenu(1, 5);
            switch (opcion) {
                case 1: menuClientes();  break;
                case 2: menuVehiculos(); break;
                case 3: menuContratos(); break;
                case 4: gestor.imprimirInforme(); break;
                case 5:
                    System.out.println("\n Hasta luego, fue un placer\n");
                    return;
            }
        }
    }

    // ===================== MENU CLIENTES =====================

    private void menuClientes() {
        while (true) {
            System.out.println(" GESTION DE CLIENTES ");
            System.out.println("==========================================");
            System.out.println(" 1. Registrar cliente");
            System.out.println(" 2. Modificar cliente");
            System.out.println(" 3. Eliminar cliente");
            System.out.println(" 4. Buscar cliente");
            System.out.println(" 5. Volver al menu principal");
            System.out.println("==========================================");

            int opcion = val.leerOpcionMenu(1, 5);
            switch (opcion) {
                case 1: formRegistrarCliente();  break;
                case 2: formModificarCliente();  break;
                case 3: formEliminarCliente();   break;
                case 4: formBuscarCliente();     break;
                case 5:
                    System.out.println("\n Volviendo al menu principal...\n");
                    return;
            }
        }
    }

    private void formRegistrarCliente() {
        System.out.println("\n === Registrar Cliente ===");
        System.out.println("(ingrese 0 para cancelar y volver al menu)");
        try {
            ObjCliente c = new ObjCliente();
            c.setCedula(leerCedulaNueva());
            c.setNombre(val.leerSoloLetras("Nombre"));
            c.setApellido(val.leerSoloLetras("Apellido"));
            c.setTelefono(val.leerTelefono("Telefono"));
            c.setDireccion(val.leerAlfanumerico("Direccion"));
            c.setLicenciaConduccion(leerLicenciaNueva());
            gestor.registrarCliente(c);
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error en formulario de cliente: " + e.getMessage());
        }
    }

    private void formModificarCliente() {
        System.out.println("\n === Modificar Cliente ===");
        System.out.println("(ingrese 0 para cancelar y volver al menu)");
        try {
            ObjCliente cliente = buscarClienteExistente();
            String telefono  = val.leerTelefono("Nuevo telefono");
            String direccion = val.leerAlfanumerico("Nueva direccion");
            String licencia  = val.leerLicencia("Nueva licencia");
            gestor.modificarCliente(cliente.getCedula(), telefono, direccion, licencia);
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al modificar cliente: " + e.getMessage());
        }
    }

    private void formEliminarCliente() {
        System.out.println("\n === Eliminar Cliente ===");
        System.out.println("(Ingrese 0 para cancelar y volver al menu)");
        try {
            ObjCliente cliente = buscarClienteExistente();
            gestor.eliminarCliente(cliente.getCedula());
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al eliminar cliente: " + e.getMessage());
        }
    }

    private void formBuscarCliente() {
        System.out.println("\n === Buscar Cliente ===");
        System.out.println("(Ingrese 0 para cancelar y volver al menu)");
        try {
            ObjCliente c = buscarClienteExistente();
            gestor.imprimirInforme(c);
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al buscar cliente: " + e.getMessage());
        }
    }

    // ===================== MENU VEHICULOS =====================

    private void menuVehiculos() {
        while (true) {
            System.out.println("=== GESTION DE VEHICULOS ===");
            System.out.println("==========================================");
            System.out.println(" 1. Registrar vehiculo");
            System.out.println(" 2. Modificar vehiculo");
            System.out.println(" 3. Eliminar vehiculo");
            System.out.println(" 4. Buscar vehiculo");
            System.out.println(" 5. Volver al menu principal");
            System.out.println("==========================================");

            int opcion = val.leerOpcionMenu(1, 5);
            switch (opcion) {
                case 1: formRegistrarVehiculo(); break;
                case 2: formModificarVehiculo(); break;
                case 3: formEliminarVehiculo();  break;
                case 4: formBuscarVehiculo();    break;
                case 5:
                    System.out.println("\n Volviendo al menu principal...\n");
                    return;
            }
        }
    }

    private void formRegistrarVehiculo() {
        System.out.println("\n ==== Registrar Vehiculo ====");
        System.out.println("(ingrese 0 para cancelar y volver al menu)");
        try {
            System.out.println(" Tipo de vehiculo:");
            System.out.println(" 1. Carro Sedan");
            System.out.println(" 2. Camioneta SUV");
            int tipo = val.leerOpcionMenu(1, 2);
            if (tipo == 1) formRegistrarSedan();
            else           formRegistrarSUV();
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al registrar vehiculo: " + e.getMessage());
        }
    }

    private void formRegistrarSedan() {
        System.out.println("\n ==== Registrar Carro Sedan ====");
        ObjCarroSedan s = new ObjCarroSedan();
        s.setPlaca(leerPlacaNueva());
        s.setMarca(val.leerSoloLetras("Marca"));
        s.setModelo(val.leerModelo("Modelo"));
        s.setPrecioDiario((float) val.leerDoublePositivo("Precio diario $$$"));
        s.setEstado("disponible");

        System.out.println(" Tipo de combustible:");
        System.out.println(" 1. Gasolina");
        System.out.println(" 2. Diesel");
        System.out.println(" 3. Electrico");
        int opCombustible = val.leerOpcionMenu(1, 3);
        String[] combustibles = {"gasolina", "diesel", "electrico"};
        s.setTipoCombustible(combustibles[opCombustible - 1]);

        System.out.println(" Transmision:");
        System.out.println(" 1. Automatica");
        System.out.println(" 2. Manual");
        int opTransmision = val.leerOpcionMenu(1, 2);
        String[] transmisiones = {"automatica", "manual"};
        s.setTransmision(transmisiones[opTransmision - 1]);

        gestor.registrarVehiculo(s);
    }

    private void formRegistrarSUV() {
        System.out.println("\n ==== Registrar Camioneta SUV ====");
        ObjCamionetaSUV suv = new ObjCamionetaSUV();
        suv.setPlaca(leerPlacaNueva());
        suv.setMarca(val.leerSoloLetras("Marca"));
        suv.setModelo(val.leerModelo("Modelo"));
        suv.setPrecioDiario((float) val.leerDoublePositivo("Precio diario $$$"));
        suv.setEstado("disponible");

        System.out.println(" Traccion:");
        System.out.println(" 1. 4x2");
        System.out.println(" 2. 4x4");
        int opTraccion = val.leerOpcionMenu(1, 2);
        String[] tracciones = {"4x2", "4x4"};
        suv.setTraccion(tracciones[opTraccion - 1]);
        suv.setCapacidadMaletero((float) val.leerDoublePositivo("Capacidad del maletero en litros"));

        gestor.registrarVehiculo(suv);
    }

    private void formModificarVehiculo() {
        System.out.println("\n === Modificar Vehiculo ===");
        System.out.println("(ingrese 0 para cancelar y volver al menu)");
        try {
            ObjVehiculo vehiculo = buscarVehiculoExistente();
            float precio = (float) val.leerDoublePositivo("Nuevo precio diario$$$");
            System.out.println(" Nuevo estado del vehiculo:");
            System.out.println("  1. Disponible");
            System.out.println("  2. Alquilado");
            int opEstado = val.leerOpcionMenu(1, 2);
            String estado = (opEstado == 1) ? "disponible" : "alquilado";
            gestor.modificarVehiculo(vehiculo.getPlaca(), precio, estado);
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al modificar vehiculo: " + e.getMessage());
        }
    }

    private void formEliminarVehiculo() {
        System.out.println("\n === Eliminar Vehiculo ===");
        System.out.println("(Ingrese 0 para cancelar y volver al menu)");
        try {
            ObjVehiculo vehiculo = buscarVehiculoExistente();
            gestor.eliminarVehiculo(vehiculo.getPlaca());
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al eliminar vehiculo: " + e.getMessage());
        }
    }

    private void formBuscarVehiculo() {
        System.out.println("\n === Buscar Vehiculo ===");
        System.out.println("(Ingrese 0 para cancelar y volver al menu)");
        try {
            ObjVehiculo v = buscarVehiculoExistente();
            gestor.imprimirInforme(v);
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al buscar vehiculo: " + e.getMessage());
        }
    }

    // ===================== MENU CONTRATOS =====================

    private void menuContratos() {
        while (true) {
            System.out.println("GESTION DE CONTRATOS DE RENTING ");
            System.out.println("==========================================");
            System.out.println(" 1. Registrar nuevo contrato");
            System.out.println(" 2. Modificar contrato");
            System.out.println(" 3. Finalizar contrato");
            System.out.println(" 4. Buscar contrato");
            System.out.println(" 5. Volver al menu principal");
            System.out.println("==========================================");

            int opcion = val.leerOpcionMenu(1, 5);
            switch (opcion) {
                case 1: formRegistrarContrato(); break;
                case 2: formModificarContrato(); break;
                case 3: formFinalizarContrato(); break;
                case 4: formBuscarContrato();    break;
                case 5:
                    System.out.println("\n Volviendo al menu principal...\n");
                    return;
            }
        }
    }

    private void formRegistrarContrato() {
        System.out.println("\n === Registrar Nuevo Contrato ===");
        System.out.println("(ingrese 0 para cancelar y volver al menu)");
        try {
            System.out.println("[Vehiculos disponibles:]");
            boolean hayDisponibles = false;
            for (ObjVehiculo v : gestor.getVectorVehiculos()) {
                if (v.getEstado().equals("disponible")) {
                    System.out.println("    -> Placa: " + v.getPlaca()
                        + " | " + v.getTipoVehiculo()
                        + " " + v.getMarca()
                        + " | $" + v.getPrecioDiario() + "/dia");
                    hayDisponibles = true;
                }
            }
            if (!hayDisponibles) {
                System.out.println("***No hay vehiculos disponibles en este momento");
                return;
            }

            ObjCliente clienteContrato = buscarClienteExistente();
            ObjContratoRenting ct = new ObjContratoRenting();
            ct.setCedulaCliente(clienteContrato.getCedula());
            ct.setPlacaVehiculo(val.leerPlaca("Placa del vehiculo"));
            ct.setFechaInicio(val.leerFecha("Fecha de inicio"));
            ct.setFechaFin(val.leerFecha("Fecha de fin"));
            ct.setTotalDias(val.leerEnteroPositivo("Total de dias"));
            gestor.registrarContrato(ct);
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al registrar contrato: " + e.getMessage());
        }
    }

    private void formModificarContrato() {
        System.out.println("\n === Modificar Contrato ===");
        System.out.println("(ingrese 0 para cancelar y volver al menu)");
        try {
            if (!gestor.hayContratosActivos()) {
                System.out.println("***No hay contratos activos en el sistema");
                return;
            }
            gestor.listarContratosActivos();
            String id     = buscarContratoExistente();
            String fechaI = val.leerFecha("Nueva fecha de inicio");
            String fechaF = val.leerFecha("Nueva fecha de fin");
            int dias      = val.leerEnteroPositivo("Nuevo total de dias");
            gestor.modificarContrato(id, fechaI, fechaF, dias);
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al modificar contrato: " + e.getMessage());
        }
    }

    private void formFinalizarContrato() {
        System.out.println("\n === Finalizar Contrato ===");
        System.out.println("(Ingrese 0 para cancelar y volver al menu)");
        try {
            if (!gestor.hayContratosActivos()) {
                System.out.println("***No hay contratos activos en el sistema");
                return;
            }
            gestor.listarContratosActivos();
            String id = buscarContratoExistente();
            gestor.finalizarContrato(id);
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al finalizar contrato: " + e.getMessage());
        }
    }

    private void formBuscarContrato() {
        System.out.println("\n === Buscar Contrato ===");
        System.out.println("(Ingrese 0 para cancelar y volver al menu)");
        try {
            if (!gestor.hayContratosActivos()) {
                System.out.println("***No hay contratos activos en el sistema");
                return;
            }
            gestor.listarContratosActivos();
            String id = buscarContratoExistente();
            gestor.imprimirInforme(gestor.buscarContratoPorId(id));
        } catch (Validaciones.CancelacionException e) {
            System.out.println("Operacion cancelada, volviendo al menu\n");
        } catch (Exception e) {
            System.out.println("***Error al buscar contrato: " + e.getMessage());
        }
    }

    // ===================== HELPERS DE BUSQUEDA =====================

    private ObjCliente buscarClienteExistente() {
        String cedula = val.leerCedula("Cedula del cliente");
        ObjCliente c = gestor.buscarClientePorCedula(cedula);
        if (c == null) {
            System.out.println("***No se encontro ningun cliente con esa cedula, intente de nuevo");
            return buscarClienteExistente();
        }
        return c;
    }

    private ObjVehiculo buscarVehiculoExistente() {
        System.out.print("  Placa del vehiculo: ");
        String entrada = sc.nextLine().trim();
        if (entrada.equals("0")) throw new Validaciones.CancelacionException();
        String placa = entrada.toUpperCase();
        if (!placa.matches("[A-Z]{3}\\d{3}")) {
            System.out.println("***Formato incorrecto, use el formato colombiano, intente de nuevo");
            return buscarVehiculoExistente();
        }
        ObjVehiculo v = gestor.buscarVehiculoPorPlaca(placa);
        if (v == null) {
            System.out.println("***No se encontro ningun vehiculo con esa placa, intente de nuevo");
            return buscarVehiculoExistente();
        }
        return v;
    }

    private String buscarContratoExistente() {
        String id = val.leerAlfanumerico("ID del contrato");
        if (gestor.buscarContratoPorId(id) == null) {
            System.out.println("***No se encontro ningun contrato con el ID " + id + ", intente de nuevo");
            return buscarContratoExistente();
        }
        return id;
    }

    private String leerCedulaNueva() {
        String cedula = val.leerCedula("Cedula");
        if (gestor.buscarClientePorCedula(cedula) != null) {
            System.out.println("***Ya existe un cliente registrado con la cedula " + cedula + ", intente con otra");
            return leerCedulaNueva();
        }
        return cedula;
    }

    private String leerPlacaNueva() {
        System.out.print("  Placa: ");
        String entrada = sc.nextLine().trim();
        if (entrada.equals("0")) throw new Validaciones.CancelacionException();
        String placa = entrada.toUpperCase();
        if (!placa.matches("[A-Z]{3}\\d{3}")) {
            System.out.println("***Formato incorrecto, use el formato colombiano, intente de nuevo");
            return leerPlacaNueva();
        }
        if (gestor.buscarVehiculoPorPlaca(placa) != null) {
            System.out.println("***Ya existe un vehiculo registrado con la placa " + placa + ", intente con otra");
            return leerPlacaNueva();
        }
        return placa;
    }

    private String leerLicenciaNueva() {
        String licencia = val.leerLicencia("Licencia de Conduccion");
        if (gestor.buscarClientePorLicencia(licencia) != null) {
            System.out.println("***Ya existe un cliente registrado con la licencia " + licencia + ", intente con otra");
            return leerLicenciaNueva();
        }
        return licencia;
    }
}
