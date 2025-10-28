package q2;

public class SuperCalculadora {
	
	//metodos
	
	public void somar(int num1, int num2) {
		
		int resultado=num1+num2;
		System.out.println("(Método chamado: somar(int, int)");
		System.out.println("A soma de "+num1+ "somado com"+num2+" é igual a: "+resultado);
	}
public void somar(double num1, double num2) {
		
		double resultado=num1+num2;
		System.out.println("(Método chamado: somar(double, double)");
		System.out.println("A soma de "+num1+ "somado com"+num2+" é igual a: "+resultado);
	}

public void somar(int num1, int num2, int num3) {
	
	double resultado=num1+num2+num3;
	System.out.println("(Método chamado: somar(int, int,int)");
	System.out.println("A soma de "+num1+ "com"+num2+"com"+num3+" é igual a: "+resultado);
}


public void somar(double num1, double num2, double num3) {
	
	double resultado=num1+num2+num3;
	System.out.println("(Método chamado: somar(double, double, double)");
	System.out.println("A soma de "+num1+ "com"+num2+"com"+num3+" é igual a: "+resultado);
}





public void subtrair(double num1, double num2) {
		
		double resultado=num1-num2;
		System.out.println("(Método chamado: somar(double, double)");
		System.out.println("A subtracao de "+num1+ " com"+num2+" é igual a: "+resultado);
	}

public void subtrair(int num1, int num2) {
	
	double resultado=num1-num2;
	System.out.println("(Método chamado: somar(double, double)");
	System.out.println("A subtracao de "+num1+ " com"+num2+" é igual a: "+resultado);
}

public void subtrair(double num1, double num2, double num3) {
	
	double resultado=num1-num2-num3;
	System.out.println("(Método chamado: somar(double, double, double)");
	System.out.println("A subtracao de "+num1+ "com"+num2+"com"+num3+" é igual a: "+resultado);
}

public void subtrair(int num1, int num2, int num3) {
	
	double resultado=num1-num2-num3;
	System.out.println("(Método chamado: somar(int,int, int)");
	System.out.println("A subtracao de "+num1+ "com"+num2+"com"+num3+" é igual a: "+resultado);
}












public void multiplicar(int num1, int num2,int num3) {
	
	int resultado=num1*num2*num3;
	System.out.println("(Método chamado: somar(int, int, int)");
	System.out.println("A multiplicacao de "+num1+ "vezes"+num2+"vezes"+num3+" é igual a: "+resultado);
}

// FAZER OS OUTROS 3 METODOS





public void dividir(double num1, double num2, double num3) {
	
	double resultado=(num1/num2)/num3;
	
	if(num1==0&&num2==0&&num3==0) {
		System.out.println("Não permitido divisaõ por 0");
	}
	else {
		
	}
	
	System.out.println("(Método chamado: somar(double, double)");
	System.out.println("A divisao de "+num1+ "dividido por "+num2+"dividido por "+num3+" é igual a: "+resultado);
}



public void dividirr(int num1, int num2, int  num3) {
	
	double resultado=(num1/num2)/num3;
	
	if(num1==0&&num2==0&&num3==0) {
		System.out.println("Não permitido divisaõ por 0");
	}
	else {
		
	}
	
	System.out.println("(Método chamado: somar(int, int, int)");
	System.out.println("A divisao de "+num1+ "dividido por "+num2+"dividido por "+num3+" é igual a: "+resultado);
}





public void dividirr(double num1, double num2) {
	
	double resultado=num1/num2;
	
	if(num1==0&&num2==0) {
		System.out.println("Não permitido divisaõ por 0");
	}
	else {
		
	}
	
	System.out.println("(Método chamado: somar(double, double)");
	System.out.println("A divisao de "+num1+ "dividido por "+num2+" é igual a: "+resultado);
}

public void dividirr(int num1, int num2) {
	
	double resultado=num1/num2;
	
	if(num1==0&&num2==0) {
		System.out.println("Não permitido divisaõ por 0");
	}
	else {
		
	}
	
	System.out.println("(Método chamado: somar(int, int)");
	System.out.println("A divisao de "+num1+ "dividido por "+num2+" é igual a: "+resultado);
}





public void exibirInformacoes() {
	System.out.println("“Esta é uma calculadora padrão");
}




}
