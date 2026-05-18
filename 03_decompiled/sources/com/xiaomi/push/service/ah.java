package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.xiaomi.push.gl;
import com.xiaomi.push.gm;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ah {

    /* renamed from: a, reason: collision with root package name */
    private static volatile ah f12348a;

    /* renamed from: a, reason: collision with other field name */
    protected SharedPreferences f957a;

    /* renamed from: a, reason: collision with other field name */
    private HashSet<a> f958a = new HashSet<>();
    protected SharedPreferences b;

    public static abstract class a implements Runnable {
        private String mDescription;
        private int mId;

        public a(int i, String str) {
            this.mId = i;
            this.mDescription = str;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.mId == ((a) obj).mId;
        }

        public int hashCode() {
            return this.mId;
        }

        public abstract void onCallback();

        @Override // java.lang.Runnable
        public final void run() {
            onCallback();
        }
    }

    private ah(Context context) {
        this.f957a = context.getSharedPreferences("mipush_oc_normal", 0);
        this.b = context.getSharedPreferences("mipush_oc_custom", 0);
    }

    public int a(int i, int i2) {
        try {
            String a2 = a(i);
            return this.b.contains(a2) ? this.b.getInt(a2, 0) : this.f957a.contains(a2) ? this.f957a.getInt(a2, 0) : i2;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a(i + " oc int error " + e);
            return i2;
        }
    }

    public void b() {
        com.xiaomi.channel.commonutils.logger.b.c("OC_Callback : receive new oc data");
        HashSet hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f958a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }

    public int a(gm gmVar, int i) {
        try {
            return this.f957a.getInt(a(gmVar), i);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a(gmVar + " version error " + e);
            return i;
        }
    }

    public long a(int i, long j) {
        try {
            String a2 = a(i);
            return this.b.contains(a2) ? this.b.getLong(a2, 0L) : this.f957a.contains(a2) ? this.f957a.getLong(a2, 0L) : j;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a(i + " oc long error " + e);
            return j;
        }
    }

    public static ah a(Context context) {
        if (f12348a == null) {
            synchronized (ah.class) {
                try {
                    if (f12348a == null) {
                        f12348a = new ah(context);
                    }
                } finally {
                }
            }
        }
        return f12348a;
    }

    private String a(int i) {
        return "oc_".concat(String.valueOf(i));
    }

    public String a(int i, String str) {
        try {
            String a2 = a(i);
            return this.b.contains(a2) ? this.b.getString(a2, null) : this.f957a.contains(a2) ? this.f957a.getString(a2, null) : str;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a(i + " oc string error " + e);
            return str;
        }
    }

    private String a(gm gmVar) {
        return "oc_version_" + gmVar.a();
    }

    public synchronized void a() {
        this.f958a.clear();
    }

    private void a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        Object obj = pair.second;
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) obj).booleanValue());
            }
        } else {
            String str2 = (String) obj;
            if (str.equals(a(gl.AppIsInstalledList.a()))) {
                editor.putString(str, com.xiaomi.push.az.a(str2));
            } else {
                editor.putString(str, str2);
            }
        }
    }

    public synchronized void a(a aVar) {
        if (!this.f958a.contains(aVar)) {
            this.f958a.add(aVar);
        }
    }

    public void a(List<Pair<Integer, Object>> list) {
        if (com.xiaomi.push.aa.a(list)) {
            return;
        }
        SharedPreferences.Editor edit = this.b.edit();
        for (Pair<Integer, Object> pair : list) {
            Object obj = pair.first;
            if (obj != null) {
                String a2 = a(((Integer) obj).intValue());
                if (pair.second == null) {
                    edit.remove(a2);
                } else {
                    a(edit, pair, a2);
                }
            }
        }
        edit.apply();
    }

    public void a(List<Pair<gm, Integer>> list, List<Pair<Integer, Object>> list2) {
        if (com.xiaomi.push.aa.a(list) || com.xiaomi.push.aa.a(list2)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("not update oc, because versions or configs are empty");
            return;
        }
        SharedPreferences.Editor edit = this.f957a.edit();
        edit.clear();
        for (Pair<gm, Integer> pair : list) {
            Object obj = pair.first;
            if (obj != null && pair.second != null) {
                edit.putInt(a((gm) obj), ((Integer) pair.second).intValue());
            }
        }
        for (Pair<Integer, Object> pair2 : list2) {
            Object obj2 = pair2.first;
            if (obj2 != null && pair2.second != null) {
                a(edit, pair2, a(((Integer) obj2).intValue()));
            }
        }
        edit.apply();
    }

    public boolean a(int i, boolean z) {
        try {
            String a2 = a(i);
            return this.b.contains(a2) ? this.b.getBoolean(a2, false) : this.f957a.contains(a2) ? this.f957a.getBoolean(a2, false) : z;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a(i + " oc boolean error " + e);
            return z;
        }
    }
}
