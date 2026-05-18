package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class t0 extends RootICP implements IBindDataView, z7 {
    public static final /* synthetic */ int h = 0;

    /* renamed from: a, reason: collision with root package name */
    public j0 f6882a;
    public i0 b;
    public MimoAdInfo c;
    public CommonActionHandler d;
    public r3 e;
    public RelativeLayout f;
    public final Runnable g;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t0 t0Var = t0.this;
            MimoAdInfo mimoAdInfo = t0Var.c;
            if (mimoAdInfo != null) {
                j7 j7Var = new j7(t0Var.getContext(), null);
                j7Var.setDuration(mimoAdInfo.J0 * 1000);
                j7Var.setImages(mimoAdInfo.L0);
                j7Var.setRedPacketItemClickListener(new u0(t0Var, j7Var));
                j7Var.a();
                t0Var.addView(j7Var);
            }
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j0 f6884a;

        public b(j0 j0Var) {
            this.f6884a = j0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6884a.setOutlineProvider(new o6(w8.a(t0.this.getContext(), 6.54f), 1));
            this.f6884a.setClipToOutline(true);
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i0 f6885a;

        public c(i0 i0Var) {
            this.f6885a = i0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6885a.setOutlineProvider(new o6(w8.a(t0.this.getContext(), 6.54f), 2));
            this.f6885a.setClipToOutline(true);
        }
    }

    public class d implements CommonActionHandler.c {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6886a;
        public final /* synthetic */ ClickAreaType b;

        public d(View view, ClickAreaType clickAreaType) {
            this.f6886a = view;
            this.b = clickAreaType;
        }

        @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
        public void a(boolean z) {
            r3 r3Var;
            t0 t0Var = t0.this;
            View view = this.f6886a;
            int i = t0.h;
            x5 a2 = t0Var.a(view);
            AdEvent adEvent = AdEvent.CLICK;
            t0 t0Var2 = t0.this;
            com.miui.zeus.mimo.sdk.b.a(adEvent, t0Var2.c, t0Var2.mViewEventInfo, f6.a(null, z ? ClickAreaType.TYPE_CPM_BUTTON : this.b, a2.f6987a, this.b == ClickAreaType.TYPE_NATIVE_SHAKE ? t0Var2.f6882a.getExtShakeInfo() : null));
            r3 r3Var2 = t0.this.e;
            if (r3Var2 != null) {
                r3Var2.onClicked();
            }
            if ((this.b == ClickAreaType.TYPE_BUTTON && t0.this.c.S) || t0.this.c.y() || (r3Var = t0.this.e) == null) {
                return;
            }
            r3Var.onClickCloseView();
        }
    }

    public t0(@NonNull Context context) {
        this(context, null);
    }

    public final RelativeLayout a(Activity activity, MimoAdInfo mimoAdInfo) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        addView(relativeLayout, b(activity, mimoAdInfo));
        setBackgroundColor(-1728053248);
        setClipToPadding(false);
        setClipChildren(false);
        return relativeLayout;
    }

    public j0 b() {
        j0 w0Var = this.c.o() ? new w0(getContext()) : new z0(getContext());
        w0Var.post(new b(w0Var));
        w0Var.g = false;
        w0Var.setBackgroundColor(-1);
        return w0Var;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        j0 j0Var = this.f6882a;
        if (j0Var != null) {
            j0Var.destroy();
        }
        i0 i0Var = this.b;
        if (i0Var != null) {
            i0Var.destroy();
        }
        CommonActionHandler commonActionHandler = this.d;
        if (commonActionHandler != null) {
            commonActionHandler.a();
        }
    }

    public RelativeLayout.LayoutParams getBottomLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.f6882a.getId());
        return layoutParams;
    }

    @Override // android.view.View, com.miui.zeus.mimo.sdk.view.IBindDataView
    public View getRootView() {
        return this;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        ClickEventType a2 = this.c.a(clickAreaType);
        if (AdMarkICP.a(view) || ClickAreaType.TYPE_CLOSE == clickAreaType) {
            com.miui.zeus.mimo.sdk.b.a(AdEvent.CLOSE, this.c, this.mViewEventInfo, f6.a(null, a(view).f6987a, clickAreaType));
            r3 r3Var = this.e;
            if (r3Var != null) {
                r3Var.onClickCloseView();
                return;
            }
            return;
        }
        if (a2 == ClickEventType.CLICK_DISABLE) {
            return;
        }
        j0 j0Var = this.f6882a;
        if (j0Var != null) {
            j0Var.removeShakeView();
        }
        CommonActionHandler commonActionHandler = this.d;
        if (commonActionHandler != null) {
            commonActionHandler.b = new d(view, clickAreaType);
            commonActionHandler.a(this.c, clickAreaType);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
        j0 j0Var = this.f6882a;
        if (j0Var != null) {
            j0Var.pause();
        }
        i0 i0Var = this.b;
        if (i0Var != null) {
            i0Var.pause();
        }
        p8.b.removeCallbacks(this.g);
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
        j0 j0Var = this.f6882a;
        if (j0Var != null) {
            j0Var.resume();
        }
        i0 i0Var = this.b;
        if (i0Var != null) {
            i0Var.resume();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        this.c = mimoAdInfo;
        this.e = r3Var;
        removeAllViews();
        this.f = a(activity, mimoAdInfo);
        j0 b2 = b();
        this.f6882a = b2;
        b2.setId(View.generateViewId());
        this.f.addView(this.f6882a);
        i0 a2 = a();
        this.b = a2;
        a2.setId(View.generateViewId());
        this.f.addView(this.b, getBottomLayoutParams());
        this.f6882a.setIClickAreaListener(this);
        this.f6882a.setAdInfo(activity, mimoAdInfo, r3Var);
        this.b.setIClickAreaListener(this);
        this.b.setAdInfo(activity, mimoAdInfo, r3Var);
        this.d = new CommonActionHandler(getContext(), activity, r3Var);
        String str = mimoAdInfo.K0;
        if (com.miui.zeus.mimo.sdk.b.a(str, ijiami_1011.s.s.s.d(new byte[]{2, 66, 95, 68, 69, 94, 15, 2}, "f00457"))) {
            p8.b.postDelayed(this.g, this.c.j());
            return;
        }
        if (com.miui.zeus.mimo.sdk.b.a(str, ijiami_1011.s.s.s.d(new byte[]{94, 91, 10, 73, 39, 95, 6, 9, 87}, "87c9f1"))) {
            List<String> list = mimoAdInfo.L0;
            if (list == null || list.isEmpty()) {
                return;
            }
            ImageICP imageICP = new ImageICP(getContext());
            imageICP.setClickAreaType(ClickAreaType.TYPE_MOD);
            String str2 = list.get(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), 45.0f), w8.a(getContext(), 45.0f));
            layoutParams.addRule(6, this.b.getId());
            layoutParams.addRule(7, this.b.getId());
            layoutParams.setMargins(0, -5, -10, 0);
            this.f.addView(imageICP, layoutParams);
            imageICP.a(str2, this);
            return;
        }
        if (com.miui.zeus.mimo.sdk.b.a(str, ijiami_1011.s.s.s.d(new byte[]{87, 66, 87, 7, 95, 82}, "575e37"))) {
            if (mimoAdInfo.p0.trim().contains(ijiami_1011.s.s.s.d(new byte[]{75, 84, Ascii.DC4, 86, 85, 12, 41, 10, SignedBytes.MAX_POWER_OF_TWO, 89, 77, 9, 86, 67, 7, 95, 113, 85}, "87f30b")) || mimoAdInfo.p0.trim().contains(ijiami_1011.s.s.s.d(new byte[]{69, 87, 16, 7, 86, 95, 55, 0, SignedBytes.MAX_POWER_OF_TWO, 68, 94, 5, 87, 88, 35, 85}, "64bb31"))) {
                p7 p7Var = new p7(getContext(), getContext().getResources().getConfiguration().orientation);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                if (activity.getResources().getConfiguration().orientation == 1) {
                    layoutParams2.topMargin = w8.a(getContext(), mimoAdInfo.v() ? 4.0f : 32.0f);
                    layoutParams2.bottomMargin = w8.a(getContext(), 82.0f);
                } else {
                    layoutParams2.leftMargin = w8.a(getContext(), 20.0f);
                    layoutParams2.rightMargin = w8.a(getContext(), 0.0f);
                }
                addView(p7Var, layoutParams2);
                p7Var.a(mimoAdInfo.L0, this);
            }
        }
    }

    public t0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    public final x5 a(View view) {
        return new x5(view, getRootView(), this.f6882a.getCloseICP(), null, new View[]{this.b.getDownloadBtn()}, this.mViewEventInfo, false, false);
    }

    public FrameLayout.LayoutParams b(Activity activity, MimoAdInfo mimoAdInfo) {
        Context context;
        float f;
        boolean z = !mimoAdInfo.o() || mimoAdInfo.p0.trim().endsWith(ijiami_1011.s.s.s.d(new byte[]{87}, "a3d977")) || mimoAdInfo.p0.trim().endsWith(ijiami_1011.s.s.s.d(new byte[]{83, 108, 10, 73, 83}, "e391ad"));
        int a2 = w8.a(getContext(), z ? 29.1f : 21.8f);
        if (z) {
            context = getContext();
            f = 334.5f;
        } else {
            context = getContext();
            f = 349.0f;
        }
        int a3 = w8.a(context, f);
        if (activity.getResources().getConfiguration().orientation == 1) {
            a3 = w8.d(getContext()) - (a2 * 2);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a3, -2);
        layoutParams.gravity = 17;
        return layoutParams;
    }

    public t0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = new a();
    }

    public i0 a() {
        i0 l0Var;
        if (!this.c.o()) {
            l0Var = new p0(getContext());
        } else if (this.c.p0.trim().endsWith(ijiami_1011.s.s.s.d(new byte[]{8}, "94c020")) || this.c.p0.trim().endsWith(ijiami_1011.s.s.s.d(new byte[]{9, 57, 0, Ascii.GS, 3}, "8f3e14"))) {
            l0Var = new l0(getContext());
        } else {
            l0Var = (this.c.p0.trim().endsWith(ijiami_1011.s.s.s.d(new byte[]{7}, "10948b")) || this.c.p0.trim().endsWith(ijiami_1011.s.s.s.d(new byte[]{6, 102, 86, 75, 7}, "09e351"))) ? new n0(getContext()) : new m0(getContext());
        }
        l0Var.post(new c(l0Var));
        l0Var.setBackgroundColor(-1);
        return l0Var;
    }
}
