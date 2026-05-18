package cn.fly.commons.c;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import cn.fly.commons.c.h;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k extends h {
    public k(Context context) {
        super(context);
    }

    private String a(String str, String str2) {
        Bundle b = b(str, str2);
        if (a(b)) {
            return b.getString(cn.fly.commons.n.a("002Zbgba"));
        }
        if (b != null) {
            return b.getString(cn.fly.commons.n.a("007=bdNdBdgdg+bKchTd"));
        }
        return null;
    }

    @Override // cn.fly.commons.c.h
    public h.b b() {
        h.b bVar = new h.b();
        bVar.f1214a = a(cn.fly.commons.n.a("0075chZdg7efdbccdj"), (String) null);
        return bVar;
    }

    private Bundle b(String str, String str2) {
        Bundle bundle = null;
        try {
            Uri parse = Uri.parse(cn.fly.commons.n.a("036a4bi0cgdcgijjacUbjGc]beddbgYbQbjbgbaCdcg>bg$g<ca0jIbgbaDdcgMbg!g4ca"));
            int oSVersionIntForFly = DH.SyncMtd.getOSVersionIntForFly();
            if (oSVersionIntForFly >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = this.f1212a.getContentResolver().acquireUnstableContentProviderClient(parse);
                bundle = acquireUnstableContentProviderClient.call(str, str2, null);
                if (oSVersionIntForFly >= 24) {
                    acquireUnstableContentProviderClient.close();
                } else {
                    acquireUnstableContentProviderClient.release();
                }
            } else if (oSVersionIntForFly >= 11) {
                bundle = this.f1212a.getContentResolver().call(parse, str, str2, (Bundle) null);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        return bundle;
    }

    private boolean a(Bundle bundle) {
        return bundle != null && bundle.getInt(cn.fly.commons.n.a("004aIbiba1d"), -1) == 0;
    }
}
