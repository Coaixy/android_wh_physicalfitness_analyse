package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.xiaomi.push.bx;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bu extends bx.e {

    /* renamed from: a, reason: collision with root package name */
    private String f12088a;

    public bu(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.f12088a = str2;
    }

    public static bu a(Context context, String str, gk gkVar) {
        byte[] a2 = hq.a(gkVar);
        if (a2 == null || a2.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put("messageId", "");
        contentValues.put("messageItemId", gkVar.d());
        contentValues.put("messageItem", a2);
        contentValues.put("appId", bo.a(context).b());
        contentValues.put(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, bo.a(context).m274a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new bu(str, contentValues, "a job build to insert message to db");
    }
}
