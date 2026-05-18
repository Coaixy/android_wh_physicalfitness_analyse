package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.util.f;
import com.amap.api.maps.model.LatLng;
import java.lang.ref.WeakReference;
import java.util.Hashtable;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f2540a = false;
    private static volatile dm d;
    private Hashtable<String, String> b = new Hashtable<>();
    private WeakReference<Context> c = null;

    private dm() {
    }

    public static dm a() {
        if (d == null) {
            synchronized (dm.class) {
                try {
                    if (d == null) {
                        d = new dm();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public static void b() {
        if (d != null) {
            if (d.b != null && d.b.size() > 0) {
                synchronized (d.b) {
                    try {
                        d.d();
                        if (d.c != null) {
                            d.c.clear();
                        }
                    } finally {
                    }
                }
            }
            d = null;
        }
        a(false);
    }

    public static boolean c() {
        return f2540a;
    }

    private void d() {
        WeakReference<Context> weakReference;
        if (!f2540a) {
            this.b.clear();
            return;
        }
        if (this.b != null) {
            StringBuffer stringBuffer = new StringBuffer();
            int size = this.b.size();
            if (size > 0) {
                stringBuffer.append("[");
                Iterator<String> it = this.b.values().iterator();
                int i = 0;
                while (it.hasNext()) {
                    i++;
                    stringBuffer.append(it.next());
                    if (i < size) {
                        stringBuffer.append(",");
                    }
                }
                stringBuffer.append("]");
                String stringBuffer2 = stringBuffer.toString();
                if (!TextUtils.isEmpty(stringBuffer2) && (weakReference = this.c) != null && weakReference.get() != null) {
                    pg.a(stringBuffer2, this.c.get());
                }
            }
            this.b.clear();
        }
    }

    private boolean e() {
        Hashtable<String, String> hashtable = this.b;
        return hashtable != null && hashtable.size() > 20;
    }

    public static void a(boolean z) {
        f2540a = z;
    }

    public final void a(Context context) {
        if (context != null) {
            this.c = new WeakReference<>(context);
        }
    }

    public final void a(LatLng latLng, String str, String str2) {
        if (!f2540a) {
            this.b.clear();
            return;
        }
        if (latLng == null || TextUtils.isEmpty(str)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        stringBuffer.append("\"lon\":");
        stringBuffer.append(latLng.longitude);
        stringBuffer.append(",");
        stringBuffer.append("\"lat\":");
        stringBuffer.append(latLng.latitude);
        stringBuffer.append(",");
        stringBuffer.append("\"title\":\"");
        stringBuffer.append(str);
        stringBuffer.append("\",");
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        stringBuffer.append("\"snippet\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\"");
        stringBuffer.append(f.d);
        a(stringBuffer.toString());
    }

    private void a(String str) {
        Hashtable<String, String> hashtable;
        if (str == null || (hashtable = this.b) == null) {
            return;
        }
        synchronized (hashtable) {
            try {
                String b = mn.b(str);
                Hashtable<String, String> hashtable2 = this.b;
                if (hashtable2 != null && !hashtable2.contains(b)) {
                    this.b.put(b, str);
                }
                if (e()) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
