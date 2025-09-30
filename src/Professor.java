class Professor extends Pessoa {
    private String especialidade;
    private double salario;

    public Professor(String nome, int idade, String sexo, String especialidade, double salario){
        super(nome, idade, sexo);
        this.especialidade = especialidade;
        this.salario = salario;
    }

    public void receberAum(double valor){
        this.salario += valor;
        System.out.println("Novo salário"+ salario);
    }

    
}
