package com.miui.zeus.mimo.sdk.ad.reward.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.view.MimoScoreView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP.a;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;
import com.miui.zeus.mimo.sdk.view.component.IconICP;
import com.miui.zeus.mimo.sdk.view.component.SummaryICP;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardPHRightView extends FrameLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public DownloadButtonICP f6582a;
    public z7 b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RewardPHRightView rewardPHRightView = RewardPHRightView.this;
            z7 z7Var = rewardPHRightView.b;
            if (z7Var != null) {
                z7Var.onClick(view, rewardPHRightView.getClickAreaType());
            }
        }
    }

    public RewardPHRightView(Context context) {
        this(context, null);
    }

    public void a(MimoAdInfo mimoAdInfo, r3 r3Var, z7 z7Var) {
        LayoutInflater from;
        int i;
        Context context;
        float f;
        Context context2;
        float f2;
        if (mimoAdInfo == null) {
            return;
        }
        this.b = z7Var;
        removeAllViews();
        Context context3 = getContext();
        if (!mimoAdInfo.o() || mimoAdInfo.p0.trim().startsWith(s.d(new byte[]{13, 94, 84, 84, 89, Ascii.SYN, 8, 19, 87, 102, 94, 2, 1, 95, Byte.MAX_VALUE, 94, 69, 11, Ascii.ESC, 10, 92, 68, 86, 10, 59, 96, 6}, "d0717b")) || mimoAdInfo.p0.trim().startsWith(s.d(new byte[]{93, 88, 80, 87, 88, 66, 8, 19, 87, 121, 90, 1, 124, 89, 65, 109, 102, 7}, "463266"))) {
            from = LayoutInflater.from(context3);
            i = a0.S2;
        } else {
            from = LayoutInflater.from(context3);
            i = a0.A3;
        }
        View inflate = from.inflate(i, (ViewGroup) this, true);
        IconICP iconICP = (IconICP) inflate.findViewById(a0.W2);
        BrandICP brandICP = (BrandICP) inflate.findViewById(a0.Y2);
        SummaryICP summaryICP = (SummaryICP) inflate.findViewById(a0.x3);
        this.f6582a = (DownloadButtonICP) inflate.findViewById(a0.R);
        AdMarkICP adMarkICP = (AdMarkICP) inflate.findViewById(a0.d0);
        MimoScoreView mimoScoreView = (MimoScoreView) inflate.findViewById(a0.t3);
        adMarkICP.f6948a.setText(mimoAdInfo.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, z7Var));
        iconICP.setVisibility(mimoAdInfo.o() ? 0 : 8);
        iconICP.setClickAreaType(ClickAreaType.TYPE_BOTTOM_ICON);
        iconICP.a(b.h(mimoAdInfo.b(r3Var)) ? mimoAdInfo.b(r3Var) : mimoAdInfo.A, z7Var);
        mimoScoreView.setVisibility(mimoAdInfo.o() ? 0 : 8);
        int a2 = w8.a(getContext(), 4.36f);
        mimoScoreView.c = false;
        mimoScoreView.d = a2;
        mimoScoreView.setGravity(17);
        mimoScoreView.a(mimoAdInfo.o, mimoAdInfo.b(), z7Var);
        brandICP.setVisibility(TextUtils.isEmpty(mimoAdInfo.n()) ? 8 : 0);
        brandICP.a(mimoAdInfo.n(), z7Var);
        summaryICP.a(mimoAdInfo.l(), z7Var);
        this.f6582a.setClickAreaType(ClickAreaType.TYPE_BOTTOM_BUTTON);
        this.f6582a.a(mimoAdInfo, false, true, z7Var);
        if (mimoAdInfo.p0.trim().startsWith(s.d(new byte[]{91, 86, 90, 92, 88, 65, 8, 19, 87, 102, 94, 2, 87, 87, 111, 92, 68, 65, 8, 6, 83, 92, 104, 54, 3}, "289965")) || mimoAdInfo.o()) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) brandICP.getLayoutParams();
            if (mimoAdInfo.o()) {
                context = getContext();
                f = 10.9f;
            } else {
                context = getContext();
                f = 28.7f;
            }
            layoutParams.topMargin = w8.a(context, f);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) adMarkICP.getLayoutParams();
            if (mimoAdInfo.o()) {
                context2 = getContext();
                f2 = 9.45f;
            } else {
                context2 = getContext();
                f2 = 12.4f;
            }
            layoutParams2.topMargin = w8.a(context2, f2);
        }
        setOnClickListener(new a());
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_BOTTOM_CARD;
    }

    public View getDownloadButton() {
        return this.f6582a;
    }

    public RewardPHRightView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RewardPHRightView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
