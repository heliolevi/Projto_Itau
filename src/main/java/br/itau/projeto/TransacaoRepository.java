package br.itau.projeto;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {
    private  final List<TransacaoRequest> transacoes = new ArrayList<>();

    public void salvar(TransacaoRequest transacao){
        this.transacoes.add(transacao);
    }

    public void limparTudo() {
        this.transacoes.clear();
    }

    public List<TransacaoRequest> buscarTodas() {
        return this.transacoes;
    }
}
