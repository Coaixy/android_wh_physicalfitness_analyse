package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.navi.core.network.e;
import com.amap.api.navi.core.network.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hq {

    /* renamed from: a, reason: collision with root package name */
    public static String f2733a = "YTFRBSW13N3dRNUI2R0N5TA==";
    public static String b = "OY1h0UUt6MlFPenZUV1E3ZUZ3c29hS3VaQTBTUWpD";
    public static int c = 1;
    public static int d = 0;
    public static boolean e = false;
    public static volatile boolean f = false;
    public static volatile boolean g = false;
    public static volatile boolean h = false;
    public static volatile boolean i = false;
    private static boolean j = false;

    public static boolean b(Context context) {
        if (d >= c && e) {
            c(context);
        }
        return e && j;
    }

    private static void c(Context context) {
        try {
            qc.a().b(new h(context, j ? 0 : c, new e() { // from class: com.amap.api.col.3nsl.hq.1
                @Override // com.amap.api.navi.core.network.e
                public final void a(int i2) {
                    boolean z = i2 == 10019 || i2 == 10020 || i2 == 10003 || i2 == 40000;
                    try {
                        int i3 = hq.d - hq.c;
                        hq.d = i3;
                        if (i3 < 0) {
                            hq.d = 0;
                        }
                        boolean unused = hq.j = z;
                    } catch (Throwable th) {
                        nv.c(th, "AliTTS", "onResult");
                    }
                }
            }));
        } catch (Throwable th) {
            nv.c(th, "AliTTS", "statisticsTTSCompose");
            th.printStackTrace();
        }
    }

    public static void a(Context context) {
        d = fz.b(context, "tts_compose_count", 0);
        c = fz.b(context, "tts_statistics_rate", 1);
        e = fz.b(context, "tts_statistics_able", false);
        if (fz.b(context, "tts_ali_able", false)) {
            String b2 = fz.b(context, "t_a_i", (String) null);
            String b3 = fz.b(context, "t_a_s", (String) null);
            if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
                return;
            }
            f2733a = b2;
            b = b3;
        }
    }
}
