
package gestiondedatoss8;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class GestionDeDatosS8 {
    
    public static int idVentaCounter =1;
    public static int idFuncionCounter =1;
    public static double valorEntrada = 10990;             

    //almacenamos datos de película seleccionada    
    public static class Funcion {
        
        String fecha = "", nomFuncion ="";
        int eventSells = 0, idEvent=0;
        double ingresosFuncion = 0;
        int capacidad = 100;
        int asientosDispo = 100;        
        
        ArrayList<Entrada> listaEntradas;//lista anidada de entradas
        
        Funcion (String nomFuncion, String fecha, int idEvent) {
            this.nomFuncion = nomFuncion;            
            this.fecha = fecha;
            this.idEvent = idEvent;           
            this.listaEntradas = new ArrayList<>();//la inicializamos vacía
        }        
    }
    //mostrar estadísticas de las funciones
    public static void statsFuncion(ArrayList<Funcion> catalogo, Scanner sc){
        if (catalogo.isEmpty()){
            System.out.println("El catalogo esta vacio");
            return;
        }
        System.out.println("\n--- Estado de la Funcion ---");
        for (int i = 0; i < catalogo.size(); i++){
            Funcion f = catalogo.get(i);
            System.out.println((i+1)+". "+f.nomFuncion+ " - Fecha "+f.fecha);
        }
        System.out.println("Seleccione una funcion para ver estadisticas");
        int opcion;
        try {
            opcion = sc.nextInt();
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Seleccion invalida. Escoja un numero del 1 al 4");
            sc.nextLine();
            return;
        }
        if (opcion < 1 || opcion > catalogo.size()) {
            System.out.println("Seleccion invalida. Escoja un numero del 1 al 4");
            return;
        }
        Funcion elegida = catalogo.get(opcion - 1);
        System.out.println("\nEstadisticas de la Funcion");
        System.out.println("Pelicula: "+elegida.nomFuncion
                + "\nFecha: "+elegida.fecha
                + "\nEntradas vendidas: "+elegida.eventSells
                + "\nAsientos disponibles: "+elegida.asientosDispo
                + "\nIngresos: "+elegida.ingresosFuncion
                + "\nTotal de ventas: "+elegida.listaEntradas.size());
    }
    //almacenamos datos de la venta
    public static class Entrada {
        
        String nomPeli ="", nombre = "", apellido = "";
        String asientos;
        int idVenta = 0;
        double subtotal = 0;
        
        Entrada (String nomPeli, String nombre, String apellido, String asientos, int idVenta, double subtotal){
            this.nomPeli = nomPeli;
            this.nombre = nombre;
            this.apellido = apellido;
            this.asientos = asientos;
            this.idVenta = idVenta;
            this.subtotal = subtotal;
        }
    }
    //funcion para iniciarlizar descuentos
    public static Map<String, Double> descuentos(){
        Map<String, Double> descuentos = new HashMap<>();
        descuentos.put("Estudiante", 0.9);
        descuentos.put("Tercera Edad", 0.85);
        descuentos.put("General", 1.0);
        return descuentos;
    }    
    
    //función para mostrar peliculas disponibles
    public static ArrayList<Funcion> catalogo () {
        ArrayList<Funcion> catalogo = new ArrayList<>();
        //Agregamos películas a la lista
        catalogo.add(new Funcion("Saving Private Ryan (Accion)", "06/10/2025", idFuncionCounter++));
        catalogo.add(new Funcion("Prisoners (Misterio/Suspenso)", "07/10/2025", idFuncionCounter++));
        catalogo.add(new Funcion("A Silent Voice (Vida/Drama)", "08/10/2025", idFuncionCounter++));
        catalogo.add(new Funcion("About Time (Romance/Drama)", "09/10/2025", idFuncionCounter++));
        return catalogo;
    }
    //funcion para modificar catalogo
    public static void modificarCatalogo(ArrayList<Funcion> catalogo, Scanner sc){
        System.out.println("\n---- Modificar Catalogo ----");
        System.out.println("");
        System.out.println("Seleccione accion a realizar:");
        System.out.println("1. Agregar nueva funcion"
                + "\n2. Eliminar funcion existente"
                + "\n3. Reemplazar funcion existente por una nueva"
                + "\n4. Salir al Menu Principal");
        int seleccion;
        try {
            seleccion = sc.nextInt();
            sc.nextLine();
        }catch (Exception e) {
            System.out.println("Seleccion invalida");
            sc.nextLine();
            return;
        }
        switch (seleccion) {
            case 1:
                System.out.println("Ingrese nombre de la pelicula");
                String nombre = sc.nextLine();
                System.out.println("Ingrese fecha de la funcion (DD/MM/AAAA)");
                String fecha = sc.nextLine();
                catalogo.add(new Funcion(nombre, fecha, idFuncionCounter++));
                System.out.println("Funcion agredada correctamente");
                break;
            case 2:
                if (catalogo.isEmpty()) {
                    System.out.println("El catalogo esta vacio");
                    return;
                }
                System.out.println("Catalogo actual:");
                for (int i = 0; i < catalogo.size(); i++){
                    Funcion f = catalogo.get(i);
                    System.out.println((i+1)+". "+f.nomFuncion+" - "+f.fecha);
                }
                System.out.println("Seleccione numero de funcion a eliminar");
                int eliminar = sc.nextInt();
                sc.nextLine();
                if (eliminar < 1 || eliminar > catalogo.size()){
                    System.out.println("Opcion no valida");
                }else{
                    if (!catalogo.get(eliminar - 1).listaEntradas.isEmpty()){
                        System.out.println("ADVERTENCIA! Esta funcion ya tiene ventas registradas. Desea proceder con eliminacion? (S/N)");
                        String confirmacion = sc.nextLine();
                        if(!confirmacion.equalsIgnoreCase("s")){
                            System.out.println("Eliminacion cancelada");
                            return;
                        }
                    }
                    Funcion eliminada = catalogo.remove(eliminar - 1);
                    System.out.println("Funcion "+eliminada.nomFuncion+" eliminada correctamente");
                }
                break;
            case 3:
                if (catalogo.isEmpty()) {
                    System.out.println("El catalogo esta vacio");
                    return;
                }
                System.out.println("Catalogo actual:");
                for (int i = 0; i < catalogo.size(); i++){
                    Funcion f = catalogo.get(i);
                    System.out.println((i+1)+". "+f.nomFuncion+" - "+f.fecha);
                }
                System.out.println("Seleccione numero de funcion a reemplazar");
                int reemplazar = sc.nextInt();
                sc.nextLine();
                if (reemplazar < 1 || reemplazar > catalogo.size()){
                    System.out.println("Opcion no valida");
                    return;
                }                                    
                System.out.println("Ingrese nombre de la pelicula:");
                String nuevoNombre = sc.nextLine();
                System.out.println("Ingrese fecha de la funcion (DD/MM/AAAA");
                String nuevaFecha = sc.nextLine();
                
                Funcion nuevaFuncion = new Funcion(nuevoNombre, nuevaFecha, idFuncionCounter++);
                catalogo.set(reemplazar - 1, nuevaFuncion);
                System.out.println("Funcion reemplazada correctamente");
                break;
            case 4:
                System.out.println("Saliendo al Menu Principal...");
                break;
            default:
                System.out.println("Opcion invalida");
        }
    }
  
    //creamos nueva función al seleccionar película deseada
    public static Funcion crearFuncion(ArrayList<Funcion> catalogo, Scanner sc) {
        
        System.out.println("Peliculas disponibles: "); 
        
        for (int i = 0; i < catalogo.size(); i++){//llamamos a la función para que nos muestre las películas            
            Funcion f = catalogo.get(i);
            System.out.println((i+1)+". "+f.nomFuncion+" - Fecha: "+f.fecha);
        }
        
        int opcion = 0;
        
        do {
            System.out.println("Seleccione numero de pelicula que desea ver: ");
            try {
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error! Debe ingresar un numero");
                sc.nextLine();
                continue;
            }
            } while (opcion < 1 || opcion > catalogo.size());        
        
            return catalogo.get(opcion - 1);//función seleccionada
    }
        
    //obtenemos datos del usuario
    public static String[] datosUsuario(Scanner sc) {

        System.out.println("Ingrese su nombre:");
        String nombre = sc.nextLine().toUpperCase();
        System.out.println("Ingrese su apellido:");
        String apellido = sc.nextLine().toUpperCase();        
        return new String[]{nombre, apellido};
    }
    //aplicamos descuento
    public static double apliDcto(Scanner sc, Map<String, Double> descuentos){
        
        System.out.println("Ingrese su edad para obtener descuentos:");
        int edad = sc.nextInt();
        sc.nextLine();
        String tipoDcto;
        if (edad >=6 && edad <=18){
            tipoDcto = "Estudiante";
        }else if (edad >=60){
            tipoDcto = "Tercera Edad";
        }else{
            tipoDcto = "General";
        }
        return descuentos.getOrDefault(tipoDcto, 1.0);
    }
    //Seleccion de asientos
    public static int[]elegirAsientos(Scanner sc, Funcion funcion, int cantidad){
        //almacenamos asientos seleccionados para mostrar en la entrada
        int [] listaAsientos = new int [cantidad];
        for (int c=0; c < cantidad; c++){//bucle para seleccioar asientos
            //validamos que asiento sea válido
            boolean asientoValido = false;
            while (!asientoValido){
                System.out.println("Seleccione asiento numero "+(c+1)+":");
                int asientos = 0;
                try{
                    asientos = sc.nextInt();
                    sc.nextLine();
                }catch (Exception e){
                    System.out.println("Entrada invalida. Debe ingresar un numero entre 1 y 100");
                    sc.nextLine();
                    continue;
                }
                if (asientos < 1 || asientos > 100) {
                    System.out.println("Numero de asiento invalido. Debe escoger un numero entre 1 y 100 ");
                    continue;
                }
                //validamos que asiento no se repita dentro de la misma compra
                boolean repetido = false;
                for (int r = 0; r < c; r++) {
                    if (listaAsientos [r] == asientos){
                        repetido = true;
                        break;
                    }
                }
                //validamos que asiento no se repita dentro de la misma función
                boolean ocupado = false;
                for (Entrada e : funcion.listaEntradas) {
                    if (e.asientos.contains(String.valueOf(asientos))){
                        ocupado = true;
                        break;
                    }
                }
                if (repetido){
                    System.out.println("Este asiento ya fue seleccionado en esta compra. Elija otro.");
                }else if (ocupado){
                    System.out.println("Este asiento ya esta vendido en esta funcion. Elija otro.");
                }else{
                    listaAsientos[c] = asientos;
                    asientoValido = true;
                }
            }//fin while validacion de asiento            
        }//fin for
        return listaAsientos;
    }    
    //venta de entradas
    public static void ventaEntradas(ArrayList<Funcion> catalogo, Scanner sc, Map<String, Double> descuentos){
        Funcion funcion = crearFuncion(catalogo, sc);
        String [] usuario = datosUsuario(sc);
        String nombre = usuario [0];
        String apellido = usuario [1];
        double dctoApli = apliDcto(sc, descuentos);
        System.out.println("Ingrese cantidad de asientos a comprar (Maximo 4 entradas por persona): ");
        int cantidad = 0;
        try {
            cantidad = sc.nextInt();
            sc.nextLine();
        }catch (Exception e) {
            System.out.println("Error! Debe ingresar un numero");
            return;
        }
        if (cantidad <= 0 || cantidad > 4){
            System.out.println("Cantidad de entradas no valida. Intente de nuevo");
            return;           
        }
        //validamos disponibilidad de asientos
        if (cantidad > funcion.asientosDispo){
            System.out.println("Cantidad insuficiente de asientos. Quedan "+funcion.asientosDispo+" disponibles");
            return;
        }
        int[] asientos = elegirAsientos(sc, funcion, cantidad);
        
        //calculo de valor a pagar
        double subtotal = valorEntrada * cantidad * dctoApli;
        //almacenamos la entrada en la función seleccionada
        Entrada entrada = new Entrada (funcion.nomFuncion, nombre, apellido, Arrays.toString(asientos), idVentaCounter++, subtotal);
        funcion.listaEntradas.add(entrada);
        funcion.eventSells += cantidad;
        funcion.ingresosFuncion += subtotal;
        funcion.asientosDispo -= cantidad;
        System.out.println("Resumen de compra de: "+entrada.nombre+" "+entrada.apellido
                + "\nFuncion: "+funcion.nomFuncion
                + "\nFecha: "+funcion.fecha
                + "\nAsientos seleccionados: "+Arrays.toString(asientos)
                + "\nTotal a pagar: $"+subtotal
                + "\nVenta numero: "+entrada.idVenta);
    }    
  
    public static void main(String[] args) {        
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Funcion> listaFunciones = catalogo();//llamamos al catalogo        
        Map<String, Double> descuentos = descuentos();//llamamos a los descuentos
        
        int opcion =0;        
        do{
            System.out.println("\n============ Menu Principal ============");
            System.out.println("");
            System.out.println(".:: Noches de Pelicula en Teatro Moro! ::.");
            System.out.println("");
            System.out.println("Seleccione accion a realizar:");
            System.out.println("1. Comprar Entradas"
                    + "\n2. Cambiar Catalogo de Peliculas"
                    + "\n3. Datos de Funciones"
                    + "\n4. Salir.");                   
            
            try {
                opcion = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Error! Debe ingresar un numero. Intente de nuevo");
                sc.nextLine();
                continue;
            }           
            
            switch (opcion) {
                case 1:
                    ventaEntradas(listaFunciones, sc, descuentos);
                    break;
                case 2:
                    modificarCatalogo(listaFunciones,  sc);
                    break;
                case 3:
                    statsFuncion(listaFunciones,sc);
                    break;
                case 4:
                    System.out.println("Cerrando programa...");
                    System.out.println("Gracias por visitarnos");
                    break;
                default:
                    System.out.println("Entrada invalida");
                    break;
            }
        }while (opcion !=4);
    }
    
}
