package labuiiregistrocalificacionessolucion;

/**
 * El Alumno al cual se le realiza
 * el calculo de promedio final
 * @author alopezorozco
 */
public class Alumno {
    // TODO 1: Crea dos campos, un campo de tipo String que se llame nombre
    // y un arreglo para capturar las calificaciones del alumno de tipo double
    // el nombre del campo es calificaciones Ej: private double [] calificaciones;
    private String nombre;
    private double calificaciones[];

    
    // TODO 2: Crea el constructor con un parámetro de tipo String, para asignar
    // al campo nombre su valor
    // No olvides llamar al setter del campo nombre para que se validen los datos
    
    // TODO 3: Inicializa el arreglo calificaciones con un tamaño de 5
    public Alumno(String nombre) 
    {
        setNombre(nombre);
        calificaciones = new double[5];
    }
    
    
    // TODO 4: Crea el getter para el campo nombre
    /**
     * @return the nombre
     */
    public String getNombre() 
    {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) 
    {
        if(nombre.length() < 3)
            throw new IllegalArgumentException("El nombre del alumno debe ser mayor a 3 caracteres");
        else
        this.nombre = nombre;
    }
    
    // TODO 7: Crea el setter para las calificaciones
    // este método recibe dos párametros la posición donde se almacenará
    // la calificación en el arreglo y la calificación correspondiente
    // al ser un setter, el método no retorna valor
     public void setCalificaciones(int pos, double calificacion) 
    {
       if(pos < 0 ||  pos >= 5)
       {
            // TODO 8: Lanza una excepción del tipo
            // ArrayIndexOutOfBoundsException
            // si el valor de posición es menor que
            // 0 y mayor o igual a la longitud del arreglo
            // mensaje "La posición indicada para el arreglo no existe
           throw new ArrayIndexOutOfBoundsException("La posición indicada para el arreglo no existe");
       }
        
       if(calificacion < 0 || calificacion > 10)
       {
           // TODO 9: Si calificacion es menor que 0 o calificacion es menor que 10
           // lanza una excepción de tipo IllegalArgumentException con el siguiente mensaje
           // "La califcación debe estar entre 0 y 10
           throw new IllegalArgumentException("La califcacion debe estar entre 0 y 10");
       }
       
       //Guardar calificacion
       calificaciones[pos] = calificacion;
    }          
        

    // TODO 10: Crea el getter para calificaciones
    /**
     * @return the calificaciones
     */
    public double[] getCalificaciones() 
    {
        return calificaciones;
    }
    

    

    
}
