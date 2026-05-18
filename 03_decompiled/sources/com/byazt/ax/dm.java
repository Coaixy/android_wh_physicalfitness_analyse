package com.byazt.ax;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.ax.mi;
import com.byazt.hd.i;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm extends AlertDialog {
    public boolean dm;
    public String eb;
    public JSONObject ix;
    public mi.st k;
    public Context l;
    public com.byazt.sfz.mi mi;
    public com.byazt.gx.st re;
    public JSONObject st;

    public dm(String str, Context context, JSONObject jSONObject, JSONObject jSONObject2, com.byazt.sfz.mi miVar, zw zwVar) {
        super(context, i.mi(context, "tt_dialog_full"));
        this.mi = miVar;
        this.l = context;
        this.st = jSONObject;
        this.eb = str;
        this.ix = jSONObject2;
        this.re = new com.byazt.gx.st(context, zwVar);
    }

    private void ix() {
        if (this.st == null || this.ix == null || this.re == null) {
            return;
        }
        this.dm = false;
        final FrameLayout frameLayout = new FrameLayout(this.l);
        this.re.st(this.st, this.ix, new com.byazt.sfz.mi() { // from class: com.byazt.ax.dm.1
            @Override // com.byazt.sfz.mi
            public void st(int i, String str) {
                dm.this.dm = true;
                if (dm.this.mi != null) {
                    FrameLayout frameLayout2 = frameLayout;
                    if (frameLayout2 != null) {
                        frameLayout2.removeAllViews();
                    }
                    dm.this.mi.st(i, str);
                }
            }

            @Override // com.byazt.sfz.mi
            public void st(com.byazt.lr.l<View> lVar) {
                dm.this.dm = false;
                if (dm.this.mi != null) {
                    dm.this.mi.st(null);
                }
                frameLayout.addView(lVar.lg(), new FrameLayout.LayoutParams(lVar.y(), lVar.vr()));
                dm.this.setContentView(frameLayout);
            }
        });
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        mi.st stVar = this.k;
        if (stVar != null) {
            stVar.l(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ix();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (this.dm) {
            hide();
            dismiss();
        }
    }

    public String st() {
        return this.eb;
    }

    public void st(mi.st stVar) {
        this.k = stVar;
        com.byazt.gx.st stVar2 = this.re;
        if (stVar2 != null) {
            stVar2.st(stVar);
        }
    }

    public void st(com.byazt.sfz.mi miVar) {
        this.mi = miVar;
    }
}
