package cn.szhg.videoanalysisweb.videoHandler;


import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * 用于读取进程输出流的类。
 */
public   class StreamReader implements Runnable {
    private final BufferedReader reader;
    private StringBuilder log = new StringBuilder();

    public StreamReader(InputStream stream) {
        this.reader = new BufferedReader(new InputStreamReader(stream));
    }

    @Override
    public void run() {
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                log.append(line).append("\n");
                System.out.println(line); // 可选：打印到控制台
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getLog() {
        return log.toString();
    }
}
