//implementa o contrato para a lógica de PIX.
public class PagamentoPix implements ProcessadorPagamento {
    private boolean pagamentoConfirmado = false;
    @Override
    public String iniciarPagamento(Pedido pedido){
        System.out.println("Processo PIX para o pedido " + pedido.getId() + " no valor de R$ " + pedido.getValorTotal());
        System.out.println("QRCODE gerado: (simulando codigo PIX copia-e-cola)");
        System.out.println("Aguardando pegamento pelo cliente...");


        //Simulação: 50% de chance de cliente pagar na hora.
        if (Math.random() > 0.5 ) {
            this.pagamentoConfirmado = true;
        }

        return "PIX" + new java.util.Random().nextInt(1000);
    }

    @Override
    public StatusPagamento verificarStatus(String idTransacao) {
        System.out.println("consulta banco central para o PIX: " + idTransacao);
        //simulado que a confirmação chegou.
        if (this.pagamentoConfirmado) {
            return  StatusPagamento.APROVADO;
        }
        return StatusPagamento.PENDENTE;








    }






}
