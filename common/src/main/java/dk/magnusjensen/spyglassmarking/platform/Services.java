package dk.magnusjensen.spyglassmarking.platform;

import dk.magnusjensen.spyglassmarking.platform.services.INetworkHelper;

import java.util.ServiceLoader;

public final class Services {
    public static final INetworkHelper NETWORK = load(INetworkHelper.class);

    private Services() {
    }

    private static <T> T load(Class<T> clazz) {
        return ServiceLoader.load(clazz, Services.class.getClassLoader())
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("No implementation found for " + clazz.getName()));
    }
}
