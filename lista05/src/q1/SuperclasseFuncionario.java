package q1;

public class SuperclasseFuncionario {
	
	protected String nome;
	protected double salario;
	
	public SuperclasseFuncionario(String nome, double salario ) {
		this.nome=nome;
		this.salario=salario;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}
	
	//metodos
	
	public double calcularBonus() {
		double bonus=salario*0.10;
		salario=salario+bonus;
		return bonus;
	}
	public void dadosRH() {
		
		
		System.out.println("Nome: "+nome);
		System.out.println("Salario: "+salario);
		System.out.println("Bonus: "+ calcularBonus());
		System.out.println("");
	}
}
