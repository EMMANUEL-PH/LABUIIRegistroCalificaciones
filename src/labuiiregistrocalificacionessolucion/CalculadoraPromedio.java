package labuiiregistrocalificacionessolucion;

/**
 * Obtiene el promedio del alumno el cual se indique
 * como parámetro
 * @author alopezorozco
 * Emmanuel Ponce Humildad
 */
public class CalculadoraPromedio 
{
    
    // TODO 11: Crea un método que se llame calcularPromedio
    // este método es de tipo estático retorna la calificacion promedio del alumno (double)
    // y recibe como parámetro un objeto de tipo Alumno para así
    // acceder a las calificaciones del alumno
    public static double calcularPromedio(Alumno alumno)
    {
        // TODO 12: Crea una variable de tipo arreglo de tipo double que se llame
        // calificaciones
        // asigna a la variable las calificaciones del alumno
        double[] calificaciones = alumno.getCalificaciones();
        double suma = 0;
        
        // TODO 13: Lanza una excepción si del tipo IllegalArgumentException si
        // la longitud del arreglo es igual a 0
        // mensaje: "La lista de calificaciones no puede estar vacía"
        if(calificaciones.length == 0)
            throw new IllegalArgumentException("La lista de calificaciones no puede estar vacía");
        
        // TODO 14: Lanza la excepción indica si el arreglo es nulo
        // mensaje: "La lista de calificaciones no puede ser nula o vacía".
        if(calificaciones == null)
        {
            throw new IllegalArgumentException("La lista de calificaciones no puede ser nula o vacía");
        }
        
        // TODO 14: Ahora sí, calcula el promedio de las calificaciones.
        // puedes utilizar un for
        
        for(int i = 0; i < calificaciones.length;i++)
        {
            suma = suma + calificaciones[i];
        }
        return suma/calificaciones.length;
        
    }
    
}
