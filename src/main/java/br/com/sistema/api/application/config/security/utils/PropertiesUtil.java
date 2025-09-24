package br.com.sistema.api.application.config.security.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PropertiesUtil {

    private static final Logger LOGGER = LoggerFactory.getLogger(PropertiesUtil.class);
    private static PropertiesUtil propUtil;
    private Properties props;
    private String response;

    private PropertiesUtil() {
        try {
            InputStream is = PropertiesUtil.class.getResourceAsStream("/application.properties");
            props = new Properties();
            props.load(is);
        } catch (IOException ex) {
            LOGGER.error("[ERRO] " + ex);
        }
    }

    public static synchronized PropertiesUtil get() {
        if (propUtil == null) {
            propUtil = new PropertiesUtil();
        }
        return propUtil;
    }

    public String property(String property) {
        return this.props.getProperty(property);
    }
}