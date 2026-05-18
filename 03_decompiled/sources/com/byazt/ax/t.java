package com.byazt.ax;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.byazt.ax.l;
import com.byazt.hv.jf;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t extends l {
    public boolean dm;
    public JSONObject eb;
    public com.byazt.sfz.mi k;
    public Window l;
    public volatile boolean mi;
    public com.byazt.gx.dm re;

    public t(Activity activity, JSONObject jSONObject, com.byazt.sfz.mi miVar) {
        super(activity);
        this.l = activity == null ? null : activity.getWindow();
        this.eb = jSONObject;
        this.k = miVar;
        this.re = new com.byazt.gx.dm(activity);
    }

    private void eb() {
        if (this.l != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            this.l.setBackgroundDrawable(gradientDrawable);
            WindowManager.LayoutParams attributes = this.l.getAttributes();
            attributes.alpha = 1.0f;
            this.l.setAttributes(attributes);
        }
    }

    private void mi() {
        JSONObject jSONObject = this.eb;
        if (jSONObject == null) {
            return;
        }
        st(jSONObject.optString("app_name"));
        eb(this.eb.optString("app_version"));
        re(this.eb.optString("reg_number"));
        mi(this.eb.optString("reg_url"));
        ix(this.eb.optString("icon_url"));
        dm(this.eb.optString("developer_name"));
        st(this.eb.optInt("score"));
        st(this.eb.optJSONArray("creative_tags"));
        k(this.eb.optString("description"));
    }

    private void re() {
        JSONObject jSONObject = this.eb;
        if (jSONObject == null || this.k == null) {
            return;
        }
        JSONObject st = com.byazt.gx.m.st(jSONObject.remove("ugen_url").toString(), this.eb.remove("ugen_md5").toString(), (com.byazt.gx.l) null);
        if (st == null) {
            this.k.st(11, "uegnTemplate is empty");
            this.mi = true;
        } else {
            final FrameLayout frameLayout = new FrameLayout(this.st);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.re.st(st, this.eb, new com.byazt.sfz.mi() { // from class: com.byazt.ax.t.1
                @Override // com.byazt.sfz.mi
                public void st(int i, String str) {
                    t.this.mi = true;
                    if (t.this.k != null) {
                        FrameLayout frameLayout2 = frameLayout;
                        if (frameLayout2 != null) {
                            frameLayout2.removeAllViews();
                        }
                        t.this.k.st(i, str);
                    }
                }

                @Override // com.byazt.sfz.mi
                public void st(com.byazt.lr.l<View> lVar) {
                    t.this.mi = false;
                    if (t.this.k != null) {
                        t.this.k.st(null);
                    }
                    frameLayout.addView(lVar.lg(), new FrameLayout.LayoutParams(lVar.y(), lVar.vr()));
                    t.this.setContentView(frameLayout);
                }
            });
        }
    }

    @Override // com.byazt.ax.l
    public void ix() {
    }

    @Override // com.byazt.ax.l
    public void l() {
        if (this.dm) {
            super.l();
        }
    }

    @Override // com.byazt.ax.l, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.byazt.ax.l, android.app.Dialog
    public void show() {
        super.show();
        if (this.mi) {
            hide();
            dismiss();
        }
    }

    public void ix(l.st stVar) {
        super.st(stVar);
        com.byazt.gx.dm dmVar = this.re;
        if (dmVar != null) {
            dmVar.st(stVar);
        }
    }

    @Override // com.byazt.ax.l
    public void st() {
        if (this.st == null) {
            this.st = jf.getContext();
        }
        if (this.st.getResources().getConfiguration().orientation != 1) {
            this.dm = true;
            super.st();
            super.ix();
            mi();
            return;
        }
        eb();
        re();
    }
}
