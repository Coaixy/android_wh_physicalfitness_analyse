package cn.fly.commons.a;

import android.text.TextUtils;
import cn.fly.commons.ae;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.HashonHelper;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a extends c {
    private static volatile long b;
    private static volatile HashMap<Long, Long> c;

    public a() {
        super(x.b("002ch"), 0L, x.b("005ch=diQci"), 900L, 0L);
        if (c == null) {
            b = System.currentTimeMillis();
            c = n();
        }
    }

    private void m() {
        try {
            HashMap<String, Object> hashMap = new HashMap<>();
            for (Map.Entry<Long, Long> entry : c.entrySet()) {
                if (entry != null) {
                    hashMap.put(x.b("008fc8cf$dbg%ec(h"), entry.getKey());
                    hashMap.put(x.b("008Gcbcfci<ch$chcj5d"), entry.getValue());
                }
            }
            a("ARSTAMT", hashMap);
            ae.b().a(ae.f, System.currentTimeMillis());
            if (c != null) {
                c.clear();
            }
            a((HashMap<Long, Long>) null);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static HashMap<Long, Long> n() {
        HashMap fromJson;
        HashMap<Long, Long> hashMap = new HashMap<>();
        try {
            String b2 = ae.b().b(ae.n, (String) null);
            if (!TextUtils.isEmpty(b2) && (fromJson = HashonHelper.fromJson(b2)) != null && !fromJson.isEmpty()) {
                for (Map.Entry entry : fromJson.entrySet()) {
                    if (entry != null) {
                        hashMap.put(Long.valueOf(Long.parseLong((String) entry.getKey())), entry.getValue());
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return hashMap;
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        if (c == null) {
            c = new HashMap<>();
        } else {
            for (Map.Entry<Long, Long> entry : c.entrySet()) {
                if (entry != null && entry.getKey().longValue() != b) {
                    m();
                }
            }
        }
        long currentTimeMillis = System.currentTimeMillis() - b;
        c.put(Long.valueOf(b), Long.valueOf(currentTimeMillis));
        a(c);
        long b2 = ae.b().b(ae.f, 0L);
        long b3 = b() * 1000;
        if (currentTimeMillis < b3 || System.currentTimeMillis() - b2 <= b3) {
            return;
        }
        m();
    }

    @Override // cn.fly.commons.a.c
    public long b() {
        long longValue = ((Long) a(e(), (String) 0L)).longValue();
        if (longValue <= 0 || longValue >= 604800) {
            return 0L;
        }
        return longValue;
    }

    private static void a(HashMap<Long, Long> hashMap) {
        if (hashMap != null && !hashMap.isEmpty()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry<Long, Long> entry : hashMap.entrySet()) {
                if (entry != null) {
                    hashMap2.put(entry.getKey() + "", entry.getValue());
                }
            }
            ae.b().a(ae.n, HashonHelper.fromHashMap(hashMap2));
            return;
        }
        ae.b().b(ae.n);
    }
}
