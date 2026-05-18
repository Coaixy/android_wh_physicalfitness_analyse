package com.meizu.cloud.pushsdk.f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.meizu.cloud.pushsdk.f.a;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a {
    private static long b;
    private static int c;
    private static b d;
    private static com.meizu.cloud.pushsdk.e.b e;
    private static int g;

    /* renamed from: a, reason: collision with root package name */
    private static AtomicBoolean f6499a = new AtomicBoolean(false);
    private static ArrayList f = new ArrayList();
    private static Handler h = new Handler(Looper.getMainLooper());

    private static void a(String str, String str2, String str3) {
        b bVar = d;
        if (bVar == null || !bVar.c()) {
            return;
        }
        synchronized (f) {
            e();
            b(str, str2, str3);
            a();
        }
    }

    private static void b(String str, String str2, String str3) {
        try {
            if (f.size() >= 500) {
                f.remove(0);
            }
            f.add(c(str, str2, str3));
        } catch (Exception e2) {
            Log.e("LogUtils", "add logInfo error " + e2.getMessage());
        }
    }

    private static String c(String str, String str2, String str3) {
        String str4 = (new SimpleDateFormat("MM-dd HH:mm:ss.SSS").format(new Date()) + PPSLabelView.Code + g + PPSLabelView.Code + Thread.currentThread().getId() + PPSLabelView.Code + str) + PPSLabelView.Code + str2 + PPSLabelView.Code + str3;
        com.meizu.cloud.pushsdk.e.b bVar = e;
        return bVar == null ? str4 : bVar.a(str4.getBytes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d() {
        b bVar = d;
        if (bVar == null || !bVar.c()) {
            return;
        }
        com.meizu.cloud.pushsdk.j.a.a().execute(new Runnable() { // from class: bc1
            @Override // java.lang.Runnable
            public final void run() {
                a.b();
            }
        });
    }

    private static void e() {
        if (f.size() != 0) {
            return;
        }
        h.postDelayed(new Runnable() { // from class: db1
            @Override // java.lang.Runnable
            public final void run() {
                a.d();
            }
        }, b);
    }

    private static void a() {
        if (f.size() >= c) {
            d();
        }
    }

    public static void b(String str, String str2) {
        Log.e(str, str2);
        a(ExifInterface.LONGITUDE_EAST, str, str2);
    }

    public static void c(String str, String str2) {
        a("I", str, str2);
    }

    public static void d(String str, String str2) {
        a("W", str, str2);
    }

    public static void a(String str, String str2) {
        a("D", str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b() {
        synchronized (f) {
            try {
                if (f.size() == 0) {
                    return;
                }
                h.removeCallbacksAndMessages(null);
                ArrayList arrayList = new ArrayList(f);
                f.clear();
                b bVar = d;
                if (bVar == null) {
                    return;
                }
                bVar.a(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(Context context, String str) {
        if (f6499a.compareAndSet(false, true)) {
            g = Process.myPid();
            b = 60000L;
            c = 10;
            d = new b(context, 7, str);
            e = new com.meizu.cloud.pushsdk.e.b("lo");
        }
    }
}
