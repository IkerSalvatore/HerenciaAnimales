public class An2 extends An1 {
//atributo propio
protected String raza;

//constrcutrores
public An2(String nombre, String color, String raza){
   super(nombre,color);
    this.raza=raza;
}

@Override
    public void mostrarInfo(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Color: "+ this.color);
        System.out.println("La raza es: "+this.raza);
    }
}

    

