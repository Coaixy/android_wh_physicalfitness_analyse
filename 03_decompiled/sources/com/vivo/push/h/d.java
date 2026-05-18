package com.vivo.push.h;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tencent.connect.common.Constants;
import com.tianmu.http.constant.HttpConstant;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class d extends ab {
    public d(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        Intent intent;
        com.vivo.push.b.p pVar = (com.vivo.push.b.p) vVar;
        if (pVar == null) {
            com.vivo.push.util.t.d("NotifyInnerClientTask", "current onNotifyArrivedCommand is null");
            return;
        }
        InsideNotificationItem g = pVar.g();
        if (g == null) {
            com.vivo.push.util.t.d("NotifyInnerClientTask", "current notification item is null");
            return;
        }
        UPSNotificationMessage a2 = com.vivo.push.util.u.a(g);
        boolean equals = this.f11701a.getPackageName().equals(pVar.e());
        if (equals) {
            NotifyAdapterUtil.cancelNotify(this.f11701a);
        }
        if (!equals) {
            com.vivo.push.util.t.a("NotifyInnerClientTask", "notify is " + a2 + " ; isMatch is " + equals);
            return;
        }
        com.vivo.push.b.y yVar = new com.vivo.push.b.y(1030L);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("type", "2");
        hashMap.put(com.heytap.mcssdk.constant.b.c, String.valueOf(pVar.f()));
        hashMap.put(Constants.PARAM_PLATFORM, this.f11701a.getPackageName());
        String a3 = com.vivo.push.restructure.a.a().e().a();
        if (!TextUtils.isEmpty(a3)) {
            hashMap.put("remoteAppId", a3);
        }
        yVar.a(hashMap);
        com.vivo.push.m.a().a(yVar);
        com.vivo.push.util.t.d("NotifyInnerClientTask", "notification is clicked by skip type[" + a2.getSkipType() + "]");
        com.vivo.push.util.t.d("NotifyInnerClientTask", "notification is clicked by skip content[" + a2.getSkipContent() + "]");
        try {
            if (a2.getSkipType() == 2) {
                String skipContent = a2.getSkipContent();
                if (TextUtils.isEmpty(skipContent)) {
                    return;
                }
                String lowerCase = skipContent.toLowerCase();
                if (!lowerCase.startsWith("http://") && !lowerCase.startsWith(HttpConstant.HTTPS)) {
                    return;
                }
                intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(skipContent));
                intent.setFlags(268435456);
            } else {
                intent = new Intent(pVar.h());
                if (!TextUtils.isEmpty(pVar.i()) && !TextUtils.isEmpty(pVar.j())) {
                    intent.setComponent(new ComponentName(pVar.i(), pVar.j()));
                }
                String packageName = intent.getComponent() == null ? null : intent.getComponent().getPackageName();
                if (!TextUtils.isEmpty(packageName) && !this.f11701a.getPackageName().equals(packageName)) {
                    com.vivo.push.util.t.a("NotifyInnerClientTask", "inner activity component error : local pkgName is " + this.f11701a.getPackageName() + "; but remote pkgName is " + packageName);
                    return;
                }
                if (pVar.k() != null) {
                    intent.setData(pVar.k());
                }
                intent.setSelector(null);
                intent.setPackage(this.f11701a.getPackageName());
                intent.addFlags(335544320);
                ActivityInfo resolveActivityInfo = intent.resolveActivityInfo(this.f11701a.getPackageManager(), 65536);
                if (resolveActivityInfo != null && !resolveActivityInfo.exported) {
                    com.vivo.push.util.t.d("NotifyInnerClientTask", "activity is not exported : " + resolveActivityInfo.toString());
                }
            }
            intent.putExtras(pVar.l());
            this.f11701a.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
