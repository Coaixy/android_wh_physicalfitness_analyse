package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ni {

    /* renamed from: a, reason: collision with root package name */
    public static final String f3015a = ms.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");
    private static ni f;
    private List<String> b;
    private String c;
    private final Context d;
    private final Handler e;

    private ni(Context context) {
        this.d = context.getApplicationContext();
        if (Looper.myLooper() == null) {
            this.e = new a(Looper.getMainLooper(), this);
        } else {
            this.e = new a(this);
        }
    }

    public static final class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference<ni> f3017a;

        public a(ni niVar) {
            this.f3017a = new WeakReference<>(niVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            ni niVar = this.f3017a.get();
            if (niVar == null || message == null || (obj = message.obj) == null) {
                return;
            }
            niVar.a((String) obj, message.what);
        }

        public a(Looper looper, ni niVar) {
            super(looper);
            this.f3017a = new WeakReference<>(niVar);
        }
    }

    public final void b(String str) {
        List<String> list = this.b;
        if (list != null) {
            list.clear();
            this.b.add(str);
        }
        a(str, 273);
    }

    public static ni a(Context context) {
        if (f == null) {
            synchronized (ni.class) {
                try {
                    if (f == null) {
                        f = new ni(context);
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public final void a(String str) {
        this.c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(final String str, final int i) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread() { // from class: com.amap.api.col.3nsl.ni.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    String b = no.b(str);
                    if (TextUtils.isEmpty(b)) {
                        return;
                    }
                    if ((i & 1) > 0) {
                        try {
                            if (Settings.System.canWrite(ni.this.d)) {
                                Settings.System.putString(ni.this.d.getContentResolver(), ni.this.c, b);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if ((i & 16) > 0) {
                        nk.a(ni.this.d, ni.this.c, b);
                    }
                    if ((i & 256) > 0) {
                        SharedPreferences.Editor edit = ni.this.d.getSharedPreferences(ni.f3015a, 0).edit();
                        edit.putString(ni.this.c, b);
                        edit.apply();
                    }
                }
            }.start();
            return;
        }
        String b = no.b(str);
        if (!TextUtils.isEmpty(b)) {
            if ((i & 1) > 0) {
                try {
                    Settings.System.putString(this.d.getContentResolver(), this.c, b);
                } catch (Exception unused) {
                }
            }
            if ((i & 16) > 0) {
                nk.a(this.d, this.c, b);
            }
            if ((i & 256) > 0) {
                SharedPreferences.Editor edit = this.d.getSharedPreferences(f3015a, 0).edit();
                edit.putString(this.c, b);
                edit.apply();
            }
        }
    }
}
