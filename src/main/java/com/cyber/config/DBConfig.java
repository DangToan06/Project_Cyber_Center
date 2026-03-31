package com.cyber.config;

import java.io.InputStream;
import java.util.Properties;

public class DBConfig {
    private static Properties props = new Properties();

    static {
        try (InputStream is = DBConfig.class.getClassLoader().getResourceAsStream("db.properties")){
            if(is == null){
                throw new RuntimeException("Không tìm thấy file db.properties");
            }
            props.load(is);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = props.getProperty("db.url");
    public static final String USERNAME = props.getProperty("db.username");
    public static final String PASSWORD = props.getProperty("db.password");
}
