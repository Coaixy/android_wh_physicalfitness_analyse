package com.byazt.eg;

import android.app.Activity;
import android.app.Application;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.cdo.oaps.ad.OapsKey;
import com.hjq.permissions.Permission;
import com.yfanads.android.qapp.Val;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 154, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static volatile l st;
    public final ArrayList<String> ix = new ArrayList<>();
    public final AtomicBoolean l = new AtomicBoolean(false);
    public long k = System.currentTimeMillis();
    public long eb = 0;
    public long re = 0;
    public String mi = "";
    public String dm = "";
    public String lg = "";
    public boolean m = false;
    public boolean v = false;

    public static l st(Application application) {
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        l lVar = new l();
                        st = lVar;
                        lVar.m = m.st(application);
                        st.v = m.st(application.getApplicationContext(), Permission.SYSTEM_ALERT_WINDOW) == 0;
                        st.st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void ix(@ForbidWrapParam Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.ix.contains(localClassName)) {
            this.ix.remove(localClassName);
        }
        if (this.ix.size() == 0) {
            this.k = System.currentTimeMillis();
            this.l.set(true);
            this.dm = localClassName;
        }
    }

    public void st(@ForbidWrapParam Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.ix.size() == 0) {
            this.mi = localClassName;
            this.eb = System.currentTimeMillis();
            this.re = System.currentTimeMillis() - this.k;
            this.l.set(false);
        }
        if (!this.ix.contains(localClassName)) {
            this.ix.add(localClassName);
        }
        this.lg = localClassName;
    }

    private void st() {
        int size;
        boolean z = true;
        try {
            Class<?> cls = Class.forName(Val.AT);
            Method declaredMethod = cls.getDeclaredMethod(Val.CAT, null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(invoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField("stopped");
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i = 0; i < size; i++) {
                    Object valueAt = arrayMap.valueAt(i);
                    if (!((Boolean) declaredField2.get(valueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(valueAt)).getLocalClassName();
                        if (!this.ix.contains(localClassName)) {
                            this.ix.add(localClassName);
                        }
                    }
                }
                AtomicBoolean atomicBoolean = this.l;
                if (this.ix.size() > 0) {
                    z = false;
                }
                atomicBoolean.set(z);
            }
        } catch (Exception unused) {
        }
    }

    public String st(String str, long j, int i, boolean z) {
        String str2;
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.eb;
        long j3 = currentTimeMillis - j;
        int i2 = j3 < 500 ? 1 : 0;
        if (this.l.get() && this.v) {
            i2 |= 2;
        }
        if (!this.l.get() && this.re >= 5000 && j2 < 1000) {
            i2 = this.dm.equals(this.lg) ? i2 | 4 : i2 | 8;
        }
        try {
            str2 = new JSONObject().put("rst", i2).put("bakdur", this.re).put("popt", j2).put("uct", j3).put("isbak", this.l).put("alert", this.v).put("rit", i).put("tag", str).put(NotificationCompat.CATEGORY_SYSTEM, this.m).put(OapsKey.KEY_SIZE, this.ix.size()).put("mutipro", z).toString();
        } catch (JSONException unused) {
            str2 = "";
        }
        this.mi = "";
        this.re = 0L;
        this.eb = 0L;
        this.k = System.currentTimeMillis();
        return str2;
    }
}
