package com.byazt.ax;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.tz.TTViewStub;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ek {
    public TTViewStub dm;
    public ix eb;
    public TextView ix;
    public com.byazt.sq.ix k;
    public Context l;
    public View lg;
    public com.byazt.o.k mi;
    public boolean re = false;
    public View st;

    public interface ix {
        boolean m();

        void sl();
    }

    public enum st {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    private void k() {
        View view = this.st;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.l == null) {
            return;
        }
        k();
    }

    private void ix() {
        this.mi = null;
    }

    public void st(Context context, View view) {
        if (context == null || !(view instanceof ViewGroup)) {
            return;
        }
        this.lg = view;
        this.l = jf.getContext().getApplicationContext();
        try {
            this.dm = new TTViewStub(context, new com.byazt.sts.dm());
        } catch (Throwable unused) {
        }
    }

    private void st(Context context, View view, boolean z) {
        TTViewStub tTViewStub;
        if (context == null || view == null || (tTViewStub = this.dm) == null || tTViewStub.getParent() == null || this.st != null) {
            return;
        }
        this.dm.st();
        this.st = view.findViewById(2114387870);
        this.ix = (TextView) view.findViewById(2114387817);
        View findViewById = view.findViewById(2114387880);
        if (z) {
            findViewById.setClickable(true);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.ek.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ek.this.l();
                    if (ek.this.k != null) {
                        ek.this.k.st(st.START_VIDEO, (String) null);
                    }
                }
            });
        } else {
            findViewById.setOnClickListener(null);
            findViewById.setClickable(false);
        }
    }

    public void st(com.byazt.sq.ix ixVar, ix ixVar2) {
        this.eb = ixVar2;
        this.k = ixVar;
    }

    public boolean st(int i, com.byazt.o.k kVar, boolean z) {
        Context context = this.l;
        if (context != null && kVar != null) {
            try {
                st(context, this.lg, z);
                this.mi = kVar;
                if (i == 1 || i == 2) {
                    return st(i);
                }
                return true;
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
        return true;
    }

    private boolean st(int i) {
        ix ixVar;
        if (st() || this.re) {
            return true;
        }
        if (this.k != null && (ixVar = this.eb) != null) {
            if (ixVar.m()) {
                this.k.eb(null, null);
            }
            this.k.st(st.PAUSE_VIDEO, (String) null);
        }
        st(this.mi, true);
        return false;
    }

    public void st(boolean z) {
        if (z) {
            ix();
        }
        k();
    }

    public boolean st() {
        View view = this.st;
        return view != null && view.getVisibility() == 0;
    }

    private void st(com.byazt.o.k kVar, boolean z) {
        View view;
        String str;
        View view2;
        if (kVar == null || (view = this.st) == null || this.l == null || view.getVisibility() == 0) {
            return;
        }
        ix ixVar = this.eb;
        if (ixVar != null) {
            ixVar.sl();
        }
        int ceil = (int) Math.ceil((kVar.getSize() * 1.0d) / 1048576.0d);
        if (z) {
            str = i.st(this.l, "tt_video_without_wifi_tips") + ceil + i.st(this.l, "tt_video_bytesize_MB") + i.st(this.l, "tt_video_bytesize");
        } else {
            str = i.st(this.l, "tt_video_without_wifi_tips") + i.st(this.l, "tt_video_bytesize");
        }
        tp.st(this.st, 0);
        tp.st(this.ix, str);
        if (!tp.k(this.st) || (view2 = this.st) == null) {
            return;
        }
        view2.bringToFront();
    }
}
