package br.com.sistema.api.adapter.out.s3;

import br.com.sistema.api.application.config.security.utils.PropertiesUtil;
import com.amazonaws.regions.Regions;

import com.amazonaws.auth.profile.ProfileCredentialsProvider;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class FileAdapterOutS3Service {

    private final Regions regionAWS;
//    private final boolean localEnv;


    public FileAdapterOutS3Service() {
//        this.localEnv = PropertiesUtil.get().property("env").equals("LOCAL");
        this.regionAWS = Regions.SA_EAST_1;
    }

    public AmazonS3 createClient() {
        AmazonS3 clientS3 = null;
        AmazonS3ClientBuilder s3Builder = AmazonS3ClientBuilder.standard();
        try {

            /*
            if (!localEnv) {
                s3Builder = AmazonS3ClientBuilder.standard().withRegion(regionAWS);
            } else {
                // Utiliza perfil local configurado no application.properties
                s3Builder = AmazonS3ClientBuilder.standard()
                        .withRegion(regionAWS)
                        .withCredentials(new ProfileCredentialsProvider());
            }
            */

            clientS3 = s3Builder.withRegion(regionAWS).build();
        } catch (Exception ex) {
            log.error("[ERROR] Falha ao criar S3 client.");
            log.info("[EXCEPTION] -> {}", ex);
        }

        return clientS3;
    }
}