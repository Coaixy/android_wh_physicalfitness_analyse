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
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardPHBottomView extends FrameLayout implements y7, SixElementsView.e {

    /* renamed from: a, reason: collision with root package name */
    public BrandICP f6580a;
    public SixElementsView b;
    public DownloadButtonICP c;
    public z7 d;
    public r3 e;
    public AdMarkICP f;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RewardPHBottomView rewardPHBottomView = RewardPHBottomView.this;
            z7 z7Var = rewardPHBottomView.d;
            if (z7Var != null) {
                z7Var.onClick(view, rewardPHBottomView.getClickAreaType());
            }
        }
    }

    public RewardPHBottomView(Context context) {
        this(context, null);
    }

    public final void a(View view) {
        this.f6580a = (BrandICP) view.findViewById(a0.o0);
        this.c = (DownloadButtonICP) view.findViewById(a0.Z3);
        this.f = (AdMarkICP) view.findViewById(a0.d0);
        this.b = (SixElementsView) view.findViewById(a0.h);
        setOnClickListener(new a());
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_BOTTOM_CARD;
    }

    public View getDownloadButton() {
        return this.c;
    }

    public RewardPHBottomView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.miui.zeus.mimo.sdk.view.component.SixElementsView.e
    public void a(String str) {
        r3 r3Var = this.e;
        if (r3Var != null) {
            r3Var.onJumpWebView(str);
        }
    }

    public RewardPHBottomView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(LayoutInflater.from(context).inflate(a0.c5, (ViewGroup) this, true));
    }
}
