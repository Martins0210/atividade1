class Funcionario extends Pessoa {
    private String setor;
    private boolean trabalhando;

    public Funcionario(String nome, int idade, String sexo, String setor){
        super(nome, idade, sexo);
        this.setor = setor;
        this.trabalhando = false;
    }

    public void mudarTrabalho(){
        trabalhando = !trabalhando;
        System.out.println("Status de trabalho"+ (trabalhando ? "trabalhando" : "de folga"));
    }
}
