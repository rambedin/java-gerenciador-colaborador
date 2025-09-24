package br.com.sistema.api.adapter.out.s3;

import java.io.File;
import java.util.List;
import java.util.Optional;

import br.com.sistema.api.application.port.outbound.exportacao.EnviarArquivoExportacaoPort;
import br.com.sistema.api.application.port.outbound.exportacao.ExcluirArquivoExportacaoPort;
import br.com.sistema.api.application.port.outbound.exportacao.ObterArquivoExportacaoPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Service
public class CongeladoAdapterOutS3Service extends FileAdapterOutS3Service
        implements EnviarArquivoExportacaoPort,
        ExcluirArquivoExportacaoPort,
        ObterArquivoExportacaoPort {

    @Value("${bucket.name.verbas}")
    private String bucketName;

    @Autowired
    private FileAdapterOutS3Service s3ClientInstance;

    @Override
    public boolean enviarParaBucketS3(File file, String filename, Optional<ObjectMetadata> metadata) {
        try {
            AmazonS3 s3Client = s3ClientInstance.createClient();
            if (s3Client != null) {
                log.info("[INFO] S3 client instanciado com sucesso!");

                PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, filename, file);

                if (metadata.isPresent()) {
                    putObjectRequest.setMetadata(metadata.get());
                }

                s3Client.putObject(putObjectRequest);

                log.info("Arquivo enviado com sucesso para o bucket S3: {}", bucketName);
                return true;
            }
        } catch (Exception e) {
            log.error("Não foi possível enviar o arquivo para o bucket S3: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean excluirDoBucketS3(List<String> filenames) {
        try {
            AmazonS3 s3Client = s3ClientInstance.createClient();
            filenames.forEach(name -> {
                DeleteObjectRequest deleteObjectRequest = new DeleteObjectRequest(this.bucketName, name);
                s3Client.deleteObject(deleteObjectRequest);
                log.info("Arquivo {} excluído com sucesso do bucket {}", name, bucketName);
            });
            return true;
        } catch (Exception e) {
            log.error("Não foi possível excluir o arquivo do bucket: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean obterDoBucketS3(String filename) {
        try {
            AmazonS3 s3Client = s3ClientInstance.createClient();
            GetObjectRequest getObjectRequest = new GetObjectRequest(this.bucketName, filename);
            S3Object s3Object = s3Client.getObject(getObjectRequest);

            if (s3Object != null) {
                log.info("Arquivo {} encontrado no bucket {}", filename, bucketName);
                return true;
            } else {
                log.info("Arquivo {} não encontrado no bucket {}", filename, bucketName);
                return false;
            }
        } catch (Exception e) {
            log.error("Erro ao buscar arquivo no bucket: " + e.getMessage());
            return false;
        }
    }
}