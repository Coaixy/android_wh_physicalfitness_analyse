package cn.fly.commons.c;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.ae;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1207a = cn.fly.commons.a.l.a("0056emeggj eXgj");

    public static synchronized HashMap<String, Object> a(Context context) {
        synchronized (d.class) {
            try {
                HashMap<String, Object> hashMap = new HashMap<>();
                HashMap<String, Object> a2 = a();
                boolean z = a2 != null && a2.size() > 0;
                if (z) {
                    HashMap hashMap2 = new HashMap();
                    if (a2.containsKey(cn.fly.commons.a.l.a("004!ehedejed"))) {
                        a2.put(cn.fly.commons.a.l.a("005e'ehedejed"), a2.remove(cn.fly.commons.a.l.a("004Kehedejed")));
                    }
                    hashMap2.putAll(a2);
                    hashMap.put(cn.fly.commons.a.l.a("009QfgejedgjfeWedig"), hashMap2);
                }
                String ao = cn.fly.tools.b.c.a(context).d().ao();
                if (!z && TextUtils.isEmpty(ao)) {
                    return null;
                }
                hashMap.put(cn.fly.commons.a.l.a("004Qel=eEejed"), ao);
                a(ao);
                return hashMap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String b(Context context) {
        return e.b(context);
    }

    private static HashMap<String, Object> a() {
        HashMap<String, Object> hashMap;
        File file = new File(FlySDK.getContext().getFilesDir().getAbsolutePath() + cn.fly.commons.a.l.a("005m1idelggLm"), f1207a);
        if (file.exists()) {
            hashMap = (HashMap) ResHelper.readObjectFromFile(file.getAbsolutePath());
            ae.b().b("all_ds", hashMap);
            file.delete();
        } else {
            hashMap = null;
        }
        return (hashMap == null || hashMap.isEmpty()) ? (HashMap) ae.b().c("all_ds", null) : hashMap;
    }

    private static void a(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put(cn.fly.commons.a.l.a("004,elPeMejed"), str);
        }
        ae.b().b("all_ds", hashMap);
    }
}
