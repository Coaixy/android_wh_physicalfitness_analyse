package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.server.api.AdRequest;
import com.miui.zeus.mimo.sdk.server.api.AdResponse;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class m4 {
    public static final String c = ijiami_1011.s.s.s.d(new byte[]{11, 12}, "f84962");

    /* renamed from: a, reason: collision with root package name */
    public final Deque<AdRequest> f6799a = new ArrayDeque();
    public final Deque<AdRequest> b = new ArrayDeque();

    public static List a(m4 m4Var, n3 n3Var, AdResponse adResponse) {
        m4Var.getClass();
        ArrayList arrayList = new ArrayList();
        if (adResponse != null && adResponse.a()) {
            List<MimoAdInfo> list = (adResponse.f6730a == 0 && adResponse.a()) ? adResponse.f : null;
            JSONObject jSONObject = adResponse.d;
            for (int i = 0; i < list.size(); i++) {
                try {
                    MimoAdInfo mimoAdInfo = list.get(i);
                    mimoAdInfo.e0 = null;
                    if (jSONObject != null) {
                        try {
                            long optLong = jSONObject.optLong(ijiami_1011.s.s.s.d(new byte[]{65, 81, 86, 74, 83, 75, 9, 44, 92, 68, 82, Ascii.DC4, 69, 85, 92}, "340868"));
                            int optInt = jSONObject.optInt(ijiami_1011.s.s.s.d(new byte[]{90, 81, Ascii.DC4, 93, 19, 66, 4, 9, 126, 89, 90, 15, 77}, "90f2f1"));
                            mimoAdInfo.f6649a = optLong;
                            mimoAdInfo.b = optInt;
                        } catch (Exception e) {
                            m.b(c, ijiami_1011.s.s.s.d(new byte[]{86, 86, 84, 113, 5, 48, 5, 14, 123, 94, 81, 9, Ascii.ETB, 87, 16, 10, 65}, "7200ac"), e);
                        }
                    }
                    arrayList.add(mimoAdInfo);
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
    }

    public static String a(m4 m4Var, String str, String str2) {
        StringBuilder sb;
        String d;
        m4Var.getClass();
        if (TextUtils.equals(str2, String.valueOf(0))) {
            sb = new StringBuilder();
            sb.append(ijiami_1011.s.s.s.d(new byte[]{39, 67, SignedBytes.MAX_POWER_OF_TWO, 19, 84, 87, Ascii.NAK, 9, 75, 16, 66, Ascii.NAK, 1, 82, Ascii.DC2, Ascii.DC4, 65, 112, 5, 95, Ascii.DC2}, "d62a19"));
            sb.append(str);
            d = ijiami_1011.s.s.s.d(new byte[]{65, 88, 88, 70, Ascii.ETB, 87, 65, 17, 87, 93, 71, 10, 0, 66, 82, Ascii.DC2, 67, 79, 17, 0, Ascii.DC2, 81, 83, 74, 65, 70, 91, 87, 86, 69, 4, 69, 71, 67, 82, 70, Ascii.NAK, 94, 82, Ascii.DC2, 84, 89, 19, Ascii.ETB, 87, 83, 67, 70, 0, 85, 84, 87, 68, 69, 65, 8, 87, 68, 95, 9, 5}, "a67276");
        } else {
            if (!TextUtils.equals(str2, String.valueOf(1))) {
                return ijiami_1011.s.s.s.d(new byte[]{105, 10, 1, 7, 65, 82, 65, 16, 65, 85, Ascii.ETB, Ascii.DC2, 81, 3, 68, 5, 93, 69, 19, 0, 81, 68, Ascii.ETB, 7, 90, 5, 1, Ascii.NAK, 65, Ascii.ETB, 12, 0, 70, 88, 88, 2}, "9fdf27");
            }
            sb = new StringBuilder();
            sb.append(ijiami_1011.s.s.s.d(new byte[]{32, 77, Ascii.SYN, Ascii.SYN, 0, 10, Ascii.NAK, 9, 75, 16, 66, Ascii.NAK, 6, 92, 68, 17, Ascii.NAK, 45, 5, 95, Ascii.DC2}, "c8dded"));
            sb.append(str);
            d = ijiami_1011.s.s.s.d(new byte[]{69, 93, 10, Ascii.NAK, Ascii.NAK, 81, 65, 11, 83, 68, 94, 16, 0, 19, 17, Ascii.CAN, 69, 85, 65, 4, 86, Ascii.FS, Ascii.ETB, Ascii.SYN, 9, 86, 4, Ascii.DC2, 80, 16, Ascii.DC4, Ascii.SYN, 87, 16, 67, 14, 0, 19, 6, 14, 71, 66, 4, 6, 70, 16, 86, 5, 6, 86, Ascii.SYN, Ascii.DC2, Ascii.NAK, 93, 4, 17, 90, 95, 83}, "e3ea50");
        }
        sb.append(d);
        return sb.toString();
    }

    public static void a(m4 m4Var, AdRequest adRequest) {
        AdRequest poll;
        synchronized (m4Var) {
            if (adRequest != null) {
                m4Var.b.remove(adRequest);
                if (!m4Var.f6799a.isEmpty() && (poll = m4Var.f6799a.poll()) != null) {
                    m4Var.b.add(poll);
                    o8.h.execute(new l4(m4Var, poll));
                }
            }
        }
    }

    public final void a(@NonNull AdRequest adRequest, @NonNull g5<AdResponse> g5Var) {
        String b;
        h4 h4Var;
        d5 d5Var = g5Var.c;
        if (d5Var == null) {
            return;
        }
        try {
            int i = d5Var.e;
            if (i == 0) {
                b = adRequest.b();
                DiagnosisStep diagnosisStep = d5Var.f6680a;
                h4Var = new h4();
                h4Var.f6729a = diagnosisStep;
            } else {
                if (i == 1) {
                    b.a(adRequest.b(), h4.a(d5Var.f6680a, d5Var.c()));
                    return;
                }
                if (i != 2) {
                    return;
                }
                b = adRequest.b();
                DiagnosisStep diagnosisStep2 = d5Var.f6680a;
                int a2 = d5Var.a();
                String b2 = d5Var.b();
                h4 h4Var2 = new h4();
                h4Var2.f6729a = diagnosisStep2;
                h4Var2.c = a2;
                h4Var2.d = b2;
                h4Var = h4Var2;
            }
            b.a(b, h4Var);
        } catch (Exception unused) {
        }
    }

    public void a(@NonNull AdRequest adRequest, @NonNull g5<AdResponse> g5Var, boolean z) {
        try {
            if (z) {
                m.a(c, ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 85, SignedBytes.MAX_POWER_OF_TWO, 65, 86, Ascii.DC2, Ascii.NAK, 69, 83, 84, Ascii.ETB, 78, 16, SignedBytes.MAX_POWER_OF_TWO, 120, 80, 19, 92, 65}, "e0143a") + adRequest.b() + ijiami_1011.s.s.s.d(new byte[]{16, 19, 17, 67, 87, 87, 4, Ascii.SYN, 65, Ascii.FS, Ascii.ETB, 19, 74, 86, 66, 66, 93, 89, 4, 69}, "93b644") + (System.currentTimeMillis() - adRequest.g) + ijiami_1011.s.s.s.d(new byte[]{66, 91, 66}, "b61b3c"));
                String b = adRequest.b();
                adRequest.a();
                b.a(b, null, ijiami_1011.s.s.s.d(new byte[]{55, 125, 96, 51, 117, 53, 53}, "e81f0f"), ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 7, 72, 69, 84, 66, Ascii.NAK, 58, 65, 69, 84, 5, 87, 17, 74}, "2b9011"), adRequest.g, ijiami_1011.s.s.s.d(new byte[]{84}, "d25600"), ijiami_1011.s.s.s.d(new byte[]{-44, ByteSourceJsonBootstrapper.UTF8_BOM_3, -88, -36, -68, -89}, "278968"));
                return;
            }
            m.b(c, ijiami_1011.s.s.s.d(new byte[]{17, 3, 68, Ascii.ETB, 80, 67, Ascii.NAK, 69, 83, 84, Ascii.ETB, 78, Ascii.SYN, Ascii.SYN, 124, 6, Ascii.NAK, 13, 65}, "cf5b50") + adRequest.b() + ijiami_1011.s.s.s.d(new byte[]{Ascii.US, 68, 80, 85, 81, 9, 77, 69}, "6d648e") + g5Var.a());
            a(adRequest, g5Var);
            String b2 = adRequest.b();
            adRequest.a();
            String d = ijiami_1011.s.s.s.d(new byte[]{96, 32, 53, 100, 35, 103, 53}, "2ed1f4");
            d5 d5Var = g5Var.c;
            b.a(b2, null, d, d5Var != null ? d5Var.f6680a.name() : null, adRequest.g, g5.a(g5Var.c), g5.b(g5Var.c));
        } catch (Exception unused) {
        }
    }
}
