package cn.szhg.tduck.treasure.listener;


import cn.szhg.tduck.treasure.dto.RepeatDto;
import org.springframework.context.ApplicationEvent;

public class FileEvent extends ApplicationEvent {
    public FileEvent(RepeatDto repeatDto) {
        super(repeatDto);
    }
}
