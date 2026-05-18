package com.meizu.cloud.pushsdk.response.handler;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.response.MessageListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f extends MessageHandler {
    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public SubTagsStatus getMessage(Context context, Intent intent) {
        com.meizu.cloud.pushsdk.f.a.c("SubScribeTagsStatusHandler", "getMessage start");
        try {
            String messageValue = getMessageValue(intent);
            if (TextUtils.isEmpty(messageValue)) {
                com.meizu.cloud.pushsdk.f.a.b("SubScribeTagsStatusHandler", "getMessage fail, messageValue is empty");
                return null;
            }
            SubTagsStatus stringToSubTagsStatus = SubTagsStatus.stringToSubTagsStatus(messageValue);
            if (stringToSubTagsStatus == null) {
                com.meizu.cloud.pushsdk.f.a.b("SubScribeTagsStatusHandler", "getMessage fail, subTagsStatus is null");
                return null;
            }
            com.meizu.cloud.pushsdk.f.a.c("SubScribeTagsStatusHandler", "getMessage success");
            return stringToSubTagsStatus;
        } catch (Exception e) {
            com.meizu.cloud.pushsdk.f.a.b("SubScribeTagsStatusHandler", "SubTagsStatus getMessage error, " + e.getMessage());
            return null;
        }
    }

    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public String getMethod() {
        return PushConstants.METHOD_SUB_TAGS_STATUS;
    }

    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public void onMessage(Context context, SubTagsStatus subTagsStatus, MessageListener messageListener) {
        if (messageListener == null || subTagsStatus == null) {
            return;
        }
        messageListener.onSubTagsStatus(context, subTagsStatus);
    }
}
