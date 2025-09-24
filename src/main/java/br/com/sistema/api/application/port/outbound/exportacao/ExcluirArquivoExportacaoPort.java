package br.com.sistema.api.application.port.outbound.exportacao;

import java.util.List;

public interface ExcluirArquivoExportacaoPort {
    boolean excluirDoBucketS3(List<String> filenames);
}
