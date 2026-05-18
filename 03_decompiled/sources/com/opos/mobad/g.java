package com.opos.mobad;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.instant.router.callback.Callback;
import com.opos.mobad.activity.AdActivity;
import com.opos.mobad.cmn.func.a;
import com.opos.mobad.model.data.AdItemData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g implements com.opos.mobad.cmn.func.a {
    @Override // com.opos.mobad.cmn.func.a
    public void a(Context context, String str, String str2, String str3, final a.InterfaceC0919a interfaceC0919a, String str4) {
        int i;
        boolean b = com.opos.mobad.cmn.func.b.c.b(context);
        com.opos.cmn.an.f.a.a("", "instant origin =" + str + ",secret =" + str2 + ",url =" + str3 + ",traceId =" + str4);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && b) {
            com.opos.mobad.cmn.func.b.g.a(context, str, str2, str3, new Callback() { // from class: com.opos.mobad.g.1
                @Override // com.oplus.instant.router.callback.Callback
                public void onResponse(Callback.Response response) {
                    if (response.getCode() == 1) {
                        com.opos.cmn.an.f.a.a("", "instant jump success");
                        a.InterfaceC0919a interfaceC0919a2 = interfaceC0919a;
                        if (interfaceC0919a2 != null) {
                            interfaceC0919a2.a();
                            return;
                        }
                        return;
                    }
                    com.opos.cmn.an.f.a.a("", "instant jump fail" + response.getCode());
                    a.InterfaceC0919a interfaceC0919a3 = interfaceC0919a;
                    if (interfaceC0919a3 != null) {
                        interfaceC0919a3.a(response.getCode(), response.getMsg());
                    }
                }
            }, str4);
            return;
        }
        if (interfaceC0919a != null) {
            String str5 = !b ? "instant not install" : "";
            try {
                i = Integer.valueOf("0").intValue();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("", "", e);
                i = 0;
            }
            interfaceC0919a.a(i, str5);
        }
        com.opos.cmn.an.f.a.a("", "executeInstant but fail");
    }

    @Override // com.opos.mobad.cmn.func.a
    public boolean b(Context context, String str) {
        return com.opos.mobad.cmn.func.b.g.b(context, str);
    }

    @Override // com.opos.mobad.cmn.func.a
    public void c(Context context, String str) {
        com.opos.cmn.an.f.a.a("", "open browser =" + str);
        com.opos.cmn.biz.b.a.a(context, str);
    }

    @Override // com.opos.mobad.cmn.func.a
    public boolean d(Context context, String str) {
        com.opos.cmn.an.f.a.a("", "handleDeeplinkApk downloadUrl=" + str);
        return com.opos.mobad.cmn.func.b.g.f(context, str);
    }

    @Override // com.opos.mobad.cmn.func.a
    public boolean e(Context context, String str) {
        com.opos.cmn.an.f.a.a("", "handleDeeplinkApk downloadUrl=" + str);
        return com.opos.cmn.g.b.b.a.a(context, str);
    }

    @Override // com.opos.mobad.cmn.func.a
    public void a(Context context, String str, String str2, String str3, String str4) {
        com.opos.mobad.cmn.func.b.g.a(context, str, str2, str3, str4);
    }

    @Override // com.opos.mobad.cmn.func.a
    public boolean b(Context context, String str, String str2, String str3) {
        return com.opos.mobad.cmn.func.b.i.b(context, str, str2, str3);
    }

    @Override // com.opos.mobad.cmn.func.a
    public void a(b bVar, String str, String str2, AdItemData adItemData, String str3, com.opos.mobad.t.a aVar) {
        AdActivity.a(bVar.b(), str, str2, adItemData, str3, aVar);
    }

    @Override // com.opos.mobad.cmn.func.a
    public void a(b bVar, String str, String str2, AdItemData adItemData, String str3, String str4, com.opos.mobad.t.a aVar, com.opos.mobad.t.c cVar, long j) {
        AdActivity.a(bVar.b(), str, str2, adItemData, str3, str4, aVar, cVar);
    }

    @Override // com.opos.mobad.cmn.func.a
    public boolean a(Context context, String str) {
        return com.opos.mobad.cmn.func.b.g.a(context, str);
    }

    @Override // com.opos.mobad.cmn.func.a
    public boolean a(Context context, String str, String str2, String str3) {
        return com.opos.mobad.cmn.func.b.i.a(context, str, str2, str3);
    }

    @Override // com.opos.mobad.cmn.func.a
    public boolean a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb = new StringBuilder();
        sb.append("handleDLApk pkgName=");
        sb.append(str);
        sb.append(",posId=");
        sb.append(str2);
        sb.append(",channelPkg=");
        String str8 = com.igexin.push.core.b.m;
        sb.append(str3 != null ? str3 : com.igexin.push.core.b.m);
        sb.append(",trackContent=");
        sb.append(str5 != null ? str5 : com.igexin.push.core.b.m);
        sb.append(",trackReference=");
        if (str6 != null) {
            str8 = str6;
        }
        sb.append(str8);
        com.opos.cmn.an.f.a.a("", sb.toString());
        boolean a2 = com.opos.mobad.cmn.func.b.d.a(context, str, str2, str3, str4, str5, str6, str7);
        com.opos.cmn.an.f.a.a("", "executeDownloadApp result = " + a2);
        return a2;
    }
}
