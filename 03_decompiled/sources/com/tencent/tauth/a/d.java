package com.tencent.tauth.a;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {
    public static void a(Intent intent) {
        try {
            b(intent);
        } catch (Exception e) {
            SLog.e("CallbackDataHandler", "handleCallbackData exception: ", e);
        }
    }

    private static void b(Intent intent) {
        Uri uri;
        a a2;
        SLog.i("CallbackDataHandler", "doHandleIntentData--start");
        if (intent == null) {
            SLog.w("CallbackDataHandler", "doHandleIntentData intent null");
            return;
        }
        try {
            uri = intent.getData();
        } catch (Exception e) {
            SLog.e("CallbackDataHandler", "onCreate exception: ", e);
            uri = null;
        }
        SLog.v("CallbackDataHandler", "doHandleIntentData uri: " + uri);
        if (uri == null || TextUtils.isEmpty(uri.toString())) {
            SLog.w("CallbackDataHandler", "doHandleIntentData uri invalid");
            return;
        }
        String uri2 = uri.toString();
        Bundle a3 = p.a(uri2.substring(uri2.indexOf("#") + 1));
        if (a3 == null) {
            SLog.w("CallbackDataHandler", "doHandleIntentData bundle is null");
            return;
        }
        String string = a3.getString("action");
        SLog.i("CallbackDataHandler", "doHandleIntentData action: " + string);
        if (string == null || (a2 = b.a(string)) == null) {
            return;
        }
        SLog.v("CallbackDataHandler", "doHandleIntentData: " + a2);
        a2.handleAction(intent, a3);
    }
}
