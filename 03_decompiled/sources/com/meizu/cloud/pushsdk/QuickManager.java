package com.meizu.cloud.pushsdk;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.h.a;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class QuickManager {
    public static final String TAG = "QuickManager";

    public static String getPushId(Context context, String str) {
        int b = a.b(context, str);
        if (b == 0 || System.currentTimeMillis() / 1000 <= b) {
            return a.a(context, str);
        }
        return null;
    }

    public static void showQuickNotification(Context context, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.isNull("statics")) {
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("statics");
            String optString = jSONObject2.optString("taskId");
            String optString2 = jSONObject2.optString(CrashHianalyticsData.TIME);
            Long valueOf = Long.valueOf(jSONObject2.optLong("delayedReportMillis"));
            Intent intent = new Intent();
            intent.setPackage(PushConstants.PUSH_PACKAGE_NAME);
            intent.addCategory(PushConstants.PUSH_PACKAGE_NAME);
            intent.setAction(PushConstants.PUSH_MESSAGE_ACTION);
            intent.putExtra(PushConstants.MSG_TASK_ID, optString);
            intent.putExtra(PushConstants.MSG_TIMES_TAMP, optString2);
            intent.putExtra("message", str);
            intent.putExtra("method", "notification");
            intent.putExtra(PushConstants.MSG_DELAYED_REPORT_MILLIS, valueOf);
            context.sendBroadcast(intent);
        } catch (Exception e) {
            com.meizu.cloud.pushsdk.f.a.b(TAG, "showQuickNotification error, " + e);
        }
    }
}
