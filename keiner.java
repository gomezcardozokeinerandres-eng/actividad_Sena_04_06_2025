//sobreescritura metodos (poo)
//Clase padre
class Animal {
    public void hacerSonido() {
        System.out.println("El animal hace un sonido");
    }
}

// Clase hija
class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El perro ladra");
    }
}


//parametros posicionales
class Main {
    public static void saludar(String nombre, int edad) {
        System.out.println("Hola " + nombre + ", tienes " + edad + " años");
    }

    public static void main(String[] args) {
        
        saludar("Juan", 18);
    }
}