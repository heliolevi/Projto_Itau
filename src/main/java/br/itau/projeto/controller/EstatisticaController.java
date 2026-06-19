package br.itau.projeto.controller;

import br.itau.projeto.EstatisticaResponse;
import br.itau.projeto.TransacaoRepository;
import br.itau.projeto.TransacaoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {

    private final TransacaoRepository repository;

    public EstatisticaController(TransacaoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<EstatisticaResponse> obterEstatisticas() {
        List<TransacaoRequest> todasTransacoes = repository.buscarTodas();

        OffsetDateTime sessentaSegundosAtras = OffsetDateTime.now().minusSeconds(60);

        DoubleSummaryStatistics stats = todasTransacoes.stream()
                .filter(t -> t.getDataHora().isAfter(sessentaSegundosAtras))
                .mapToDouble(t -> t.getValor().doubleValue())
                .summaryStatistics();

        if (stats.getCount() == 0) {
            return ResponseEntity.ok(new EstatisticaResponse());
        }

        return ResponseEntity.ok(new EstatisticaResponse(
                stats.getCount(),
                stats.getSum(),
                stats.getAverage(),
                stats.getMin(),
                stats.getMax()
        ));
    }
}