package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b6 extends x8 {
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ c6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(c6 c6Var, String str, String str2, String str3, String str4) {
        super(str, str2);
        this.e = c6Var;
        this.c = str3;
        this.d = str4;
    }

    @Override // com.miui.zeus.mimo.sdk.x8
    public void a() {
        HashMap hashMap = new HashMap();
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{13, 11, Ascii.DC2, 65, 7, 84, 13, 0, 86, 113, 71, Ascii.SYN, 40, 12, Ascii.DC2, 65}, "dea5f8"), this.c);
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{67, 3, 71}, "5f5fe1"), this.d);
        this.e.f6657a.track(ijiami_1011.s.s.s.d(new byte[]{32, 51, 50, 110, 122, 125, 50, 49, 115, 124, 123, 35, 37, 60, 46, 120, 96, 103}, "acb133"), hashMap);
    }
}
