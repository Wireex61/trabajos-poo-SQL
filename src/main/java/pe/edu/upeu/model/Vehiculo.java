package pe.edu.upeu.model;


import pe.edu.upeu.enums.EstadoCaso;

public class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private String denuncia;
    private EstadoCaso estado;
    //contructor vacio necesario para algunas librerias

    public Vehiculo(){}

    // constructor con parametros
    public Vehiculo(String placa, String marca, String modelo, String denuncia,EstadoCaso estado){
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.denuncia = denuncia;
        this.estado = estado;
    }



    //getters y setters
    public String getPlaca() { return  placa; }

    public void  setPlaca(String placa) { this.placa = placa;  }

    public String getMarca() { return  marca; }

    public void  setMarca(String marca) { this.marca = marca;  }

    public String getModelo() { return  modelo; }

    public void  setModelo(String modelo) { this.modelo = modelo;  }

    public String getDenuncia() { return  denuncia; }

    public void  setDenuncia(String denuncia) { this.denuncia = denuncia;  }

    public EstadoCaso getEstado() { return  estado; }
    public void  setEstado(EstadoCaso estado) { this.estado = estado;  }


}