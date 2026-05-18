package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a2;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardMaskCView;
import com.miui.zeus.mimo.sdk.view.guide.GuideBuildException;
import com.miui.zeus.mimo.sdk.view.guide.GuideBuilder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c2 implements a2 {

    /* renamed from: a, reason: collision with root package name */
    public h8 f6652a;
    public a2.a b;

    public class a implements GuideBuilder.a {
        public a() {
        }

        @Override // com.miui.zeus.mimo.sdk.view.guide.GuideBuilder.a
        public void a() {
            a2.a aVar = c2.this.b;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.miui.zeus.mimo.sdk.view.guide.GuideBuilder.a
        public void b() {
            a2.a aVar = c2.this.b;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    public class b implements i8 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6654a;
        public final /* synthetic */ String[] b;

        public b(c2 c2Var, View view, String[] strArr) {
            this.f6654a = view;
            this.b = strArr;
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public int a() {
            return 0;
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public int b() {
            return 2;
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public int c() {
            return 0;
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public int d() {
            return 32;
        }

        @Override // com.miui.zeus.mimo.sdk.i8
        public View a(ViewGroup viewGroup) {
            RewardMaskCView rewardMaskCView = (RewardMaskCView) LayoutInflater.from(this.f6654a.getContext()).inflate(a0.p2, viewGroup, false);
            String[] strArr = this.b;
            rewardMaskCView.a(strArr[0], strArr[1]);
            rewardMaskCView.setMaxWith(this.f6654a.getMeasuredWidth());
            return rewardMaskCView;
        }
    }

    @Override // com.miui.zeus.mimo.sdk.a2
    public void a(Activity activity, String[] strArr, View view, a2.a aVar) {
        if (activity == null || strArr == null || view == null) {
            return;
        }
        this.b = null;
        h8 h8Var = this.f6652a;
        if (h8Var != null) {
            h8Var.a();
            this.f6652a = null;
        }
        int i = w8.f6983a;
        int round = Math.round(activity.getResources().getDisplayMetrics().density * 13.1f);
        int round2 = Math.round(activity.getResources().getDisplayMetrics().density * 13.1f);
        int round3 = Math.round(activity.getResources().getDisplayMetrics().density * 13.1f);
        int round4 = Math.round(activity.getResources().getDisplayMetrics().density * 13.1f);
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            if (gradientDrawable.getCornerRadii() != null && gradientDrawable.getCornerRadii().length > 7) {
                round = (int) gradientDrawable.getCornerRadii()[0];
                round2 = (int) gradientDrawable.getCornerRadii()[2];
                round3 = (int) gradientDrawable.getCornerRadii()[4];
                round4 = (int) gradientDrawable.getCornerRadii()[6];
            }
        }
        GuideBuilder guideBuilder = new GuideBuilder();
        if (guideBuilder.d) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{37, 14, 17, 3, 85, 83, Ascii.CAN, 69, 81, 66, 82, 7, 16, 7, 7, 72, Ascii.DC4, 69, 4, 7, 71, 89, 91, 2, 68, 3, 67, 8, 81, SignedBytes.MAX_POWER_OF_TWO, 65, 10, 92, 85, Ascii.EM}, "dbcf47"));
        }
        guideBuilder.f6971a.f6770a = view;
        GuideBuilder a2 = guideBuilder.a(150);
        boolean z = a2.d;
        if (z) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{120, 85, 74, 3, 0, 93, Ascii.CAN, 69, 81, 66, 82, 7, 77, 92, 92, 72, 65, 75, 4, 7, 71, 89, 91, 2, Ascii.EM, 88, Ascii.CAN, 8, 4, 78, 65, 10, 92, 85, Ascii.EM}, "998fa9"));
        }
        j8 j8Var = a2.f6971a;
        j8Var.p = 0;
        j8Var.g = true;
        if (z) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{118, 9, 66, 93, 7, 83, Ascii.CAN, 69, 81, 66, 82, 7, 67, 0, 84, Ascii.SYN, 70, 69, 4, 7, 71, 89, 91, 2, Ascii.ETB, 4, 16, 86, 3, SignedBytes.MAX_POWER_OF_TWO, 65, 10, 92, 85, Ascii.EM}, "7e08f7"));
        }
        j8Var.k = true;
        if (z) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{39, 14, 67, 86, 2, 85, Ascii.CAN, 69, 81, 66, 82, 7, Ascii.DC2, 7, 85, Ascii.GS, 67, 67, 4, 7, 71, 89, 91, 2, 70, 3, 17, 93, 6, 70, 65, 10, 92, 85, Ascii.EM}, "fb13c1"));
        }
        if (round < 0) {
            j8Var.l = 0;
        } else {
            j8Var.l = round;
        }
        if (round2 < 0) {
            j8Var.m = 0;
        } else {
            j8Var.m = round2;
        }
        if (round4 < 0) {
            j8Var.n = 0;
        } else {
            j8Var.n = round4;
        }
        if (round3 < 0) {
            j8Var.o = 0;
        } else {
            j8Var.o = round3;
        }
        a2.b(0);
        a aVar2 = new a();
        boolean z2 = guideBuilder.d;
        if (z2) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{115, 9, Ascii.ETB, 86, 85, 83, Ascii.CAN, 69, 81, 66, 82, 7, 70, 0, 1, Ascii.US, Ascii.DC4, 69, 4, 7, 71, 89, 91, 2, Ascii.DC2, 4, 69, 93, 81, SignedBytes.MAX_POWER_OF_TWO, 65, 10, 92, 85, Ascii.EM}, "2ee347"));
        }
        guideBuilder.c = aVar2;
        b bVar = new b(this, view, strArr);
        if (z2) {
            throw new GuideBuildException(ijiami_1011.s.s.s.d(new byte[]{117, 9, Ascii.ETB, 84, 88, 1, Ascii.CAN, 69, 81, 66, 82, 7, SignedBytes.MAX_POWER_OF_TWO, 0, 1, Ascii.GS, Ascii.EM, Ascii.ETB, 4, 7, 71, 89, 91, 2, Ascii.DC4, 4, 69, 95, 92, Ascii.DC2, 65, 10, 92, 85, Ascii.EM}, "4ee19e"));
        }
        guideBuilder.b.add(bVar);
        h8 a3 = guideBuilder.a();
        this.f6652a = a3;
        a3.a(activity);
    }

    @Override // com.miui.zeus.mimo.sdk.a2
    public void dismiss() {
        h8 h8Var = this.f6652a;
        if (h8Var != null) {
            h8Var.a();
            this.f6652a = null;
        }
        a2.a aVar = this.b;
        if (aVar != null) {
            aVar.a();
            this.b = null;
        }
    }
}
