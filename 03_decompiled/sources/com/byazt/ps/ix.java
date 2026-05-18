package com.byazt.ps;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.byazt.dn.re;
import com.byazt.hd.ax;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.pvb.e;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.byazt.rd.ix;
import com.byazt.sfz.eb;
import com.byazt.tmb.gh;
import com.byazt.tmb.zw;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 79, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix {
    public AtomicBoolean ax;
    public Activity dm;
    public Map<String, Object> e;
    public String ek;
    public gh lg;
    public ek m;
    public zw mi;
    public String sl;
    public st t;
    public String v;

    public ix(Activity activity, zw zwVar) {
        this.t = new st(false, 0, "");
        this.ax = new AtomicBoolean(false);
        this.dm = activity;
        this.mi = zwVar;
    }

    public String dm() {
        return !TextUtils.isEmpty(this.ek) ? this.ek : st();
    }

    public void eb() {
    }

    public boolean ix() {
        return false;
    }

    public void k() {
    }

    public void l() {
    }

    public int mi() {
        return 0;
    }

    public boolean re() {
        return true;
    }

    public st st(m mVar) {
        return new st(false, 0, "");
    }

    public abstract String st();

    public st ix(m mVar) {
        return new st(false, 0, "");
    }

    public void k(String str) {
        this.v = str;
    }

    public void l(String str) {
        this.sl = str;
    }

    public void st(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        Map<String, Object> map2 = this.e;
        if (map2 == null) {
            this.e = map;
        } else {
            map2.putAll(map);
        }
    }

    public void ix(String str) {
        this.ek = str;
    }

    public void k(m mVar) {
        if (mVar != null) {
            mVar.st();
        }
    }

    public st l(final m mVar) {
        if (!re()) {
            return new st(false, 0, "");
        }
        final com.byazt.ax.re reVar = new com.byazt.ax.re(this.dm);
        st(reVar);
        final FrameLayout frameLayout = new FrameLayout(this.dm);
        reVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.byazt.ps.ix.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                ek ekVar = ix.this.m;
                if (ekVar != null) {
                    ekVar.st((f) null);
                }
            }
        });
        com.byazt.rk.st stVar = new com.byazt.rk.st();
        stVar.st(this.lg.k());
        stVar.ix(this.lg.eb());
        stVar.l(this.lg.k());
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        com.byazt.sfz.eb.st(stVar, new eb.st() { // from class: com.byazt.ps.ix.2
            @Override // com.byazt.sfz.eb.st
            public void st(JSONObject jSONObject) {
                if (ix.this.ax.get()) {
                    return;
                }
                if (jSONObject == null) {
                    ix.this.t = new st(false, 0, "");
                    countDownLatch.countDown();
                } else {
                    ix.this.st(reVar, frameLayout, mVar, jSONObject);
                    ix ixVar = ix.this;
                    ixVar.t = new st(true, ixVar.mi(), ix.this.lg.k(), reVar);
                    countDownLatch.countDown();
                }
            }
        });
        try {
            countDownLatch.await(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            ax.st(e);
        }
        this.ax.set(true);
        return this.t;
    }

    @com.byazt.od.st(st = {0, 1, 79, 29})
    public static class st {
        public int ix;
        public Dialog k;
        public String l;
        public boolean st;

        public st(boolean z, int i, String str, Dialog dialog) {
            this.st = z;
            this.ix = i;
            this.l = str;
            this.k = dialog;
        }

        public void eb() {
            Dialog dialog = this.k;
            if (dialog != null) {
                dialog.dismiss();
            }
        }

        public String ix() {
            return this.l;
        }

        public boolean k() {
            Dialog dialog = this.k;
            if (dialog == null) {
                return false;
            }
            return dialog.isShowing();
        }

        public boolean l() {
            return this.st;
        }

        public int st() {
            return this.ix;
        }

        public st(boolean z, int i, String str) {
            this(z, i, str, null);
        }
    }

    public void st(final com.byazt.ax.re reVar, final ViewGroup viewGroup, final m mVar, final JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = new JSONObject(dm());
        } catch (JSONException unused) {
            jSONObject2 = new JSONObject();
        }
        final View st2 = st(jSONObject, jSONObject2, new f() { // from class: com.byazt.ps.ix.3
            @Override // com.byazt.pvb.f
            public void st(com.byazt.lr.l lVar, String str, re.st stVar) {
            }

            @Override // com.byazt.pvb.f
            public void st(e eVar, f.ix ixVar, f.st stVar) {
                JSONObject l = eVar.l();
                if (l == null) {
                    return;
                }
                String optString = l.optString("type");
                JSONObject optJSONObject = jSONObject.optJSONObject("event_template");
                boolean optBoolean = l.optBoolean("uchain", false);
                if (optJSONObject != null && optBoolean && ix.this.mi != null) {
                    reVar.dismiss();
                    uh.z();
                    com.byazt.we.ix.INSTANCE.st(optJSONObject);
                    HashMap hashMap = new HashMap();
                    hashMap.put("reward_dialog_callback", mVar);
                    new ix.st(optString).st(ix.this.mi.cb()).st(hashMap).st().st();
                    return;
                }
                optString.hashCode();
                if (!optString.equals("exit_watch")) {
                    if (optString.equals("continue_watch")) {
                        reVar.dismiss();
                        ix.this.k(mVar);
                        return;
                    }
                    return;
                }
                reVar.dismiss();
                m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.ix();
                }
            }
        });
        if (st2 == null) {
            return;
        }
        this.dm.getWindow().getDecorView().post(new Runnable() { // from class: com.byazt.ps.ix.4
            @Override // java.lang.Runnable
            public void run() {
                ix.this.st(reVar, st2, viewGroup);
                viewGroup.addView(st2);
                reVar.st(viewGroup);
                reVar.show();
            }
        });
    }

    public ix(Activity activity, zw zwVar, gh ghVar) {
        this(activity, zwVar);
        this.lg = ghVar;
    }

    public void st(com.byazt.ax.re reVar) {
        reVar.getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }

    public View st(JSONObject jSONObject, JSONObject jSONObject2, f fVar) {
        ek ekVar = new ek(this.dm);
        this.m = ekVar;
        com.byazt.lr.l<View> st2 = ekVar.st(jSONObject);
        this.m.st(fVar);
        this.m.ix(jSONObject2);
        if (st2 == null) {
            return null;
        }
        return st2.lg();
    }

    public void st(Dialog dialog, final View view, final View view2) {
        if (dialog == null || view == null) {
            return;
        }
        if (this.mi.br() == 1) {
            WindowManager.LayoutParams attributes = dialog.getWindow().getAttributes();
            attributes.y = tp.l(this.dm, -20.0f);
            dialog.getWindow().setAttributes(attributes);
        }
        if (this.mi.br() == 2) {
            view.measure(0, 0);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, view.getMeasuredHeight()));
            view.setVisibility(4);
            view.post(new com.byazt.id.lg("scaleView") { // from class: com.byazt.ps.ix.5
                @Override // java.lang.Runnable
                public void run() {
                    view.setVisibility(0);
                    View view3 = view2;
                    if (view3 != null) {
                        float height = view3.getHeight();
                        if (view.getHeight() > height) {
                            float height2 = height / view.getHeight();
                            view.setScaleY(height2);
                            view.setScaleX(height2);
                            view.setPivotY(0.0f);
                        }
                    }
                }
            });
        }
    }
}
