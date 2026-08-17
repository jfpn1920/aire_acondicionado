import java.util.Scanner;
public class aire_acondicionado {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] marcas = new String[10];
        String[] modelos = new String[10];
        String[] ubicaciones = new String[10];
        int[] capacidadesBTU = new int[10];
        double[] temperaturas = new double[10];
        double[] horasUso = new double[10];
        double[] consumos = new double[10];
        String[] fechasMantenimiento = new String[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //------------------------------------------//
        //--|menu_principal_de_aire_acondicionado|--//
        //------------------------------------------//
        do {
            System.out.println("menu principal de aire acondicionado");
            System.out.println("1) Registrar aire acondicionado");
            System.out.println("2) Editar aire acondicionado");
            System.out.println("3) Listar aires acondicionados");
            System.out.println("4) Buscar aire acondicionado");
            System.out.println("5) Eliminar aire acondicionado");
            System.out.println("6) Mostrar monitoreo");
            System.out.println("7) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //----------------------------------//
                //--|registrar_aire_acondicionado|--//
                //----------------------------------//
                case 1:
                    if (total >= marcas.length) {
                        System.out.println("No hay espacio para registrar mas equipos.");
                        break;
                    }
                    int id = total + 1;
                    System.out.println("registro del aire acondicionado");
                    System.out.println("id del equipo a registrar: " + id);
                    System.out.print("marca: ");
                    marcas[total] = entrada.nextLine();
                    System.out.print("modelo: ");
                    modelos[total] = entrada.nextLine();
                    System.out.print("ubicacion: ");
                    ubicaciones[total] = entrada.nextLine();
                    System.out.print("capacidad (BTU): ");
                    capacidadesBTU[total] = entrada.nextInt();
                    System.out.print("temperatura configurada (C): ");
                    temperaturas[total] = entrada.nextDouble();
                    System.out.print("horas de uso diario: ");
                    horasUso[total] = entrada.nextDouble();
                    System.out.print("consumo energetico (kWh): ");
                    consumos[total] = entrada.nextDouble();
                    entrada.nextLine();
                    System.out.print("fecha del ultimo mantenimiento: ");
                    fechasMantenimiento[total] = entrada.nextLine();
                    System.out.print("estado del equipo: ");
                    estados[total] = entrada.nextLine();
                    System.out.println("Aire acondicionado registrado correctamente.");
                    total++;
                    break;
                //-------------------------------//
                //--|editar_aire_acondicionado|--//
                //-------------------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen equipos registrados.");
                        break;
                    }
                    System.out.println("Datos de los aires acondicionados");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Marca: " + marcas[i] + " | Modelo: " + modelos[i] + " | Ubicacion: " + ubicaciones[i] + " | Capacidad: " + capacidadesBTU[i] + " BTU | Temperatura: " + temperaturas[i] + " C | Horas: " + horasUso[i] + " | Consumo: " + consumos[i] + " kWh | Mantenimiento: " + fechasMantenimiento[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del equipo: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato del aire acondicionado");
                        System.out.print("Nueva marca: ");
                        marcas[posicion] = entrada.nextLine();
                        System.out.print("Nuevo modelo: ");
                        modelos[posicion] = entrada.nextLine();
                        System.out.print("Nueva ubicacion: ");
                        ubicaciones[posicion] = entrada.nextLine();
                        System.out.print("Nueva capacidad (BTU): ");
                        capacidadesBTU[posicion] = entrada.nextInt();
                        System.out.print("Nueva temperatura configurada (C): ");
                        temperaturas[posicion] = entrada.nextDouble();
                        System.out.print("Nuevas horas de uso diario: ");
                        horasUso[posicion] = entrada.nextDouble();
                        System.out.print("Nuevo consumo energetico (kWh): ");
                        consumos[posicion] = entrada.nextDouble();
                        entrada.nextLine();
                        System.out.print("Nueva fecha del ultimo mantenimiento: ");
                        fechasMantenimiento[posicion] = entrada.nextLine();
                        System.out.print("Nuevo estado del equipo: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Aire acondicionado actualizado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------------------//
                //--|listar_aires_acondicionados|--//
                //---------------------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen equipos registrados.");
                    } else {
                        System.out.println("Lista de aires acondicionados");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Marca: " + marcas[i] + " | Modelo: " + modelos[i] + " | Ubicacion: " + ubicaciones[i] + " | Capacidad: " + capacidadesBTU[i] + " BTU | Temperatura: " + temperaturas[i] + " C | Horas: " + horasUso[i] + " | Consumo: " + consumos[i] + " kWh | Mantenimiento: " + fechasMantenimiento[i] + " | Estado: " + estados[i]);
                        }
                    }
                    break;
                //-------------------------------//
                //--|buscar_aire_acondicionado|--//
                //-------------------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen equipos registrados.");
                        break;
                    }
                    System.out.println("busqueda de aire acondicionado");
                    System.out.print("ingresa la id para buscar equipo: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos del equipo encontrado:");
                        System.out.println("ID: " + idBusqueda + " | Marca: " + marcas[posicion] + " | Modelo: " + modelos[posicion] + " | Ubicacion: " + ubicaciones[posicion] + " | Capacidad: " + capacidadesBTU[posicion] + " BTU | Temperatura: " + temperaturas[posicion] + " C | Horas: " + horasUso[posicion] + " | Consumo: " + consumos[posicion] + " kWh | Mantenimiento: " + fechasMantenimiento[posicion] + " | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------------------//
                //--|eliminar_aire_acondicionado|--//
                //---------------------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen equipos registrados.");
                        break;
                    }
                    System.out.println("Datos de los aires acondicionados");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Marca: " + marcas[i] + " | Modelo: " + modelos[i] + " | Ubicacion: " + ubicaciones[i] + " | Capacidad: " + capacidadesBTU[i] + " BTU | Temperatura: " + temperaturas[i] + " C | Horas: " + horasUso[i] + " | Consumo: " + consumos[i] + " kWh | Mantenimiento: " + fechasMantenimiento[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del equipo a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            marcas[i] = marcas[i + 1];
                            modelos[i] = modelos[i + 1];
                            ubicaciones[i] = ubicaciones[i + 1];
                            capacidadesBTU[i] = capacidadesBTU[i + 1];
                            temperaturas[i] = temperaturas[i + 1];
                            horasUso[i] = horasUso[i + 1];
                            consumos[i] = consumos[i + 1];
                            fechasMantenimiento[i] = fechasMantenimiento[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Aire acondicionado eliminado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //-----------------------//
                //--|mostrar_monitoreo|--//
                //-----------------------//
                case 6:
                    if (total == 0) {
                        System.out.println("No existen equipos registrados.");
                        break;
                    }
                    double consumoTotal = 0;
                    double temperaturaTotal = 0;
                    double horasTotal = 0;
                    double mayorConsumo = consumos[0];
                    int posicionMayorConsumo = 0;
                    int mayorCapacidad = capacidadesBTU[0];
                    int posicionMayorCapacidad = 0;
                    int activos = 0;
                    int mantenimiento = 0;
                    int otrosEstados = 0;
                    for (int i = 0; i < total; i++) {
                        consumoTotal += consumos[i];
                        temperaturaTotal += temperaturas[i];
                        horasTotal += horasUso[i];
                        if (consumos[i] > mayorConsumo) {
                            mayorConsumo = consumos[i];
                            posicionMayorConsumo = i;
                        }
                        if (capacidadesBTU[i] > mayorCapacidad) {
                            mayorCapacidad = capacidadesBTU[i];
                            posicionMayorCapacidad = i;
                        }
                        if (estados[i].equalsIgnoreCase("Activo")) {
                            activos++;
                        } else if (estados[i].equalsIgnoreCase("En mantenimiento")) {
                            mantenimiento++;
                        } else {
                            otrosEstados++;
                        }
                    }
                    double promedioTemperatura = temperaturaTotal / total;
                    double promedioHoras = horasTotal / total;
                    System.out.println("resumen de aire acondicionado");
                    System.out.println("Equipos registrados: " + total);
                    System.out.println("Consumo energetico total: " + consumoTotal + " kWh");
                    System.out.println("Promedio de temperatura: " + promedioTemperatura + " C");
                    System.out.println("Promedio de horas de uso: " + promedioHoras + " horas");
                    System.out.println("Mayor consumo: " + marcas[posicionMayorConsumo] + " " + modelos[posicionMayorConsumo] + " - " + mayorConsumo + " kWh");
                    System.out.println("Mayor capacidad: " + marcas[posicionMayorCapacidad] + " " + modelos[posicionMayorCapacidad] + " - " + mayorCapacidad + " BTU");
                    System.out.println("Activos: " + activos);
                    System.out.println("En mantenimiento: " + mantenimiento);
                    System.out.println("Otros estados: " + otrosEstados);
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 7:
                    System.out.println("Gracias por utilizar Aire Acondicionado.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 7);
        entrada.close();
    }
}