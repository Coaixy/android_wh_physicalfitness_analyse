package com.uyumao.sdk;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.igexin.sdk.PushConsts;
import com.umeng.ccg.ActionInfo;
import com.umeng.commonsdk.UMConfigure;
import com.uyumao.b;
import com.uyumao.c;
import com.uyumao.d;
import com.uyumao.e;
import com.uyumao.g;
import com.uyumao.h;
import com.uyumao.l;
import com.uyumao.q;
import com.uyumao.s;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class UYMManager {

    /* renamed from: a, reason: collision with root package name */
    public static UYMManager f11602a;

    public class a implements ActionInfo {
        public a(UYMManager uYMManager) {
        }

        @Override // com.umeng.ccg.ActionInfo
        public String getModule(Context context) {
            return "anti";
        }

        @Override // com.umeng.ccg.ActionInfo
        public String[] getSupportAction(Context context) {
            return new String[]{com.umeng.ccg.a.e, com.umeng.ccg.a.d, com.umeng.ccg.a.c, com.umeng.ccg.a.b};
        }

        @Override // com.umeng.ccg.ActionInfo
        public boolean getSwitchState(Context context, String str) {
            boolean z = com.umeng.ccg.a.e.equals(str) ? d.f : false;
            if (com.umeng.ccg.a.d.equals(str)) {
                boolean z2 = d.f11578a;
                boolean z3 = d.b;
                if (z2 || z3) {
                    z = true;
                }
            }
            if (com.umeng.ccg.a.c.equals(str)) {
                z = d.e;
            }
            if (com.umeng.ccg.a.b.equals(str)) {
                boolean z4 = d.c;
                boolean z5 = d.d;
                if (z4 || z5) {
                    return true;
                }
            }
            return z;
        }

        @Override // com.umeng.ccg.ActionInfo
        public void onCommand(Context context, String str, Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            boolean z = d.f11578a;
            d.g = context.getApplicationContext();
            if (jSONObject == null) {
                return;
            }
            try {
                if (jSONObject.has("actionName")) {
                    Integer num = d.m.get(jSONObject.optString("actionName"));
                    if (num != null) {
                        g.a(context, num.intValue(), d.e.f11582a, jSONObject);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void enableYm1(Context context, boolean z) {
        d.f11578a = z;
    }

    public static void enableYm2(Context context, boolean z) {
        d.b = z;
    }

    public static void enableYm3(Context context, boolean z) {
        d.c = z;
    }

    public static void enableYm4(Context context, boolean z) {
        d.d = z;
    }

    public static void enableYm5(Context context, boolean z) {
        d.e = z;
    }

    public static void enableYm6(Context context, boolean z) {
        d.f = z;
    }

    public static synchronized UYMManager getInstance() {
        UYMManager uYMManager;
        synchronized (UYMManager.class) {
            try {
                if (f11602a == null) {
                    f11602a = new UYMManager();
                }
                uYMManager = f11602a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return uYMManager;
    }

    public static String getSdkVersion() {
        return "1.1.2";
    }

    public static void processEvent(Context context, String str) {
        boolean z = d.f11578a;
        d.g = context.getApplicationContext();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("actionName")) {
                Integer num = d.m.get(jSONObject.optString("actionName"));
                if (num != null) {
                    g.a(context, num.intValue(), d.e.f11582a, jSONObject);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void init(Context context) {
        Future<?> future;
        if (context == null) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (!c.f11577a) {
                c.f11577a = true;
                if (applicationContext.getSharedPreferences("uyumao_info", 0).getBoolean(new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date()), false)) {
                    new Thread(new com.uyumao.a(applicationContext)).start();
                } else {
                    l.a().b().execute(new b(applicationContext));
                }
                try {
                    h hVar = c.b;
                    if (hVar != null) {
                        applicationContext.unregisterReceiver(hVar);
                    }
                    c.b = new h();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE);
                    applicationContext.registerReceiver(c.b, intentFilter);
                } catch (Throwable unused) {
                }
            }
            e.f11583a = context;
            try {
                if (Class.forName("com.umeng.commonsdk.UMConfigure").getDeclaredMethod("registerActionInfo", ActionInfo.class) != null) {
                    UMConfigure.registerActionInfo(new a(this));
                }
            } catch (Throwable unused2) {
            }
            if (d.f) {
                try {
                    WeakReference<Future<?>> weakReference = e.b;
                    if (weakReference == null || (future = weakReference.get()) == null || future.isDone() || future.isCancelled()) {
                        e.b = new WeakReference<>(s.a(new q()));
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
