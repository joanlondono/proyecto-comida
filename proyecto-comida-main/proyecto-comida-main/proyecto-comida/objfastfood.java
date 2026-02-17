public class objfastfood {
    private String tipocomida;
    private String tamaño;
    private String Descripcion;
    private double precio;
    private String Servicio;
    public objfastfood() {
    }
    public objfastfood(String tipocomida, String tamaño, String descripcion, double precio, String servicio) {
        this.tipocomida = tipocomida;
        this.tamaño = tamaño;
        Descripcion = descripcion;
        this.precio = precio;
        Servicio = servicio;
    }
    @Override
    public String toString() {
        return "objfastfood [tipocomida=" + tipocomida + ", tamaño=" + tamaño + ", Descripcion=" + Descripcion
                + ", precio=" + precio + ", Servicio=" + Servicio + ", getClass()=" + getClass() + ", hashCode()="
                + hashCode() + ", toString()=" + super.toString() + "]";
    }
    public String getTipocomida() {
        return tipocomida;
    }
    public void setTipocomida(String tipocomida) {
        this.tipocomida = tipocomida;
    }
    public String getTamaño() {
        return tamaño;
    }
    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }
    public String getDescripcion() {
        return Descripcion;
    }
    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String getServicio() {
        return Servicio;
    }
    public void setServicio(String servicio) {
        Servicio = servicio;
    }
    
    }
    

