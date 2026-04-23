public class Main {
    public static void main(String[] args) {
        Empregado[] empregados = new Empregado[4];

        empregados[0] = new EmpregadoHorista(1, "Jose", 140, 200);
        empregados[1] = new EmpregadoComissionado(2, "Frederico", 350000, 20);
        empregados[2] = new EmpregadoHorista(3, "Godofredo", 200, 300);
        empregados[3] = new EmpregadoComissionado(4, "Manoel", 500000, 25);

        for (Empregado empregado : empregados) {
            System.out.println(empregado.matricula + " - " + empregado.nome + " R$ " + empregado.calcularSalario());
        }
    }
}
