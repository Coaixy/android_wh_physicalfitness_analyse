package com.byazt.fv;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.fv.st;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.tmb.s;
import com.byazt.tmb.y;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.byazt.xb.RewardFullBaseLayout;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 418, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements st {
    public int ax;
    public int dm;
    public boolean e;
    public TextView eb;
    public LinearLayout ek;
    public LinearLayout f;
    public TranslateAnimation g;
    public final st.InterfaceC0157st ix;
    public SmallSlideView iy;
    public l l;
    public int lg;
    public int m;
    public int mi;
    public LinearLayout q;
    public int re;
    public TextView sl;
    public TextView t;
    public int v;
    public final AtomicBoolean st = new AtomicBoolean(false);
    public boolean k = true;
    public boolean jf = false;
    public boolean i = false;
    public boolean p = false;

    @com.byazt.od.st(st = {0, 1, 418, 81})
    /* renamed from: com.byazt.fv.ix$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ix.this.ix.st().st(new RewardFullBaseLayout.st() { // from class: com.byazt.fv.ix.1.1
                @Override // com.byazt.xb.RewardFullBaseLayout.st
                public void st() {
                    k kVar = new k();
                    kVar.st = false;
                    kVar.l = true;
                    kVar.k = true;
                    ix.this.ix.st().st();
                    ix.this.ix.getActivity().st(3, kVar);
                }
            });
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ix.this.q.getLayoutParams();
            layoutParams.bottomMargin = -ix.this.q.getMeasuredHeight();
            ix.this.q.setLayoutParams(layoutParams);
            ix.this.q.setVisibility(0);
            ix.this.g = new TranslateAnimation(0.0f, 0.0f, 0.0f, -ix.this.q.getMeasuredHeight());
            ix.this.g.setDuration(300L);
            ix.this.g.setRepeatCount(3);
            ix.this.g.setRepeatMode(2);
            ix.this.g.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.fv.ix.1.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (ix.this.jf) {
                        ix.this.q.postDelayed(new Runnable() { // from class: com.byazt.fv.ix.1.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (ix.this.jf && ix.this.g != null) {
                                    ix.this.ix.st().getSceneFrameContainer().startAnimation(ix.this.g);
                                }
                            }
                        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    ix.this.iy.st();
                }
            });
            if (ix.this.g != null) {
                ix.this.ix.st().getSceneFrameContainer().startAnimation(ix.this.g);
            }
        }
    }

    public ix(st.InterfaceC0157st interfaceC0157st) {
        this.ix = interfaceC0157st;
    }

    private void m() {
        String str;
        this.mi = this.ix.eb() + (y.lg() / 1000);
        this.f = new LinearLayout(this.ix.getActivity());
        int l = tp.l(this.ix.getActivity(), 10.0f);
        this.f.setPadding(l, l, l, l);
        this.f.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#242424"));
        gradientDrawable.setCornerRadius(com.byazt.pep.st.ix().st(this.ix.getActivity(), 12.0f));
        this.f.setBackground(gradientDrawable);
        this.iy = new SmallSlideView(this.ix.getActivity());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(tp.l(this.ix.getActivity(), 80.0f), tp.l(this.ix.getActivity(), 80.0f));
        layoutParams.gravity = 17;
        this.f.addView(this.iy, layoutParams);
        TextView textView = new TextView(this.ix.getActivity());
        if (y.m() > 0) {
            str = "上滑继续观看\n提前" + y.m() + "秒领奖";
        } else {
            str = "上滑继续观看\n才能领奖哦";
        }
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setTextSize(2, 18.0f);
        this.f.addView(textView);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(tp.l(this.ix.getActivity(), 160.0f), tp.l(this.ix.getActivity(), 160.0f));
        layoutParams2.gravity = 17;
        this.ix.st().addView(this.f, layoutParams2);
        this.q = new LinearLayout(this.ix.getActivity());
        ImageView imageView = new ImageView(this.ix.getActivity());
        i.st((Context) this.ix.getActivity(), "tt_ic_back_light", imageView);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = tp.l(this.ix.getActivity(), 10.0f);
        layoutParams3.bottomMargin = tp.l(this.ix.getActivity(), 10.0f);
        this.q.addView(imageView, layoutParams3);
        this.ix.st().getSceneFrameContainer().setClipChildren(false);
        this.q.setVisibility(4);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.gravity = 80;
        this.ix.st().getSceneFrameContainer().addView(this.q, layoutParams4);
        this.jf = true;
        this.q.post(new AnonymousClass1());
    }

    public void dm() {
        int re = this.ix.re();
        String str = "继续看" + re + "秒可领取奖励";
        l lVar = this.l;
        if (lVar != null) {
            if (lVar.l() > 0) {
                if (re <= 0) {
                    str = "成功加速" + this.l.l() + "秒，奖励已下发";
                } else {
                    str = "加速成功！".concat(String.valueOf(str));
                }
            } else if (re <= 0) {
                lg();
                return;
            }
        }
        TextView textView = this.eb;
        if (textView != null) {
            textView.setText(str);
        }
        int i = this.re;
        if (i <= 0) {
            lg();
            return;
        }
        this.re = i - 1;
        TextView textView2 = this.eb;
        if (textView2 != null) {
            textView2.postDelayed(new Runnable() { // from class: com.byazt.fv.ix.3
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.dm();
                }
            }, 500L);
        }
    }

    public void lg() {
        TextView textView = this.eb;
        if (textView == null || textView.getParent() == null) {
            return;
        }
        ((ViewGroup) this.eb.getParent()).removeView(this.eb);
        this.eb = null;
    }

    @Override // com.byazt.fv.st
    public void mi() {
        int i;
        int i2;
        if (st(3)) {
            return;
        }
        if (this.mi > 0 && this.ix.eb() >= this.mi) {
            this.mi = 0;
            k kVar = new k();
            kVar.st = false;
            kVar.l = false;
            kVar.k = true;
            this.ix.getActivity().st(3, kVar);
        }
        if (this.sl != null && (i2 = this.dm) > 0) {
            this.dm = Math.max(0, i2 - 1);
            TextView textView = this.sl;
            StringBuilder sb = new StringBuilder();
            sb.append(this.dm);
            textView.setText(sb.toString());
            if (this.dm == 0) {
                k kVar2 = new k();
                kVar2.st = false;
                kVar2.l = false;
                kVar2.k = true;
                this.ix.getActivity().st(1, kVar2);
                re();
            }
        }
        if (this.sl != null) {
            if (y.t() == 1 && y.st(this.ix.l()) != 1 && !this.e && this.ix.lg() && this.ix.dm()) {
                k kVar3 = new k();
                kVar3.st = false;
                kVar3.l = false;
                kVar3.k = true;
                this.ix.getActivity().st(2, kVar3);
            }
            if (this.lg > 0 || this.ax > 0) {
                if (y.t() != 1) {
                    this.lg = Math.max(0, this.lg - 1);
                    TextView textView2 = this.sl;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.lg);
                    textView2.setText(sb2.toString());
                    if (this.lg == 0) {
                        k kVar4 = new k();
                        kVar4.st = false;
                        kVar4.l = false;
                        kVar4.k = true;
                        this.ix.getActivity().st(2, kVar4);
                        re();
                    }
                } else if (this.ix.lg()) {
                    int max = Math.max(0, this.ax - 1);
                    this.ax = max;
                    if (max == 0) {
                        re();
                    }
                } else {
                    this.lg = Math.max(0, this.lg - 1);
                    TextView textView3 = this.sl;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(this.lg);
                    textView3.setText(sb3.toString());
                    if (this.lg == 0) {
                        k kVar5 = new k();
                        kVar5.st = false;
                        kVar5.l = false;
                        kVar5.k = true;
                        this.ix.getActivity().st(2, kVar5);
                        re();
                    }
                }
            }
        }
        int i3 = this.v;
        if (i3 > 0) {
            int max2 = Math.max(0, i3 - 1);
            this.v = max2;
            if (max2 == 0) {
                this.ix.st(-1, this.m);
                return;
            }
            return;
        }
        if (this.sl == null || (i = this.m) <= 0) {
            return;
        }
        this.m = Math.max(0, i - 1);
        TextView textView4 = this.sl;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.m);
        textView4.setText(sb4.toString());
        if (this.m == 0) {
            re();
            this.sl = null;
            this.ix.v();
        }
    }

    @Override // com.byazt.fv.st
    public boolean eb() {
        return this.st.get();
    }

    @Override // com.byazt.fv.st
    public void re() {
        if (this.ek != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.fv.ix.4
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    ix.this.ek.removeAllViews();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            this.ek.startAnimation(alphaAnimation);
        }
    }

    @Override // com.byazt.fv.st
    public int ix() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.mi();
        }
        return 0;
    }

    @Override // com.byazt.fv.st
    public boolean k() {
        return this.l != null;
    }

    @Override // com.byazt.fv.st
    public void l() {
        if (y.t() == 1 && this.p && this.sl != null && this.t != null && !TextUtils.isEmpty(y.v())) {
            this.sl.setText("");
            this.t.setText(y.v());
            int sl = y.sl();
            this.ax = sl;
            if (sl == 0) {
                this.lg = 0;
                re();
            }
        }
        if (this.jf && st(3)) {
            SmallSlideView smallSlideView = this.iy;
            if (smallSlideView != null) {
                smallSlideView.ix();
            }
            TranslateAnimation translateAnimation = this.g;
            if (translateAnimation != null) {
                translateAnimation.cancel();
            }
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                this.ix.st().removeView(this.f);
            }
            LinearLayout linearLayout2 = this.q;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
                this.ix.st().getSceneFrameContainer().removeView(this.q);
            }
            this.ix.st().st();
            this.ix.st(3);
            this.jf = false;
        }
    }

    private void ix(final int i, int i2, int i3) {
        if (i == 1) {
            this.dm = i2;
        } else if (i == 2) {
            i2++;
            this.lg = i2;
        } else if (i == -1) {
            this.m = i2;
            if (i3 > 0) {
                this.v = i3;
                return;
            }
            this.v = 0;
        } else {
            i2 = 0;
        }
        LinearLayout linearLayout = this.ek;
        if (linearLayout == null) {
            LinearLayout linearLayout2 = new LinearLayout(this.ix.getActivity());
            this.ek = linearLayout2;
            linearLayout2.setBackgroundColor(Color.parseColor("#80161823"));
            this.ek.setOrientation(0);
            this.ek.setGravity(16);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            ((ViewGroup) this.ix.getActivity().getWindow().getDecorView()).addView(this.ek, layoutParams);
        } else {
            linearLayout.removeAllViews();
        }
        TextView textView = new TextView(this.ix.getActivity());
        this.sl = textView;
        textView.setTextColor(Color.parseColor("#FFBA33"));
        this.sl.setText(String.valueOf(i2));
        TextView textView2 = this.sl;
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        this.sl.setTextSize(2, 14.0f);
        this.ek.addView(this.sl);
        TextView textView3 = new TextView(this.ix.getActivity());
        this.t = textView3;
        textView3.setTextColor(-1);
        this.t.setTypeface(typeface);
        this.t.setSingleLine();
        this.t.setEllipsize(TextUtils.TruncateAt.END);
        this.t.setText(y.re(this.ix.l()));
        this.t.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.setMargins(tp.l(this.ix.getActivity(), 4.0f), 0, 0, 0);
        layoutParams2.weight = 1.0f;
        this.ek.addView(this.t, layoutParams2);
        TextView textView4 = new TextView(this.ix.getActivity());
        textView4.setText("取消");
        textView4.setTypeface(typeface);
        textView4.setTextSize(2, 13.0f);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fv.ix.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int i4 = i;
                ix.this.e = true;
                int i5 = i;
                if (i5 == 1) {
                    ix.this.dm = 0;
                } else if (i5 == 2) {
                    ix.this.lg = 0;
                    ix.this.ax = 0;
                } else if (i5 == -1) {
                    ix.this.m = 0;
                    i4 = 2;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", i4);
                } catch (JSONException unused) {
                }
                ax.st().st(ix.this.ix.l(), "stats_switch_tip_cancel", jSONObject);
                ix.this.re();
                ix.this.ix.m();
            }
        });
        this.ek.addView(textView4);
        this.ek.setPadding(tp.l(this.ix.getActivity(), 20.0f), tp.l(this.ix.getActivity(), 16.0f), tp.l(this.ix.getActivity(), 20.0f), tp.f(this.ix.getActivity()));
        this.ek.setClickable(false);
        if (i == 1) {
            this.i = true;
        } else if (i == 2) {
            this.p = true;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, tp.l(this.ix.getActivity(), 100.0f), 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        this.ek.startAnimation(translateAnimation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r2.remove(r0);
        r3.j(r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // com.byazt.fv.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(com.byazt.fv.l r6, int r7, com.byazt.fv.k r8) {
        /*
            r5 = this;
            com.byazt.fv.st$st r0 = r5.ix
            com.byazt.tmb.zw r0 = r0.l()
            r1 = 0
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: org.json.JSONException -> L37
            java.lang.String r0 = r0.mn()     // Catch: org.json.JSONException -> L37
            r2.<init>(r0)     // Catch: org.json.JSONException -> L37
            r0 = 0
        L11:
            int r3 = r2.length()     // Catch: org.json.JSONException -> L37
            if (r0 >= r3) goto L3b
            org.json.JSONObject r3 = r2.getJSONObject(r0)     // Catch: org.json.JSONException -> L37
            com.byazt.tmb.zw r3 = com.byazt.hv.st.st(r3)     // Catch: org.json.JSONException -> L37
            boolean r4 = r5.st(r3, r7)     // Catch: org.json.JSONException -> L37
            if (r4 == 0) goto L34
            r2.remove(r0)     // Catch: org.json.JSONException -> L31
            java.lang.String r0 = r2.toString()     // Catch: org.json.JSONException -> L31
            r3.j(r0)     // Catch: org.json.JSONException -> L31
            r1 = r3
            goto L3b
        L31:
            r0 = move-exception
            r1 = r3
            goto L38
        L34:
            int r0 = r0 + 1
            goto L11
        L37:
            r0 = move-exception
        L38:
            com.byazt.hd.ax.st(r0)
        L3b:
            if (r1 == 0) goto Lc2
            r0 = 1
            if (r7 != r0) goto L52
            if (r8 == 0) goto L52
            boolean r2 = r8.st
            if (r2 == 0) goto L52
            boolean r6 = r5.i
            if (r6 != 0) goto L51
            com.byazt.fv.st$st r6 = r5.ix
            int r8 = r8.ix
            r6.st(r7, r8)
        L51:
            return
        L52:
            r2 = 2
            if (r7 != r2) goto L67
            if (r8 == 0) goto L67
            boolean r2 = r8.st
            if (r2 == 0) goto L67
            boolean r6 = r5.p
            if (r6 != 0) goto L66
            com.byazt.fv.st$st r6 = r5.ix
            int r8 = r8.ix
            r6.st(r7, r8)
        L66:
            return
        L67:
            r2 = 3
            if (r7 != r2) goto L7c
            if (r8 == 0) goto L7c
            boolean r2 = r8.st
            if (r2 == 0) goto L7c
            boolean r6 = r5.jf
            if (r6 != 0) goto L7b
            com.byazt.fv.st$st r6 = r5.ix
            int r8 = r8.ix
            r6.st(r7, r8)
        L7b:
            return
        L7c:
            com.byazt.aq.st r7 = com.byazt.aq.st.st()
            java.lang.String r8 = ""
            java.lang.String r8 = com.byazt.iv.uh.st(r1, r8)
            com.byazt.cy.ix r7 = r7.st(r8)
            com.byazt.fv.st$st r8 = r5.ix
            boolean r8 = r8.ix()
            if (r8 == 0) goto La8
            com.byazt.vi.l r8 = new com.byazt.vi.l
            android.content.Context r2 = com.byazt.hv.jf.getContext()
            r8.<init>(r2, r1, r7)
            r8.st(r6)
            com.byazt.fv.st$st r6 = r5.ix
            com.byazt.ipt.TTBaseVideoActivity r6 = r6.getActivity()
            r8.st(r6)
            goto Lbd
        La8:
            com.byazt.vi.ix r8 = new com.byazt.vi.ix
            android.content.Context r2 = com.byazt.hv.jf.getContext()
            r8.<init>(r2, r1, r7)
            r8.st(r6)
            com.byazt.fv.st$st r6 = r5.ix
            com.byazt.ipt.TTBaseVideoActivity r6 = r6.getActivity()
            r8.st(r6)
        Lbd:
            java.util.concurrent.atomic.AtomicBoolean r6 = r5.st
            r6.set(r0)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.fv.ix.st(com.byazt.fv.l, int, com.byazt.fv.k):void");
    }

    private boolean st(zw zwVar, int i) {
        if (i != 1) {
            return i != 2 ? i == 3 && y.ix(zwVar, true) : y.st(zwVar, true);
        }
        return y.st(this.ix.ix(), zwVar, true);
    }

    @Override // com.byazt.fv.st
    public void st(l lVar) {
        this.l = lVar;
    }

    @Override // com.byazt.fv.st
    public int st() {
        l lVar = this.l;
        if (lVar != null) {
            return Math.max(0, lVar.ix() - this.l.l());
        }
        return 0;
    }

    @Override // com.byazt.fv.st
    public void st(boolean z) {
        this.k = z;
    }

    @Override // com.byazt.fv.st
    public int st(int i, boolean z) {
        if (!this.k || st(i)) {
            return 0;
        }
        if (i == 1) {
            if (y.st(this.ix.l()) != 1) {
                return 0;
            }
            if (!z) {
                if (!y.st(this.ix.ix(), k() ? this.ix.k() : zw.ix(this.ix.l()), this.ix.eb())) {
                    return 0;
                }
            }
            return i;
        }
        if (i == 2) {
            if (y.ix(this.ix.l()) != 1) {
                return 0;
            }
            if (!z && this.ix.mi() && y.t() == 0) {
                return 0;
            }
            if (y.t() == 1) {
                if (this.e) {
                    return 0;
                }
                if (this.ix.lg()) {
                    if (this.ix.dm()) {
                        return i;
                    }
                    return 0;
                }
            }
            if (z || y.st(this.ix.eb(), this.ix.l(), this.ix.ix())) {
                return i;
            }
            return 0;
        }
        if (i != 3 || y.l(this.ix.l()) != 1 || this.ix.dm()) {
            return 0;
        }
        if (z || y.st(this.ix.eb(), this.ix.l())) {
            return i;
        }
        return 0;
    }

    @Override // com.byazt.fv.st
    public void ix(boolean z) {
        this.v = 0;
        if (z) {
            this.m = 0;
        }
    }

    @Override // com.byazt.fv.st
    public boolean st(int i) {
        if (this.ix.lg()) {
            return s.qj(this.ix.l()) == com.byazt.pv.k.eb || (s.qj(this.ix.l()) == com.byazt.pv.k.re && !this.ix.dm());
        }
        return false;
    }

    @Override // com.byazt.fv.st
    public void st(FrameLayout frameLayout) {
        if (frameLayout == null) {
            return;
        }
        if (this.eb == null) {
            this.eb = tp.iy(this.ix.getActivity());
        }
        if (this.eb.getParent() != null) {
            ((ViewGroup) this.eb.getParent()).removeView(this.eb);
        }
        this.re = y.dm() * 2;
        frameLayout.addView(this.eb);
        dm();
    }

    @Override // com.byazt.fv.st
    public void st(int i, int i2, int i3) {
        if (i == -1 || i == 1 || i == 2) {
            ix(i, i2, i3);
        } else {
            if (i != 3) {
                return;
            }
            m();
        }
    }
}
