package com.byazt.wax;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.wax.iy;

@com.byazt.od.st(st = {0, 1, 201, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ek implements iy {
    @Override // com.byazt.wax.iy
    public boolean ix(Context context) {
        return Build.VERSION.SDK_INT > 28;
    }

    @Override // com.byazt.wax.iy
    public iy.st l(Context context) {
        try {
            ContentProviderClient acquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (acquireContentProviderClient == null) {
                return null;
            }
            Bundle call = acquireContentProviderClient.call("getOAID", null, null);
            acquireContentProviderClient.close();
            if (call == null) {
                return null;
            }
            if (call.getInt("code", -1) == 0) {
                iy.st stVar = new iy.st();
                stVar.ix = call.getString("id");
                return stVar;
            }
            String string = call.getString("message");
            if (!TextUtils.isEmpty(string)) {
                com.byazt.oeb.m.ix(string);
            }
            return null;
        } catch (Exception e) {
            com.byazt.oeb.m.st(e);
            return null;
        }
    }
}
