// *** ABSTRAÇÃO AQUI ***
//Nosso contrato. Todo processador deve saber
// como 'iniciarPamento' e 'verificarStatus'
public interface ProcessadorPagamento {


    //inicia o processo de pagamento e retorna uum ID da trasação
    String iniciarPagamento(Pedido pedido);


    //Verfica os status de uma transação existente
    StatusPagamento verificarStatus(String idTransacao);
}

