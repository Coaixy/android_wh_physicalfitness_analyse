package com.byazt.hv;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.hd.ab;
import com.byazt.iv.st;
import com.byazt.tmb.zw;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 26, 27})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class EmptyView extends View implements ab.st {
    public String ax;
    public List<View> dm;
    public boolean e;
    public View eb;
    public boolean ek;
    public int f;
    public volatile boolean ix;
    public final AtomicBoolean iy;
    public st k;
    public volatile boolean l;
    public int lg;
    public final Handler m;
    public List<View> mi;
    public boolean q;
    public List<View> re;
    public int sl;
    public st.ix st;
    public zw t;
    public final AtomicBoolean v;

    @com.byazt.od.st(st = {0, 1, 26, 2221})
    public static final class ix implements st {
        public final st st;

        public ix(st stVar) {
            this.st = stVar;
        }

        @Override // com.byazt.hv.EmptyView.st
        public void ix() {
            if (this.st != null) {
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.EmptyView.ix.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ix.this.st.ix();
                    }
                });
            }
        }

        @Override // com.byazt.hv.EmptyView.st
        public void st(final boolean z) {
            if (this.st != null) {
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.EmptyView.ix.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ix.this.st.st(z);
                    }
                });
            }
        }

        @Override // com.byazt.hv.EmptyView.st
        public void st() {
            if (this.st != null) {
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.EmptyView.ix.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ix.this.st.st();
                    }
                });
            }
        }

        @Override // com.byazt.hv.EmptyView.st
        public void st(final View view, final Map<String, Object> map) {
            if (this.st != null) {
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.EmptyView.ix.4
                    @Override // java.lang.Runnable
                    public void run() {
                        ix.this.st.st(view, map);
                    }
                });
            }
        }
    }

    public interface st {
        void ix();

        void st();

        void st(View view, Map<String, Object> map);

        void st(boolean z);
    }

    public EmptyView(Context context, View view) {
        super(jf.getContext());
        this.l = true;
        this.v = new AtomicBoolean(true);
        this.sl = 1000;
        this.ek = false;
        this.e = false;
        this.iy = new AtomicBoolean(false);
        this.f = 0;
        this.q = false;
        this.st = new st.ix() { // from class: com.byazt.hv.EmptyView.5
            @Override // com.byazt.iv.st.ix
            public void ix() {
                if (!dm.iy().wy() && EmptyView.this.q) {
                    EmptyView.this.q = false;
                    if (EmptyView.this.t == null || !EmptyView.this.re()) {
                        return;
                    }
                    com.byazt.zu.st.ix(EmptyView.this.t.st(), 1);
                }
            }

            @Override // com.byazt.iv.st.ix
            public void st() {
                if (dm.iy().wy() || EmptyView.this.q || !vr.ix(EmptyView.this.eb, 20, EmptyView.this.lg)) {
                    return;
                }
                EmptyView.this.q = true;
                if (EmptyView.this.t == null || !EmptyView.this.re()) {
                    return;
                }
                com.byazt.zu.st.st(EmptyView.this.t.st(), 1);
            }
        };
        this.eb = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.m = new com.byazt.hd.ab(com.byazt.nf.mi.ix(), this);
        this.ek = jf.ix().tv();
        this.e = jf.ix().td();
    }

    public static /* synthetic */ int l(EmptyView emptyView) {
        int i = emptyView.f;
        emptyView.f = i + 1;
        return i;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.iy.set(false);
        k();
        if (this.ek) {
            st("checkWhenAddToWindow");
        }
        ix();
        dm.iy().k().st(this.st);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.iy.set(false);
        eb();
        l();
        if (this.q) {
            this.q = false;
            if (this.t != null && re()) {
                com.byazt.zu.st.ix(this.t.st(), 0);
            }
        }
        dm.iy().k().ix(this.st);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        st stVar = this.k;
        if (stVar != null) {
            stVar.st(z);
        }
    }

    public void setAdType(int i) {
        this.lg = i;
    }

    public void setCallback(st stVar) {
        this.k = new ix(stVar);
    }

    public void setNeedCheckingShow(final boolean z) {
        this.iy.set(false);
        this.m.post(new Runnable() { // from class: com.byazt.hv.EmptyView.4
            @Override // java.lang.Runnable
            public void run() {
                EmptyView.this.l = z;
                if (!z && EmptyView.this.ix) {
                    EmptyView.this.eb();
                } else {
                    if (!z || EmptyView.this.ix) {
                        return;
                    }
                    EmptyView.this.k();
                }
            }
        });
    }

    public void setRefClickViews(List<View> list) {
        this.re = list;
    }

    public void setRefCreativeViews(List<View> list) {
        this.mi = list;
    }

    public void setRefDirectDownloadViews(List<View> list) {
        this.dm = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb() {
        this.m.post(new Runnable() { // from class: com.byazt.hv.EmptyView.3
            @Override // java.lang.Runnable
            public void run() {
                EmptyView.this.ix = false;
                EmptyView.this.m.removeMessages(1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.m.post(new Runnable() { // from class: com.byazt.hv.EmptyView.1
            @Override // java.lang.Runnable
            public void run() {
                if (!EmptyView.this.l || EmptyView.this.ix) {
                    return;
                }
                EmptyView.this.ix = true;
                EmptyView.l(EmptyView.this);
                Message obtain = Message.obtain();
                obtain.what = 1;
                EmptyView.this.m.handleMessage(obtain);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean re() {
        int i = this.lg;
        return i == 1 || i == 5 || i == 9;
    }

    private void ix() {
        st stVar;
        if (!this.v.getAndSet(false) || (stVar = this.k) == null) {
            return;
        }
        stVar.st();
    }

    private void l() {
        st stVar;
        if (this.v.getAndSet(true) || (stVar = this.k) == null) {
            return;
        }
        stVar.ix();
    }

    public void st() {
        st(this.re, (com.byazt.rv.k) null);
        st(this.mi, (com.byazt.rv.k) null);
        st(this.dm, (com.byazt.rv.k) null);
    }

    public void st(List<View> list, com.byazt.rv.k kVar) {
        if (com.byazt.hd.sl.ix(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(kVar);
                    view.setOnTouchListener(kVar);
                }
            }
        }
    }

    public void st(final String str) {
        this.m.post(new Runnable() { // from class: com.byazt.hv.EmptyView.2
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.equals(str, "checkWhenClicked")) {
                    if (!EmptyView.this.l) {
                        EmptyView.this.st(8, (String) null);
                    }
                    if (!EmptyView.this.ix) {
                        EmptyView.this.st(EmptyView.this.iy.get() ? 10 : 9, (String) null);
                    }
                }
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = str;
                EmptyView.this.m.handleMessage(obtain);
            }
        });
    }

    public void st(zw zwVar, String str) {
        this.t = zwVar;
        this.ax = str;
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        int i;
        boolean z = this.ek || this.e;
        Object obj = message.obj;
        boolean z2 = (obj instanceof String) && (TextUtils.equals("checkWhenAddToWindow", obj.toString()) || TextUtils.equals("checkWhenClicked", message.obj.toString()));
        if (message.what != 1) {
            return;
        }
        if (this.ix || (z && z2)) {
            String str = null;
            if (!z) {
                if (vr.ix(this.eb, 20, this.lg)) {
                    eb();
                    if (!this.q) {
                        this.q = true;
                        if (this.t != null && re()) {
                            com.byazt.zu.st.st(this.t.st(), 0);
                        }
                    }
                    st stVar = this.k;
                    if (stVar != null) {
                        stVar.st(this.eb, null);
                        return;
                    }
                    return;
                }
                this.m.sendEmptyMessageDelayed(1, this.sl);
                return;
            }
            try {
                i = vr.st(this.eb, 20, this.lg);
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
                str = th.getMessage();
                i = 7;
            }
            if (i == 0) {
                eb();
                if (!this.q) {
                    this.q = true;
                    if (this.t != null && re()) {
                        com.byazt.zu.st.st(this.t.st(), 0);
                    }
                }
                if (this.k != null && !this.iy.get()) {
                    this.iy.set(true);
                    this.k.st(this.eb, st(z2, message));
                }
            } else if (!z2) {
                this.m.sendEmptyMessageDelayed(1, this.sl);
            }
            Object obj2 = message.obj;
            if ((obj2 instanceof String) && TextUtils.equals("checkWhenClicked", obj2.toString())) {
                st(i, str);
            }
        }
    }

    public EmptyView(Context context, View view, int i) {
        this(context, view);
        this.sl = i;
    }

    private Map<String, Object> st(boolean z, Message message) {
        if (!z) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (TextUtils.equals("checkWhenAddToWindow", message.obj.toString())) {
            hashMap.put("show_send_type", 2);
        } else if (TextUtils.equals("checkWhenClicked", message.obj.toString())) {
            hashMap.put("show_send_type", 1);
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, String str) {
        HashMap hashMap = new HashMap();
        if (i == 0) {
            hashMap.put("is_success", Boolean.TRUE);
        } else {
            hashMap.put("is_success", Boolean.FALSE);
            if (i != 7) {
                str = vr.st(i);
            }
            hashMap.put("error_code", Integer.valueOf(i));
            hashMap.put("error_message", str);
        }
        hashMap.put("checking_cnt", Integer.valueOf(this.f));
        com.byazt.zc.k.st(this.t, this.ax, hashMap);
    }
}
