package rail.stream.vision.config;

import java.util.List;
import java.util.Optional;

import org.picocontainer.DefaultPicoContainer;
import org.picocontainer.MutablePicoContainer;


public class DeviewAppPicoContainer {

    private static volatile DeviewAppPicoContainer deviewAppPicoContainer;

    private MutablePicoContainer picoContainer;

    private boolean frozen = false;


    private DeviewAppPicoContainer(MutablePicoContainer picoContainer){
        this.picoContainer = picoContainer;
    }

    // To initialize an empty PicoContainer
    public static synchronized DeviewAppPicoContainer getInstance(){

        if(deviewAppPicoContainer == null){
            MutablePicoContainer picoInstance = new DefaultPicoContainer();
            deviewAppPicoContainer = new DeviewAppPicoContainer(picoInstance);
        }

        return deviewAppPicoContainer;
    }

    public void addComponents(List<?> addedComponents){
        checkNotFrozen();
        for(Object obj : addedComponents){
            picoContainer.addComponent(obj);
        }
    }

    public <T> void addComponent(T addedComponent){
        checkNotFrozen();
        picoContainer.addComponent(addedComponent);
    }

    public <T> void addComponent(Class<T> componentType){
        checkNotFrozen();
        picoContainer.addComponent(componentType);
    }

    public <T> void addComponent(Class<T> componentType, Class<? extends T> implementation){
        checkNotFrozen();
        picoContainer.addComponent(componentType, implementation);
    }


    public <T> T getComponent(Class<T> componentType) {
        freeze(); 
        return picoContainer.getComponent(componentType);
    }


    // The method of checking the work with the container, If the work with the container is already underway, then new components cannot be added to it.
    private void checkNotFrozen() {
        if (frozen) {
            throw new IllegalStateException("Container is frozen. Cannot add components after usage.");
        }
    }

    private void freeze() {
        this.frozen = true;
    }


    public <T> Optional<T> getComponentOptional(Class<T> componentType) {
        try {
            freeze();
            return Optional.ofNullable(picoContainer.getComponent(componentType));
        } catch (Exception e) {
            return Optional.empty();
        }
    }


    public boolean containsComponent(Class<?> componentType) {
        try {
            return picoContainer.getComponent(componentType) != null;
        } catch (Exception e) {
            return false;
        }
    }


    public void dispose() {
        synchronized (DeviewAppPicoContainer.class) {
            if (picoContainer != null) {
                picoContainer.dispose();
            }
        }
    }
}
