package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d5 {

    /* renamed from: a, reason: collision with root package name */
    public DiagnosisStep f6680a;
    public Throwable b;
    public String c;
    public a d;

    @NonNull
    public int e = 0;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f6681a;
        public String b;
        public String c;

        public a(int i, String str, String str2) {
            this.f6681a = i;
            this.b = str;
            this.c = str2;
        }
    }

    public d5(@NonNull DiagnosisStep diagnosisStep, String str) {
        this.f6680a = diagnosisStep;
        this.c = str;
    }

    public final String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        return sb.toString();
    }

    public String b() {
        a aVar = this.d;
        return aVar != null ? aVar.b : "";
    }

    public String c() {
        Throwable th = this.b;
        return th != null ? th.getMessage() : "";
    }

    public String d() {
        a aVar;
        int i = this.e;
        if (i == 0) {
            return a(this.c, "");
        }
        if (i == 1) {
            String str = this.c;
            Throwable th = this.b;
            return a(str, th != null ? th.getMessage() : "");
        }
        StringBuilder sb = new StringBuilder();
        if (this.e == 2 && (aVar = this.d) != null) {
            if (TextUtils.equals(aVar.c, ijiami_1011.s.s.s.d(new byte[]{80, 77, 68, Ascii.NAK, 104, 80, 19, Ascii.ETB, 93, 66}, "890e75"))) {
                sb.append(ijiami_1011.s.s.s.d(new byte[]{6, 72, 66, 81, 68, 11, 0, 9, 122, 68, 67, Ascii.SYN, 38, 66, 68, 91, 68, 38, 14, 1, 87, 16, 10, 70}, "c0646e"));
            } else {
                sb.append(TextUtils.equals(this.d.c, ijiami_1011.s.s.s.d(new byte[]{71, 4, 68, Ascii.SYN, 12, 92, Ascii.DC2, 0, 109, 85, 69, Ascii.DC4, 90, 19}, "5a7fc2")) ? ijiami_1011.s.s.s.d(new byte[]{92, 74, 16, 6, SignedBytes.MAX_POWER_OF_TWO, 12, 0, 9, 96, 85, 68, Ascii.SYN, 86, 92, Ascii.ETB, 6, 119, 16, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 115, 88, 2, 92, Ascii.DC2, 89, 67}, "92dc2b") : ijiami_1011.s.s.s.d(new byte[]{81, Ascii.GS, 68, 4, 68, 92, 0, 9, 119, 66, 69, 9, 70, 38, 95, 5, 83, Ascii.DC2, 92, 69}, "4e0a62"));
            }
            sb.append(this.d.f6681a);
            String str2 = this.d.b;
            if (!TextUtils.isEmpty(str2)) {
                sb.append(ijiami_1011.s.s.s.d(new byte[]{79, Ascii.ETB}, "c719c7"));
                if (TextUtils.equals(this.d.c, ijiami_1011.s.s.s.d(new byte[]{80, Ascii.SYN, 16, SignedBytes.MAX_POWER_OF_TWO, Base64.padSymbol, 86, 19, Ascii.ETB, 93, 66}, "8bd0b3"))) {
                    sb.append(ijiami_1011.s.s.s.d(new byte[]{93, Ascii.RS, Ascii.SYN, 0, 70, 8, 0, 9, 122, 68, 67, Ascii.SYN, 125, Ascii.DC4, 16, 10, 70, 43, 4, Ascii.SYN, 65, 81, 80, 3, Ascii.CAN, 91, 66}, "8fbe4f"));
                } else {
                    sb.append(TextUtils.equals(this.d.c, ijiami_1011.s.s.s.d(new byte[]{71, 6, 69, 71, 14, 86, Ascii.DC2, 0, 109, 85, 69, Ascii.DC4, 90, 17}, "5c67a8")) ? ijiami_1011.s.s.s.d(new byte[]{1, 77, 17, 3, 74, 12, 0, 9, 96, 85, 68, Ascii.SYN, 11, 91, Ascii.SYN, 3, 125, 16, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 125, 82, Ascii.NAK, Ascii.ETB, 84, 2, 3, Ascii.CAN, 95, 65}, "d5ef8b") : ijiami_1011.s.s.s.d(new byte[]{1, 75, Ascii.DC2, 3, 66, 11, 0, 9, 119, 66, 69, 9, Ascii.SYN, 126, 3, Ascii.NAK, 67, 4, 6, 0, Ascii.DC2, 13, Ascii.ETB}, "d3ff0e"));
                }
                sb.append(str2);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        String sb3 = sb.toString();
        if (!TextUtils.isEmpty(sb3)) {
            sb2.append(ijiami_1011.s.s.s.d(new byte[]{72}, "37df92"));
            sb2.append(sb3);
            sb2.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.RS}, "c74ba4"));
        }
        return a(this.c, sb2.toString());
    }

    public d5(@NonNull DiagnosisStep diagnosisStep, String str, a aVar) {
        this.f6680a = diagnosisStep;
        this.c = str;
        this.d = aVar;
    }

    public int a() {
        a aVar = this.d;
        if (aVar != null) {
            return aVar.f6681a;
        }
        return 0;
    }

    public d5(@NonNull DiagnosisStep diagnosisStep, String str, Throwable th) {
        this.f6680a = diagnosisStep;
        this.c = str;
        this.b = th;
    }
}
