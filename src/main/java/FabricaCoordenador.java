public class FabricaCoordenador implements FabricaAbstrata{

    @Override
    public ContraCheque createContraCheque() {
        return new ContraChequeCoordenador();
    }

    @Override
    public FolhaPagamento createFolhaPagamento() {
        return new FolhaPagamentoCoordenador();
    }
}
