package com.bytedance.sdk.openadsdk.core.activity.base;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.byazt.ar.BaseLandingPageActivity;
import com.byazt.gx.m;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.hv.dm;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.jm.eb;
import com.byazt.ld.ix;
import com.byazt.ow.ix;
import com.byazt.ow.k;
import com.byazt.pq.l;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.tz.TTViewStub;
import com.byazt.xh.st;
import com.byazt.zc.mi;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.x;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTNativePageActivity extends BaseLandingPageActivity implements ab.st {
    private static WeakReference<l> by;

    /* renamed from: a, reason: collision with root package name */
    private FrameLayout f3955a;
    private boolean an;
    private boolean b;
    private FrameLayout gu;
    private TTViewStub j;
    private boolean ja;
    private st jz;
    private int nh;
    private ix oj;
    private long px;
    private k rt;
    private int s;
    private ImageView tp;
    private TTViewStub uh;
    private TTViewStub yq;
    private mi zw;
    private boolean sp = true;
    private final ab au = new ab(Looper.getMainLooper(), this);

    private void ax() {
        this.px = System.currentTimeMillis();
        mi miVar = new mi(this.ut);
        this.zw = miVar;
        miVar.st(true);
        this.zw.st();
        if (!m.dm(this.ut)) {
            e();
            return;
        }
        st stVar = new st(this, this.gu, this.zw, this.ut, this.l, this.k, ek());
        this.jz = stVar;
        stVar.st(new com.byazt.emq.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.4
            @Override // com.byazt.emq.st
            public void st(View view) {
            }

            @Override // com.byazt.emq.st
            public void st(int i) {
                TTNativePageActivity.this.ix(i);
            }
        });
        this.jz.st();
    }

    private void e() {
        com.byazt.rk.st wy = this.ut.wy();
        if (wy == null) {
            return;
        }
        int k = wy.k();
        if (k == 2) {
            k kVar = new k(this.eb, this.gu, this.zw, this.ut, this.l, this.k);
            this.rt = kVar;
            kVar.sl();
            return;
        }
        if (k == 3) {
            ix ixVar = new ix(this.eb, this.gu, this.zw, this.ut, this.l, this.k);
            this.oj = ixVar;
            ixVar.ix(false);
            this.oj.sl();
            if (TextUtils.equals(wy.st(), "3")) {
                return;
            }
            final ImageView imageView = new ImageView(this.eb);
            float l = tp.l(this.eb, 18.0f);
            float l2 = tp.l(this.eb, 18.0f);
            int i = (int) l;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
            layoutParams.gravity = 53;
            int i2 = (int) l2;
            layoutParams.setMargins(i2, i2, i2, i2);
            this.f3955a.addView(imageView, layoutParams);
            i.st((Context) this.eb, "tt_unmute", imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.b = !r3.b;
                    TTNativePageActivity tTNativePageActivity = TTNativePageActivity.this;
                    i.st((Context) tTNativePageActivity.eb, tTNativePageActivity.b ? "tt_mute" : "tt_unmute", imageView);
                    TTNativePageActivity.this.oj.l(TTNativePageActivity.this.b);
                }
            });
        }
    }

    private com.byazt.wy.st ek() {
        String stringExtra = getIntent().getStringExtra("multi_process_data");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        try {
            return com.byazt.wy.st.st(new JSONObject(stringExtra));
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    private boolean f() {
        return zw.l(this.ut);
    }

    private boolean iy() {
        return this.ja || this.an;
    }

    private void l(int i) {
        if (i <= 0) {
            if (this.ja) {
                tp.st(this.e, "领取成功");
                return;
            } else {
                if (this.an) {
                    tp.st((View) this.tp, 8);
                    tp.st(this.e, "恭喜你！福利已领取");
                    return;
                }
                return;
            }
        }
        if (this.ja) {
            tp.st(this.e, i + "s后可领取奖励");
            return;
        }
        if (this.an) {
            SpannableString spannableString = new SpannableString("浏览 " + i + "秒 获得更多福利");
            spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), spannableString.length() + (-4), spannableString.length(), 17);
            tp.st(this.e, spannableString);
        }
    }

    private void q() {
        this.nh = 0;
        if (this.ja) {
            this.nh = com.byazt.pv.k.st;
        } else if (this.an && !com.byazt.pv.k.k) {
            this.nh = s.ax(this.ut);
        }
        l(this.nh);
        if (this.nh > 0 && !this.au.hasMessages(10)) {
            if (this.ja) {
                this.au.sendEmptyMessageDelayed(10, 1000L);
            } else if (this.an) {
                this.au.sendEmptyMessageDelayed(10, 1000L);
            }
        }
    }

    private void sl() {
        zw zwVar = this.ut;
        if (zwVar == null || zwVar.wy() == null || this.ut.wy().k() != 3) {
            return;
        }
        com.byazt.xj.ix.st().st(this.ut);
    }

    private void t() {
        this.an = s.q(this.ut);
        boolean f = s.f(this.ut);
        this.ja = f;
        if (this.an) {
            if (!com.byazt.pv.k.k) {
                this.ja = false;
            } else if (f) {
                this.an = false;
            }
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void eb() {
        TTViewStub tTViewStub;
        this.f3955a = (FrameLayout) findViewById(2114387634);
        this.gu = (FrameLayout) findViewById(2114387720);
        this.lg = (TTViewStub) findViewById(2114387956);
        this.j = (TTViewStub) findViewById(2114387770);
        this.yq = (TTViewStub) findViewById(2114387792);
        this.uh = (TTViewStub) findViewById(2114387933);
        t();
        zw zwVar = this.ut;
        if (zwVar != null && zwVar.vc() != null) {
            this.ut.vc().st("landing_page");
        }
        if (this.ja || this.an) {
            TTViewStub tTViewStub2 = this.uh;
            if (tTViewStub2 != null) {
                tTViewStub2.setVisibility(0);
            }
            this.tp = (ImageView) findViewById(2114387843);
        } else {
            int z = dm.iy().z();
            if (z == 0) {
                TTViewStub tTViewStub3 = this.j;
                if (tTViewStub3 != null) {
                    tTViewStub3.setVisibility(0);
                }
            } else if (z == 1 && (tTViewStub = this.yq) != null) {
                tTViewStub.setVisibility(0);
            }
        }
        ImageView imageView = (ImageView) findViewById(2114387705);
        this.ax = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.finish();
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(2114387704);
        this.ek = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.finish();
                }
            });
        }
        this.e = (TextView) findViewById(2114387952);
        this.iy = (TextView) findViewById(2114387627);
        TextView textView = this.e;
        if (textView != null && !this.ja && !this.an) {
            textView.setText(TextUtils.isEmpty(this.t) ? i.st(this.eb, "tt_web_title_default") : this.t);
        }
        TextView textView2 = this.iy;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.st(new ix.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.3.1
                        @Override // com.byazt.ld.ix.st
                        public void ix() {
                            TTNativePageActivity.this.v();
                        }

                        @Override // com.byazt.ld.ix.st
                        public void st() {
                            TTNativePageActivity.this.m();
                        }

                        @Override // com.byazt.ld.ix.st
                        public void st(int i, String str, boolean z2) {
                            TTNativePageActivity.this.v();
                        }
                    });
                }
            });
        }
        ax();
        st(4);
        if (this.ja || this.an) {
            q();
        }
    }

    public void m() {
        if (iy()) {
            this.au.removeMessages(10);
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public View mi() {
        return eb.by(this.eb);
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        try {
            if (getWindow() != null && (viewGroup = (ViewGroup) getWindow().getDecorView()) != null) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        st stVar = this.jz;
        if (stVar != null) {
            stVar.k();
        }
        com.byazt.ow.ix ixVar = this.oj;
        if (ixVar != null) {
            ixVar.ek();
        }
        mi miVar = this.zw;
        if (miVar != null) {
            miVar.k();
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        st stVar = this.jz;
        if (stVar != null) {
            stVar.ix();
        }
        m();
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mi miVar = this.zw;
        if (miVar != null) {
            miVar.l();
        }
        v();
        st stVar = this.jz;
        if (stVar != null) {
            stVar.l();
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        mi miVar = this.zw;
        if (miVar != null) {
            miVar.st(0);
        }
        if (this.sp) {
            this.sp = false;
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.px);
                jSONObject.put(TtmlNode.END, System.currentTimeMillis());
                com.byazt.agh.st.st(jSONObject, this.ut);
            } catch (JSONException e) {
                ax.st(e);
            }
            com.byazt.zc.k.st(this.ut, x.dh, "agg_stay_page", new com.byazt.ao.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.6
                @Override // com.byazt.ao.st
                public void st(JSONObject jSONObject2) throws JSONException {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
                }
            });
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void re() {
        com.byazt.zc.k.st(this.ut, getClass().getName());
        sl();
    }

    public void v() {
        if (!iy() || this.au.hasMessages(10)) {
            return;
        }
        this.au.sendEmptyMessageDelayed(10, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(int i) {
        WeakReference<l> weakReference;
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        if (!intent.getBooleanExtra("is_replace_dialog", false) || (weakReference = by) == null || weakReference.get() == null) {
            Intent intent2 = (zw.ix(this.ut) && uh.mi(this.ut)) ? new Intent(this, (Class<?>) TTVideoWebPageActivity.class) : new Intent(this, (Class<?>) TTWebPageActivity.class);
            intent2.putExtras(intent);
            try {
                com.byazt.hd.ix.st(this.eb, intent2, null);
            } catch (Throwable th) {
                ax.ix("TTNativePageActivity", th);
            }
        } else {
            by.get().st(false);
            by.get().st(uh.i(this.ut), false);
            by = null;
        }
        finish();
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void st(Bundle bundle) {
        setRequestedOrientation(1);
        getWindow().addFlags(1024);
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void st(int i) {
        if (f()) {
            tp.st((View) this.ek, 4);
        } else {
            if (this.ek == null || !f()) {
                return;
            }
            tp.st((View) this.ek, i);
        }
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what == 10 && iy()) {
            int i = this.s + 1;
            this.s = i;
            if (this.ja) {
                com.byazt.pv.k.ix = i;
            }
            int max = Math.max(0, this.nh - i);
            l(max);
            if (max <= 0 && this.an) {
                com.byazt.pv.k.k = true;
            }
            this.au.sendEmptyMessageDelayed(10, 1000L);
        }
    }

    public static void st(l lVar) {
        by = new WeakReference<>(lVar);
    }
}
