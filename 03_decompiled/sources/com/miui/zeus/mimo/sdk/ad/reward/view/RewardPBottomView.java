package com.miui.zeus.mimo.sdk.ad.reward.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.primitives.SignedBytes;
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
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardPBottomView extends FrameLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public z7 f6578a;
    public IconICP b;
    public BrandICP c;
    public SummaryICP d;
    public AdMarkICP e;
    public DownloadButtonICP f;
    public View g;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RewardPBottomView rewardPBottomView = RewardPBottomView.this;
            z7 z7Var = rewardPBottomView.f6578a;
            if (z7Var != null) {
                z7Var.onClick(view, rewardPBottomView.getClickAreaType());
            }
        }
    }

    public RewardPBottomView(@NonNull Context context) {
        this(context, null);
    }

    public View a(Context context, MimoAdInfo mimoAdInfo) {
        if (mimoAdInfo.p0.trim().startsWith(s.d(new byte[]{94, 93, 90, 86, 89, 65, 8, 19, 87, 121, 90, 1, 97, 86, 75, 108, 103, 4}, "739375"))) {
            return LayoutInflater.from(context).inflate(a0.g2, (ViewGroup) this, true);
        }
        if (!mimoAdInfo.o()) {
            return LayoutInflater.from(context).inflate(a0.f3, (ViewGroup) this, true);
        }
        boolean startsWith = mimoAdInfo.p0.trim().startsWith(s.d(new byte[]{11, 90, 84, 4, 88, SignedBytes.MAX_POWER_OF_TWO, 8, 19, 87, 102, 94, 2, 7, 91, 97, 4, 68, SignedBytes.MAX_POWER_OF_TWO, 8, 6, 83, 92, 104, 54, 83}, "b47a64"));
        LayoutInflater from = LayoutInflater.from(context);
        return startsWith ? from.inflate(a0.O0, (ViewGroup) this, true) : from.inflate(a0.W4, (ViewGroup) this, true);
    }

    public View getCardView() {
        return this.g;
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_BOTTOM_CARD;
    }

    public View getDownloadButton() {
        return this.f;
    }

    public RewardPBottomView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RewardPBottomView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void a(MimoAdInfo mimoAdInfo, r3 r3Var, z7 z7Var) {
        if (mimoAdInfo == null) {
            return;
        }
        this.f6578a = z7Var;
        removeAllViews();
        View a2 = a(getContext(), mimoAdInfo);
        this.g = a2.findViewById(a0.q3);
        this.b = (IconICP) a2.findViewById(a0.E3);
        this.c = (BrandICP) a2.findViewById(a0.o0);
        this.e = (AdMarkICP) a2.findViewById(a0.d0);
        MimoScoreView mimoScoreView = (MimoScoreView) a2.findViewById(a0.c2);
        this.d = (SummaryICP) a2.findViewById(a0.F2);
        DownloadButtonICP downloadButtonICP = (DownloadButtonICP) a2.findViewById(a0.Z3);
        this.f = downloadButtonICP;
        if (downloadButtonICP != null) {
            downloadButtonICP.a(mimoAdInfo, false, true, z7Var);
            this.f.setClickAreaType(ClickAreaType.TYPE_BOTTOM_BUTTON);
        }
        IconICP iconICP = this.b;
        if (iconICP != null) {
            iconICP.setClickAreaType(ClickAreaType.TYPE_BOTTOM_ICON);
            this.b.a(b.h(mimoAdInfo.b(r3Var)) ? mimoAdInfo.b(r3Var) : mimoAdInfo.A, z7Var);
            if (!mimoAdInfo.o()) {
                this.b.setVisibility(8);
            }
        }
        this.c.a(mimoAdInfo.n(), z7Var);
        AdMarkICP adMarkICP = this.e;
        if (adMarkICP != null) {
            adMarkICP.f6948a.setText(mimoAdInfo.a());
            adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, z7Var));
        }
        SummaryICP summaryICP = this.d;
        if (summaryICP != null) {
            summaryICP.a(mimoAdInfo.l(), z7Var);
        }
        if (mimoScoreView != null) {
            if (!mimoAdInfo.o()) {
                mimoScoreView.setVisibility(8);
            }
            mimoScoreView.a(mimoAdInfo.o, mimoAdInfo.b(), z7Var);
        }
        setOnClickListener(new a());
        LinearLayout linearLayout = (LinearLayout) a2.findViewById(a0.C1);
        if (mimoAdInfo.r() || linearLayout != null) {
            b.a(linearLayout, this.e, this.c);
        }
        if (mimoAdInfo.r()) {
            this.g.setBackgroundResource(a0.d5);
        }
    }
}
