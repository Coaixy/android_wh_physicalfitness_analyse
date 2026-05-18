package cn.fly.commons.b;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.commons.ac;
import cn.fly.commons.ae;
import cn.fly.commons.c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.g;
import cn.fly.tools.utils.h;
import cn.fly.tools.utils.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f1190a;

    public a(Context context) {
        this.f1190a = context;
    }

    private void b(String str, String str2) {
        ae.b().a(str, str2);
    }

    private String c(String str, String str2) {
        return g.a().b(str, str2);
    }

    private boolean d(String str) {
        return new File(str).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        FlyLog.getInstance().d("[3GTH] " + str, new Object[0]);
    }

    private boolean b(String str) {
        boolean z;
        try {
            z = d(c(str));
        } catch (Throwable th) {
            a(th);
            z = false;
        }
        e("ck tgt: " + str + " ext: " + z);
        return z;
    }

    private String c(String str) {
        return this.f1190a.getApplicationInfo().dataDir + "/shared_prefs/" + str + ".xml";
    }

    public void a() {
        ac.f1180a.execute(new i() { // from class: cn.fly.commons.b.a.1
            @Override // cn.fly.tools.utils.i
            public void a() throws Throwable {
                a.this.e("=====>");
                try {
                    Map b = a.this.b();
                    if (b != null && !b.isEmpty()) {
                        for (Map.Entry entry : b.entrySet()) {
                            List list = (List) entry.getKey();
                            if (((Boolean) entry.getValue()).booleanValue()) {
                                a.this.a((List<String>) list);
                            } else {
                                a.this.e("ign: " + list);
                            }
                        }
                    }
                } catch (Throwable th) {
                    a.this.a(th);
                }
                a.this.e("<=====");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<String> list) {
        e("=> " + list);
        if (list != null && list.size() == 4) {
            try {
                String str = list.get(0);
                String str2 = list.get(1);
                String str3 = list.get(2);
                String str4 = list.get(3);
                int a2 = a(str3);
                if (a(str3, a2) && !a(a(str3, str4, a2, (String) null), (Object) null)) {
                    String a3 = a(str, str2, (String) null);
                    if (!TextUtils.isEmpty(a3) && !a(a(str3, str4, a2, (String) null), (Object) null)) {
                        a(str3, str4, a3, a2);
                    }
                }
            } catch (Throwable th) {
                a(th);
            }
        } else {
            e("oops");
        }
        e("<= " + list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<List<String>, Boolean> b() {
        String[] split;
        String[] split2;
        HashMap hashMap = new HashMap();
        try {
            String str = (String) c.a("spcfg", "");
            e("ori-cfg: " + str);
            if (str != null && !TextUtils.isEmpty(str.trim()) && (split = str.split(";")) != null && split.length > 0) {
                for (String str2 : split) {
                    if (!TextUtils.isEmpty(str2) && (split2 = str2.split(",")) != null && split2.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        boolean z = true;
                        for (String str3 : split2) {
                            if (TextUtils.isEmpty(str3)) {
                                z = false;
                            }
                            arrayList.add(str3);
                        }
                        if (arrayList.size() != 4) {
                            z = false;
                        }
                        hashMap.put(arrayList, Boolean.valueOf(z));
                    }
                }
            }
        } catch (Throwable th) {
            a(th);
        }
        e("ana-cfg: " + hashMap);
        return hashMap;
    }

    private boolean a(Object obj, Object obj2) {
        boolean z = (a(obj) || Objects.equals(obj, obj2)) ? false : true;
        e("val: " + obj + ", def: " + obj2 + ", val ext: " + z);
        return z;
    }

    private boolean a(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof Integer) {
            if (((Integer) obj).intValue() == -1) {
                return true;
            }
        } else if (obj instanceof Long) {
            if (((Long) obj).longValue() == -1) {
                return true;
            }
        } else {
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
        }
        return false;
    }

    private int a(String str) {
        if (ae.a().equals(str)) {
            return 1;
        }
        if (g.b().equals(str)) {
            return 2;
        }
        e("unsupported: " + str);
        return 0;
    }

    private boolean a(String str, int i) {
        boolean z = false;
        try {
            if (i == 1) {
                z = ae.c();
            } else if (i == 2) {
                z = g.c();
            } else {
                e("unsupported: " + str + ", tp: " + i);
            }
        } catch (Throwable th) {
            a(th);
        }
        e("ck slf: " + str + ", t: " + i + ", ext: " + z);
        return z;
    }

    private String a(String str, String str2, int i, String str3) {
        if (i == 1) {
            return a(str2, str3);
        }
        if (i == 2) {
            return c(str2, str3);
        }
        e("unsupported: " + str + ", tp: " + i);
        return str3;
    }

    private void a(String str, String str2, String str3, int i) {
        e("w2s f: " + str + ", k: " + str2 + ", v: " + str3 + "t: " + i);
        if (i == 1) {
            b(str2, str3);
            return;
        }
        if (i == 2) {
            a(str2, str3, System.currentTimeMillis() + 604800000);
            return;
        }
        e("unsupported: " + str + ", tp: " + i);
    }

    private String a(String str, String str2, String str3) {
        try {
            return b(str) ? new h(this.f1190a, str).b(str2, str3) : str3;
        } catch (Throwable th) {
            a(th);
            return str3;
        }
    }

    private String a(String str, String str2) {
        return ae.b().b(str, str2);
    }

    private void a(String str, String str2, long j) {
        g.a().a(str, str2, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th) {
        FlyLog.getInstance().e(th, "[3GTH]", new Object[0]);
    }
}
