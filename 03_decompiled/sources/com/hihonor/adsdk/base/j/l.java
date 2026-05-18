package com.hihonor.adsdk.base.j;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.i.i.b;
import com.hihonor.id.router.Router;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class l {
    private static final String hnadsa = "RouterUtils";
    private static final String hnadsb = "deeplinkStart";
    private static final String hnadsc = "openApp";
    private static final String hnadsd = "content://com.hihonor.mms.ads.remote";

    @NonNull
    public static com.hihonor.adsdk.base.i.i.b hnadsa(String str, String str2) {
        Uri parse = Uri.parse("content://com.hihonor.mms.ads.remote/deeplinkStart");
        HashMap hashMap = new HashMap(2);
        hashMap.put(c.r1.hnadsd, str);
        hashMap.put("pkgName", str2);
        return hnadsa(hashMap, parse);
    }

    @NonNull
    private static com.hihonor.adsdk.base.i.i.b hnadsa(Map<String, Object> map, Uri uri) {
        try {
            try {
                Set<String> keySet = map.keySet();
                com.hihonor.adsdk.base.i.i.a aVar = new com.hihonor.adsdk.base.i.i.a();
                for (String str : keySet) {
                    aVar.hnadsa(str, map.get(str));
                }
                Cursor query = Router.query(HnAds.get().getContext(), uri, null, aVar.toString(), null, null);
                if (query == null) {
                    com.hihonor.adsdk.base.i.i.b hnadsa2 = new b.a().hnadsa(1000).hnadsa("query provide,but cursor is null.").hnadsa();
                    com.hihonor.adsdk.common.f.m.hnadsa(query);
                    return hnadsa2;
                }
                Bundle extras = query.getExtras();
                if (extras == null) {
                    com.hihonor.adsdk.base.i.i.b hnadsa3 = new b.a().hnadsa(1001).hnadsa("query provide,but bundle is null.").hnadsa();
                    com.hihonor.adsdk.common.f.m.hnadsa(query);
                    return hnadsa3;
                }
                com.hihonor.adsdk.base.i.i.b hnadsa4 = new b.a().hnadsb(extras.getInt("command")).hnadsa(extras.getInt("code")).hnadsa(extras.getString("msg")).hnadsa();
                com.hihonor.adsdk.common.f.m.hnadsa(query);
                return hnadsa4;
            } catch (Exception e) {
                String str2 = "Router query exception " + e.getMessage();
                com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, str2, new Object[0]);
                com.hihonor.adsdk.base.i.i.b hnadsa5 = new b.a().hnadsa(1002).hnadsa(str2).hnadsa();
                com.hihonor.adsdk.common.f.m.hnadsa(null);
                return hnadsa5;
            }
        } catch (Throwable th) {
            com.hihonor.adsdk.common.f.m.hnadsa(null);
            throw th;
        }
    }

    @NonNull
    public static com.hihonor.adsdk.base.i.i.b hnadsa(String str) {
        Uri parse = Uri.parse("content://com.hihonor.mms.ads.remote/openApp");
        HashMap hashMap = new HashMap(1);
        hashMap.put("pkgName", str);
        return hnadsa(hashMap, parse);
    }
}
