package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a2;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardMaskBView;
import com.miui.zeus.mimo.sdk.view.guide.GuideBuildException;
import com.miui.zeus.mimo.sdk.view.guide.GuideBuilder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b2 implements a2 {

    /* renamed from: a, reason: collision with root package name */
    public h8 f6631a;
    public a2.a b;

    public class a implements GuideBuilder.a {
        public a() {
        }

        @Override // com.miui.zeus.mimo.sdk.view.guide.GuideBuilder.a
        public void a() {
            a2.a aVar = b2.this.b;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.miui.zeus.mimo.sdk.view.guide.GuideBuilder.a
        public void b() {
            a2.a aVar = b2.this.b;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    public class b implements i8 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6633a;
        public final /* synthetic */ String[] b;
        public final /* synthetic */ Activity c;

        public b(b2 b2Var, View view, String[] strArr, Activity activity) {
            this.f6633a = view;
            this.b = strArr;
            this.c = activity;
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public View a(ViewGroup viewGroup) {
            RewardMaskBView rewardMaskBView = (RewardMaskBView) LayoutInflater.from(this.f6633a.getContext()).inflate(a0.P2, viewGroup, false);
            String[] strArr = this.b;
            rewardMaskBView.a(strArr[0], strArr[1]);
            rewardMaskBView.setMaxWith(((this.f6633a.getMeasuredWidth() * 3) / 5) - a());
            return rewardMaskBView;
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public int b() {
            return 2;
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public int c() {
            return w8.a(p8.f6839a, 2.0f);
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public int d() {
            return 32;
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public int a() {
            int d = w8.d(p8.f6839a);
            if (this.c.getResources().getConfiguration().orientation == 2) {
                d = w8.c(p8.f6839a);
            }
            if (this.f6633a.getWidth() > d / 2) {
                return w8.a(p8.f6839a, 30.0f);
            }
            return 0;
        }
    }

    @Override // com.miui.zeus.mimo.sdk.a2
    public void a(Activity activity, String[] strArr, View view, a2.a aVar) {
        if (activity == null || strArr == null || view == null) {
            return;
        }
        this.b = null;
        h8 h8Var = this.f6631a;
        if (h8Var != null) {
            h8Var.a();
            this.f6631a = null;
        }
        GuideBuilder guideBuilder = new GuideBuilder();
        if (guideBuilder.d) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{116, 13, SignedBytes.MAX_POWER_OF_TWO, 80, 2, 0, Ascii.CAN, 69, 81, 66, 82, 7, 65, 4, 86, Ascii.ESC, 67, Ascii.SYN, 4, 7, 71, 89, 91, 2, Ascii.NAK, 0, Ascii.DC2, 91, 6, 19, 65, 10, 92, 85, Ascii.EM}, "5a25cd"));
        }
        guideBuilder.f6971a.f6770a = view;
        GuideBuilder a2 = guideBuilder.a(0);
        if (a2.d) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{39, 13, 69, 81, 84, 6, Ascii.CAN, 69, 81, 66, 82, 7, Ascii.DC2, 4, 83, 26, Ascii.NAK, 16, 4, 7, 71, 89, 91, 2, 70, 0, Ascii.ETB, 90, 80, Ascii.NAK, 65, 10, 92, 85, Ascii.EM}, "fa745b"));
        }
        j8 j8Var = a2.f6971a;
        j8Var.p = 0;
        j8Var.g = false;
        a2.b(0);
        a aVar2 = new a();
        boolean z = guideBuilder.d;
        if (z) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{35, 88, 65, 6, 7, 82, Ascii.CAN, 69, 81, 66, 82, 7, Ascii.SYN, 81, 87, 79, 70, 68, 4, 7, 71, 89, 91, 2, 66, 85, 19, 13, 3, 65, 65, 10, 92, 85, Ascii.EM}, "b43cf6"));
        }
        guideBuilder.c = aVar2;
        b bVar = new b(this, view, strArr, activity);
        if (z) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{37, 14, 66, 85, 80, 93, Ascii.CAN, 69, 81, 66, 82, 7, 16, 7, 84, Ascii.FS, 17, 75, 4, 7, 71, 89, 91, 2, 68, 3, 16, 94, 84, 78, 65, 10, 92, 85, Ascii.EM}, "db0019"));
        }
        guideBuilder.b.add(bVar);
        h8 a3 = guideBuilder.a();
        this.f6631a = a3;
        a3.a(activity);
    }

    @Override // com.miui.zeus.mimo.sdk.a2
    public void dismiss() {
        h8 h8Var = this.f6631a;
        if (h8Var != null) {
            h8Var.a();
            this.f6631a = null;
        }
        a2.a aVar = this.b;
        if (aVar != null) {
            aVar.a();
            this.b = null;
        }
    }
}
