package com.kwad.components.core.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.widget.a;
import com.kwad.components.core.widget.c;
import com.kwad.components.model.FeedType;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bx;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.m;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b<T extends AdResultData, R extends AdTemplate> extends KSFrameLayout implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener, com.kwad.components.core.innerEc.a.g, com.kwad.sdk.core.j.c {
    public a auN;
    private long auO;
    private com.kwad.sdk.core.j.b du;
    private com.kwad.components.core.widget.a.c fn;
    public AdInfo mAdInfo;

    @NonNull
    protected T mAdResultData;

    @NonNull
    public R mAdTemplate;

    @NonNull
    public Context mContext;
    private bx mTimerHelper;
    protected boolean oX;

    public interface a {
        void onAdClicked();

        void onAdShow();

        void onDislikeClicked();

        void onDownloadTipsDialogDismiss();

        void onDownloadTipsDialogShow();
    }

    public b(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ long a(b bVar, long j) {
        long j2 = bVar.auO + j;
        bVar.auO = j2;
        return j2;
    }

    private void b(ViewGroup viewGroup) {
        if (!com.kwad.sdk.core.config.e.Kb() && com.kwad.sdk.core.config.e.Ka() >= 0.0f) {
            e(viewGroup);
            com.kwad.components.core.widget.a aVar = new com.kwad.components.core.widget.a(viewGroup.getContext(), viewGroup);
            viewGroup.addView(aVar);
            aVar.setViewCallback(new a.InterfaceC0751a() { // from class: com.kwad.components.core.widget.b.1
                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void ac() {
                }

                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void ad() {
                    if (b.this.mAdTemplate.mPvReported) {
                        b bVar = b.this;
                        if (bVar.oX) {
                            long WX = bVar.getTimerHelper().WX();
                            b.a(b.this, WX);
                            com.kwad.sdk.core.adlog.c.a(b.this.mAdTemplate, WX, (JSONObject) null);
                            b.this.oX = false;
                        }
                    }
                }

                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void ay() {
                    if (b.this.mAdTemplate.mPvReported) {
                        b bVar = b.this;
                        if (bVar.oX) {
                            long WX = bVar.getTimerHelper().WX();
                            b.a(b.this, WX);
                            com.kwad.sdk.core.adlog.c.a(b.this.mAdTemplate, WX, (JSONObject) null);
                            b.this.oX = false;
                        }
                    }
                }

                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void c(View view) {
                    if (!b.this.mAdTemplate.mPvReported) {
                        b bVar = b.this;
                        if (bVar.auN != null) {
                            bVar.oX = true;
                            bVar.Y();
                            b.this.getTimerHelper().startTiming();
                        }
                    }
                    b bVar2 = b.this;
                    if (!bVar2.oX) {
                        bVar2.getTimerHelper().startTiming();
                    }
                    b.this.oX = true;
                }

                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void onWindowFocusChanged(boolean z) {
                }
            });
            aVar.zL();
            return;
        }
        c d = d(viewGroup);
        if (d == null) {
            d = new c(viewGroup.getContext(), viewGroup);
            viewGroup.addView(d);
        }
        d.setViewCallback(new c.a() { // from class: com.kwad.components.core.widget.b.2
            @Override // com.kwad.components.core.widget.c.a
            public final void fu() {
                b.this.Y();
            }
        });
        d.setNeedCheckingShow(true);
    }

    public static void e(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof com.kwad.components.core.widget.a) {
                viewGroup.removeView(childAt);
            }
        }
    }

    private void initView() {
        m.inflate(this.mContext, getLayoutId(), this);
        setRatio(getHWRatio());
        bw();
        this.fn = new com.kwad.components.core.widget.a.c(this, 70);
    }

    public void Y() {
        a aVar;
        if (!this.mAdTemplate.mPvReported && (aVar = this.auN) != null) {
            aVar.onAdShow();
        }
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        a.C0779a c0779a = new a.C0779a();
        R r = this.mAdTemplate;
        FeedType fromInt = FeedType.fromInt(r.type, r.defaultType);
        if (fromInt == FeedType.FEED_TYPE_TEXT_NEW) {
            fromInt = FeedType.FEED_TYPE_TEXT_BELOW;
        }
        c0779a.templateId = String.valueOf(fromInt.getType());
        c0779a.aKw = String.valueOf(fromInt.getFeedDefaultType() == null ? 0 : fromInt.getFeedDefaultType().getDefaultType());
        bVar.b(c0779a);
        bVar.z(getHeight(), getWidth());
        com.kwad.components.core.t.b.wE().a(this.mAdTemplate, null, bVar);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public void ac() {
        super.ac();
        this.fn.a(this);
        this.fn.a(this.du);
        this.fn.zZ();
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public void ad() {
        super.ad();
        this.fn.Aa();
        this.fn.b(this);
        cq();
    }

    public final void bO(int i) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.mO = i;
        a.C0779a c0779a = new a.C0779a();
        R r = this.mAdTemplate;
        FeedType fromInt = FeedType.fromInt(r.type, r.defaultType);
        c0779a.templateId = String.valueOf(fromInt.getType());
        c0779a.aKw = String.valueOf(fromInt.getFeedDefaultType() == null ? 0 : fromInt.getFeedDefaultType().getDefaultType());
        aVar.Ql = c0779a;
        int i2 = this.mAdTemplate.swipeAngle;
        if (i2 != 0) {
            aVar.aMe = i2;
        }
        if (getTouchCoords() != null) {
            aVar.mQ = getTouchCoords();
        }
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, aVar, (JSONObject) null);
        a aVar2 = this.auN;
        if (aVar2 != null) {
            aVar2.onAdClicked();
        }
    }

    public void bt() {
    }

    public void bu() {
    }

    public abstract void bw();

    public final void c(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
        bVar.f(getTouchCoords());
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, bVar, (JSONObject) null);
        a aVar = this.auN;
        if (aVar != null) {
            aVar.onAdClicked();
        }
    }

    public void cq() {
    }

    public void d(@NonNull T t) {
        this.mAdResultData = t;
        R r = (R) com.kwad.sdk.core.response.b.c.r(t);
        this.mAdTemplate = r;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(r);
        b(this);
    }

    @Override // com.kwad.components.core.innerEc.a.g
    public final void dj() {
        bu();
    }

    @Override // com.kwad.components.core.innerEc.a.g
    public final void dk() {
        bt();
    }

    public final boolean fs() {
        int i = this.mAdInfo.status;
        return (i == 2 || i == 3) ? false : true;
    }

    public float getHWRatio() {
        return 0.0f;
    }

    public abstract int getLayoutId();

    public long getStayTime() {
        return this.auO + getTimerHelper().getTime();
    }

    public bx getTimerHelper() {
        if (this.mTimerHelper == null) {
            this.mTimerHelper = new bx();
        }
        return this.mTimerHelper;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        a aVar = this.auN;
        if (aVar != null) {
            aVar.onDownloadTipsDialogDismiss();
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        a aVar = this.auN;
        if (aVar != null) {
            aVar.onDownloadTipsDialogShow();
        }
    }

    public void setInnerAdInteractionListener(a aVar) {
        this.auN = aVar;
    }

    public void setMargin(int i) {
        setPadding(i, i, i, i);
        if (com.kwad.sdk.core.config.e.Ky()) {
            return;
        }
        setBackgroundColor(-1);
    }

    public void setPageExitListener(com.kwad.sdk.core.j.b bVar) {
        this.du = bVar;
    }

    public final void zM() {
        a aVar = this.auN;
        if (aVar != null) {
            aVar.onAdClicked();
        }
    }

    public final void zN() {
        com.kwad.sdk.core.adlog.c.cj(this.mAdTemplate);
        a aVar = this.auN;
        if (aVar != null) {
            aVar.onDislikeClicked();
        }
    }

    public b(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public b(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        initView();
    }

    private static c d(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof c) {
                return (c) childAt;
            }
        }
        return null;
    }
}
