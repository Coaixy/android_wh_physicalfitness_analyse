package com.byazt.cl;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.tmb.ja;
import com.byazt.tmb.q;
import com.byazt.tmb.z;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 22, 1168})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class TopLayoutImpl extends FrameLayout implements st<TopLayoutImpl> {
    public View ax;
    public View dm;
    public TextView e;
    public TextView eb;
    public View ek;
    public View f;
    public boolean g;
    public zw i;
    public ImageView ix;
    public View iy;
    public ix jf;
    public View k;
    public View l;
    public TextView lg;
    public View m;
    public View mi;
    public TextView q;
    public View re;
    public View sl;
    public View st;
    public View t;
    public TextView v;

    public TopLayoutImpl(Context context) {
        this(context, null);
    }

    @Override // com.byazt.cl.st
    public View getCloseButton() {
        return this.m;
    }

    @Override // com.byazt.cl.st
    public boolean getSkipOrCloseVisible() {
        return tp.k(this.m) || (this.re != null && tp.k(this.v) && !TextUtils.isEmpty(this.v.getText()));
    }

    public ix getTopListener() {
        return this.jf;
    }

    @Override // com.byazt.cl.st
    public void setDislikeLeft(boolean z) {
        if (this.st.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.st.getLayoutParams();
            layoutParams.gravity = z ? GravityCompat.START : GravityCompat.END;
            this.st.setLayoutParams(layoutParams);
        }
    }

    @Override // com.byazt.cl.st
    public void setListener(ix ixVar) {
        this.jf = ixVar;
    }

    @Override // com.byazt.cl.st
    public void setPlayAgainEntranceText(String str) {
        tp.st(this.eb, str);
    }

    @Override // com.byazt.cl.st
    public void setShowAgain(boolean z) {
        tp.st(this.k, z ? 0 : 8);
    }

    @Override // com.byazt.cl.st
    public void setShowBack(boolean z) {
        View view = this.l;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.byazt.cl.st
    public void setShowDislike(boolean z) {
        View view = this.st;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.byazt.cl.st
    public void setShowSound(boolean z) {
        ImageView imageView = this.ix;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.byazt.cl.st
    public void setSoundMute(boolean z) {
        this.g = z;
        i.st(getContext(), this.g ? "tt_mute" : "tt_unmute", this.ix);
    }

    @Override // com.byazt.cl.st
    public void setVisible(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    public TopLayoutImpl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void k() {
        tp.st(this.st, new View.OnClickListener() { // from class: com.byazt.cl.TopLayoutImpl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.jf != null) {
                    TopLayoutImpl.this.jf.l(view);
                }
            }
        }, "top_dislike_button");
        tp.st(this.ix, new View.OnClickListener() { // from class: com.byazt.cl.TopLayoutImpl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TopLayoutImpl.this.g = !r0.g;
                i.st(TopLayoutImpl.this.getContext(), TopLayoutImpl.this.g ? "tt_mute" : "tt_unmute", TopLayoutImpl.this.ix);
                if (TopLayoutImpl.this.jf != null) {
                    TopLayoutImpl.this.jf.ix(view);
                }
            }
        }, "top_mute_button");
        tp.st(this.mi, new View.OnClickListener() { // from class: com.byazt.cl.TopLayoutImpl.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "top_before_button");
        tp.st(this.m, new View.OnClickListener() { // from class: com.byazt.cl.TopLayoutImpl.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("topListener", TopLayoutImpl.this.jf);
                    jSONObject.put("topImpl", 1);
                } catch (Throwable unused) {
                }
                if (!z.st(TopLayoutImpl.this.i) || com.byazt.lw.k.st(String.valueOf(uh.sl(TopLayoutImpl.this.i)))) {
                    ax.st().st(TopLayoutImpl.this.i, "stats_reward_full_click_native_close", jSONObject);
                }
                if (TopLayoutImpl.this.jf != null) {
                    TopLayoutImpl.this.jf.st(view);
                }
            }
        }, "top_skip_button");
        tp.st(this.l, new View.OnClickListener() { // from class: com.byazt.cl.TopLayoutImpl.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.jf != null) {
                    TopLayoutImpl.this.jf.k(view);
                }
            }
        }, "top_back_button");
        tp.st(this.k, new View.OnClickListener() { // from class: com.byazt.cl.TopLayoutImpl.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.jf != null) {
                    TopLayoutImpl.this.jf.eb(view);
                }
            }
        }, "top_again_button");
        tp.st(this.re, new View.OnClickListener() { // from class: com.byazt.cl.TopLayoutImpl.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.jf != null) {
                    TopLayoutImpl.this.jf.re(view);
                }
            }
        }, "top_skip_border");
        tp.st(this.f, new View.OnClickListener() { // from class: com.byazt.cl.TopLayoutImpl.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.jf != null) {
                    TopLayoutImpl.this.jf.mi(view);
                }
            }
        }, "top_next_video_cancel");
    }

    @Override // com.byazt.cl.st
    public void ix() {
        ImageView imageView = this.ix;
        if (imageView != null) {
            imageView.performClick();
        }
    }

    @Override // com.byazt.cl.st
    public void l() {
        View view = this.st;
        if (view != null) {
            view.performClick();
        }
    }

    public TopLayoutImpl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public TopLayoutImpl st(zw zwVar) {
        this.i = zwVar;
        if (q.t(zwVar)) {
            addView(com.byazt.jm.eb.dm(getContext()));
        } else if (ja.dm(this.i)) {
            addView(com.byazt.jm.eb.mi(getContext()));
        } else {
            addView(com.byazt.jm.eb.re(getContext()));
        }
        this.st = findViewById(2114387845);
        this.ix = (ImageView) findViewById(2114387758);
        this.l = findViewById(2114387819);
        this.k = findViewById(2114387673);
        this.eb = (TextView) findViewById(2114387632);
        this.re = findViewById(2114387713);
        this.mi = findViewById(2114387951);
        this.dm = findViewById(2114387725);
        this.lg = (TextView) findViewById(2114387606);
        this.m = findViewById(2114387635);
        this.v = (TextView) findViewById(2114387785);
        this.sl = findViewById(2114387738);
        this.t = findViewById(2114387924);
        this.ax = findViewById(2114387950);
        this.ek = findViewById(2114387949);
        this.e = (TextView) findViewById(2114387948);
        this.iy = findViewById(2114387947);
        this.f = findViewById(2114387946);
        this.q = (TextView) findViewById(2114387945);
        View view = this.m;
        if (view != null) {
            view.setEnabled(false);
            this.m.setClickable(false);
        }
        k();
        return this;
    }

    @Override // com.byazt.cl.st
    public void st(boolean z, String str, String str2, boolean z2, boolean z3) {
        tp.st(this.re, 0);
        boolean z4 = z || !TextUtils.isEmpty(str);
        boolean z5 = z2 || !TextUtils.isEmpty(str2);
        boolean z6 = z4 && z5;
        tp.st(this.re, (z4 || z5) ? 0 : 4);
        tp.st(this.mi, z4 ? 0 : 8);
        tp.st(this.m, z5 ? 0 : 8);
        tp.st(this.t, z6 ? 0 : 8);
        tp.st(this.dm, z ? 0 : 8);
        tp.st((View) this.lg, !TextUtils.isEmpty(str) ? 0 : 8);
        tp.st(this.sl, z2 ? 0 : 8);
        tp.st((View) this.v, TextUtils.isEmpty(str2) ? 8 : 0);
        if (!TextUtils.isEmpty(str)) {
            tp.st(this.lg, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            tp.st(this.v, str2);
        }
        View view = this.m;
        if (view != null) {
            view.setEnabled(z3);
            this.m.setClickable(z3);
        }
    }

    @Override // com.byazt.cl.st
    public void st(String str, String str2, boolean z) {
        boolean z2 = !TextUtils.isEmpty(str);
        boolean z3 = !TextUtils.isEmpty(str2);
        boolean z4 = z2 && z3;
        tp.st(this.ax, (z2 || z3) ? 0 : 4);
        tp.st(this.ek, z2 ? 0 : 8);
        tp.st(this.f, z3 ? 0 : 8);
        tp.st(this.iy, z4 ? 0 : 8);
        tp.st((View) this.e, !TextUtils.isEmpty(str) ? 0 : 8);
        tp.st((View) this.q, TextUtils.isEmpty(str2) ? 8 : 0);
        if (!TextUtils.isEmpty(str)) {
            tp.st(this.e, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            tp.st(this.q, str2);
        }
        View view = this.m;
        if (view != null) {
            view.setEnabled(z);
            this.m.setClickable(z);
        }
    }

    @Override // com.byazt.cl.st
    public void st() {
        View view = this.m;
        if (view != null) {
            view.performClick();
        }
    }
}
