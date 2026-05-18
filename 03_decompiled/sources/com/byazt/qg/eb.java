package com.byazt.qg;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import com.byazt.xe.ax;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1591, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static JSONObject st(boolean z) throws JSONException {
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("thread_number", 1);
        jSONObject.put("mainStackFromTrace", ax.st(stackTrace));
        return jSONObject;
    }

    public static String st(Context context, int i) {
        ActivityManager.ProcessErrorStateInfo st = com.byazt.xe.st.st(context, i);
        if (st == null || Process.myPid() != st.pid) {
            return null;
        }
        return ix.st(st);
    }
}
