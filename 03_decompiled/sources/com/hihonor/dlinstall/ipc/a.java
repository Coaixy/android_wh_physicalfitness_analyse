package com.hihonor.dlinstall.ipc;

import android.os.Bundle;
import android.text.TextUtils;
import com.hihonor.dlinstall.ipc.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a extends n.a {

    /* renamed from: a, reason: collision with root package name */
    public final b f5032a;
    public final m b;

    /* renamed from: com.hihonor.dlinstall.ipc.a$a, reason: collision with other inner class name */
    public static class C0499a {

        /* renamed from: a, reason: collision with root package name */
        public int f5033a;
        public String b;

        public C0499a(int i, String str) {
            this.f5033a = i;
            this.b = str;
        }
    }

    public a(m mVar, b bVar) {
        this.b = mVar;
        this.f5032a = bVar;
    }

    public final C0499a a(String str, Bundle bundle) {
        bundle.getLong("key_service_version");
        int i = bundle.getInt("key_channel");
        String string = bundle.getString("key_package_name");
        if (!TextUtils.isEmpty(string)) {
            return new C0499a(i, string);
        }
        com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "getBaseInfo: pkgName is null, from is " + str);
        return null;
    }
}
