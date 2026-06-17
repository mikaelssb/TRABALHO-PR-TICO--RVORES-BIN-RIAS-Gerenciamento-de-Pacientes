package GerenciamentoEstrutura;

public class ArvoreBinaria {

    No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public void inserir(Paciente paciente) {
        raiz = inserirRecursivo(raiz, paciente);
    }

    private No inserirRecursivo(No no, Paciente paciente) {
        if (no == null) {
            return new No(paciente);
        }

        if (paciente.numeroProntuario < no.paciente.numeroProntuario) {
            no.esquerda = inserirRecursivo(no.esquerda, paciente);
        } else if (paciente.numeroProntuario > no.paciente.numeroProntuario) {
            no.direita = inserirRecursivo(no.direita, paciente);
        } else {
            System.out.println("Prontuario ja cadastrado!");
        }

        return no;
    }

    public Paciente buscar(int numeroProntuario) {
        No resultado = buscarRecursivo(raiz, numeroProntuario);
        if (resultado == null) {
            return null;
        }
        return resultado.paciente;
    }

    private No buscarRecursivo(No no, int numeroProntuario) {
        if (no == null) {
            return null;
        }

        if (numeroProntuario == no.paciente.numeroProntuario) {
            return no;
        } else if (numeroProntuario < no.paciente.numeroProntuario) {
            return buscarRecursivo(no.esquerda, numeroProntuario);
        } else {
            return buscarRecursivo(no.direita, numeroProntuario);
        }
    }

    public void remover(int numeroProntuario) {
        if (buscar(numeroProntuario) == null) {
            System.out.println("Paciente nao encontrado.");
            return;
        }
        raiz = removerRecursivo(raiz, numeroProntuario);
        System.out.println("Paciente removido com sucesso.");
    }

    private No removerRecursivo(No no, int numeroProntuario) {
        if (no == null) {
            return null;
        }

        if (numeroProntuario < no.paciente.numeroProntuario) {
            no.esquerda = removerRecursivo(no.esquerda, numeroProntuario);
        } else if (numeroProntuario > no.paciente.numeroProntuario) {
            no.direita = removerRecursivo(no.direita, numeroProntuario);
        } else {

            if (no.esquerda == null && no.direita == null) {
                return null;
            }

            if (no.esquerda == null) {
                return no.direita;
            }

            if (no.direita == null) {
                return no.esquerda;
            }

            No sucessor = encontrarMenor(no.direita);
            no.paciente = sucessor.paciente;
            no.direita = removerRecursivo(no.direita, sucessor.paciente.numeroProntuario);
        }

        return no;
    }

    public void exibirEmOrdem() {
        if (raiz == null) {
            System.out.println("Arvore vazia.");
            return;
        }
        System.out.println("=== Pacientes em Ordem Crescente (Em-Ordem) ===");
        emOrdem(raiz);
    }

    private void emOrdem(No no) {
        if (no != null) {
            emOrdem(no.esquerda);
            no.paciente.exibir();
            emOrdem(no.direita);
        }
    }

    public void exibirPreOrdem() {
        if (raiz == null) {
            System.out.println("Arvore vazia.");
            return;
        }
        System.out.println("=== Pacientes em Pre-Ordem ===");
        preOrdem(raiz);
    }

    private void preOrdem(No no) {
        if (no != null) {
            no.paciente.exibir();
            preOrdem(no.esquerda);
            preOrdem(no.direita);
        }
    }

    public void exibirPosOrdem() {
        if (raiz == null) {
            System.out.println("Arvore vazia.");
            return;
        }
        System.out.println("=== Pacientes em Pos-Ordem ===");
        posOrdem(raiz);
    }

    private void posOrdem(No no) {
        if (no != null) {
            posOrdem(no.esquerda);
            posOrdem(no.direita);
            no.paciente.exibir();
        }
    }

    public void mostrarMaiorProntuario() {
        if (raiz == null) {
            System.out.println("Arvore vazia.");
            return;
        }
        No maior = encontrarMaior(raiz);
        System.out.println("=== Paciente com Maior Prontuario ===");
        maior.paciente.exibir();
    }

    private No encontrarMaior(No no) {
        if (no.direita == null) {
            return no;
        }
        return encontrarMaior(no.direita);
    }

    public void mostrarMenorProntuario() {
        if (raiz == null) {
            System.out.println("Arvore vazia.");
            return;
        }
        No menor = encontrarMenor(raiz);
        System.out.println("=== Paciente com Menor Prontuario ===");
        menor.paciente.exibir();
    }

    private No encontrarMenor(No no) {
        if (no.esquerda == null) {
            return no;
        }
        return encontrarMenor(no.esquerda);
    }

    public void mostrarQuantidade() {
        int total = contarRecursivo(raiz);
        System.out.println("Total de pacientes cadastrados: " + total);
    }

    private int contarRecursivo(No no) {
        if (no == null) {
            return 0;
        }
        return 1 + contarRecursivo(no.esquerda) + contarRecursivo(no.direita);
    }

    public void mostrarAlturaPorNos() {
        int altura = calcularAlturaPorNos(raiz);
        System.out.println("Altura da arvore: " + altura);
    }

    private int calcularAlturaPorNos(No no) {
        if (no == null) {
            return 0;
        }
        int alturaEsquerda = calcularAlturaPorNos(no.esquerda);
        int alturaDireita = calcularAlturaPorNos(no.direita);

        if (alturaEsquerda > alturaDireita) {
            return 1 + alturaEsquerda;
        } else {
            return 1 + alturaDireita;
        }
    }
    
    public void mostrarAlturaPorArestas() {
        int altura = calcularAlturaPorArestas(raiz);
        System.out.println("Altura da arvore: " + altura);
    }
    
    private int calcularAlturaPorArestas(No no) {
        if (no == null) {
            return -1;
        }
        int alturaEsquerda = calcularAlturaPorArestas(no.esquerda);
        int alturaDireita = calcularAlturaPorArestas(no.direita);

        if (alturaEsquerda > alturaDireita) {
            return 1 + alturaEsquerda;
        } else {
            return 1 + alturaDireita;
        }
    }
}

