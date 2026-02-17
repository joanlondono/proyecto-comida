public class main {
    public static void main(String[] args) {
       
        objfastfood[][] obj1 = new objfastfood[4][4];
        obj1[0][0] = new objfastfood("tipocomida", "tamaño", "descripcion", 10.0, "servicio");
        System.out.println(obj1[0][0].toString());
    }
}
