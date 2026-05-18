package com.byazt.ed;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byazt.ewo.re;
import com.byazt.fg.ek;
import com.byazt.hd.ax;
import com.byazt.iv.by;
import com.byazt.iv.tp;
import com.byazt.rv.k;
import com.byazt.rv.l;
import com.byazt.tmb.m;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.byazt.ty.v;
import com.hihonor.adsdk.base.c;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1095, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends k implements com.byazt.qf.st, l {
    public volatile boolean eb;
    public boolean ix;
    public WeakReference<ViewGroup> k;
    public zw l;
    public View m;
    public int sl;
    public v st;
    public ek v;

    public st(zw zwVar, WeakReference<ViewGroup> weakReference) {
        super(null);
        this.eb = false;
        this.sl = Integer.MIN_VALUE;
        this.l = zwVar;
        this.k = weakReference;
    }

    private JSONObject k(View view) {
        return new JSONObject();
    }

    private void l(View view) {
        try {
            st(view, ((Integer) view.getTag()).intValue());
        } catch (ArrayIndexOutOfBoundsException e) {
            ax.st(e);
            e.getMessage();
        } catch (Exception e2) {
            ax.k("DynamicClickListener", e2.getMessage());
        }
    }

    @Override // com.byazt.qf.st
    public void ix(View view) {
        this.mi.st(view);
    }

    @Override // com.byazt.qf.st
    public void st(v vVar) {
        this.st = vVar;
    }

    private void ix() {
        WeakReference<ViewGroup> weakReference = this.k;
        if (weakReference == null || weakReference.get() == null || !by.st(this.k.get())) {
            return;
        }
        this.sl = 1;
        l(this.m);
    }

    @Override // com.byazt.qf.st
    public void st(boolean z, ek ekVar) {
        this.eb = true;
        this.ix = z;
        this.v = ekVar;
        WeakReference<ViewGroup> weakReference = this.k;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        by.st(this.k, this);
    }

    @Override // com.byazt.qf.st
    public void st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.sl = jSONObject.optInt("convertActionType", Integer.MIN_VALUE);
    }

    @Override // com.byazt.qf.st
    public void st(View view) {
        this.mi.ix(view);
    }

    @Override // com.byazt.rv.k
    public void st(View view, m mVar) {
        this.m = view;
        if (this.eb) {
            this.eb = false;
        } else {
            l(view);
        }
    }

    private void st(View view, int i) {
        CharSequence text;
        if (this.st != null) {
            if (this.ix && this.l != null) {
                re.k = true;
            }
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            View lg = this.mi.lg();
            if (lg != null) {
                int[] st = tp.st(lg);
                if (st != null) {
                    iArr = st;
                }
                int[] l = tp.l(lg);
                if (l != null) {
                    iArr2 = l;
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && text.toString().contains(c.g1.hnadsa)) {
                    jSONObject.put("is_compliant_download", true);
                }
                jSONObject.putOpt("convertActionType", Integer.valueOf(this.sl));
            } catch (Throwable unused) {
            }
            this.st.st(view, i, new x.st().k(this.mi.iy()).l(this.mi.f()).ix(this.mi.q()).st(this.mi.g()).ix(this.mi.ek()).st(this.mi.e()).st(iArr[0]).ix(iArr[1]).l(iArr2[0]).k(iArr2[1]).st(k(view)).l(String.valueOf(i)).ix(String.valueOf(view.getTag(2097610714))).st(String.valueOf(view.getTag(2097610715))).k(String.valueOf(view.getTag(2097610713))).st(this.mi.dm()).st(jSONObject).st(this.mi.t()).st(), -1);
        }
    }

    @Override // com.byazt.rv.l
    public void st() {
        ix();
        this.eb = false;
        ek ekVar = this.v;
        if (ekVar != null) {
            ekVar.eb();
        }
    }
}
