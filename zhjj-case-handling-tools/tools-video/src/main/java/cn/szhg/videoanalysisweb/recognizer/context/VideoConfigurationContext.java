package cn.szhg.videoanalysisweb.recognizer.context;

public class VideoConfigurationContext {

    private static final ThreadLocal<VideoConfiguration> currentVideoConfiguration = new ThreadLocal<>();

    public static void setCurrentVideoConfiguration(VideoConfiguration videoConfiguration) {
        currentVideoConfiguration.set(videoConfiguration);
    }

    public static VideoConfiguration getConfiguration() {
        VideoConfiguration configuration = currentVideoConfiguration.get();
        if (configuration == null) {
            throw new IllegalStateException("No video configuration found. Make sure to call setCurrentVideoConfiguration() first.");
        } else return configuration;
    }

    public static void removeConfiguration() {
        currentVideoConfiguration.remove();
    }

}
