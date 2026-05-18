package com.miui.zeus.mimo.sdk.ad.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.view.component.IconICP;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardMiniGamePBottomView extends RewardPBottomView {

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LinearLayout f6577a;

        public a(LinearLayout linearLayout) {
            this.f6577a = linearLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f6577a.setGravity(1);
                ((LinearLayout) RewardMiniGamePBottomView.this.findViewById(a0.C1)).getLayoutParams().width = -2;
                LinearLayout linearLayout = (LinearLayout) RewardMiniGamePBottomView.this.findViewById(a0.e4);
                ((LinearLayout.LayoutParams) linearLayout.getLayoutParams()).width = -2;
                linearLayout.requestLayout();
                ((LinearLayout.LayoutParams) RewardMiniGamePBottomView.this.d.getLayoutParams()).width = -2;
            } catch (Exception unused) {
            }
        }
    }

    public RewardMiniGamePBottomView(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.miui.zeus.mimo.sdk.ad.reward.view.RewardPBottomView
    public View a(Context context, MimoAdInfo mimoAdInfo) {
        return LayoutInflater.from(context).inflate(a0.v2, (ViewGroup) this, true);
    }

    public void b() {
        LinearLayout linearLayout = (LinearLayout) findViewById(a0.q3);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        requestLayout();
        ((LinearLayout) findViewById(a0.C1)).setGravity(1);
        this.d.setGravity(1);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.setMarginEnd(0);
        layoutParams.bottomMargin = w8.a(getContext(), 10.0f);
        layoutParams.gravity = 1;
    }

    @Override // com.miui.zeus.mimo.sdk.ad.reward.view.RewardPBottomView
    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_OTHER;
    }

    public void setIconSize(int i) {
        float f = i == 2 ? 36.36f : 18.2f;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = w8.a(getContext(), f);
        layoutParams.height = w8.a(getContext(), f);
        layoutParams.gravity = 16;
        this.b.setLayoutParams(layoutParams);
    }

    public RewardMiniGamePBottomView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a() {
        LinearLayout linearLayout = (LinearLayout) findViewById(a0.q3);
        if (linearLayout == null) {
            return;
        }
        linearLayout.post(new a(linearLayout));
    }

    public RewardMiniGamePBottomView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.miui.zeus.mimo.sdk.ad.reward.view.RewardPBottomView
    public void a(MimoAdInfo mimoAdInfo, r3 r3Var, z7 z7Var) {
        super.a(mimoAdInfo, r3Var, z7Var);
        if (mimoAdInfo == null) {
            return;
        }
        IconICP iconICP = this.b;
        if (iconICP != null) {
            iconICP.setVisibility(0);
            this.b.setClickAreaType(ClickAreaType.TYPE_ICON);
            if (b.g(mimoAdInfo.A)) {
                this.b.setVisibility(8);
            }
        }
        if (mimoAdInfo.p0.trim().contains(s.d(new byte[]{91, 86, 2, 84, 93, 16, 8, 19, 87, 116, 69, 7, 69, 93, 19}, "28a13d"))) {
            setIconSize(2);
            this.c.setStyle(8);
            this.d.setStyle(20);
            ((LinearLayout) findViewById(a0.q3)).setGravity(1);
            return;
        }
        if (mimoAdInfo.p0.trim().contains(s.d(new byte[]{89, 95, 91, 0, 95, 76, 8, 19, 87, 118, 66, 10, 92, 98, 91, Ascii.ETB, 84, 93, 15}, "018e18"))) {
            setIconSize(2);
            this.c.setStyle(8);
            this.c.setTextColor(Color.parseColor(s.d(new byte[]{66, 119, 36, 37, 118, 118, 39, 35, 116}, "a1bc00")));
            this.d.setStyle(19);
        }
    }
}
