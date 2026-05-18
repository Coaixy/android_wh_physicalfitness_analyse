package com.tianmu.c.i.d;

import android.content.Intent;
import android.text.TextUtils;
import com.tianmu.biz.utils.d1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {
    private static c b;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Intent> f10657a = new HashMap();

    private c() {
    }

    private int a(int i) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(random.nextInt(10));
        }
        return Integer.parseInt(sb.toString());
    }

    public int b(String str) {
        Intent a2;
        Map<String, Intent> map = this.f10657a;
        if (map == null || !map.containsKey(str) || (a2 = a(str)) == null) {
            return 0;
        }
        return a2.getIntExtra("downloadState", 0);
    }

    public int c(String str) {
        Intent a2;
        Map<String, Intent> map = this.f10657a;
        if (map == null || !map.containsKey(str) || (a2 = a(str)) == null) {
            return 0;
        }
        int intExtra = a2.getIntExtra("notificationId", 0);
        if (intExtra != 0) {
            return intExtra;
        }
        int a3 = a(8);
        a2.putExtra("notificationId", a3);
        return a3;
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent a2 = c().a(str);
            String stringExtra = a2.getStringExtra("title");
            String stringExtra2 = a2.getStringExtra("appPackageName");
            a2.getIntExtra("downloadState", 0);
            b.a().a(str, stringExtra, stringExtra2, true);
        } catch (Throwable th) {
            d1.a("下载出错了~");
            th.printStackTrace();
        }
    }

    public void e(String str) {
        Map<String, Intent> map = this.f10657a;
        if (map != null) {
            map.remove(str);
        }
    }

    public void f(String str) {
        int b2;
        if (TextUtils.isEmpty(str) || (b2 = c().b(str)) == 2 || b2 == 1) {
            return;
        }
        try {
            Intent a2 = c().a(str);
            b.a().b(str, a2.getStringExtra("title"), a2.getStringExtra("appPackageName"), true);
        } catch (Throwable th) {
            d1.a("下载出错了~");
            th.printStackTrace();
        }
    }

    public void g(String str) {
        try {
            Intent a2 = c().a(str);
            b.a().c(str, a2.getStringExtra("title"), a2.getStringExtra("appPackageName"), true);
        } catch (Throwable th) {
            d1.a("下载出错了~");
            th.printStackTrace();
        }
    }

    public static c c() {
        if (b == null) {
            synchronized (c.class) {
                try {
                    if (b == null) {
                        b = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public Intent a(String str) {
        Map<String, Intent> map = this.f10657a;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public void b() {
        Map<String, Intent> map = this.f10657a;
        if (map != null) {
            map.clear();
        }
    }

    public List<Intent> a() {
        ArrayList arrayList = new ArrayList();
        Map<String, Intent> map = this.f10657a;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(this.f10657a.get(it.next()));
            }
        }
        return arrayList;
    }

    public void a(String str, int i) {
        Intent a2;
        Map<String, Intent> map = this.f10657a;
        if (map == null || !map.containsKey(str) || (a2 = a(str)) == null) {
            return;
        }
        a2.putExtra("downloadState", i);
    }

    public void a(String str, Intent intent) {
        if (this.f10657a == null) {
            this.f10657a = new HashMap();
        }
        this.f10657a.put(str, intent);
    }
}
