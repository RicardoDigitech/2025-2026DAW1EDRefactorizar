// 1. Comentarios de la clase

// 2. Paquetes
package models;

// 3. Imports

import java.util.Scanner;

// 4. Clase única con el mismo nombre que el archivo
// 5. Sentencia de la clase
public class AlumnoModel {

    // 6. Variables estáticas
    public static Scanner leer;

    static {
        leer = new Scanner(System.in);
    }

    // 7. Atributos o variables de instancia
    private String nombre;
    private int edad;

    // 8. Constructores
    public AlumnoModel() {
    }

    public AlumnoModel(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // 9. Métodos
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
