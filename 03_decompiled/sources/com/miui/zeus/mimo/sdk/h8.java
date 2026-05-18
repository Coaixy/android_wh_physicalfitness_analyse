package com.miui.zeus.mimo.sdk;

import android.view.ViewGroup;
import com.miui.zeus.mimo.sdk.view.guide.GuideBuilder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h8 {
    public static final /* synthetic */ boolean e = true;

    /* renamed from: a, reason: collision with root package name */
    public j8 f6733a;
    public k8 b;
    public i8[] c;
    public GuideBuilder.a d;

    public void a() {
        ViewGroup viewGroup;
        k8 k8Var = this.b;
        if (k8Var == null || (viewGroup = (ViewGroup) k8Var.getParent()) == null) {
            return;
        }
        this.f6733a.getClass();
        viewGroup.removeView(this.b);
        GuideBuilder.a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
        b();
    }

    public final void b() {
        this.f6733a = null;
        this.c = null;
        this.d = null;
        this.b.removeAllViews();
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00a6 A[LOOP:0: B:9:0x00a4->B:10:0x00a6, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.app.Activity r9) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.h8.a(android.app.Activity):void");
    }
}
