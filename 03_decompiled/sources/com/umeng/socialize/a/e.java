package com.umeng.socialize.a;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.ccg.ActionInfo;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.UMShareAPI;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements ActionInfo {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f11476a = false;
    private static final String b = "Action";

    @Override // com.umeng.ccg.ActionInfo
    public String getModule(Context context) {
        return "share";
    }

    @Override // com.umeng.ccg.ActionInfo
    public String[] getSupportAction(Context context) {
        return new String[]{com.umeng.ccg.a.e};
    }

    @Override // com.umeng.ccg.ActionInfo
    public boolean getSwitchState(Context context, String str) {
        if (TextUtils.equals(str, com.umeng.ccg.a.e)) {
            return UMShareAPI.getSmartEnableFlag();
        }
        return false;
    }

    @Override // com.umeng.ccg.ActionInfo
    public void onCommand(Context context, String str, Object obj) {
        try {
            if (TextUtils.equals(str, com.umeng.ccg.a.e) && (obj instanceof JSONObject) && UMUtils.isMainProgress(context)) {
                j.a((JSONObject) obj);
            }
        } catch (Throwable unused) {
        }
    }
}
