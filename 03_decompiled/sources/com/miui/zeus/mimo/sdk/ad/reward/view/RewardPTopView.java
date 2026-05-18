package com.miui.zeus.mimo.sdk.ad.reward.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;
import com.miui.zeus.mimo.sdk.view.component.IconICP;
import com.miui.zeus.mimo.sdk.view.component.SummaryICP;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardPTopView extends FrameLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public IconICP f6587a;
    public BrandICP b;
    public SummaryICP c;
    public DownloadButtonICP d;
    public z7 e;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RewardPTopView rewardPTopView = RewardPTopView.this;
            z7 z7Var = rewardPTopView.e;
            if (z7Var != null) {
                z7Var.onClick(view, rewardPTopView.getClickAreaType());
            }
        }
    }

    public RewardPTopView(Context context) {
        this(context, null);
    }

    public final void a(View view) {
        IconICP iconICP = (IconICP) view.findViewById(a0.H3);
        this.f6587a = iconICP;
        iconICP.setClickAreaType(ClickAreaType.TYPE_TOP_ICON);
        this.b = (BrandICP) view.findViewById(a0.u4);
        this.c = (SummaryICP) view.findViewById(a0.r5);
        this.d = (DownloadButtonICP) view.findViewById(a0.B2);
        setOnClickListener(new a());
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_TOP_CARD;
    }

    public View getDownloadButton() {
        return this.d;
    }

    public RewardPTopView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RewardPTopView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(LayoutInflater.from(context).inflate(a0.J2, (ViewGroup) this, true));
    }
}
