import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    @Test
    void deveEmitirContraChequeAnalista(){
        FabricaAbstrata fabrica = new FabricaAnalista();
        Funcionario funcionario = new Funcionario(fabrica);
        assertEquals("Contra Cheque de Analista", funcionario.emitirContraCheque());
    }

    @Test
    void deveEmitirContraChequeCoordenador(){
        FabricaAbstrata fabrica = new FabricaCoordenador();
        Funcionario funcionario = new Funcionario(fabrica);
        assertEquals("Contra Cheque de Coordenador", funcionario.emitirContraCheque());
    }

    @Test
    void deveEmitirFolhaPagamentoAnalista(){
        FabricaAbstrata fabrica = new FabricaAnalista();
        Funcionario funcionario = new Funcionario(fabrica);
        assertEquals("Folha de Pagamento de Analista", funcionario.emitirFolhaPagamento());
    }

    @Test
    void deveEmitirFolhaPagamentoCoordenador(){
        FabricaAbstrata fabrica = new FabricaCoordenador();
        Funcionario funcionario = new Funcionario(fabrica);
        assertEquals("Folha de Pagamento de Coordenador", funcionario.emitirFolhaPagamento());
    }
}
