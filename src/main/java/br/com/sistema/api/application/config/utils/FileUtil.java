package br.com.sistema.api.application.config.utils;

import java.io.File;

public class FileUtil {

    public static String getAbsolutePath(String filename) throws Exception {

        String path = "";

        File file = new File(filename);

        if(file.isFile()){
            path = file.getAbsolutePath();
        }
        else throw new Exception("Arquivo não encontrado: " + filename);

        return path;
    }

}
