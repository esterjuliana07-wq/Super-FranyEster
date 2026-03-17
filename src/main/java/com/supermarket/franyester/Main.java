package com.supermarket.franyester;

import java.util.*;

// ================== PRODUCTO ==================
class Producto {
    String nombre;
    double precio;
    int cantidad;
    int pasillo;

    public Producto(String nombre, double precio, int cantidad, int pasillo) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.pasillo = pasillo;
    }
}

// ================== PASILLO ==================
class Pasillo {
    int id;
    String nombre;

    public Pasillo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
}

// ================== EMPLEADO ==================
class Empleado {
    String nombre;
    String cargo;

    public Empleado(String nombre, String cargo) {
        this.nombre = nombre;
        this.cargo = cargo;
    }
}

// ================== VENTA ==================
class Venta {
    List<Producto> productos = new ArrayList<>();
    double total = 0;

    public void agregarProducto(Producto p, int cantidad) {
        if (p.cantidad >= cantidad) {
            p.cantidad -= cantidad;
            total += p.precio * cantidad;
        } else {
            System.out.println("Stock insuficiente de " + p.nombre);
        }
    }

    public void mostrarVenta() {
        System.out.println("Total de venta: $" + total);
    }
}

// ================== USUARIO ==================
abstract class Usuario {
    String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    abstract void menu(Supermercado sm);
}

// ================== ADMINISTRADOR ==================
class Administrador extends Usuario {

    public Administrador(String nombre) {
        super(nombre);
    }

    @Override
    void menu(Supermercado sm) {
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n--- MENU ADMIN ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Ver productos");
            System.out.println("3. Agregar empleado");
            System.out.println("4. Ver empleados");
            System.out.println("5. Ver reportes");
            System.out.println("0. Salir");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    System.out.print("Cantidad: ");
                    int cant = sc.nextInt();
                    System.out.print("Pasillo: ");
                    int pasillo = sc.nextInt();

                    sm.productos.add(new Producto(nombre, precio, cant, pasillo));
                    break;

                case 2:
                    sm.mostrarProductos();
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Nombre empleado: ");
                    String emp = sc.nextLine();
                    System.out.print("Cargo: ");
                    String cargo = sc.nextLine();

                    sm.empleados.add(new Empleado(emp, cargo));
                    break;

                case 4:
                    sm.mostrarEmpleados();
                    break;

                case 5:
                    sm.reportes();
                    break;
            }

        } while (op != 0);
    }
}

// ================== CAJERO ==================
class Cajero extends Usuario {

    public Cajero(String nombre) {
        super(nombre);
    }

    @Override
    void menu(Supermercado sm) {
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n--- MENU CAJERO ---");
            System.out.println("1. Realizar venta");
            System.out.println("2. Ver productos");
            System.out.println("0. Salir");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    Venta venta = new Venta();
                    int opc;

                    do {
                        sm.mostrarProductos();
                        System.out.print("Seleccione producto (-1 salir): ");
                        int i = sc.nextInt();

                        if (i == -1) break;

                        System.out.print("Cantidad: ");
                        int c = sc.nextInt();

                        venta.agregarProducto(sm.productos.get(i), c);

                    } while (true);

                    venta.mostrarVenta();
                    sm.ventas.add(venta);
                    break;

                case 2:
                    sm.mostrarProductos();
                    break;
            }

        } while (op != 0);
    }
}

// ================== SUPERMERCADO ==================
class Supermercado {
    List<Producto> productos = new ArrayList<>();
    List<Empleado> empleados = new ArrayList<>();
    List<Venta> ventas = new ArrayList<>();

    public void mostrarProductos() {
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            System.out.println(i + ". " + p.nombre + " | $" + p.precio + " | Stock: " + p.cantidad);
        }
    }

    public void mostrarEmpleados() {
        for (Empleado e : empleados) {
            System.out.println(e.nombre + " - " + e.cargo);
        }
    }

    public void reportes() {
        System.out.println("\n--- REPORTES ---");

        System.out.println("Productos registrados: " + productos.size());
        System.out.println("Empleados: " + empleados.size());
        System.out.println("Ventas realizadas: " + ventas.size());
    }
}

// ================== MAIN ==================
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Supermercado sm = new Supermercado();

        int tipo;

        do {
            System.out.println("\n--- LOGIN ---");
            System.out.println("1. Administrador");
            System.out.println("2. Cajero");
            System.out.println("0. Salir");
            tipo = sc.nextInt();

            switch (tipo) {
                case 1:
                    Usuario admin = new Administrador("Admin");
                    admin.menu(sm);
                    break;

                case 2:
                    Usuario cajero = new Cajero("Cajero");
                    cajero.menu(sm);
                    break;
            }

        } while (tipo != 0);
    }
}