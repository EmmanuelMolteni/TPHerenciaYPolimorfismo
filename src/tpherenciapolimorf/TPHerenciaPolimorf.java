package tpherenciapolimorf;

import java.util.ArrayList;
import java.util.List;

// ========== KATA 1: VEHÍCULOS ==========
class Vehiculo {
    protected String marca;
    protected String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void mostrarInfo() {
        System.out.println("Vehículo: " + marca + " " + modelo);
    }
}

class Auto extends Vehiculo {
    private int cantidadPuertas;

    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Auto: " + marca + " " + modelo + " | Puertas: " + cantidadPuertas);
    }
}

// ========== KATA 2: FIGURAS GEOMÉTRICAS ==========
abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    abstract double calcularArea();

    public void mostrarArea() {
        System.out.println(nombre + " - Área: " + calcularArea());
    }
}

class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        super("Círculo");
        this.radio = radio;
    }

    @Override
    double calcularArea() {
        return Math.PI * radio * radio;
    }
}

class Rectangulo extends Figura {
    private double ancho;
    private double alto;

    public Rectangulo(double ancho, double alto) {
        super("Rectángulo");
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    double calcularArea() {
        return ancho * alto;
    }
}

// ========== KATA 3: EMPLEADOS ==========
abstract class Empleado {
    protected String nombre;
    protected double sueldoBase;

    public Empleado(String nombre, double sueldoBase) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
    }

    abstract double calcularSueldo();

    public void mostrarSueldo() {
        System.out.println(nombre + " (" + this.getClass().getSimpleName() + "): $" + calcularSueldo());
    }
}

class EmpleadoPlanta extends Empleado {
    private double bonificacion;

    public EmpleadoPlanta(String nombre, double sueldoBase, double bonificacion) {
        super(nombre, sueldoBase);
        this.bonificacion = bonificacion;
    }

    @Override
    double calcularSueldo() {
        return sueldoBase + bonificacion;
    }
}

class EmpleadoTemporal extends Empleado {
    private int diasTrabajados;

    public EmpleadoTemporal(String nombre, double sueldoBase, int diasTrabajados) {
        super(nombre, sueldoBase);
        this.diasTrabajados = diasTrabajados;
    }

    @Override
    double calcularSueldo() {
        return (sueldoBase / 30) * diasTrabajados;
    }
}

// ========== KATA 4: ANIMALES ==========
class Animal {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public void hacerSonido() {
        System.out.println(nombre + " hace un sonido genérico.");
    }

    public void describirAnimal() {
        System.out.println("Soy un animal llamado " + nombre);
    }
}

class Perro extends Animal {
    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " ladra: ¡Guau guau!");
    }
}

class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " maúlla: ¡Miau!");
    }
}

class Vaca extends Animal {
    public Vaca(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " muge: ¡Muuu!");
    }
}

// ========== MAIN ==========
public class TPHerenciaPolimorf {
    public static void main(String[] args) {
        System.out.println("========== KATA 1: VEHÍCULOS ==========");
        Auto auto = new Auto("Toyota", "Corolla", 4);
        auto.mostrarInfo();

        System.out.println("\n========== KATA 2: FIGURAS GEOMÉTRICAS ==========");
        List<Figura> figuras = new ArrayList<>();
        figuras.add(new Circulo(5));
        figuras.add(new Rectangulo(4, 6));
        figuras.add(new Circulo(3));

        for (Figura fig : figuras) {
            fig.mostrarArea();
        }

        System.out.println("\n========== KATA 3: EMPLEADOS ==========");
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoPlanta("Juan", 50000, 10000));
        empleados.add(new EmpleadoTemporal("María", 60000, 20));
        empleados.add(new EmpleadoPlanta("Carlos", 55000, 8000));

        for (Empleado emp : empleados) {
            emp.mostrarSueldo();
            
            if (emp instanceof EmpleadoPlanta) {
                System.out.println("  → Es empleado de planta");
            } else if (emp instanceof EmpleadoTemporal) {
                System.out.println("  → Es empleado temporal");
            }
        }

        System.out.println("\n========== KATA 4: ANIMALES ==========");
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Rex"));
        animales.add(new Gato("Misi"));
        animales.add(new Vaca("Bessie"));
        animales.add(new Perro("Firulais"));

        for (Animal animal : animales) {
            animal.describirAnimal();
            animal.hacerSonido();
            System.out.println();
        }
    }
}