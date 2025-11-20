public class Main {
    public static void main(String[] args) {
        EmpleadoTiempoCompleto empleado1 = new EmpleadoTiempoCompleto("Carlos", "S23017355", 1500, 2, "Desarrollo");
        EmpleadoFreelance empleado2 = new EmpleadoFreelance("Emilio", "S23017360", 8000, 200, 10);

        System.out.println(empleado1.mostrarInfo());
        System.out.println("Salario Total: " + empleado1.calcularSalario());
        System.out.println("Descuento Seguro: " + empleado1.aplicarDescuntoSeguro());   
        System.out.println();

        System.out.println(empleado2.mostrarInfo());
        System.out.println("Salario Total: " + empleado2.calcularSalario());
        System.out.println("Descuento Seguro: " + empleado2.aplicarDescuntoSeguro());

    }
}
