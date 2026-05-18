package com.bytedance.sdk.openadsdk.core.activity.base;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.internal.view.SupportMenu;
import com.byazt.ar.BaseLandingPageActivity;
import com.byazt.hd.ab;
import com.byazt.hd.i;
import com.byazt.hv.dm;
import com.byazt.iv.j;
import com.byazt.iv.tp;
import com.byazt.jmo.l;
import com.byazt.jmo.st;
import com.byazt.ka.TTProgressBar;
import com.byazt.ld.ix;
import com.byazt.pv.k;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.tz.TTViewStub;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTWebPageActivity extends BaseLandingPageActivity implements ab.st {
    private static final String by = "TTWebPageActivity";
    private final ab gu = new ab(Looper.getMainLooper(), this);
    private ImageView j;
    private int tp;
    private boolean uh;
    private boolean yq;
    private int zw;

    private boolean ax() {
        return this.yq || this.uh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!ax() || this.gu.hasMessages(10)) {
            return;
        }
        this.gu.sendEmptyMessageDelayed(10, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ek() {
        if (ax()) {
            this.gu.removeMessages(10);
        }
    }

    private void sl() {
        TTViewStub tTViewStub;
        this.uh = s.q(this.ut);
        boolean z = s.f(this.ut) && !k.l;
        this.yq = z;
        if (this.uh) {
            if (!k.k) {
                this.yq = false;
            } else if (z) {
                this.uh = false;
            }
        }
        if (this.yq || this.uh) {
            TTViewStub tTViewStub2 = this.dm;
            if (tTViewStub2 != null) {
                tTViewStub2.setVisibility(0);
            }
            this.j = (ImageView) findViewById(2114387843);
            return;
        }
        zw zwVar = this.ut;
        if (zwVar != null && zwVar.ax()) {
            TTViewStub tTViewStub3 = this.re;
            if (tTViewStub3 != null) {
                tTViewStub3.setVisibility(8);
            }
            TTViewStub tTViewStub4 = this.mi;
            if (tTViewStub4 != null) {
                tTViewStub4.setVisibility(8);
                return;
            }
            return;
        }
        int z2 = dm.iy().z();
        if (z2 != 0) {
            if (z2 == 1 && (tTViewStub = this.mi) != null) {
                tTViewStub.setVisibility(0);
                return;
            }
            return;
        }
        TTViewStub tTViewStub5 = this.re;
        if (tTViewStub5 != null) {
            tTViewStub5.setVisibility(0);
        }
    }

    private void t() {
        this.tp = 0;
        if (this.yq) {
            this.tp = k.st;
        } else if (this.uh && !k.k) {
            this.tp = s.ax(this.ut);
        }
        ix(this.tp);
        if (this.tp > 0 && !this.gu.hasMessages(10)) {
            if (this.yq) {
                this.gu.sendEmptyMessageDelayed(10, 1000L);
            } else if (this.uh) {
                this.gu.sendEmptyMessageDelayed(10, 1000L);
            }
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void eb() {
        sl();
        boolean ax = ax();
        st(new ix.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.1
            @Override // com.byazt.ld.ix.st
            public void ix() {
                TTWebPageActivity.this.e();
            }

            @Override // com.byazt.ld.ix.st
            public void st() {
                TTWebPageActivity.this.ek();
            }

            @Override // com.byazt.ld.ix.st
            public void st(int i, String str, boolean z) {
                TTWebPageActivity.this.e();
            }
        }, !ax);
        if (ax) {
            t();
        }
        ix();
        st(false);
    }

    public int m() {
        return -1;
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public View mi() {
        Activity activity = this.eb;
        if (activity == null) {
            return null;
        }
        Resources resources = activity.getResources();
        LinearLayout v = v();
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        v.setOrientation(1);
        v.setLayoutParams(layoutParams);
        TTViewStub tTViewStub = new TTViewStub(this.eb, new com.byazt.jmo.ix());
        this.re = tTViewStub;
        tTViewStub.setId(2114387770);
        v.addView(this.re, new LinearLayout.LayoutParams(-1, -2));
        TTViewStub tTViewStub2 = new TTViewStub(this.eb, new l());
        this.mi = tTViewStub2;
        tTViewStub2.setId(2114387792);
        v.addView(this.mi, new LinearLayout.LayoutParams(-1, -2));
        TTViewStub tTViewStub3 = new TTViewStub(this.eb, new com.byazt.jmo.k());
        this.dm = tTViewStub3;
        tTViewStub3.setId(2114387933);
        v.addView(this.dm, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(this.eb);
        v.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        SSWebView sSWebView = new SSWebView(this.eb);
        this.i = sSWebView;
        sSWebView.setMaterialMeta(j.st(this.ut));
        this.i.setId(2114387733);
        this.i.setLayoutParams(new FrameLayout.LayoutParams(-1, m()));
        frameLayout.addView(this.i);
        TTViewStub tTViewStub4 = new TTViewStub(this.eb, new st());
        this.lg = tTViewStub4;
        tTViewStub4.setId(2114387956);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        layoutParams2.gravity = 81;
        frameLayout.addView(this.lg, layoutParams2);
        TTProgressBar tTProgressBar = new TTProgressBar(this.eb, null, R.style.Widget.ProgressBar.Horizontal);
        this.x = tTProgressBar;
        tTProgressBar.setId(2114387922);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()));
        layoutParams3.gravity = 49;
        this.x.setLayoutParams(layoutParams3);
        this.x.setProgress(1);
        this.x.setProgressDrawable(i.l(this.eb, "tt_browser_progress_style"));
        frameLayout.addView(this.x);
        return v;
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.byazt.xj.ix.st().ix(this.ut);
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ek();
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        e();
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void re() {
        super.re();
        com.byazt.xj.ix.st().st(this.ut);
    }

    public LinearLayout v() {
        return new LinearLayout(this.eb);
    }

    private void ix(int i) {
        if (i <= 0) {
            if (this.yq) {
                tp.st(this.e, "领取成功");
                return;
            } else {
                if (this.uh) {
                    tp.st((View) this.j, 8);
                    tp.st(this.e, "恭喜你！福利已领取");
                    return;
                }
                return;
            }
        }
        if (this.yq) {
            tp.st(this.e, i + "s后可领取奖励");
            return;
        }
        if (this.uh) {
            SpannableString spannableString = new SpannableString("浏览 " + i + "秒 获得更多福利");
            spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), spannableString.length() + (-4), spannableString.length(), 17);
            tp.st(this.e, spannableString);
        }
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what == 10 && ax()) {
            int i = this.zw + 1;
            this.zw = i;
            if (this.yq) {
                k.ix = i;
            }
            int max = Math.max(0, this.tp - i);
            ix(max);
            if (max <= 0 && this.uh) {
                k.k = true;
            }
            this.gu.sendEmptyMessageDelayed(10, 1000L);
        }
    }
}
