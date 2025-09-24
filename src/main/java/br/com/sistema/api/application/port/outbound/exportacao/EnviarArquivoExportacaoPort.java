package br.com.sistema.api.application.port.outbound.exportacao;

import com.amazonaws.services.s3.model.ObjectMetadata;

import java.io.File;
import java.util.Optional;

public interface EnviarArquivoExportacaoPort {
    boolean enviarParaBucketS3(File file, String filename, Optional<ObjectMetadata> metadata);
}
