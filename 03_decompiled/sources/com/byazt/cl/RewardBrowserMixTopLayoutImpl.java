package com.byazt.cl;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 22, 1388})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class RewardBrowserMixTopLayoutImpl extends FrameLayout implements st<RewardBrowserMixTopLayoutImpl> {
    public Context eb;
    public View ix;
    public zw k;
    public ix l;
    public View st;

    public RewardBrowserMixTopLayoutImpl(Context context) {
        this(context, null);
    }

    private void k() {
        tp.st(this.st, new View.OnClickListener() { // from class: com.byazt.cl.RewardBrowserMixTopLayoutImpl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("topListener", RewardBrowserMixTopLayoutImpl.this.l);
                    jSONObject.put("topImpl", 2);
                } catch (Throwable unused) {
                }
                ax.st().st(RewardBrowserMixTopLayoutImpl.this.k, "stats_reward_full_click_native_close", jSONObject);
                if (RewardBrowserMixTopLayoutImpl.this.l != null) {
                    RewardBrowserMixTopLayoutImpl.this.l.st(view);
                }
            }
        }, "top_skip_border");
        tp.st(this.ix, new View.OnClickListener() { // from class: com.byazt.cl.RewardBrowserMixTopLayoutImpl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RewardBrowserMixTopLayoutImpl.this.l != null) {
                    RewardBrowserMixTopLayoutImpl.this.l.l(view);
                }
            }
        }, "top_dislike_button");
    }

    @Override // com.byazt.cl.st
    public View getCloseButton() {
        return this.st;
    }

    @Override // com.byazt.cl.st
    public boolean getSkipOrCloseVisible() {
        return tp.k(this.st);
    }

    public ix getTopListener() {
        return this.l;
    }

    @Override // com.byazt.cl.st
    public void ix() {
    }

    @Override // com.byazt.cl.st
    public void l() {
        View view = this.ix;
        if (view != null) {
            view.performClick();
        }
    }

    @Override // com.byazt.cl.st
    public void setDislikeLeft(boolean z) {
    }

    @Override // com.byazt.cl.st
    public void setListener(ix ixVar) {
        this.l = ixVar;
    }

    @Override // com.byazt.cl.st
    public void setPlayAgainEntranceText(String str) {
    }

    @Override // com.byazt.cl.st
    public void setShowAgain(boolean z) {
    }

    @Override // com.byazt.cl.st
    public void setShowBack(boolean z) {
    }

    @Override // com.byazt.cl.st
    public void setShowDislike(boolean z) {
    }

    @Override // com.byazt.cl.st
    public void setShowSound(boolean z) {
    }

    @Override // com.byazt.cl.st
    public void setSoundMute(boolean z) {
    }

    @Override // com.byazt.cl.st
    public void setVisible(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    @Override // com.byazt.cl.st
    public void st(String str, String str2, boolean z) {
    }

    public RewardBrowserMixTopLayoutImpl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.byazt.cl.st
    public void st(boolean z, String str, String str2, boolean z2, boolean z3) {
    }

    public RewardBrowserMixTopLayoutImpl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.eb = context;
    }

    public RewardBrowserMixTopLayoutImpl st(zw zwVar) {
        this.k = zwVar;
        addView(com.byazt.jm.eb.dm(getContext()));
        this.st = findViewById(2114387869);
        View findViewById = findViewById(2114387453);
        this.ix = findViewById(2114387454);
        if (q.ek(zwVar)) {
            this.st = findViewById(2114387869);
            this.ix.setVisibility(8);
            findViewById.setVisibility(8);
            i.st(this.eb, "tt_ad_skip_btn_bg", this.st);
        } else if (q.e(zwVar)) {
            findViewById(2114387738).setVisibility(8);
            this.st = findViewById(2114387869);
        } else {
            this.st = findViewById(2114387713);
            this.ix.setVisibility(8);
            findViewById.setVisibility(8);
        }
        if (this.st != null) {
            if (zwVar.e()) {
                this.st.setVisibility(8);
            } else {
                this.st.setVisibility(0);
                this.st.setEnabled(true);
                this.st.setClickable(true);
            }
        }
        k();
        return this;
    }

    @Override // com.byazt.cl.st
    public void st() {
        View view = this.st;
        if (view != null) {
            view.performClick();
        }
    }
}
