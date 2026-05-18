package com.kwad.components.core.innerEc.live.b.c;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.kwad.sdk.R;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.widget.KSLinearLayout;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g extends com.kwad.components.core.innerEc.live.b.a.a {
    private EditText UT;
    private View UU;
    private boolean VJ;
    private ViewGroup.MarginLayoutParams VQ;
    private KSLinearLayout VR;
    private ViewGroup VS;
    private String VT;
    private TextView VU;
    private View VV;
    private ViewGroup.MarginLayoutParams VW;
    private int VX;
    private int VY;
    private ViewTreeObserver.OnGlobalLayoutListener qg;
    private final Handler iS = new Handler(Looper.getMainLooper());
    private boolean VK = false;
    private int VL = 0;
    private boolean VM = false;
    private boolean VN = false;
    private int VO = 0;
    private ValueAnimator VP = null;

    /* JADX INFO: Access modifiers changed from: private */
    public void aM(int i) {
        aO(i);
        this.VJ = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aN(int i) {
        if (this.VJ) {
            if (i == 0) {
                sb();
            }
            aO(i);
        }
    }

    private void aO(int i) {
        if (this.VN) {
            final boolean z = ((float) i) < 200.0f;
            if (this.VO != i) {
                ValueAnimator valueAnimator = this.VP;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.VO = i;
                ValueAnimator ofInt = ValueAnimator.ofInt(this.VQ.bottomMargin, i);
                this.VP = ofInt;
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.core.innerEc.live.b.c.g.5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        g.this.VQ.bottomMargin = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                        g.this.VR.setLayoutParams(g.this.VQ);
                        if (z) {
                            g.this.VW.bottomMargin = (g.this.VX - ((Integer) valueAnimator2.getAnimatedValue()).intValue()) + 66;
                        } else {
                            g.this.VW.bottomMargin = (g.this.VX + ((Integer) valueAnimator2.getAnimatedValue()).intValue()) - 66;
                        }
                        g.this.VV.setLayoutParams(g.this.VW);
                    }
                });
                this.VP.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.core.innerEc.live.b.c.g.6
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (z) {
                            g.this.VS.setVisibility(8);
                            g.this.VW.bottomMargin = g.this.VX;
                            g.this.VV.setLayoutParams(g.this.VW);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator, boolean z2) {
                        super.onAnimationStart(animator, z2);
                    }
                });
                this.VP.setDuration(z ? 30L : 200L);
                this.VP.setInterpolator(new DecelerateInterpolator());
                this.VP.start();
            }
        }
    }

    private void sb() {
        this.VS.setVisibility(8);
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.VS.getWindowToken(), 2);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    private void si() {
        int sJ = com.kwad.components.core.innerEc.live.i.c.sJ();
        if (sJ >= 0) {
            aO(sJ);
        } else {
            aO(com.kwad.components.core.innerEc.live.i.c.c(ServiceProvider.getContext(), false));
        }
    }

    private void sj() {
        if (this.qg == null) {
            this.qg = z(findViewById(R.id.ksad_live_frag_root));
        }
        getRootView().getViewTreeObserver().addOnGlobalLayoutListener(this.qg);
    }

    private void sk() {
        this.UT.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.kwad.components.core.innerEc.live.b.c.g.2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (keyEvent == null) {
                    return false;
                }
                return i == 6 || keyEvent.getKeyCode() == 66;
            }
        });
        this.UT.addTextChangedListener(new TextWatcher() { // from class: com.kwad.components.core.innerEc.live.b.c.g.3
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                g.this.VT = charSequence.toString().trim().replace("\n", "").replace("\r", "");
                g.this.UU.setVisibility(TextUtils.isEmpty(g.this.VT) ? 8 : 0);
                g.this.UT.setHeight((g.this.UT.getLineHeight() * g.this.UT.getLineCount()) + com.kwad.sdk.c.a.a.a(g.this.getContext(), 16.0f));
                if (g.this.VT.length() > 34) {
                    g.this.UT.setText(g.this.VT.subSequence(0, 34));
                    g.this.UT.setSelection(g.this.VT.length());
                    ae.W(ServiceProvider.getContext(), "字数超出最大限制");
                }
                g.this.VU.setVisibility(g.this.VT.length() > 22 ? 0 : 8);
                g.this.VU.setText(String.valueOf(34 - g.this.VT.length()));
                g.this.VU.setTextColor(Color.parseColor(g.this.VT.length() == 34 ? "#FE3666" : "#C6C6C6"));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sl() {
        this.VK = true;
        if (this.VM && !this.VJ && com.kwad.sdk.c.a.a.bx(ServiceProvider.getContext()) == 0) {
            this.VL = 0;
            aM(0);
            com.kwad.components.core.innerEc.live.i.c.aS(this.VL);
        }
    }

    private void sm() {
        if (this.qg != null) {
            getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.qg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sn() {
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this.UT, 1);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private ViewTreeObserver.OnGlobalLayoutListener z(final View view) {
        return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kwad.components.core.innerEc.live.b.c.g.4
            private int Wa = 0;
            private boolean Wb = false;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Context context = ServiceProvider.getContext();
                if (g.this.getActivity() != null) {
                    g.this.getActivity().getWindow();
                }
                int ay = com.kwad.components.core.innerEc.live.i.c.ay(context);
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int height = view.getHeight();
                com.kwad.sdk.core.d.c.w("LiveInputPresenter", "rect:" + rect + ",location:" + Arrays.toString(iArr) + ", viewHeight: " + height);
                int height2 = rect.height();
                if (height2 <= height) {
                    height = height2;
                }
                com.kwad.sdk.core.d.c.w("LiveInputPresenter", "visibleHeight:" + height + ",curNavigationVisible:false,curNavigationHeight:0,location[1]:" + iArr[1]);
                int i = height - this.Wa;
                int b = com.kwad.components.core.innerEc.live.i.c.b(ServiceProvider.getContext(), false);
                int i2 = this.Wa;
                if (i2 == 0 || i2 == height) {
                    if (!g.this.VJ && this.Wa == height && !g.this.VK) {
                        g.this.iS.removeCallbacksAndMessages(null);
                        g.this.iS.postDelayed(new bi() { // from class: com.kwad.components.core.innerEc.live.b.c.g.4.1
                            @Override // com.kwad.sdk.utils.bi
                            public final void doTask() {
                                g.this.sl();
                            }
                        }, 600L);
                    }
                    this.Wa = height;
                    this.Wb = false;
                    return;
                }
                if (!g.a(g.this, Math.abs(i) + rect.top + this.Wa, b) && !g.a(g.this, Math.abs(i) + rect.top + height, b) && ((g.this.VL <= 0 || !g.a(g.this, Math.abs(i), g.this.VL)) && ((com.kwad.components.core.innerEc.live.i.c.sJ() <= 0 || !g.a(g.this, Math.abs(i), com.kwad.components.core.innerEc.live.i.c.sJ())) && (g.this.VJ || Math.abs(i) <= com.kwad.components.core.innerEc.live.i.c.ax(g.this.getContext()))))) {
                    if (!g.this.VJ) {
                        Math.abs(i);
                        com.kwad.components.core.innerEc.live.i.c.ax(g.this.getContext());
                    }
                    if ((!this.Wb || !g.a(g.this, Math.abs(i), ay)) && g.this.VJ) {
                        int bx = com.kwad.sdk.c.a.a.bx(ServiceProvider.getContext());
                        if (bx <= 0) {
                            bx = b - (rect.top + height);
                        }
                        g.this.VL = bx;
                        g gVar = g.this;
                        gVar.aN(gVar.VL);
                        com.kwad.components.core.innerEc.live.i.c.aS(g.this.VL);
                    }
                } else if (i < 0) {
                    if (this.Wb) {
                        i -= ay;
                    }
                    g.this.VL = -i;
                    g gVar2 = g.this;
                    gVar2.aM(gVar2.VL);
                    com.kwad.components.core.innerEc.live.i.c.aS(g.this.VL);
                } else {
                    g.this.aN(0);
                }
                this.Wa = height;
                this.Wb = false;
            }
        };
    }

    @Override // com.kwad.components.core.innerEc.live.b.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.TC.Up = new com.kwad.sdk.g.b<Object, Object>() { // from class: com.kwad.components.core.innerEc.live.b.c.g.1
            @Override // com.kwad.sdk.g.b
            public final Object apply(Object obj) {
                g.a(g.this, true);
                g.this.VS.setVisibility(0);
                g.this.UT.requestFocus();
                g.this.VR.setVisibility(0);
                g.this.sn();
                return null;
            }
        };
        si();
        sj();
        sk();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        KSLinearLayout kSLinearLayout = (KSLinearLayout) findViewById(R.id.ksad_comment_edit_layout);
        this.VR = kSLinearLayout;
        this.VQ = (ViewGroup.MarginLayoutParams) kSLinearLayout.getLayoutParams();
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.comment_edit_root);
        this.VS = viewGroup;
        viewGroup.setVisibility(8);
        this.UT = (EditText) findViewById(R.id.ksad_comment_edit);
        View findViewById = findViewById(R.id.ksad_comment_send);
        this.UU = findViewById;
        findViewById.setVisibility(8);
        this.VU = (TextView) findViewById(R.id.ksad_comment_edit_count);
        View findViewById2 = findViewById(R.id.ksad_live_ad_container);
        this.VV = findViewById2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) findViewById2.getLayoutParams();
        this.VW = marginLayoutParams;
        this.VX = marginLayoutParams.bottomMargin;
        this.VR.setRadius(com.kwad.sdk.c.a.a.a(r0.getContext(), 24.0f), com.kwad.sdk.c.a.a.a(this.VR.getContext(), 24.0f), 0.0f, 0.0f);
        this.VY = com.kwad.sdk.c.a.a.l(getActivity());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        sm();
        sb();
    }

    private static boolean k(int i, int i2) {
        return Math.abs(i - i2) <= 0;
    }

    public static /* synthetic */ boolean a(g gVar, int i, int i2) {
        return k(i, i2);
    }

    public static /* synthetic */ boolean a(g gVar, boolean z) {
        gVar.VN = true;
        return true;
    }
}
