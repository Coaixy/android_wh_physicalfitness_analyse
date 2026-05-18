package com.kwad.components.core.page.widget.a;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.widget.a.c;
import com.kwad.components.core.t.l;
import com.kwad.components.core.t.v;
import com.kwad.sdk.R;
import com.kwad.sdk.core.view.RoundCornerNewLayout;
import com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends b {
    private c afH;
    private ColorDrawable afJ;
    private l.a afL;
    private Handler afM;
    private h afN;
    private e afI = new e();
    private int afK = 4;
    private String afO = null;

    /* JADX INFO: Access modifiers changed from: private */
    public void bo(int i) {
        View findViewById;
        if (getView() == null || i < 0 || (findViewById = getView().findViewById(R.id.ksad_half_bottom_container)) == null) {
            return;
        }
        findViewById.setPadding(0, 0, 0, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(float f) {
        if (getView() != null) {
            FrameLayout frameLayout = (FrameLayout) getView().findViewById(R.id.ksad_half_container_content_fragment);
            if (frameLayout instanceof RoundCornerNewLayout) {
                ((RoundCornerNewLayout) frameLayout).setTopRadius(f < 1.0f ? com.kwad.sdk.c.a.a.a(getView().getContext(), this.afI.agW) : 0);
            }
        }
    }

    private void uW() {
        if (getDialog() == null) {
            return;
        }
        e eVar = this.afI;
        if (eVar == null || eVar.ahb) {
            getDialog().getWindow().setSoftInputMode(18);
            this.afL = new l.a() { // from class: com.kwad.components.core.page.widget.a.a.1
                @Override // com.kwad.components.core.t.l.a
                public final void bp(int i) {
                    a.this.bo(i);
                }

                @Override // com.kwad.components.core.t.l.a
                public final void vb() {
                    if (a.this.afM == null) {
                        a.this.afM = new Handler();
                    }
                    a.this.afM.postDelayed(new Runnable() { // from class: com.kwad.components.core.page.widget.a.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.bo(0);
                        }
                    }, 20L);
                }
            };
            l.a(getDialog().getWindow(), this.afL);
        }
    }

    private void uX() {
        if (this.afI.agZ) {
            return;
        }
        v.c(getDialog().getWindow());
    }

    private void uY() {
        if (this.afI.agZ) {
            getDialog().getWindow().clearFlags(2);
            getDialog().getWindow().setLayout(-1, -2);
        } else {
            v.d(getDialog().getWindow());
        }
        if (this.afI.agY) {
            return;
        }
        Window window = getDialog().getWindow();
        e eVar = this.afI;
        getContext();
        window.setLayout(-1, (int) eVar.vm());
    }

    private void uZ() {
        if (getView() != null) {
            View findViewById = getView().findViewById(R.id.ksad_container_coordinator_layout);
            findViewById.setOnClickListener(new com.kwad.components.core.t.i() { // from class: com.kwad.components.core.page.widget.a.a.2
            });
            if (this.afI.agY) {
                ColorDrawable colorDrawable = new ColorDrawable(Color.parseColor("#80000000"));
                this.afJ = colorDrawable;
                colorDrawable.setAlpha(0);
                findViewById.setBackground(this.afJ);
                FrameLayout frameLayout = (FrameLayout) getView().findViewById(R.id.ksad_half_container_content_fragment);
                if (frameLayout != null) {
                    frameLayout.setBackgroundColor(0);
                    if (this.afH == null) {
                        this.afH = new c();
                    }
                    this.afH.aW(true);
                    this.afH.k(0.8f);
                    c cVar = this.afH;
                    e eVar = this.afI;
                    getContext();
                    cVar.bt((int) eVar.vm());
                    ((KSCoordinatorLayout.LayoutParams) frameLayout.getLayoutParams()).setBehavior(this.afH);
                    this.afH.a(new c.a() { // from class: com.kwad.components.core.page.widget.a.a.3
                        @Override // com.kwad.components.core.page.widget.a.c.a
                        public final void bq(int i) {
                            if (i == 5) {
                                a.this.dismissAllowingStateLoss();
                            }
                            a aVar = a.this;
                            if (aVar.afZ instanceof h) {
                                aVar.va();
                            }
                            if (a.this.afN != null && i != 1) {
                                h unused = a.this.afN;
                            }
                            if (i != 1) {
                                a.this.afK = i;
                            }
                        }

                        @Override // com.kwad.components.core.page.widget.a.c.a
                        public final void i(float f) {
                            if (a.this.afN != null) {
                                h unused = a.this.afN;
                            }
                            a.this.h(f);
                        }
                    });
                }
            }
            h(0.0f);
            setCanceledOnTouchOutside(!this.afI.agX);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void va() {
        if (((h) this.afZ).vn()) {
            return;
        }
        int i = this.afK;
        if (i == 3 || i == 4) {
            this.afH.setState(i);
        }
    }

    @Override // com.kwad.components.core.proxy.j, android.app.DialogFragment
    public final void dismiss() {
        if (this.afL != null && getDialog() != null && getDialog().getWindow() != null) {
            l.b(getDialog().getWindow(), this.afL);
            this.afL = null;
        }
        dismissAllowingStateLoss();
    }

    @Override // com.kwad.components.core.page.widget.a.b
    public final int getLayoutId() {
        return R.layout.ksad_half_bottom_dialog_fragment;
    }

    @Override // com.kwad.components.core.page.widget.a.b, android.app.DialogFragment, android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        uX();
        super.onActivityCreated(bundle);
        uY();
        uZ();
        uW();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            Parcelable parcelable = getArguments().getParcelable("containerParams");
            if (parcelable instanceof e) {
                this.afI = (e) parcelable;
            }
            this.afH = this.afI.ahc;
        }
        j(this.afI.agV);
        Map<String, String> map = this.afI.ahd;
        if (map != null) {
            this.afO = map.get("merchantLaunchToken");
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        Handler handler = this.afM;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.afM = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.kwad.components.core.page.widget.a.b
    public final int uV() {
        return R.style.ksad_Theme_Dialog_Popup_ContainerTransparent;
    }

    public static a a(e eVar) {
        a aVar = new a();
        Bundle bundle = new Bundle();
        bundle.putParcelable("containerParams", eVar);
        aVar.setArguments(bundle);
        return aVar;
    }
}
