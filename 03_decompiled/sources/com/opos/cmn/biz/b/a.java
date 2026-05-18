package com.opos.cmn.biz.b;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.opos.cmn.biz.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7295a = "a";

    public static final boolean a(Context context, String str) {
        if (context == null) {
            com.opos.cmn.an.f.a.b(f7295a, "executeBrowser with null context");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            com.opos.cmn.an.f.a.b(f7295a, "executeBrowserWeb with null url");
            return false;
        }
        String b = c.b(context);
        com.opos.cmn.an.f.a.b(f7295a, "getBrowserName=" + b);
        if (TextUtils.isEmpty(b)) {
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(Uri.parse(str));
            intent.setClassName(b, "com.android.browser.BrowserActivity");
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            Log.e(f7295a, "executeBrowserWeb fail", e);
            return false;
        }
    }
}
