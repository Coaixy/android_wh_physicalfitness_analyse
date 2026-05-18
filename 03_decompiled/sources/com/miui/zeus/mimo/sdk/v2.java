package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardMiniGamePBottomView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP.a;
import com.miui.zeus.mimo.sdk.view.component.CloseICP;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class v2 extends f2 {
    public CloseICP G;
    public RelativeLayout H;
    public ImageView I;
    public TextView J;
    public LinearLayout K;
    public DownloadButtonICP L;
    public RewardMiniGamePBottomView M;
    public MimoMediaView N;
    public RelativeLayout O;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v2.this.onClick(view, ClickAreaType.TYPE_OTHER);
        }
    }

    public v2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void a(View view) {
        super.a(view);
        this.G = (CloseICP) view.findViewById(a0.d2);
        this.J = (TextView) view.findViewById(a0.l0);
        this.L = (DownloadButtonICP) view.findViewById(a0.M0);
        this.M = (RewardMiniGamePBottomView) view.findViewById(a0.i2);
        this.N = (MimoMediaView) view.findViewById(a0.z3);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(a0.m4);
        this.O = relativeLayout;
        relativeLayout.setOnClickListener(new a());
        this.I = (ImageView) view.findViewById(a0.y0);
        this.H = (RelativeLayout) view.findViewById(a0.q2);
        this.K = (LinearLayout) view.findViewById(a0.H2);
    }

    public final SpannableString b(String str) {
        if (str == null) {
            str = ijiami_1011.s.s.s.d(new byte[]{-124, -25, -102, -36, -90, -86, -123, -40, -110, -40, -71, -47, -121, -40, -96, -35, -120, -74, -121, -55, -109, 11, -34, -60, -28, -125, -72, -81, -43, -109, -9, -125, -82, -118, -45, -38, -8}, "bf7906");
        }
        String replace = str.replace(ijiami_1011.s.s.s.d(new byte[]{94}, "ea880a"), "\n");
        Matcher matcher = Pattern.compile(ijiami_1011.s.s.s.d(new byte[]{104, 82, Ascii.CAN}, "463b81")).matcher(replace);
        SpannableString spannableString = new SpannableString(replace);
        String d = ijiami_1011.s.s.s.d(new byte[]{66, 4, 4, 82, 123, 7, 83}, "a23c96");
        String d2 = ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 115, 32, 5, 11, 13, 88}, "c5f028");
        if (this.f.p0.trim().contains(ijiami_1011.s.s.s.d(new byte[]{91, 95, 7, 87, 88, SignedBytes.MAX_POWER_OF_TWO, 8, 19, 87, 118, 66, 10, 94, 98, 7, SignedBytes.MAX_POWER_OF_TWO, 83, 81, 15}, "21d264"))) {
            d = ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 114, 115, 116, 35, 35, 34}, "1452fe");
            d2 = ijiami_1011.s.s.s.d(new byte[]{65, 37, 117, 36, 117, 36, 34}, "bc3b0b");
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(d)), 0, replace.length(), 33);
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            try {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(d2)), start, end, 33);
            } catch (IllegalArgumentException unused) {
            }
            spannableString.setSpan(new RelativeSizeSpan(1.3f), start, end, 33);
        }
        return spannableString;
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        super.destroy();
        DownloadButtonICP downloadButtonICP = this.L;
        if (downloadButtonICP != null) {
            downloadButtonICP.a();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View getCloseView() {
        return this.G;
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View[] getDownloadViews() {
        return new View[]{this.L};
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View getGuideTargetView() {
        return this.L;
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public int getLayoutId() {
        MimoAdInfo mimoAdInfo = this.f;
        if (mimoAdInfo != null) {
            if (mimoAdInfo.p0.trim().contains(ijiami_1011.s.s.s.d(new byte[]{10, 87, 7, 82, 88, 71, 8, 19, 87, 116, 69, 7, Ascii.DC4, 92, Ascii.SYN}, "c9d763"))) {
                return a0.L1;
            }
            if (this.f.p0.trim().contains(ijiami_1011.s.s.s.d(new byte[]{10, 10, 1, 0, 87, 70, 8, 19, 87, 118, 66, 10, 15, 55, 1, Ascii.ETB, 92, 87, 15}, "cdbe92"))) {
                return a0.b2;
            }
        }
        return a0.G1;
    }

    public final boolean k() {
        return this.f.o() && !r6.a(p8.f6839a, this.f);
    }

    public final boolean l() {
        return b.h(this.f.f()) || b.h(this.f.B);
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        if (ClickAreaType.TYPE_CLOSE == clickAreaType && this.z != null && this.f.k() == 2 && this.z.b()) {
            if (ijiami_1011.s.s.s.d(new byte[]{2, 94, 9, 65, 93, 1, Ascii.NAK, 0, Byte.MAX_VALUE, 89, 68, Ascii.NAK, 8, 94, 10}, "a1d11d").equals(this.f.f1)) {
                j();
                return;
            }
        }
        super.onClick(view, clickAreaType);
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        ViewGroup.LayoutParams layoutParams;
        Context context;
        float f;
        RelativeLayout.LayoutParams layoutParams2;
        Context context2;
        float f2;
        this.A = false;
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        if (mimoAdInfo == null) {
            return;
        }
        this.G.setClickAreaListener(this);
        this.L.a(mimoAdInfo, false, true, this);
        this.M.a(mimoAdInfo, r3Var, this);
        AdMarkICP adMarkICP = this.M.e;
        MimoAdInfo mimoAdInfo2 = this.f;
        adMarkICP.f6948a.setText(mimoAdInfo2.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo2, this));
        MimoAdInfo mimoAdInfo3 = this.f;
        if (mimoAdInfo3 != null) {
            String trim = mimoAdInfo3.p0.trim();
            if (trim.contains(ijiami_1011.s.s.s.d(new byte[]{93, 88, 84, 81, 92, 77, 8, 19, 87, 98, 82, 2, 100, 87, 84, 95, 87, 77}, "467429"))) {
                if (a(activity)) {
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.G.getLayoutParams();
                    layoutParams3.removeRule(3);
                    layoutParams3.removeRule(14);
                    layoutParams3.addRule(17, this.H.getId());
                    layoutParams3.addRule(6, this.H.getId());
                    layoutParams3.topMargin = w8.a(getContext(), 0.0f);
                }
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.M.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.K.getLayoutParams();
                if (this.f.t() || k() || !l()) {
                    ImageView imageView = this.I;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    layoutParams5.topMargin = w8.a(getContext(), 49.5f);
                    this.N.setVisibility(8);
                    this.f6696a.setVisibility(8);
                    this.M.a();
                    layoutParams2 = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
                    context2 = getContext();
                    f2 = 14.5f;
                } else {
                    ImageView imageView2 = this.I;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    layoutParams5.topMargin = w8.a(getContext(), 8.0f);
                    this.N.setVisibility(0);
                    findViewById(a0.t4).getLayoutParams().height = w8.a(getContext(), 140.0f);
                    layoutParams4.removeRule(3);
                    layoutParams4.addRule(3, this.N.getId());
                    this.O.getLayoutParams().height = w8.a(getContext(), 348.0f);
                    layoutParams4.topMargin = w8.a(getContext(), 0.0f);
                    layoutParams2 = (RelativeLayout.LayoutParams) this.L.getLayoutParams();
                    if (this.c.getVisibility() != 0) {
                        context2 = getContext();
                        f2 = 28.0f;
                    } else {
                        context2 = getContext();
                        f2 = 24.0f;
                    }
                }
                layoutParams2.bottomMargin = w8.a(context2, f2);
                this.M.a();
                this.N.setOutlineProvider(new o6(w8.a(getContext(), 11.0f)));
                this.N.setClipToOutline(true);
            } else if (trim.contains(ijiami_1011.s.s.s.d(new byte[]{81, 10, 85, 1, 91, Ascii.NAK, 8, 19, 87, 116, 69, 7, 79, 1, 68}, "8d6d5a"))) {
                if (a(activity)) {
                    this.O.getLayoutParams().height = w8.a(getContext(), 269.8f);
                    this.O.getLayoutParams().width = w8.a(getContext(), 533.45f);
                }
                if (this.f.t() || k() || !l()) {
                    this.N.setVisibility(8);
                    this.f6696a.setVisibility(8);
                    this.M.a();
                } else {
                    this.N.setVisibility(0);
                    findViewById(a0.L2).setVisibility(0);
                    if (a(activity)) {
                        this.O.getLayoutParams().height = w8.a(getContext(), 318.5f);
                        this.N.getLayoutParams().height = w8.a(getContext(), 136.86f);
                        this.N.getLayoutParams().width = w8.a(getContext(), 243.27f);
                    } else {
                        this.O.getLayoutParams().height = w8.a(getContext(), 429.8f);
                    }
                    LinearLayout linearLayout = (LinearLayout) findViewById(a0.L0);
                    if (linearLayout != null) {
                        ((RelativeLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = w8.a(getContext(), 73.7f);
                        if (a(activity)) {
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(16);
                            ((LinearLayout.LayoutParams) this.M.getLayoutParams()).setMarginStart(w8.a(getContext(), 14.45f));
                            this.M.b();
                        }
                    }
                }
                SixElementsView sixElementsView = this.c;
                if (sixElementsView != null) {
                    sixElementsView.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{66, 6, 5, 0, 85, 86, 81, 85, 2}, "a030ef")));
                }
                this.N.setOutlineProvider(new o6(w8.a(getContext(), 20.0f)));
                this.N.setClipToOutline(true);
            } else if (trim.contains(ijiami_1011.s.s.s.d(new byte[]{93, 89, 86, 84, 90, 67, 8, 19, 87, 118, 66, 10, 88, 100, 86, 67, 81, 82, 15}, "475147"))) {
                if (a(activity)) {
                    RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) this.G.getLayoutParams();
                    layoutParams6.removeRule(2);
                    layoutParams6.addRule(6, this.O.getId());
                    layoutParams6.addRule(19, this.O.getId());
                    layoutParams6.removeRule(21);
                    layoutParams6.setMarginEnd(w8.a(getContext(), -40.0f));
                }
                if (this.f.t() || k() || !l()) {
                    this.N.setVisibility(8);
                    this.f6696a.setVisibility(8);
                    this.M.setIconSize(1);
                } else {
                    this.N.setVisibility(0);
                    findViewById(a0.L2).setVisibility(0);
                    LinearLayout linearLayout2 = (LinearLayout) findViewById(a0.L0);
                    if (linearLayout2 != null) {
                        RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) linearLayout2.getLayoutParams();
                        layoutParams7.topMargin = w8.a(getContext(), 24.72f);
                        if (w8.c(getContext()) < 1940) {
                            layoutParams = this.O.getLayoutParams();
                            context = getContext();
                            f = 480.45f;
                        } else {
                            layoutParams = this.O.getLayoutParams();
                            context = getContext();
                            f = 545.45f;
                        }
                        layoutParams.width = w8.a(context, f);
                        if (a(activity)) {
                            this.J.setMaxLines(1);
                            layoutParams7.topMargin = w8.a(getContext(), 20.0f);
                            ((RelativeLayout.LayoutParams) ((LinearLayout) findViewById(a0.Y4)).getLayoutParams()).topMargin = w8.a(getContext(), 7.27f);
                            linearLayout2.setOrientation(0);
                            ((RelativeLayout.LayoutParams) this.L.getLayoutParams()).topMargin = w8.a(getContext(), 0.0f);
                            this.N.getLayoutParams().height = w8.a(getContext(), 128.27f);
                            this.N.getLayoutParams().width = w8.a(getContext(), 228.0f);
                            linearLayout2.setGravity(16);
                            ((LinearLayout.LayoutParams) this.M.getLayoutParams()).setMarginStart(w8.a(getContext(), 14.45f));
                            this.J.setMaxLines(1);
                            this.M.b();
                        }
                    }
                    this.N.setOutlineProvider(new o6(w8.a(getContext(), 11.0f)));
                    this.N.setClipToOutline(true);
                }
                this.M.a();
                this.N.setOutlineProvider(new o6(w8.a(getContext(), 11.0f)));
                this.N.setClipToOutline(true);
            }
        }
        this.J.setText(b((!mimoAdInfo.o() || r6.a(p8.f6839a, mimoAdInfo)) ? mimoAdInfo.h1 : mimoAdInfo.g1));
        this.J.setTypeface(Typeface.DEFAULT_BOLD);
        setCLickAreaListener(null);
        this.N.setViewClickAreaType(ClickAreaType.TYPE_VIDEO);
        this.N.setPicStartCountDown(false);
        this.N.setLooping(true);
        SixElementsView sixElementsView2 = this.c;
        MimoAdInfo mimoAdInfo4 = this.f;
        String str = mimoAdInfo4.i;
        String str2 = mimoAdInfo4.k;
        String e = mimoAdInfo4.e();
        MimoAdInfo mimoAdInfo5 = this.f;
        sixElementsView2.a(str, str2, e, mimoAdInfo5.m, mimoAdInfo5.l, mimoAdInfo5.n, true);
        this.c.setGravity(17);
    }

    public v2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final boolean a(Activity activity) {
        return activity.getResources().getConfiguration().orientation == 2;
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public boolean a(int i, long j) {
        if (this.y) {
            return true;
        }
        if (i == 4 && j < this.f.C0 * 1000) {
            return true;
        }
        if (this.f.u()) {
            return this.f.f1.contains(ijiami_1011.s.s.s.d(new byte[]{91, 86, 11, 73, 8, 80, Ascii.NAK, 0, Byte.MAX_VALUE, 89, 68, Ascii.NAK, 81, 86, 8}, "89f9d5")) ? (i == 4 || i == 3) ? false : true : i != 5;
        }
        return false;
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void a(int i) {
        this.J.setText(b(ijiami_1011.s.s.s.d(new byte[]{-34, -71, -102, -44, -82, -92, -123, -40, -110, Ascii.FS, -46, -47, -118, -48, -71, -122, -35, -122, -10, Byte.MIN_VALUE, -105, -90, -46, -20, -119, Ascii.EM}, "887188")));
        Toast.makeText(getContext(), ijiami_1011.s.s.s.d(new byte[]{-46, -80, -102, -127, -16, -91, -123, -40, -110, Ascii.FS, -46, -47, -122, -39, -71, -45, -125, -121, -10, Byte.MIN_VALUE, -105, -90, -46, -20, -123, 16}, "417df9"), 0).show();
        if (!this.f.o() || r6.a(p8.f6839a, this.f)) {
            a();
        }
    }
}
