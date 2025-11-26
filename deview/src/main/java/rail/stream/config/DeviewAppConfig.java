package rail.stream.config;


public class DeviewAppConfig {

    private static volatile DeviewAppConfig deviewAppConfig;

    private final DeviewAppPicoContainer configuredPicoContainer;

    private DeviewAppConfig(DeviewAppPicoContainer configuredPicoContainer){
        this.configuredPicoContainer = configuredPicoContainer;
    }

    public static DeviewAppConfig getConfigInstance(){

        DeviewAppConfig appConfig = deviewAppConfig;

        if(appConfig == null){
            
            synchronized(DeviewAppConfig.class){
                appConfig = deviewAppConfig;
                if(appConfig == null){
                    DeviewAppPicoContainer picoContainerApp = DeviewAppPicoContainer.getInstance();
                    picoContainerApp.addComponent(FXMLSimpleFactory.class);
                    appConfig = deviewAppConfig = new DeviewAppConfig(picoContainerApp);
                }
            }
        }

        return appConfig;

    } 

    public DeviewAppPicoContainer getPreparedPicoContainer(){
        return configuredPicoContainer;
    }

}
