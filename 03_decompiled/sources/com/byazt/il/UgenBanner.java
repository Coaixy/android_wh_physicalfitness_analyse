package com.byazt.il;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.dn.re;
import com.byazt.hd.ax;
import com.byazt.iv.tp;
import com.byazt.lr.l;
import com.byazt.pvb.e;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.byazt.rv.ix;
import com.byazt.sfz.eb;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 30, 1677})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UgenBanner extends FrameLayout {
    public WeakReference<ObjectAnimator> eb;
    public View ix;
    public final AtomicBoolean k;
    public boolean l;
    public int re;
    public ek st;

    public UgenBanner(Context context) {
        super(context);
        this.k = new AtomicBoolean(false);
    }

    public void ix() {
        View view = this.ix;
        if (view == null || this.l) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        layoutParams.topMargin = this.re;
        addView(this.ix, layoutParams);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.ix, "translationY", -400.0f, 0.0f);
        ofFloat.setDuration(600L);
        ofFloat.start();
        this.eb = new WeakReference<>(ofFloat);
    }

    public void setTopMargin(int i) {
        this.re = i;
    }

    public void st(zw zwVar, ix ixVar) {
        if (zwVar.iv() == null || TextUtils.isEmpty(zwVar.iv().l())) {
            return;
        }
        st(q.ax(zwVar), zwVar, ixVar, zwVar.iv().l(), zwVar.af(), TextUtils.isEmpty(zwVar.vf()) ? "立即下载" : zwVar.vf(), false);
    }

    public void st(com.byazt.rk.st stVar, final zw zwVar, final ix ixVar, final String str, final String str2, final String str3, final boolean z) {
        if (stVar == null || this.k.getAndSet(true) || zwVar.nx() == null || TextUtils.isEmpty(zwVar.nx().st())) {
            return;
        }
        eb.st(stVar, new eb.st() { // from class: com.byazt.il.UgenBanner.1
            @Override // com.byazt.sfz.eb.st
            public void st(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("icon", zwVar.nx().st());
                    jSONObject2.put("app_name", str);
                    jSONObject2.put("title", str2);
                    jSONObject2.put("button_text", str3);
                } catch (JSONException e) {
                    ax.st(e);
                }
                UgenBanner ugenBanner = UgenBanner.this;
                ugenBanner.ix = ugenBanner.st(jSONObject, jSONObject2, new f() { // from class: com.byazt.il.UgenBanner.1.1
                    @Override // com.byazt.pvb.f
                    public void st(l lVar, String str4, re.st stVar2) {
                    }

                    @Override // com.byazt.pvb.f
                    public void st(e eVar, f.ix ixVar2, f.st stVar2) {
                        if (eVar.l() != null && "banner_click".equals(eVar.l().optString("type"))) {
                            UgenBanner.this.ix.setTag(2114387594, Boolean.TRUE);
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            ixVar.st(UgenBanner.this.ix, null);
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            if (z) {
                                UgenBanner.this.st();
                            }
                        }
                    }
                });
            }
        });
        postDelayed(new Runnable() { // from class: com.byazt.il.UgenBanner.2
            @Override // java.lang.Runnable
            public void run() {
                UgenBanner.this.ix();
            }
        }, 3000L);
    }

    public void st() {
        ObjectAnimator objectAnimator;
        this.l = true;
        View view = this.ix;
        if (view != null) {
            view.setVisibility(8);
        }
        WeakReference<ObjectAnimator> weakReference = this.eb;
        if (weakReference == null || (objectAnimator = weakReference.get()) == null) {
            return;
        }
        objectAnimator.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View st(JSONObject jSONObject, JSONObject jSONObject2, f fVar) {
        ek ekVar = new ek(getContext());
        this.st = ekVar;
        l<View> st = ekVar.st(jSONObject);
        this.st.st(fVar);
        this.st.ix(jSONObject2);
        if (st == null) {
            return null;
        }
        View lg = st.lg();
        if (lg != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(st.y(), st.vr());
            layoutParams.leftMargin = tp.l(getContext(), 16.0f);
            layoutParams.rightMargin = tp.l(getContext(), 16.0f);
            lg.setLayoutParams(layoutParams);
        }
        return lg;
    }
}
