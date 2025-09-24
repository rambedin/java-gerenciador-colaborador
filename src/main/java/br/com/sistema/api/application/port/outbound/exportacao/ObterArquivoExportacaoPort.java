package br.com.sistema.api.application.port.outbound.exportacao;

public interface ObterArquivoExportacaoPort {
    boolean obterDoBucketS3(String filename);
}
