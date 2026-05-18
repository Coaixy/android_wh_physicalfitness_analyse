package com.meizu.cloud.pushsdk.response.handler;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.response.MessageListener;
import com.meizu.cloud.pushsdk.ups.UPSServiceHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends MessageHandler {
    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public PushSwitchStatus getMessage(Context context, Intent intent) {
        com.meizu.cloud.pushsdk.f.a.c("PushSwitchStatusHandler", "getMessage start");
        try {
            String messageValue = getMessageValue(intent);
            if (TextUtils.isEmpty(messageValue)) {
                com.meizu.cloud.pushsdk.f.a.b("PushSwitchStatusHandler", "getMessage fail, messageValue is empty");
                return null;
            }
            PushSwitchStatus stringToSwitchStatus = PushSwitchStatus.stringToSwitchStatus(messageValue);
            if (stringToSwitchStatus == null) {
                com.meizu.cloud.pushsdk.f.a.b("PushSwitchStatusHandler", "getMessage fail, pushSwitchStatus is null");
                return null;
            }
            String code = stringToSwitchStatus.getCode();
            if ("200".equals(code)) {
                com.meizu.cloud.pushsdk.f.a.c("PushSwitchStatusHandler", "getMessage success");
            } else {
                com.meizu.cloud.pushsdk.f.a.d("PushSwitchStatusHandler", "getMessage warn, pushSwitchStatus code: " + code);
            }
            return stringToSwitchStatus;
        } catch (Exception e) {
            com.meizu.cloud.pushsdk.f.a.b("PushSwitchStatusHandler", "getMessage error, " + e.getMessage());
            return null;
        }
    }

    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public String getMethod() {
        return PushConstants.METHOD_SWITCH_STATUS;
    }

    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public void onMessage(Context context, PushSwitchStatus pushSwitchStatus, MessageListener messageListener) {
        if (messageListener != null && pushSwitchStatus != null) {
            messageListener.onPushStatus(context, pushSwitchStatus);
        }
        UPSServiceHelper.upsTurnCallBack(pushSwitchStatus);
    }
}
