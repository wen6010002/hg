package cn.szhg.agent.exception;

import cn.szhg.base.exception.ErrorCode;
import cn.szhg.base.exception.RemoteCallException;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-26 14:08
 */
public class AgentRemoteCallException extends RemoteCallException {
    public AgentRemoteCallException(ErrorCode errorCode) {
        super(errorCode);
    }

    public AgentRemoteCallException(String message, ErrorCode errorCode) {
        super(message, errorCode);
    }
}
