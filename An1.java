public class An1{
    //atributos

    protected String nombre;
    protected String color;



//constructor
    public An1(String nombre, String color){
        this.nombre=nombre;
        this.color=color;
    }
 //metodo
    public void mostrarInfo(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Color: "+ this.color);
        System.out.println("------------------------");
    }





}