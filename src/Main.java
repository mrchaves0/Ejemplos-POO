
    public class Main {
    public class Cuentabancaria { //Encapsulamiento
        private double saldo;
         public Cuentabancaria(double saldoinicial) {
             saldo  = saldoinicial;
         }
        public double getSaldo() {
         return saldo;
         }
         public void depositar(double cantidad) {
             if (cantidad > 0) {
                 saldo += cantidad;
             }
         }
    }
    public class Carro { //Herencia
        public void mover() {
            System.out.println("El carro se mueve");
        }
    }
    public class Bicicleta extends Carro {
        public void pedalear() {
            System.out.println("El bicicleta avanza pedaleando");
        }
    }
    class Empleado { //Polimorfismo
        public void trabajar(){
            System.out.println("empleado trabajando");
        }
    }
    class Ingeniero extends Empleado {
        public void trabajar(){
            System.out.println("Ingeniero diseñando");
        }
    }
    class Doctor extends Empleado {
        public void trabajar(){
            System.out.println("Doctor atendiendo pacientes");
        }
    }
    abstract class Animal { // Abstracción
        public abstract void hacersonido();
    }
    class Pajaro extends Animal {
        public void hacersonido(){
            System.out.println("Pio pio");
        }
    }

}