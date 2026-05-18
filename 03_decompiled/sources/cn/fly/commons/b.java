package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b {
    private static volatile b c;

    /* renamed from: a, reason: collision with root package name */
    private final File f1188a;
    private byte[] b;
    private final HashMap<String, Object> d;

    private b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        this.d = hashMap;
        File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), n.a("005YbjIaaXbafd"));
        this.f1188a = dataCacheFile;
        if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
            return;
        }
        try {
            Map<? extends String, ? extends Object> map = (Map) C1257r.a(dataCacheFile, b());
            if (map == null || map.isEmpty()) {
                return;
            }
            hashMap.putAll(map);
        } catch (Throwable unused) {
        }
    }

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                try {
                    if (c == null) {
                        c = new b();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] b() {
        if (this.b == null) {
            try {
                this.b = Arrays.copyOf(n.a("012HbgdjKdZdebegahdfhfabighbd").getBytes("UTF-8"), 16);
            } catch (Throwable unused) {
            }
        }
        return this.b;
    }

    private void c() {
        synchronized (this) {
            this.d.clear();
            C1257r.a(this.f1188a, b(), this.d);
        }
    }

    public void a(final String str, final Object obj) {
        ac.f1180a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.b.1
            @Override // cn.fly.tools.utils.i
            public void a() throws Throwable {
                synchronized (this) {
                    b.this.d.put(str, obj);
                    C1257r.a(b.this.f1188a, b.this.b(), b.this.d);
                }
            }
        });
    }

    public void a(String str, String str2) {
        if (this.d.isEmpty()) {
            return;
        }
        try {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(n.a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
            hashMap.put(n.a("0052bdbibaQde"), DH.SyncMtd.getModel());
            if (!TextUtils.isEmpty(str2)) {
                hashMap.put(n.a("004Pbabebgba"), str2);
            }
            hashMap.put("usridt", ad.i());
            hashMap.put(n.a("004Pbdbibgba"), str);
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = this.d.values().iterator();
            while (it.hasNext()) {
                arrayList.add((HashMap) it.next());
            }
            hashMap.put(n.a("0050ba7bgb3dg"), arrayList);
            hashMap.put(n.a("005g5bicf6dc"), null);
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = com.xiaomi.onetrack.g.b.b;
            if ("200".equals(String.valueOf(HashonHelper.fromJson((String) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut).requestWithoutEncode(false, null, hashMap, j.a().a("gclg") + "/v6/gcl", false)).get(n.a("006Ydg<gbg>bedg"))))) {
                c();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
