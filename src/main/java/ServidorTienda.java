import java.util.Scanner;

public class ServidorTienda {
    static Scanner teclado = new Scanner(System.in);

    // 1- Metodo: Inicio de sesion.
    public static boolean iniciarSesion() {
        String usuarioValido = "UserInfra1";
        String contrasenaValida = "admin123";
        int contadorIntentos = 0;

        System.out.println("========================================");
        System.out.println("INICIO DE SESION");
        System.out.println("========================================");

        while (contadorIntentos < 3) {
            contadorIntentos = contadorIntentos + 1;
            System.out.println("Intento " + contadorIntentos + " de 3");
            System.out.print("Usuario: ");
            String usuarioIngresado = teclado.nextLine();
            System.out.print("Contraseña: ");
            String contrasenaIngresada = teclado.nextLine();

            if (usuarioIngresado.equals(usuarioValido) && contrasenaIngresada.equals(contrasenaValida)) {
                System.out.println("Acceso concedido. Bienvenido.");
                return true;
            } else {
                System.out.println("Usuario o contraseña incorrectos.");
            }
        }

        System.out.println("Acceso bloqueado. Se agotaron los 3 intentos.");
        return false;
    }



    //2- Metodo: Servidores ya creados o servidores base.
    public static void cargarServidoresIniciales(String[] nombresServidores, String[] direccionesIP, String[] funcionesServidores, String[] estadosServidores) {

        nombresServidores[0] = "Servidor de base de datos";
        direccionesIP[0] = "192.168.1.10";
        funcionesServidores[0] = "Base de datos de la tienda";
        estadosServidores[0] = "En linea";

        nombresServidores[1] = "Servidor de correo";
        direccionesIP[1] = "192.168.1.11";
        funcionesServidores[1] = "Envio y recepcion de correos";
        estadosServidores[1] = "En linea";

        nombresServidores[2] = "Servidor de pagos";
        direccionesIP[2] = "192.168.1.12";
        funcionesServidores[2] = "Procesamiento de pagos";
        estadosServidores[2] = "En linea";

        nombresServidores[3] = "Servidor de sitio web";
        direccionesIP[3] = "192.168.1.13";
        funcionesServidores[3] = "Sitio web de la tienda";
        estadosServidores[3] = "En linea";
    }


    //3- Metodo: Para mostrar el menu principal y que elija una.
    public static void mostrarMenu() {
        System.out.println("\n========================================");
        System.out.println("MENU PRINCIPAL");
        System.out.println("========================================");
        System.out.println("1. Registrar servidores");
        System.out.println("2. Mostrar servidores");
        System.out.println("3. Cambiar direccion IP");
        System.out.println("4. Registrar caidas");
        System.out.println("5. Consultar incidentes");
        System.out.println("6. Ver estadisticas");
        System.out.println("7. Salir");
        System.out.print("Elige una opcion: ");
    }


    //4- Metodo para crear un arreglo de String, para poner nombres, ips etc.
    public static String[] ampliarArregloTexto(String[] arregloActual) {
        String[] arregloAmpliado = new String[arregloActual.length + 1];
        for (int i = 0; i < arregloActual.length; i++) {
            arregloAmpliado[i] = arregloActual[i];
        }
        return arregloAmpliado;
    }



        //5- Metodo: Lo mismo que el anterior pero con arreglos de tipo int como "contador de caidas por servidor, etc".
    public static int[] ampliarArregloEnteros(int[] arregloActual) {
        int[] arregloAmpliado = new int[arregloActual.length + 1];
        for (int indice = 0; indice < arregloActual.length; indice++) {
            arregloAmpliado[indice] = arregloActual[indice];
        }
        return arregloAmpliado;
    }



        /*6- Metodo: crea un arreglo bidimensional de String del total de filas por 5 columnas
        * y copia con 2 ciclos for los incidentes ya guardados para agregar nuevas caidas. */
    public static String[][] ampliarMatrizIncidentes(String[][] matrizActual, int totalFilas) {
        String[][] matrizAmpliada = new String[totalFilas][5];
        for (int fila = 0; fila < matrizActual.length; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                matrizAmpliada[fila][columna] = matrizActual[fila][columna];
            }
        }
        return matrizAmpliada;
    }




        // 7- Metodo: Pide nombre del nuevo servidor y revisa con un do-while y un for que no este repetido y luego pide IP y funcion y lo guarda con estado "En linea"
    public static void registrarServidor(
            int posicionNuevoServidor,
            String[] nombresServidores,
            String[] direccionesIP,
            String[] funcionesServidores,
            String[] estadosServidores
    ) {
        System.out.println("\n========================================");
        System.out.println("REGISTRAR NUEVO SERVIDOR");
        System.out.println("========================================");
        String nombreNuevoServidor;
        boolean nombreRepetido;

        do {
            nombreRepetido = false;
            System.out.print("Nombre del servidor: ");
            nombreNuevoServidor = teclado.nextLine();

            for (int indice = 0; indice < posicionNuevoServidor; indice++) {
                if (nombresServidores[indice].equals(nombreNuevoServidor)) {
                    nombreRepetido = true;
                    System.out.println("Ese nombre ya existe. Escribe otro.");
                }
            }
        } while (nombreRepetido);

        System.out.print("Direccion IP: ");
        String nuevaDireccionIP = teclado.nextLine();

        System.out.print("Funcion del servidor: ");
        String nuevaFuncionServidor = teclado.nextLine();

        nombresServidores[posicionNuevoServidor] = nombreNuevoServidor;
        direccionesIP[posicionNuevoServidor] = nuevaDireccionIP;
        funcionesServidores[posicionNuevoServidor] = nuevaFuncionServidor;
        estadosServidores[posicionNuevoServidor] = "En linea";

        System.out.println("Servidor registrado correctamente. Estado: En linea.");
    }




        //8- Metodo: Recorre los servidores ya registrados con un for y muestra sus estadisticas.
    public static void mostrarServidores(int totalServidores, String[] nombresServidores, String[] direccionesIP, String[] funcionesServidores, String[] estadosServidores) {

        System.out.println("\n========================================");
        System.out.println("LISTA DE SERVIDORES");
        System.out.println("========================================");
        for (int indice = 0; indice < totalServidores; indice++) {
            System.out.println((indice + 1) + ". Nombre: " + nombresServidores[indice]);
            System.out.println("   Direccion IP: " + direccionesIP[indice]);
            System.out.println("   Funcion: " + funcionesServidores[indice]);
            System.out.println("   Estado: " + estadosServidores[indice]);
            System.out.println("----------------------------------------");
        }
    }




    //9- Metodo: Muestra lista de servidores  te permite elegir uno te enseña su ip actual te pide la nueva y actualiza el arreglo.
    public static void cambiarDireccionIP(int totalServidores, String[] nombresServidores, String[] direccionesIP, String[] funcionesServidores, String[] estadosServidores) {

        System.out.println("\n========================================");
        System.out.println("MODIFICAR DIRECCION IP");
        System.out.println("========================================");
        mostrarServidores(totalServidores, nombresServidores, direccionesIP, funcionesServidores, estadosServidores);

        System.out.print("Selecciona el numero del servidor: ");
        int numeroServidorSeleccionado = teclado.nextInt();
        teclado.nextLine();

        if (numeroServidorSeleccionado >= 1 && numeroServidorSeleccionado <= totalServidores) {
            int indiceServidor = numeroServidorSeleccionado - 1;
            System.out.println("Servidor: " + nombresServidores[indiceServidor]);
            System.out.println("Direccion IP actual: " + direccionesIP[indiceServidor]);
            System.out.print("Nueva direccion IP: ");
            String direccionIPActualizada = teclado.nextLine();
            direccionesIP[indiceServidor] = direccionIPActualizada;
            System.out.println("La direccion IP se actualizo correctamente.");
        } else {
            System.out.println("Numero de servidor no valido.");
        }
    }





        //10- Metodo: Imprime el comprobante de incidente con los datos de caida y minutos en ese servidor.
    public static void mostrarComprobante(String nombreServidor, String direccionIP, String estadoServidor, String diaCaida, int minutosFueraServicio, int minutosAcumuladosServidor) {

        System.out.println("\n========================================");
        System.out.println("COMPROBANTE DE INCIDENTE");
        System.out.println("SISTEMA DE GESTION DE SERVIDORES");
        System.out.println("========================================");
        System.out.println("Informacion del incidente");
        System.out.println("Nombre del servidor: " + nombreServidor);
        System.out.println("Direccion IP: " + direccionIP);
        System.out.println("Estado: " + estadoServidor);
        System.out.println("Dia de la caida: " + diaCaida);
        System.out.println("Tiempo fuera de servicio: " + minutosFueraServicio + " minutos");
        System.out.println("----------------------------------------");
        System.out.println("Resultado");
        System.out.println("Tiempo total de interrupcion registrado: " + minutosAcumuladosServidor + " minutos");
        System.out.println("========================================");
    }




        //11- Metodo: Te deja registrar caida, eligiendo el servidor afectado solicitando el dia y los minutos inactivo.
    public static int registrarCaida(int totalServidores, String[] nombresServidores, String[] direccionesIP, String[] estadosServidores, int[] contadorCaidasPorServidor, int[] minutosAcumuladosPorServidor, String[][] registroIncidentes, int totalIncidentes) {

        System.out.println("\n========================================");
        System.out.println("REGISTRAR CAIDA DE SERVIDOR");
        System.out.println("========================================");
        for (int indice = 0; indice < totalServidores; indice++) {
            System.out.println((indice + 1) + ". " + nombresServidores[indice] + " | IP: " + direccionesIP[indice] + " | Estado: " + estadosServidores[indice]);
        }

        System.out.print("Selecciona el numero del servidor afectado: ");
        int numeroServidorAfectado = teclado.nextInt();
        teclado.nextLine();

        if (numeroServidorAfectado >= 1 && numeroServidorAfectado <= totalServidores) {
            int indiceServidor = numeroServidorAfectado - 1;

            System.out.print("Dia en que ocurrio la caida: ");
            String diaCaida = teclado.nextLine();

            int minutosFueraServicio;
            do {
                System.out.print("Minutos que permanecio fuera de servicio: ");
                minutosFueraServicio = teclado.nextInt();
                teclado.nextLine();
                if (minutosFueraServicio <= 0) {
                    System.out.println("Escribe un numero mayor a 0.");
                }
            } while (minutosFueraServicio <= 0);

            estadosServidores[indiceServidor] = "Caido";
            contadorCaidasPorServidor[indiceServidor] = contadorCaidasPorServidor[indiceServidor] + 1;
            minutosAcumuladosPorServidor[indiceServidor] = minutosAcumuladosPorServidor[indiceServidor] + minutosFueraServicio;

            registroIncidentes[totalIncidentes][0] = nombresServidores[indiceServidor];
            registroIncidentes[totalIncidentes][1] = direccionesIP[indiceServidor];
            registroIncidentes[totalIncidentes][2] = estadosServidores[indiceServidor];
            registroIncidentes[totalIncidentes][3] = diaCaida;
            registroIncidentes[totalIncidentes][4] = minutosFueraServicio + " minutos";

            mostrarComprobante(nombresServidores[indiceServidor], direccionesIP[indiceServidor], estadosServidores[indiceServidor], diaCaida, minutosFueraServicio, minutosAcumuladosPorServidor[indiceServidor]);
            return totalIncidentes + 1;
        } else {
            System.out.println("Seleccion no valida.");
            return totalIncidentes;
        }
    }



            // 12- Metodo: Muestra el estado actual de cada servidor e imprime el historial de caidas en total.
    public static void consultarIncidentes(int totalServidores, String[] nombresServidores, String[] estadosServidores, int[] contadorCaidasPorServidor, int[] minutosAcumuladosPorServidor, String[][] registroIncidentes, int totalIncidentes) {

        System.out.println("\n========================================");
        System.out.println("CONTROL DE TIEMPO FUERA DE SERVICIO");
        System.out.println("========================================");
        int tiempoTotalAcumuladoInterrupciones = 0;

        for (int indice = 0; indice < totalServidores; indice++) {
            System.out.println("Servidor: " + nombresServidores[indice]);
            System.out.println("Estado actual: " + estadosServidores[indice]);
            System.out.println("Total de caidas: " + contadorCaidasPorServidor[indice]);
            System.out.println("Minutos fuera de servicio: " + minutosAcumuladosPorServidor[indice]);
            System.out.println("----------------------------------------");
            tiempoTotalAcumuladoInterrupciones = tiempoTotalAcumuladoInterrupciones + minutosAcumuladosPorServidor[indice];
        }

        System.out.println("Tiempo total acumulado de interrupciones: " + tiempoTotalAcumuladoInterrupciones + " minutos");

        System.out.println("\n========================================");
        System.out.println("REGISTRO DE CAIDAS");
        System.out.println("========================================");
        if (totalIncidentes == 0) {
            System.out.println("No hay caidas registradas.");
        } else {
            for (int indice = 0; indice < totalIncidentes; indice++) {
                System.out.println((indice + 1) + ". Servidor: " + registroIncidentes[indice][0]
                        + " | IP: " + registroIncidentes[indice][1]
                        + " | Estado: " + registroIncidentes[indice][2]
                        + " | Dia: " + registroIncidentes[indice][3]
                        + " | Tiempo: " + registroIncidentes[indice][4]);
            }
        }
    }



    // 13- Metodo: Cuenta los servidores que esten en linea y los caidos.
    public static void mostrarEstadisticas(int totalServidores, String[] nombresServidores, String[] estadosServidores, int[] contadorCaidasPorServidor, int[] minutosAcumuladosPorServidor, int totalIncidentes) {

        int cantidadServidoresEnLinea = 0;
        int cantidadServidoresCaidos = 0;
        int totalMinutosFueraServicio = 0;

        for (int indice = 0; indice < totalServidores; indice++) {
            if (estadosServidores[indice].equals("En linea")) {
                cantidadServidoresEnLinea = cantidadServidoresEnLinea + 1;
            } else {
                cantidadServidoresCaidos = cantidadServidoresCaidos + 1;
            }
            totalMinutosFueraServicio = totalMinutosFueraServicio + minutosAcumuladosPorServidor[indice];
        }

        System.out.println("\n========================================");
        System.out.println("ESTADISTICAS DEL SISTEMA");
        System.out.println("========================================");
        System.out.println("Total de servidores registrados: " + totalServidores);
        System.out.println("Total de incidentes registrados: " + totalIncidentes);
        System.out.println("Cantidad de servidores en linea: " + cantidadServidoresEnLinea);
        System.out.println("Cantidad de servidores caidos: " + cantidadServidoresCaidos);
        System.out.println("Total de minutos fuera de servicio: " + totalMinutosFueraServicio);
        System.out.println("Minutos acumulados de interrupcion por servidor:");

        for (int indice = 0; indice < totalServidores; indice++) {
            System.out.println("- " + nombresServidores[indice] + ": " + minutosAcumuladosPorServidor[indice] + " minutos (" + contadorCaidasPorServidor[indice] + " caidas)");
        }
    }



            // 14- Metodo: Pregunta si quieres salir realmente del sistema.
    public static boolean confirmarSalida(
            int totalServidores,
            String[] nombresServidores,
            String[] estadosServidores,
            int[] contadorCaidasPorServidor,
            int[] minutosAcumuladosPorServidor,
            int totalIncidentes
    ) {
        System.out.print("\nDeseas realmente finalizar el sistema? (SI / NO): ");
        String respuestaSalida = teclado.nextLine().toUpperCase();

        if (respuestaSalida.equals("SI")) {
            mostrarEstadisticas(
                    totalServidores,
                    nombresServidores,
                    estadosServidores,
                    contadorCaidasPorServidor,
                    minutosAcumuladosPorServidor,
                    totalIncidentes
            );
            return true;
        } else if (respuestaSalida.equals("NO")) {
            System.out.println("Regresando al menu principal...");
            return false;
        } else {
            System.out.println("Respuesta no valida. Regresando al menu principal.");
            return false;
        }
    }



    //15- Metodo: Es el codigo principal del proyecto.
    public static void main(String[] args) {
        if (iniciarSesion()) {
            int totalServidores = 4;
            String[] nombresServidores = new String[totalServidores];
            String[] direccionesIP = new String[totalServidores];
            String[] funcionesServidores = new String[totalServidores];
            String[] estadosServidores = new String[totalServidores];
            int[] contadorCaidasPorServidor = new int[totalServidores];
            int[] minutosAcumuladosPorServidor = new int[totalServidores];

            String[][] registroIncidentes = new String[0][5];
            int totalIncidentes = 0;

            cargarServidoresIniciales(nombresServidores, direccionesIP, funcionesServidores, estadosServidores);

            int opcionMenu;
            boolean finalizarPrograma = false;

            do {
                mostrarMenu();
                opcionMenu = teclado.nextInt();
                teclado.nextLine();

                switch (opcionMenu) {
                    case 1:
                        nombresServidores = ampliarArregloTexto(nombresServidores);
                        direccionesIP = ampliarArregloTexto(direccionesIP);
                        funcionesServidores = ampliarArregloTexto(funcionesServidores);
                        estadosServidores = ampliarArregloTexto(estadosServidores);
                        contadorCaidasPorServidor = ampliarArregloEnteros(contadorCaidasPorServidor);
                        minutosAcumuladosPorServidor = ampliarArregloEnteros(minutosAcumuladosPorServidor);

                        registrarServidor(totalServidores, nombresServidores, direccionesIP, funcionesServidores, estadosServidores);
                        totalServidores = totalServidores + 1;
                        break;

                    case 2:
                        mostrarServidores(totalServidores, nombresServidores, direccionesIP, funcionesServidores, estadosServidores);
                        break;

                    case 3:
                        cambiarDireccionIP(totalServidores, nombresServidores, direccionesIP, funcionesServidores, estadosServidores);
                        break;

                    case 4:
                        registroIncidentes = ampliarMatrizIncidentes(registroIncidentes, totalIncidentes + 1);
                        totalIncidentes = registrarCaida(totalServidores, nombresServidores, direccionesIP, estadosServidores, contadorCaidasPorServidor, minutosAcumuladosPorServidor, registroIncidentes, totalIncidentes);
                        break;

                    case 5:
                        consultarIncidentes(totalServidores, nombresServidores, estadosServidores, contadorCaidasPorServidor, minutosAcumuladosPorServidor, registroIncidentes, totalIncidentes);
                        break;

                    case 6:
                        mostrarEstadisticas(totalServidores, nombresServidores, estadosServidores, contadorCaidasPorServidor, minutosAcumuladosPorServidor, totalIncidentes);
                        break;

                    case 7:
                        finalizarPrograma = confirmarSalida(totalServidores, nombresServidores, estadosServidores, contadorCaidasPorServidor, minutosAcumuladosPorServidor, totalIncidentes);
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                        break;
                }
            } while (!finalizarPrograma);
        }

        teclado.close();
        System.out.println("Sistema finalizado.");
    }
}


// THAT'S ALL.