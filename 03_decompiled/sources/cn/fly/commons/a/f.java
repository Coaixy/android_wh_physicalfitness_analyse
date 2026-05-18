package cn.fly.commons.a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.ae;
import cn.fly.tools.FlyLog;
import cn.fly.tools.b.h;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.e;
import com.cdo.oaps.ad.OapsKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f extends c {
    private static volatile a b;

    public class a {
        private long b;
        private long c;
        private AtomicInteger d;

        private a() {
            this.d = new AtomicInteger(0);
            cn.fly.tools.utils.e.a().a(new e.a() { // from class: cn.fly.commons.a.f.a.1
                @Override // cn.fly.tools.utils.e.a
                public void a() {
                    if (cn.fly.commons.c.d()) {
                        if (System.currentTimeMillis() - a.this.b >= ((Integer) cn.fly.commons.c.a("gpdi", 120)).intValue() * 1000) {
                            FlyLog.getInstance().d("[cl] tme > ", new Object[0]);
                            a.this.a();
                            a.this.b = System.currentTimeMillis();
                        }
                        a.this.b();
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (this.d.get() >= 3 || System.currentTimeMillis() - this.c < ((Integer) cn.fly.commons.c.a("gpdi", 120)).intValue() * 1000) {
                return;
            }
            c();
        }

        private void c() {
            float f;
            Object c = cn.fly.tools.utils.e.a().c();
            this.d.getAndIncrement();
            this.c = System.currentTimeMillis();
            Object b = cn.fly.tools.utils.e.a().b();
            if (c == null || b == null) {
                f = 0.0f;
            } else {
                try {
                    f = new h.a(c).a(b);
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                    return;
                }
            }
            if (c != null) {
                if (b == null || f > ((Float) cn.fly.commons.c.a("gped", Float.valueOf(10.0f))).floatValue()) {
                    FlyLog.getInstance().d("[cl] cur != las", new Object[0]);
                    cn.fly.tools.utils.e.a().a(c);
                    f.this.a(c);
                    d.a().a(f.this, 0L, 0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.d.getAndSet(0);
        }
    }

    public f() {
        super(cn.fly.commons.m.a("002Qfm<i"), 0L, cn.fly.commons.m.a("006GfmOi;gl*flj"), 60L, c.a(cn.fly.commons.m.a("002Qfm<i"), (Long) 0L));
    }

    private void m() {
        DH.requester(FlySDK.getContext()).getPosCommForce(0, 0, true, false).getMbcdi().getMcdi().request(new DH.DHResponder() { // from class: cn.fly.commons.a.f.1
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                List<HashMap<String, Object>> a2;
                JSONObject jSONObject;
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty() || (a2 = f.this.a(dHResponse.getPosCommForce(new int[0]))) == null || a2.isEmpty()) {
                    return;
                }
                HashMap<String, Object> hashMap = a2.get(a2.size() - 1);
                if (hashMap == null || hashMap.isEmpty()) {
                    return;
                }
                f.this.a(hashMap, hashMap);
                HashMap hashMap2 = hashMap.get("nl") != null ? (HashMap) hashMap.get("nl") : null;
                String mcdi = dHResponse.getMcdi();
                String mbcdi = dHResponse.getMbcdi();
                if (!TextUtils.isEmpty(mbcdi)) {
                    hashMap.put("cbsmt", mbcdi);
                }
                if (!TextUtils.isEmpty(mcdi)) {
                    hashMap.put("cssmt", mcdi);
                }
                if (hashMap2 == null || hashMap2.isEmpty()) {
                    jSONObject = new JSONObject(f.this.b(dHResponse.getPosCommForce(new int[0]).get(a2.size() - 1)));
                } else {
                    TreeMap treeMap = new TreeMap();
                    treeMap.put("ltdmt", hashMap2.get("ltdmt"));
                    treeMap.put("lndmt", hashMap2.get("lndmt"));
                    jSONObject = new JSONObject(treeMap);
                }
                String MD5 = Data.MD5(jSONObject.toString());
                ae b2 = ae.b();
                String str = ae.g;
                String b3 = b2.b(str, (String) null);
                ae b4 = ae.b();
                String str2 = ae.h;
                long b5 = b4.b(str2, 0L);
                long longValue = ((Long) f.this.a(cn.fly.commons.m.a("0069fm:i^glWfli"), (String) 3600L)).longValue() * 1000;
                long currentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(b3) || !b3.equals(MD5) || currentTimeMillis - b5 >= longValue) {
                    int i = f.this.i() ? 1 : currentTimeMillis - b5 >= longValue ? 2 : 3;
                    hashMap.put(OapsKey.KEY_PAGE_TYPE, Integer.valueOf(i));
                    if (hashMap2 != null && !hashMap2.isEmpty()) {
                        hashMap2.put(OapsKey.KEY_PAGE_TYPE, Integer.valueOf(i));
                    }
                    f.this.a("O_LCMT", hashMap);
                    ae.b().a(str, MD5);
                    ae.b().a(str2, currentTimeMillis);
                }
            }
        });
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        HashMap<String, Object> hashMap;
        if (this.f1142a == null) {
            m();
            return;
        }
        FlyLog.getInstance().d("[cl] paramObj not null", new Object[0]);
        Object obj = this.f1142a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        List<HashMap<String, Object>> a2 = a((List) arrayList);
        if (a2 == null || a2.isEmpty() || (hashMap = a2.get(a2.size() - 1)) == null || hashMap.isEmpty()) {
            return;
        }
        hashMap.put(OapsKey.KEY_PAGE_TYPE, 4);
        a("O_LCMT", hashMap);
    }

    @Override // cn.fly.commons.a.c
    public void d() {
        if (b == null) {
            b = new a();
        }
    }
}
