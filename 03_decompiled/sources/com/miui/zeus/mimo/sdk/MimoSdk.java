package com.miui.zeus.mimo.sdk;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.g4;
import com.miui.zeus.mimo.sdk.utils.MimoSdkInitHolder;
import dalvik.system.BaseDexClassLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class MimoSdk {
    private static final String TAG = ijiami_1011.s.s.s.d(new byte[]{121, 12, 85, 13, 55, 87, 10}, "4e8bd3");

    public interface InitCallback {
        void fail(int i, String str);

        void success();
    }

    private static boolean checkLibraryExist(Context context, InitCallback initCallback) {
        String findLibrary;
        try {
            context.getClassLoader().loadClass(ijiami_1011.s.s.s.d(new byte[]{15, 81, 90, 93, 108, 7, 81, 84, 3, Ascii.RS, 121, 37, 3, 84, 91}, "b87236"));
            try {
                findLibrary = ((BaseDexClassLoader) context.getClassLoader()).findLibrary(ijiami_1011.s.s.s.d(new byte[]{89, 81, 8, 91, 58, 8, 81, 84, 3}, "48e4e9"));
            } catch (Throwable th) {
                Log.e(TAG, ijiami_1011.s.s.s.d(new byte[]{90, 80, 0, 82, 90, 124, 8, 7, SignedBytes.MAX_POWER_OF_TWO, 81, 69, Ascii.US, 124, SignedBytes.MAX_POWER_OF_TWO, 12, 66, 69, 16, 91, 69}, "98e110") + th.getMessage());
            }
        } catch (ClassNotFoundException unused) {
        }
        if (findLibrary != null) {
            if (TextUtils.isEmpty(findLibrary)) {
            }
            return true;
        }
        if (initCallback != null) {
            initCallback.fail(6000, ijiami_1011.s.s.s.d(new byte[]{87, 10, 71, Ascii.DC4, 81, 95, Ascii.DC4, 11, 86, 16, 90, 15, 84, 10, 108, 5, 7, 1, 80, 75, 65, 95}, "9e3470"));
        }
        return false;
    }

    public static void init(Context context) {
        init(context, null);
    }

    public static boolean isHasInit() {
        return MimoSdkInitHolder.isHasInit();
    }

    public static boolean isInitSuccess() {
        return MimoSdkInitHolder.isInitSuccess();
    }

    public static void setDebugOn(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 92, 69, 124, 84, 86, Ascii.DC4, 2, 125, 94, Ascii.ETB, 92, 68}, "d91814"));
        sb.append(z);
        MimoSdkInitHolder.setDebugOn(z);
    }

    public static void setPersonalizedAdEnabled(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 93, 77, 104, 83, 16, Ascii.DC2, 10, 92, 81, 91, 15, Ascii.ESC, 93, 93, 121, 82, 39, 15, 4, 80, 92, 82, 2, 65, 2, Ascii.EM}, "a8986b"));
        sb.append(z);
        MimoSdkInitHolder.setPersonalizedAdEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void trackSdkInit(String str) {
        String d = ijiami_1011.s.s.s.d(new byte[]{99, 112, 125, 60, 121, 121, 40, 49}, "046c07");
        long currentTimeMillis = System.currentTimeMillis();
        c6 a2 = c6.a();
        a2.getClass();
        o8.h.execute(new y5(a2, ijiami_1011.s.s.s.d(new byte[]{44, 11, 4, 48, 74, 89, 2, 14, 87, 66}, "cead88"), ijiami_1011.s.s.s.d(new byte[]{120, 88, 80, 48, 19, 81, 2, 14, 102, 66, 86, 5, 92, 83, 71, 68, 5, 89, 0, 2, 92, 95, 68, 15, 68, 98, 71, 5, 2, 91, 65, 0, 74, 83, 82, Ascii.SYN, 67, 95, 90, 10, 91}, "765da0"), str, d, null, null, currentTimeMillis, null, null, null, null));
    }

    public static void init(final Context context, final MimoCustomController mimoCustomController, final InitCallback initCallback) {
        if (checkLibraryExist(context, initCallback)) {
            o8.d(new Runnable() { // from class: com.miui.zeus.mimo.sdk.MimoSdk.1
                @Override // java.lang.Runnable
                public void run() {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ijiami_1011.s.s.s.d(new byte[]{50, 83, 68, SignedBytes.MAX_POWER_OF_TWO, 92, 88, 15, 43, 83, 93, 82, 70, 89, Ascii.SYN}, "d66357"));
                    sb.append(MimoSdkInitHolder.getVersionName());
                    ijiami_1011.s.s.s.d(new byte[]{117, 89, 84, 90, 102, 87, 10}, "809553");
                    Context context2 = context;
                    if (context2 == null) {
                        MimoSdkInitHolder.setHasInit(true);
                        MimoSdkInitHolder.setInitSuccess(false);
                        InitCallback initCallback2 = initCallback;
                        if (initCallback2 != null) {
                            initCallback2.fail(5000, ijiami_1011.s.s.s.d(new byte[]{1, 94, 90, Ascii.SYN, 93, 78, Ascii.NAK, 69, 91, 67, Ascii.ETB, 8, Ascii.ETB, 93, 88}, "b14b86"));
                        }
                        Log.e(ijiami_1011.s.s.s.d(new byte[]{122, 88, 85, 95, 50, 80, 10}, "7180a4"), ijiami_1011.s.s.s.d(new byte[]{126, 12, 89, 9, 97, 1, 10, 69, 91, 94, 94, Ascii.DC2, 19, 3, 85, 15, 94, 0, 5, 69, 8, 16, 84, 9, 93, 17, 81, Ascii.RS, 70, 69, 8, Ascii.SYN, Ascii.DC2, 94, 66, 10, 95}, "3e4f2e"));
                        return;
                    }
                    String d = ijiami_1011.s.s.s.d(new byte[]{72, 82, Ascii.DC4, 69, Ascii.DC4, 89, 8, 8, 93, Ascii.GS}, "27a694");
                    try {
                        int i = m.f6796a;
                        m.c(context2.getPackageName(), ijiami_1011.s.s.s.d(new byte[]{77}, "c96b97"));
                        m.b = d;
                        new Thread(new l(context2)).start();
                        p8.a(context);
                        MimoSdkInitHolder.setHasInit(true);
                        MimoSdkInitHolder.setsCustomController(mimoCustomController);
                        p5.a((Application) context.getApplicationContext());
                        MimoSdkInitHolder.setInitSuccess(true);
                        MimoSdk.trackSdkInit(ijiami_1011.s.s.s.d(new byte[]{66, Ascii.SYN, 87, 0, 7, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2}, "1c4cb3"));
                        InitCallback initCallback3 = initCallback;
                        if (initCallback3 != null) {
                            initCallback3.success();
                        }
                        ijiami_1011.s.s.s.d(new byte[]{122, 10, 85, 94, 102, 82, 10}, "7c8156");
                        ijiami_1011.s.s.s.d(new byte[]{123, 92, 89, 86, 103, 2, 10, 69, 91, 94, 94, Ascii.DC2, Ascii.SYN, 70, 65, 90, 87, 3, Ascii.DC2, Ascii.SYN}, "65494f");
                    } catch (Exception e) {
                        MimoSdkInitHolder.setHasInit(true);
                        MimoSdkInitHolder.setInitSuccess(false);
                        MimoSdk.trackSdkInit(e.getMessage());
                        InitCallback initCallback4 = initCallback;
                        if (initCallback4 != null) {
                            initCallback4.fail(4000, e.getMessage());
                        }
                        Log.e(ijiami_1011.s.s.s.d(new byte[]{116, 15, 88, 12, 103, 92, 10}, "9f5c48"), ijiami_1011.s.s.s.d(new byte[]{117, 93, 9, 93, 107, 92, 10, 69, 91, 94, 94, Ascii.DC2, Ascii.CAN, 82, 5, 91, 84, 93, 5, 69, 8, 16}, "84d288"), e);
                        DiagnosisStep diagnosisStep = DiagnosisStep.KEY_EXCEPTION_WHEN_INIT_MIMO_SDK;
                        f4 f4Var = new f4();
                        f4Var.f6711a = diagnosisStep;
                        f4Var.b = h4.a(diagnosisStep, e);
                        try {
                            g4 g4Var = g4.a.f6721a;
                            if (g4Var.a()) {
                                g4Var.f6720a = f4Var;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            });
        }
    }

    public static void init(Context context, InitCallback initCallback) {
        init(context, null, initCallback);
    }
}
