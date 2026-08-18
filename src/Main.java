import static java.lang.IO.*;

void main() {

    println("Digite o nome do Personagem:");
    String nome = readln();

    PersonagemJogo personagem = new PersonagemJogo(nome);
    

    boolean jogando = true;

    while (jogando) {
        println("\n=== MENU DO PERSONAGEM ===");
        println("1. Atacar");
        println("2. Descansar");
        println("3. Receber Dano");
        println("4. Ver Status");
        println("0. Sair");
        print("Escolha uma opção: ");

        int opcao = Integer.parseInt(readln());

        switch (opcao) {
            case 1:
                personagem.atacar();
                break;

            case 2:
                print("Digite a quantidade de energia para recuperar: ");
                int pontos = Integer.parseInt(readln());
                personagem.descansar(pontos);
                break;

            case 3:
                print("Digite a quantidade de dano: ");
                int dano = Integer.parseInt(readln());
                personagem.receberDano(dano);
                break;

            case 4:
                println("\n--- STATUS ATUAL ---");
                println("Nome: " + personagem.getNome());
                println("Nível: " + personagem.getNivel());
                println("Vida: " + personagem.getVida());
                println("Energia: " + personagem.getEnergia());
                println("Estado: " + personagem.getStatus());
                break;

            case 0:
                println("Saindo do jogo...");
                jogando = false;
                break;

            default:
                println("Opção inválida! Tente novamente.");
                break;
        }
    }
}


