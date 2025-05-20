package CITIM21_09.controller;


import CITIM21_09.model.Jugador;
import CITIM21_09.model.JugadorHumano;
import CITIM21_09.view.JugadorVista;

import es.upm.etsisi.fis.model.IJugador;
import servidor.Autenticacion;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Scanner;

public class SesionControlador {

    private static final String RUTA_LISTA_NEGRA = "src/main/resources/list_raw.txt";
    private static final String RUTA_DATOS = "src/main/resources/datos.txt"; //posicion

    private JugadorVista vista;
    //private Autenticacion autenticacion;


    public SesionControlador(JugadorVista vista){
        this.vista=vista;
        //this.autenticacion=autenticacion;
    }


    public boolean registrar(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Seleccione un número:");
        System.out.println("1 - LDAP");
        System.out.println("2 - Redes Sociales");
        int opcion=scanner.nextInt();

        while ( opcion != 1 && opcion != 2 ){
            System.out.println("Introduce un número");
        }

        if(opcion==1){ return vista.mostrarLoginLDAP()!=null; }else{
            return vista.mostrarLoginRRSS()!=null;
        }

    }

    public IJugador login (String nombre, String contra){
        String email=existeNombre(nombre);
        if (email!=null){
            return new JugadorHumano(nombre,email);
        }
        return null;
    }

    private boolean esNombrePermitido(String nombre) {
        HashSet<String> listaNegra = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_LISTA_NEGRA))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                listaNegra.add(linea.trim().toLowerCase());
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo de lista negra: " + e.getMessage());
            // Si el archivo no existe, por defecto permitimos todo
            return true;
        }

        return !listaNegra.contains(nombre.toLowerCase());
    }

    private String existeNombre(String nombre){
        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.startsWith("{") && linea.endsWith("}")) {
                    // Elimina las llaves y separa por espacios
                    String contenido = linea.substring(1, linea.length() - 1).trim();
                    String[] partes = contenido.split("\\s+");
                    if (partes.length >= 1) {
                        String nombreArchivo = partes[0].toLowerCase();
                        String nombreEmail = partes[1];
                        if (nombreArchivo.equals(nombre.toLowerCase())) {
                            return nombreEmail;
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
        return null;
    }


    /*
    private void guardarJugador(Jugador jugador) {
        //List<Jugador> lista = cargarJugadores();
        //lista.add(jugador);
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FICHERO_JUGADORES))) {
            out.writeObject(jugador);
        } catch (IOException e) {
            vista.mostrarMensaje("Error al guardar jugador: " + e.getMessage());
        }
    }

    private List<Jugador> cargarJugadores() {
        File file = new File(FICHERO_JUGADORES);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Jugador>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            vista.mostrarMensaje("Error al cargar jugadores, iniciando lista vacía.");
            return new ArrayList<>();
        }
    }*/


}
