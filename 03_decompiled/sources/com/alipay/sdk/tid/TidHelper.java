package com.alipay.sdk.tid;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.packet.impl.c;
import com.alipay.sdk.sys.b;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class TidHelper {
    private static void a(Context context) {
        if (context == null) {
            return;
        }
        b.a().a(context);
    }

    private static Tid b(Context context) throws Exception {
        try {
            com.alipay.sdk.packet.b a2 = new c().a(com.alipay.sdk.sys.a.a(), context);
            if (a2 != null) {
                JSONObject jSONObject = new JSONObject(a2.b());
                a a3 = a.a(context);
                String optString = jSONObject.optString("tid");
                String string = jSONObject.getString(a.d);
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(string)) {
                    a3.a(optString, string);
                }
                return a(context, a3);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void clearTID(Context context) {
        a.a(context).g();
    }

    public static String getIMEI(Context context) {
        a(context);
        return com.alipay.sdk.util.a.a(context).b();
    }

    public static String getIMSI(Context context) {
        a(context);
        return com.alipay.sdk.util.a.a(context).a();
    }

    public static synchronized String getTIDValue(Context context) {
        String tid;
        synchronized (TidHelper.class) {
            try {
                Tid loadOrCreateTID = loadOrCreateTID(context);
                tid = Tid.isEmpty(loadOrCreateTID) ? "" : loadOrCreateTID.getTid();
            } finally {
            }
        }
        return tid;
    }

    public static String getVirtualImei(Context context) {
        a(context);
        com.alipay.sdk.data.b.b();
        return com.alipay.sdk.data.b.c();
    }

    public static String getVirtualImsi(Context context) {
        a(context);
        com.alipay.sdk.data.b.b();
        return com.alipay.sdk.data.b.d();
    }

    public static Tid loadLocalTid(Context context) {
        a a2 = a.a(context);
        if (a2.h()) {
            return null;
        }
        return new Tid(a2.a(), a2.b(), a2.i().longValue());
    }

    public static synchronized Tid loadOrCreateTID(Context context) {
        synchronized (TidHelper.class) {
            com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, "load_create_tid");
            a(context);
            Tid loadTID = loadTID(context);
            if (Tid.isEmpty(loadTID)) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return null;
                }
                try {
                    loadTID = b(context);
                } catch (Throwable unused) {
                }
            }
            return loadTID;
        }
    }

    public static Tid loadTID(Context context) {
        a(context);
        Tid a2 = a(context, a.a(context));
        if (a2 == null) {
            com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, "load_tid null");
        }
        return a2;
    }

    public static boolean resetTID(Context context) throws Exception {
        Tid tid;
        com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, "reset_tid");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new Exception("Must be called on worker thread");
        }
        a(context);
        clearTID(context);
        try {
            tid = b(context);
        } catch (Throwable unused) {
            tid = null;
        }
        return !Tid.isEmpty(tid);
    }

    private static Tid a(Context context, a aVar) {
        if (aVar == null || aVar.e()) {
            return null;
        }
        return new Tid(aVar.a(), aVar.b(), aVar.i().longValue());
    }
}
