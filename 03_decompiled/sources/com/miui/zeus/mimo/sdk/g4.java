package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.utils.MimoSdkInitHolder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g4 {

    /* renamed from: a, reason: collision with root package name */
    public f4 f6720a;
    public final Map<String, List<h4>> b = new LinkedHashMap();
    public final Map<String, List<h4>> c = new LinkedHashMap();
    public boolean d;
    public boolean e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final g4 f6721a = new g4();
    }

    public final List<String> a(Map<String, List<h4>> map) {
        List<h4> value;
        if (map == null || map.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<h4>> entry : map.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key) && (value = entry.getValue()) != null && !value.isEmpty()) {
                    arrayList.add(key);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 1361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.g4.b():void");
    }

    public final String a(List<h4> list) {
        DiagnosisStep diagnosisStep;
        String errorReason;
        if (list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (h4 h4Var : list) {
            if (h4Var != null && (diagnosisStep = h4Var.f6729a) != null) {
                i++;
                if (i > 1) {
                    sb.append("\n");
                }
                sb.append(ijiami_1011.s.s.s.d(new byte[]{-36, -24, -4, -48, -86, -103}, "9fc519") + i + ijiami_1011.s.s.s.d(new byte[]{95, 51}, "e921d4"));
                int reasonLevel = diagnosisStep.getReasonLevel();
                if (reasonLevel == 1) {
                    sb.append(diagnosisStep.getThrowableReason(h4Var.b));
                } else {
                    if (reasonLevel == 2) {
                        errorReason = diagnosisStep.getErrorReason(h4Var.c, h4Var.d);
                    } else if (reasonLevel == 3) {
                        errorReason = diagnosisStep.getErrorReason();
                    }
                    sb.append(errorReason);
                }
                sb.append("\n");
                sb.append(ijiami_1011.s.s.s.d(new byte[]{-36, -34, -125, -115, -56, -105}, "9e9ef9") + i + ijiami_1011.s.s.s.d(new byte[]{94, 51}, "d9c31d"));
                sb.append(reasonLevel == 2 ? diagnosisStep.getSuggest(h4Var.c) : diagnosisStep.getSuggest());
            }
        }
        return sb.toString();
    }

    public final <T extends h4> int a(List<T> list, T t) {
        for (int i = 0; i < list.size(); i++) {
            T t2 = list.get(i);
            if (t2 != null && t2.f6729a == t.f6729a) {
                return i;
            }
        }
        return -1;
    }

    public boolean a() {
        return p8.f6839a != null && MimoSdkInitHolder.isDebugOn();
    }

    public final void a(boolean z) {
        b.a(null, null, null, ijiami_1011.s.s.s.d(new byte[]{118, 126, 114, 112, 120, 124, 50, 44, 97}, "273763"), z ? ijiami_1011.s.s.s.d(new byte[]{1, 10, 87, 87, 10, 11, Ascii.DC2, 12, 65, 111, 68, 19, 6, 0, 83, 67, Ascii.ETB}, "ec60dd") : ijiami_1011.s.s.s.d(new byte[]{83, 88, 82, 86, 10, 89, Ascii.DC2, 12, 65, 111, 82, Ascii.DC4, 69, 94, 65}, "7131d6"), null, System.currentTimeMillis(), null, null);
    }
}
