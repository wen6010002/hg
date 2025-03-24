package cn.szhg.videoanalysisweb.videoHandler;


/**
 * 结果类，用于封装退出代码、耗时和日志信息。
 */
public  class VideoResult {
    private final int exitCode;
    private final long durationMillis;
    private final String outputLog;
    private final String errorLog;

    public VideoResult(int exitCode, long durationMillis, String outputLog, String errorLog) {
        this.exitCode = exitCode;
        this.durationMillis = durationMillis;
        this.outputLog = outputLog;
        this.errorLog = errorLog;
    }

    public int getExitCode() {
        return exitCode;
    }

    public long getDurationMillis() {
        return durationMillis;
    }

    public String getOutputLog() {
        return outputLog;
    }

    public String getErrorLog() {
        return errorLog;
    }

    @Override
    public String toString() {
        return "Result{" +
                "exitCode=" + exitCode +
                ", durationMillis=" + durationMillis +
                ", outputLogLength=" + outputLog.length() +
                ", errorLogLength=" + errorLog.length() +
                '}';
    }
}