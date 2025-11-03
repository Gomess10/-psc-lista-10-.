class Pessoa {
    String nome;
    int idade;
    String cpf;
    String email;

    Pessoa(String nome, int idade, String cpf, String email) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.email = email;
    }

    void andar() { System.out.println(nome + " está andando."); }
    void comer() { System.out.println(nome + " está comendo."); }
    void dormir() { System.out.println(nome + " está dormindo."); }
    void falar() { System.out.println(nome + " está falando."); }
}

class Carro {
    String marca;
    String modelo;
    int ano;
    String cor;

    Carro(String marca, String modelo, int ano, String cor) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
    }

    void acelerar() { System.out.println(marca + " acelerando."); }
    void frear() { System.out.println(marca + " freando."); }
    void ligar() { System.out.println(marca + " ligado."); }
    void buzinar() { System.out.println(marca + " buzina."); }
}

class Animal {
    String especie;
    int idade;
    String cor;
    double peso;

    Animal(String especie, int idade, String cor, double peso) {
        this.especie = especie;
        this.idade = idade;
        this.cor = cor;
        this.peso = peso;
    }

    void comer() { System.out.println(especie + " está comendo."); }
    void dormir() { System.out.println(especie + " está dormindo."); }
    void correr() { System.out.println(especie + " está correndo."); }
    void brincar() { System.out.println(especie + " está brincando."); }
}

class Computador {
    String processador;
    int memoriaRAM;
    int HD;
    String placaVideo;

    Computador(String processador, int memoriaRAM, int HD, String placaVideo) {
        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.HD = HD;
        this.placaVideo = placaVideo;
    }

    void ligar() { System.out.println("Computador ligado."); }
    void processarDados() { System.out.println("Processando dados..."); }
    void salvarArquivos() { System.out.println("Arquivos salvos."); }
    void exibirImagem() { System.out.println("Imagem exibida."); }
}

class Celular {
    String marca;
    String modelo;
    String cor;
    int bateria;

    Celular(String marca, String modelo, String cor, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.bateria = bateria;
    }

    void ligar() { System.out.println(marca + " ligado."); }
    void tirarFoto() { System.out.println("Foto tirada."); }
    void enviarMensagem() { System.out.println("Mensagem enviada."); }
    void tocarMusica() { System.out.println("Música tocando."); }
}

class Televisao {
    int tamanho;
    String marca;
    String resolucao;
    String modelo;

    Televisao(int tamanho, String marca, String resolucao, String modelo) {
        this.tamanho = tamanho;
        this.marca = marca;
        this.resolucao = resolucao;
        this.modelo = modelo;
    }

    void ligar() { System.out.println("TV ligada."); }
    void mudarCanal() { System.out.println("Canal mudado."); }
    void aumentarVolume() { System.out.println("Volume aumentado."); }
    void desligar() { System.out.println("TV desligada."); }
}

class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    String genero;

    Livro(String titulo, String autor, int numeroPaginas, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.genero = genero;
    }

    void abrir() { System.out.println("Livro aberto."); }
    void ler() { System.out.println("Lendo o livro."); }
    void folhear() { System.out.println("Folheando o livro."); }
    void fechar() { System.out.println("Livro fechado."); }
}

class Relogio {
    String marca;
    String cor;
    String tipo;
    String material;

    Relogio(String marca, String cor, String tipo, String material) {
        this.marca = marca;
        this.cor = cor;
        this.tipo = tipo;
        this.material = material;
    }

    void marcarHora() { System.out.println("Hora marcada."); }
    void despertar() { System.out.println("Despertador tocando."); }
    void cronometrar() { System.out.println("Cronômetro iniciado."); }
    void ajustarHorario() { System.out.println("Horário ajustado."); }
}

class Casa {
    String cor;
    int numero;
    String tamanho;
    String endereco;

    Casa(String cor, int numero, String tamanho, String endereco) {
        this.cor = cor;
        this.numero = numero;
        this.tamanho = tamanho;
        this.endereco = endereco;
    }

    void abrirPorta() { System.out.println("Porta aberta."); }
    void fecharJanela() { System.out.println("Janela fechada."); }
    void acenderLuz() { System.out.println("Luz acesa."); }
    void trancarPorta() { System.out.println("Porta trancada."); }
}

class Bicicleta {
    String cor;
    String tamanho;
    String marca;

    Bicicleta(String cor, String tamanho, String marca) {
        this.cor = cor;
        this.tamanho = tamanho;
        this.marca = marca;
    }

    void pedalar() { System.out.println("Pedalando a bicicleta."); }
    void frear() { System.out.println("Bicicleta freada."); }
    void virar() { System.out.println("Bicicleta virada."); }
}

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa("Gabriel", 20, "123.456.789-00", "gabriel@email.com");
        Carro carro = new Carro("Fiat", "Uno", 2020, "Vermelho");
        Animal animal = new Animal("Cachorro", 3, "Marrom", 10.5);
        Computador computador = new Computador("Intel i5", 16, 500, "NVIDIA GTX 1660");
        Celular celular = new Celular("Samsung", "S22", "Preto", 80);
        Televisao tv = new Televisao(55, "LG", "4K", "OLED");
        Livro livro = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1200, "Fantasia");
        Relogio relogio = new Relogio("Casio", "Preto", "Digital", "Plástico");
        Casa casa = new Casa("Azul", 101, "Grande", "Rua das Flores");
        Bicicleta bicicleta = new Bicicleta("Vermelha", "M", "Caloi");

        pessoa.andar();
        carro.acelerar();
        animal.brincar();
        computador.ligar();
        celular.tirarFoto();
        tv.mudarCanal();
        livro.ler();
        relogio.despertar();
        casa.acenderLuz();
        bicicleta.pedalar();
    }
}
