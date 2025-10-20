package model;

public class Usuarios {
    private Long id;
    private String nombre;
    private Long edad;

    /* Construcor para insertar usuario */
    public Usuarios(String nombre, Long edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    /* Constructor para listar y Actualizar Usuarios */
    public Usuarios(Long id, String nombre, Long edad){
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    /* Constructor para eliminar Usuarios */
    public Usuarios(Long id){
        this.id = id;
    }

    public Usuarios(String nombre){
        this.nombre = nombre;
    }


    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public Long getEdad(){
        return edad;
    }

    public void setEdad(Long edad){
        this.edad = edad;
    }
}
