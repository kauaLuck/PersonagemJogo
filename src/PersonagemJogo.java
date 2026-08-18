public class PersonagemJogo {
    private String nome;
    private int vida;
    private int energia;
    private int nivel;

    public PersonagemJogo(String nome) {
        this.nome = nome;
        this.vida = 100;
        this.energia = 100;
        this.nivel = 1;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }


    public int getEnergia() {
        return energia;
    }


    public int getNivel() {
        return nivel;
    }


    public void receberDano(int dano) {
        this.vida -= dano;

        if (this.vida <= 0) {
            this.vida = 0;
            IO.println(nome + " Morreu");
        }else {
            IO.println(nome + " levou " + dano + " de dano!");
        }
    }

    public void descansar(int pontosRecuperados) {
        this.energia += pontosRecuperados;

        if (this.energia > 100) {
            this.energia = 100;
        }

        IO.println(nome + " descansou! Energia atual: " + this.energia);
    }

    public void atacar(){
        int custodeAtaque = 10;

        if (this.energia >= custodeAtaque){
            this.energia -= custodeAtaque;
            IO.println(nome + " realizou um ataque!");
        }else{
            IO.println(nome + " está sem energia");
        }
    }

    public String getStatus() {
        return (this.vida > 0) ? "Vivo" : "Derrotado";
    }


}
