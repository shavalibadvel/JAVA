package config;

import java.io.*;
import java.util.Properties;



public class ConfigLoader {
    private static final Properties Props =load();
    private static  Properties load() {
       String env=System.getProperty("run.env","qa");
       String file ="config-"+env+".properties";
       Properties p = new Properties();
       try(InputStream in=ConfigLoader.class.getClassLoader().getResourceAsStream(file)){
           if(in==null) throw new IllegalStateException("Missing "+file);
           p.load(in);
       }catch(IOException e){throw new UncheckedIOException(e);}
       return p;
    }
    public static String baseUrl(){
        return System.getenv().getOrDefault("API_BASE_URL",Props.getProperty("base.url"));
    }
    public static String loginUsername(){
        return System.getenv().getOrDefault("TEST_USERNAME","smoker007");
    }
    public static String loginPassword(){
        return System.getenv().getOrDefault("TEST_PASSWORD","Smoker@007");
    }
}
