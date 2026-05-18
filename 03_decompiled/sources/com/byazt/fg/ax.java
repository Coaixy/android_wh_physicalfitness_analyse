package com.byazt.fg;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.ShakeAnimationView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ax implements ek, mi<ShakeAnimationView> {
    public boolean dm;
    public com.byazt.ft.mi eb;
    public ShakeAnimationView ix;
    public DynamicBaseWidget k;
    public Context l;
    public com.byazt.ft.m mi;
    public String re;
    public int st;

    public ax(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar, String str, com.byazt.ft.m mVar, boolean z, int i) {
        this.l = context;
        this.k = dynamicBaseWidget;
        this.eb = miVar;
        this.re = str;
        this.mi = mVar;
        this.dm = z;
        this.st = i;
        re();
    }

    private void re() {
        final com.byazt.qf.st dynamicClickListener = this.k.getDynamicClickListener();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("convertActionType", 1);
            dynamicClickListener.st(jSONObject);
        } catch (Throwable unused) {
        }
        if ("16".equals(this.re)) {
            Context context = this.l;
            ShakeAnimationView shakeAnimationView = new ShakeAnimationView(context, com.byazt.ky.st.dm(context), this.mi, this.dm, this.st);
            this.ix = shakeAnimationView;
            if (shakeAnimationView.getShakeLayout() != null) {
                this.ix.getShakeLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
        } else {
            Context context2 = this.l;
            this.ix = new ShakeAnimationView(context2, com.byazt.ky.st.mi(context2), this.mi, this.dm, this.st);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.ix.setGravity(17);
        layoutParams.gravity = 17;
        this.ix.setLayoutParams(layoutParams);
        this.ix.setTranslationY(com.byazt.qh.dm.st(this.l, this.eb.aa()));
        this.ix.setShakeText(this.eb.ja());
        this.ix.setClipChildren(false);
        this.ix.setOnShakeViewListener(new ShakeAnimationView.st() { // from class: com.byazt.fg.ax.1
            @Override // com.byazt.zp.ShakeAnimationView.st
            public void st(boolean z) {
                com.byazt.qf.st stVar = dynamicClickListener;
                if (stVar != null) {
                    stVar.st(z, ax.this);
                }
                ax.this.ix.setOnClickListener((View.OnClickListener) dynamicClickListener);
                ax.this.ix.performClick();
                if (ax.this.eb == null || !ax.this.eb.s()) {
                    return;
                }
                ax.this.ix.setOnClickListener(null);
            }
        });
    }

    @Override // com.byazt.fg.ek
    public void eb() {
        if (this.ix.getParent() != null) {
            ((ViewGroup) this.ix.getParent()).setVisibility(8);
        }
    }

    @Override // com.byazt.fg.mi
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public ShakeAnimationView l() {
        return this.ix;
    }

    @Override // com.byazt.fg.mi
    public void ix() {
        this.ix.clearAnimation();
    }

    @Override // com.byazt.fg.mi
    public void st() {
        this.ix.st();
    }
}
