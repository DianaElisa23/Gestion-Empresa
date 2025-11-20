public class EmpleadoFreelance extends Empleado implements Beneficiable {
    private int horasTrabajadas;
    private double tarifaHora;

    public EmpleadoFreelance(String nombre, String id, double salarioBase, int horasTrabajadas, double tarifaHora) {
        super(nombre, id, salarioBase);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
    }

    public double calcularSalario() {
        return (horasTrabajadas * tarifaHora) + calcularBonificacion();
    }

    @Override
    public double calcularBonificacion() {
        if (horasTrabajadas > 160) {
            return (horasTrabajadas * tarifaHora) * 0.05;
        }else {
            return 0;
        }
    }

    @Override
    public  double aplicarDescuntoSeguro() {
        return calcularSalario() * 0.03;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(double tarifaHora) {
        this.tarifaHora = tarifaHora;
    }

    


}

