public class Funcionario {

    private ContraCheque contraCheque;
    private FolhaPagamento folhaPagamento;

    public Funcionario (FabricaAbstrata fabrica) {
        this.contraCheque = fabrica.createContraCheque();
        this.folhaPagamento = fabrica.createFolhaPagamento();
    }

    public String emitirContraCheque() {
        return this.contraCheque.emitir();
    }

    public String emitirFolhaPagamento() {
        return this.folhaPagamento.emitir();
    }
}