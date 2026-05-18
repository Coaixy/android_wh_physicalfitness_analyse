package com.huawei.hms.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class gk {
    private static final String B = "NotificationActionManager";
    public static final String Code = "com.huawei.ads.notification.action.CLICK";
    public static final int I = 1;
    private static gk S = null;
    public static final String V = "com.huawei.ads.notification.action.DELETE";
    public static final String Z = "type";
    private Context D;
    private ej L;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Class<? extends gj>> f5369a = new HashMap();
    private BroadcastReceiver b = new BroadcastReceiver() { // from class: com.huawei.hms.ads.gk.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || TextUtils.isEmpty(intent.getAction())) {
                fh.Code(gk.B, "intent or action maybe empty.");
            } else {
                fh.Code(gk.B, " action name:%s", intent.getAction());
                gk.this.Code(context, intent);
            }
        }
    };
    private static final byte[] C = new byte[0];
    private static final byte[] F = new byte[0];

    private gk(Context context) {
        this.D = context.getApplicationContext();
        this.L = ej.Code(context);
    }

    public static gk Code(Context context) {
        synchronized (C) {
            try {
                if (S == null) {
                    S = new gk(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return S;
    }

    private void V() {
        this.f5369a.put("com.huawei.ads.notification.action.CLICK1", ge.class);
        this.f5369a.put("com.huawei.ads.notification.action.DELETE1", gg.class);
    }

    public boolean I(String str) {
        if (TextUtils.isEmpty(str)) {
            fh.V(B, "isPackageExist packageName is Empty.");
            return false;
        }
        synchronized (F) {
            try {
                Set<String> ak = this.L.ak();
                if (ak == null) {
                    return false;
                }
                return ak.contains(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Code() {
        String str;
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(V);
            com.huawei.openalliance.ad.utils.z.Code(this.D, this.b, intentFilter);
        } catch (IllegalStateException unused) {
            str = "init IllegalStateException";
            fh.I(B, str);
            V();
        } catch (Exception unused2) {
            str = "init Exception";
            fh.I(B, str);
            V();
        }
        V();
    }

    public void V(String str) {
        if (TextUtils.isEmpty(str)) {
            fh.V(B, "remove packageName is Empty.");
            return;
        }
        synchronized (F) {
            try {
                Set<String> ak = this.L.ak();
                if (ak != null) {
                    ak.remove(str);
                    ej.Code(this.D).Code(ak);
                }
            } finally {
            }
        }
    }

    public void Code(Context context, Intent intent) {
        StringBuilder sb;
        String str;
        String str2;
        try {
            int intExtra = intent.getIntExtra("type", 1);
            String str3 = intent.getAction() + intExtra;
            Class<? extends gj> cls = this.f5369a.get(str3);
            if (cls != null) {
                try {
                    cls.newInstance().Code(this.D, intent);
                } catch (InstantiationException unused) {
                    str2 = "InstantiationException can not instantiation notification Action";
                    fh.I(B, str2);
                } catch (Throwable unused2) {
                    str2 = "Throwable can not instantiation notification Action";
                    fh.I(B, str2);
                }
            } else {
                fh.V(B, "can not find action key:" + str3);
            }
        } catch (IllegalStateException e) {
            e = e;
            sb = new StringBuilder();
            str = "actionReceiver.onReceive IllegalStateException:";
            sb.append(str);
            sb.append(e.getClass().getSimpleName());
            fh.I(B, sb.toString());
        } catch (Throwable th) {
            e = th;
            sb = new StringBuilder();
            str = "actionReceiver.onReceive Exception:";
            sb.append(str);
            sb.append(e.getClass().getSimpleName());
            fh.I(B, sb.toString());
        }
    }

    public void Code(String str) {
        if (TextUtils.isEmpty(str)) {
            fh.V(B, "add packageName is Empty.");
            return;
        }
        synchronized (F) {
            try {
                Set<String> ak = this.L.ak();
                if (ak != null) {
                    ak.add(str);
                    ej.Code(this.D).Code(ak);
                }
            } finally {
            }
        }
    }
}
