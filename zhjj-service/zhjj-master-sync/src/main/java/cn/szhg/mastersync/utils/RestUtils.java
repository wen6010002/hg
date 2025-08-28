package cn.szhg.mastersync.utils;




import java.io.IOException;
import java.util.logging.Logger;

public class RestUtils {

    private static final Logger logger = Logger.getLogger("RestUtils");
    public static Object sendMsgDefault(String detailContent,
                                        String hrefContent,
                                        String toUserId,
                                        String toUserName) throws IOException {
        String url = "http://10.94.81.131:9980/notify-api/common/sendDefault?detailContent="+detailContent+
                "&hrefContent="+hrefContent+"&toUserId="+toUserId+"&toUserName="+toUserName;
        //logger.info(url);
        return HttpClientUtils.get(url);
    }
}
