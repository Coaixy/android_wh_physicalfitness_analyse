package com.meizu.cloud.pushsdk.handler;

import android.text.TextUtils;
import com.meizu.cloud.pushsdk.f.a;
import com.meizu.cloud.pushsdk.response.data.MessageData;
import com.meizu.cloud.pushsdk.response.data.PushMessageExData;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MzPushMessage {
    private static final String TAG = "MzPushMessage";
    private String content;
    private int notifyId;
    private int pushType;
    private String selfDefineContentString;
    private String taskId;
    private String title;

    public static MzPushMessage fromMessage(MessageData messageData) {
        return fromMessage(messageData, false);
    }

    private static String selfDefineContentString(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            if (map != null) {
                str = map.get("sk");
                if (TextUtils.isEmpty(str)) {
                    str = new JSONObject(map).toString();
                }
            } else {
                str = null;
            }
        }
        a.c(TAG, "self json " + str);
        return str;
    }

    public String getContent() {
        return this.content;
    }

    public int getNotifyId() {
        return this.notifyId;
    }

    public int getPushType() {
        return this.pushType;
    }

    public String getSelfDefineContentString() {
        return this.selfDefineContentString;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setNotifyId(int i) {
        this.notifyId = i;
    }

    public void setPushType(int i) {
        this.pushType = i;
    }

    public void setSelfDefineContentString(String str) {
        this.selfDefineContentString = str;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "MzPushMessage{title='" + this.title + "', content='" + this.content + "', pushType=" + this.pushType + ", taskId='" + this.taskId + "', selfDefineContentString='" + this.selfDefineContentString + "', notifyId=" + this.notifyId + '}';
    }

    public static MzPushMessage fromMessage(MessageData messageData, boolean z) {
        MzPushMessage mzPushMessage;
        int notifyId = messageData.getNotificationCoreData() != null ? messageData.getNotificationCoreData().getNotifyId() : 0;
        if (z) {
            PushMessageExData pushMessageExData = new PushMessageExData();
            pushMessageExData.setClickType(messageData.getClickType());
            pushMessageExData.setPushTimestamp(messageData.getPushTimestamp());
            pushMessageExData.setActivity(messageData.getActivity());
            mzPushMessage = pushMessageExData;
        } else {
            mzPushMessage = new MzPushMessage();
        }
        mzPushMessage.setTitle(messageData.getTitle());
        mzPushMessage.setContent(messageData.getContent());
        mzPushMessage.setTaskId(messageData.getTaskId());
        mzPushMessage.setPushType(0);
        mzPushMessage.setNotifyId(notifyId);
        mzPushMessage.setSelfDefineContentString(selfDefineContentString(messageData.getWebUrl(), messageData.getParamsMap()));
        return mzPushMessage;
    }
}
