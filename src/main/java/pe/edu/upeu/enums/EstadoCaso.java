package pe.edu.upeu.enums;

public enum EstadoCaso {
    EN_INVESTIGACION("En Investigación"),
    RECUPERADO("Recuperado"),
    CERRADO("Cerrado");

    private final String nombre;

    //contructor del enum
    EstadoCaso(String nombre){ this.nombre = nombre;}

    //este metodo es el javaFX para llamar o mostrar  el texto del combobox y la tabla
    @Override
    public String toString(){return nombre;}
}