package com.vivo.push.h;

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
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class e extends ab {
    public e(com.vivo.push.v vVar) {
        super(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent b(Intent intent, Map<String, String> map) {
        if (map != null && map.entrySet() != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
        return intent;
    }

    private void a(UPSNotificationMessage uPSNotificationMessage) {
        com.vivo.push.t.b(new g(this, uPSNotificationMessage));
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        String concat;
        Intent parseUri;
        String str;
        com.vivo.push.b.p pVar = (com.vivo.push.b.p) vVar;
        InsideNotificationItem g = pVar.g();
        if (g == null) {
            com.vivo.push.util.t.d("NotifyOpenClientTask", "current notification item is null");
            return;
        }
        UPSNotificationMessage a2 = com.vivo.push.util.u.a(g);
        boolean equals = this.f11701a.getPackageName().equals(pVar.e());
        if (equals) {
            NotifyAdapterUtil.cancelNotify(this.f11701a);
        }
        if (!equals) {
            com.vivo.push.util.t.a("NotifyOpenClientTask", "notify is " + a2 + " ; isMatch is " + equals);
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
        com.vivo.push.util.t.d("NotifyOpenClientTask", "notification is clicked by skip type[" + a2.getSkipType() + "]");
        int skipType = a2.getSkipType();
        if (skipType == 1) {
            new Thread(new f(this, this.f11701a, a2.getParams())).start();
            a(a2);
            return;
        }
        if (skipType == 2) {
            String skipContent = a2.getSkipContent();
            if (skipContent.startsWith("http://") || skipContent.startsWith(HttpConstant.HTTPS)) {
                Uri parse = Uri.parse(skipContent);
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, parse);
                intent.setFlags(268435456);
                b(intent, a2.getParams());
                try {
                    this.f11701a.startActivity(intent);
                } catch (Exception unused) {
                    concat = "startActivity error : ".concat(String.valueOf(parse));
                }
                a(a2);
                return;
            }
            concat = "url not legal";
            com.vivo.push.util.t.a("NotifyOpenClientTask", concat);
            a(a2);
            return;
        }
        if (skipType == 3) {
            a(a2);
            return;
        }
        if (skipType != 4) {
            com.vivo.push.util.t.a("NotifyOpenClientTask", "illegitmacy skip type error : " + a2.getSkipType());
            return;
        }
        String skipContent2 = a2.getSkipContent();
        try {
            parseUri = Intent.parseUri(skipContent2, 1);
            str = parseUri.getPackage();
        } catch (Exception e) {
            com.vivo.push.util.t.a("NotifyOpenClientTask", "open activity error : ".concat(String.valueOf(skipContent2)), e);
        }
        if (!TextUtils.isEmpty(str) && !this.f11701a.getPackageName().equals(str)) {
            com.vivo.push.util.t.a("NotifyOpenClientTask", "open activity error : local pkgName is " + this.f11701a.getPackageName() + "; but remote pkgName is " + parseUri.getPackage());
            return;
        }
        String packageName = parseUri.getComponent() == null ? null : parseUri.getComponent().getPackageName();
        if (!TextUtils.isEmpty(packageName) && !this.f11701a.getPackageName().equals(packageName)) {
            com.vivo.push.util.t.a("NotifyOpenClientTask", "open activity component error : local pkgName is " + this.f11701a.getPackageName() + "; but remote pkgName is " + parseUri.getPackage());
            return;
        }
        parseUri.setSelector(null);
        parseUri.setPackage(this.f11701a.getPackageName());
        parseUri.addFlags(335544320);
        b(parseUri, a2.getParams());
        ActivityInfo resolveActivityInfo = parseUri.resolveActivityInfo(this.f11701a.getPackageManager(), 65536);
        if (resolveActivityInfo == null || resolveActivityInfo.exported) {
            this.f11701a.startActivity(parseUri);
            a(a2);
        } else {
            com.vivo.push.util.t.a("NotifyOpenClientTask", "activity is not exported : " + resolveActivityInfo.toString());
        }
    }
}
