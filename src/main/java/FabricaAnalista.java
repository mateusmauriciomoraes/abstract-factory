public class FabricaAnalista implements FabricaAbstrata{

    @Override
    public ContraCheque createContraCheque() {
        return new ContraChequeAnalista();
    }

    @Override
    public FolhaPagamento createFolhaPagamento() {
        return new FolhaPagamentoAnalista();
    }
}
