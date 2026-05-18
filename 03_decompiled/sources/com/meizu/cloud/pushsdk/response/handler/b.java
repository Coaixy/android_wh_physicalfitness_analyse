package com.meizu.cloud.pushsdk.response.handler;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.response.MessageListener;
import com.meizu.cloud.pushsdk.response.data.MessageData;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends MessageHandler {
    private Intent a(Context context, MessageData messageData) {
        Intent intent;
        String clickPackageName = messageData.getClickPackageName();
        if (TextUtils.isEmpty(clickPackageName)) {
            clickPackageName = messageData.getPackageName();
        }
        com.meizu.cloud.pushsdk.f.a.c("NotificationClickHandler", "openClassName is " + clickPackageName);
        if (messageData.getClickType() == 0) {
            intent = context.getPackageManager().getLaunchIntentForPackage(clickPackageName);
            if (intent != null && messageData.getParamsMap() != null) {
                for (Map.Entry<String, String> entry : messageData.getParamsMap().entrySet()) {
                    com.meizu.cloud.pushsdk.f.a.c("NotificationClickHandler", " launcher activity key " + entry.getKey() + " value " + entry.getValue());
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        intent.putExtra(entry.getKey(), entry.getValue());
                    }
                }
            }
        } else if (1 == messageData.getClickType()) {
            intent = new Intent();
            if (messageData.getParamsMap() != null) {
                for (Map.Entry<String, String> entry2 : messageData.getParamsMap().entrySet()) {
                    com.meizu.cloud.pushsdk.f.a.c("NotificationClickHandler", " key " + entry2.getKey() + " value " + entry2.getValue());
                    if (!TextUtils.isEmpty(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                        intent.putExtra(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            intent.setClassName(clickPackageName, messageData.getActivity());
            com.meizu.cloud.pushsdk.f.a.c("NotificationClickHandler", intent.toUri(1));
        } else if (2 == messageData.getClickType()) {
            Intent intent2 = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(messageData.getWebUrl()));
            String clickPackageName2 = messageData.getClickPackageName();
            if (!TextUtils.isEmpty(clickPackageName2)) {
                intent2.setPackage(clickPackageName2);
                com.meizu.cloud.pushsdk.f.a.c("NotificationClickHandler", "set uri package " + clickPackageName2);
            }
            intent = intent2;
        } else {
            if (3 == messageData.getClickType()) {
                com.meizu.cloud.pushsdk.f.a.c("NotificationClickHandler", "CLICK_TYPE_SELF_DEFINE_ACTION");
            }
            intent = null;
        }
        if (intent != null) {
            intent.putExtra(PushConstants.PUSH_PLATFORM_EXTRA, com.meizu.cloud.pushsdk.c.a.a().c(messageData.getTaskId()).a().e());
        }
        return intent;
    }

    private void b(Context context, MessageData messageData) {
        Intent a2 = a(context, messageData);
        if (a2 != null) {
            a2.addFlags(268435456);
            try {
                context.startActivity(a2);
            } catch (Exception e) {
                com.meizu.cloud.pushsdk.f.a.b("NotificationClickHandler", "Click message StartActivity error " + e.getMessage());
            }
        }
    }

    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public MessageData getMessage(Context context, Intent intent) {
        com.meizu.cloud.pushsdk.f.a.c("NotificationClickHandler", "getMessage start");
        try {
            String messageValue = getMessageValue(intent);
            if (TextUtils.isEmpty(messageValue)) {
                com.meizu.cloud.pushsdk.f.a.b("NotificationClickHandler", "getMessage fail, messageValue is empty");
                return null;
            }
            MessageData stringToMessageData = MessageData.stringToMessageData(messageValue);
            if (stringToMessageData == null) {
                com.meizu.cloud.pushsdk.f.a.b("NotificationClickHandler", "getMessage fail, messageData is null");
                return null;
            }
            com.meizu.cloud.pushsdk.f.a.c("NotificationClickHandler", "getMessage success");
            return stringToMessageData;
        } catch (Exception e) {
            com.meizu.cloud.pushsdk.f.a.b("NotificationClickHandler", "getMessage error, " + e.getMessage());
            return null;
        }
    }

    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public String getMethod() {
        return "private";
    }

    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public void onMessage(Context context, MessageData messageData, MessageListener messageListener) {
        if (messageData == null) {
            return;
        }
        b(context, messageData);
        if (!TextUtils.isEmpty(messageData.getTitle()) && !TextUtils.isEmpty(messageData.getContent()) && messageListener != null) {
            messageListener.onNotificationClicked(context, MzPushMessage.fromMessage(messageData));
        }
        clearNotification(context, messageData);
    }

    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public void onMessageBefore(Context context, MessageData messageData) {
        if (messageData == null) {
            return;
        }
        com.meizu.cloud.pushsdk.k.a.a(context, messageData.getPackageName(), messageData.getTaskId(), messageData.getSeqId(), messageData.getPushTimestamp());
    }

    @Override // com.meizu.cloud.pushsdk.response.handler.MessageHandler
    public boolean securityCheck(Context context, MessageData messageData) {
        return messageData != null && securityCheckMessage(context, messageData);
    }
}
