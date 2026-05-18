package com.miui.zeus.mimo.sdk;

import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a6 extends x8 {
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ c6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(c6 c6Var, String str, String str2, String str3, String str4) {
        super(str, str2);
        this.e = c6Var;
        this.c = str3;
        this.d = str4;
    }

    @Override // com.miui.zeus.mimo.sdk.x8
    public void a() {
        HashMap hashMap = new HashMap();
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{69, 93, 66}, "3807c5"), this.c);
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{93, 17, 2}, "0be0b5"), this.d.length() > 1500 ? this.d.substring(0, 1500) : this.d);
        this.e.f6657a.track(ijiami_1011.s.s.s.d(new byte[]{32, 49, 39, 103, 125, 111, 40, 43, 116, Byte.MAX_VALUE}, "ccf450"), hashMap);
    }
}
