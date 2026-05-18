package com.miui.zeus.mimo.sdk;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ad.reward.recycler.RewardRecyclerItemView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.view.MimoPagerIndicatorView;
import com.miui.zeus.mimo.sdk.view.card.CardLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class r2 extends d2 {
    public RecyclerView s;
    public MimoPagerIndicatorView t;
    public View u;
    public t6 v;
    public ValueAnimator w;
    public RewardRecyclerItemView x;
    public int y;

    public r2(@NonNull Context context) {
        super(context);
        this.y = 8;
    }

    @Override // com.miui.zeus.mimo.sdk.d2
    public void a(View view) {
        super.a(view);
        this.o = true;
        this.s = (RecyclerView) view.findViewById(a0.K0);
        this.t = (MimoPagerIndicatorView) view.findViewById(a0.n5);
        this.u = view.findViewById(a0.i);
        this.f.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 11, 85, 34, 37, 36, 39, 35, 116}, "43edcb")));
        this.i.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 92, 95, Byte.MAX_VALUE, Byte.MAX_VALUE, 117, 39, 35, 116}, "cef993")));
    }

    @Override // com.miui.zeus.mimo.sdk.d2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        super.destroy();
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.w.removeAllUpdateListeners();
            this.w.cancel();
        }
        t6 t6Var = this.v;
        if (t6Var != null) {
            t6Var.a();
            this.v = null;
        }
    }

    @Override // com.miui.zeus.mimo.sdk.d2
    public int getLayoutId() {
        Activity activity = this.j;
        return (activity == null || activity.getResources().getConfiguration().orientation != 2) ? a0.j5 : a0.R1;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        r3 r3Var;
        z1 z1Var;
        double d;
        double d2;
        super.onWindowVisibilityChanged(i);
        if (i != 0 || this.y == i) {
            return;
        }
        this.y = i;
        MimoAdInfo mimoAdInfo = this.l;
        if (mimoAdInfo == null || (r3Var = this.n) == null) {
            return;
        }
        List<String> a2 = mimoAdInfo.a(r3Var);
        ArrayList arrayList = (ArrayList) a2;
        if (arrayList.isEmpty()) {
            ((ViewGroup) this.s.getParent()).setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams.addRule(12, 0);
            layoutParams.addRule(13);
            layoutParams.removeRule(2);
            layoutParams.width = this.j.getResources().getConfiguration().orientation == 1 ? (w8.d(getContext()) * 884) / 1080 : w8.a(getContext(), 320.0f);
            this.b.setLayoutParams(layoutParams);
            return;
        }
        int i2 = this.j.getResources().getConfiguration().orientation;
        this.t.setVisibility(0);
        this.t.a(arrayList.size(), 0);
        this.u.setOnClickListener(new l2(this));
        q7 q7Var = new q7();
        q7Var.f6847a = 3;
        if (i2 == 2) {
            q7Var.b = w8.d(getContext()) / 13;
        } else {
            q7Var.b = ((int) (w8.d(getContext()) * 0.25f)) + w8.a(getContext(), 3.0f);
        }
        int i3 = mimoAdInfo.f0;
        if (i3 == -1) {
            i3 = b.a(a2);
        }
        if (i3 != 1 || this.t == null) {
            z1Var = new z1(getContext(), a2, i2 != 2 ? 0 : 1);
        } else {
            z1Var = new z1(getContext(), a2, 2);
            this.t.setOrientation(false);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.t.getLayoutParams();
            layoutParams2.width = -2;
            layoutParams2.removeRule(12);
            layoutParams2.addRule(11);
            layoutParams2.addRule(15);
            layoutParams2.setMargins(0, 0, w8.a(p8.f6839a, 15.0f), 0);
            this.t.setLayoutParams(layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.s.getLayoutParams();
            if (i2 == 1) {
                int c = w8.c(getContext());
                if (c < 1900) {
                    d = c;
                    d2 = 0.2d;
                } else {
                    d = c;
                    d2 = 0.28d;
                }
                layoutParams3.setMargins(layoutParams3.leftMargin, (int) (d * d2), layoutParams3.rightMargin, layoutParams3.bottomMargin);
            } else {
                q7Var.d = w8.a(p8.f6839a, 79.0f);
            }
            q7Var.c = 0;
        }
        r7 r7Var = new r7(z1Var, a2, q7Var);
        r7Var.c = new n2(this);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(r7Var);
        itemTouchHelper.attachToRecyclerView(this.s);
        this.s.setVisibility(0);
        this.s.setItemAnimator(new DefaultItemAnimator());
        this.s.setAdapter(z1Var);
        RecyclerView recyclerView = this.s;
        recyclerView.setLayoutManager(new CardLayoutManager(recyclerView, itemTouchHelper, q7Var));
        this.s.post(new m2(this));
    }

    @Override // com.miui.zeus.mimo.sdk.d2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        super.setAdInfo(activity, mimoAdInfo, r3Var);
    }

    public r2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.y = 8;
    }

    public final void a(ViewGroup viewGroup, boolean z) {
        if (z) {
            this.x = null;
        }
        if (viewGroup == null) {
            return;
        }
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt != null) {
                if (childAt instanceof RewardRecyclerItemView) {
                    this.x = (RewardRecyclerItemView) childAt;
                    return;
                } else if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt, false);
                }
            }
        }
    }
}
