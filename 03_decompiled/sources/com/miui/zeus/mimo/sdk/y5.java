package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Field;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class y5 extends x8 {
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;
    public final /* synthetic */ String h;
    public final /* synthetic */ n3 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ c6 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(c6 c6Var, String str, String str2, String str3, String str4, String str5, String str6, long j, String str7, n3 n3Var, String str8, String str9) {
        super(str, str2);
        this.l = c6Var;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = j;
        this.h = str7;
        this.i = n3Var;
        this.j = str8;
        this.k = str9;
    }

    @Override // com.miui.zeus.mimo.sdk.x8
    public void a() {
        String str;
        String d;
        String str2;
        if (b.g(this.c)) {
            str = ijiami_1011.s.s.s.d(new byte[]{122, 94, 87, 49, 75, 87, 2, 14, 102, 66, 86, 5, 94, 85, SignedBytes.MAX_POWER_OF_TWO, 69, 93, 95, 0, 2, 92, 95, 68, 15, 70, 100, SignedBytes.MAX_POWER_OF_TWO, 4, 90, 93, 65, 95, Ascii.DC2}, "502e96") + this.d;
            d = ijiami_1011.s.s.s.d(new byte[]{126, 88, 93, 53, 70, 4, 2, 14, 87, 66}, "168a4e");
        } else {
            str = ijiami_1011.s.s.s.d(new byte[]{121, 88, 3, 102, Ascii.DC4, 89, 2, 14, 102, 66, 86, 5, 93, 83, Ascii.DC4, Ascii.DC2, 2, 81, 0, 2, 92, 95, 68, 15, 69, 98, Ascii.DC4, 83, 5, 83, 65, 95, Ascii.DC2}, "66f2f8") + this.d + ijiami_1011.s.s.s.d(new byte[]{74, Ascii.SYN}, "f6646d") + this.c;
            d = ijiami_1011.s.s.s.d(new byte[]{45, 13, 86, 98, 70, 82, 2, 14, 87, 66}, "bc3643");
        }
        m.a(d, str);
        HashMap hashMap = new HashMap();
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{68, SignedBytes.MAX_POWER_OF_TWO, 44, 1}, "10ee68"), this.e);
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{68, Ascii.SYN, 84}, "1d8378"), this.f);
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{88, 3, 16}, "4bd629"), Long.valueOf(System.currentTimeMillis() - this.g));
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{74}, "812b32"), this.c);
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{87, 80, 40, 87}, "64a362"), this.h);
        String d2 = ijiami_1011.s.s.s.d(new byte[]{73, 10}, "9dae73");
        n3 n3Var = this.i;
        hashMap.put(d2, n3Var != null ? n3Var.b : p8.f6839a.getPackageName());
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{16, 65, 85, 87, 80, 120, 5}, "d34451"), p8.e);
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{87}, "9a4e86"), Integer.valueOf(y8.b(p8.f6839a)));
        String d3 = ijiami_1011.s.s.s.d(new byte[]{70, 6, 71}, "0c55a5");
        try {
            Field declaredField = p8.f6839a.getClassLoader().loadClass(ijiami_1011.s.s.s.d(new byte[]{0, 13, 14, Ascii.SYN, 12, 80, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 16, 76, 14, 81, 12, 86, 79, Ascii.SYN, 86, 91, Ascii.EM, 36, Ascii.SYN, 11, 15, 92, 34, 86, 15, 3, 91, 87}, "cbc8a9")).getDeclaredField(ijiami_1011.s.s.s.d(new byte[]{98, 39, 51, 96, 40, 41, 47, 58, 124, 113, 122, 35}, "4ba3af"));
            declaredField.setAccessible(true);
            str2 = String.valueOf(declaredField.get(null));
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "";
        }
        hashMap.put(d3, str2);
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{85, 94, Ascii.ESC}, "77a1c8"), ijiami_1011.s.s.s.d(new byte[]{92, 11, 15, 14}, "1bba57"));
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{93, 65, 80}, "027fcb"), this.j);
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{9, 87, 92, 65, 70, 0, 2, 14, 97, 95, 66, Ascii.DC4, 5, 92}, "f9954a"), ijiami_1011.s.s.s.d(new byte[]{8, 91, 89, 10, 107, 86, 10}, "e24e82"));
        String str3 = this.k;
        if (!TextUtils.isEmpty(str3)) {
            try {
                Integer.parseInt(str3);
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{82, 94, 93, 6}, "119ce9"), Integer.valueOf(Integer.parseInt(this.k)));
            } catch (Exception unused) {
            }
        }
        this.l.f6657a.track(this.d, hashMap);
    }
}
