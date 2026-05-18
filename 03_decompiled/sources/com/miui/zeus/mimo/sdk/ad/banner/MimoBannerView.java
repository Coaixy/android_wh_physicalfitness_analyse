package com.miui.zeus.mimo.sdk.ad.banner;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.f6;
import com.miui.zeus.mimo.sdk.i6;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.o6;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP.a;
import com.miui.zeus.mimo.sdk.view.component.CloseICP;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;
import com.miui.zeus.mimo.sdk.view.component.IconICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import com.miui.zeus.mimo.sdk.view.component.SummaryICP;
import com.miui.zeus.mimo.sdk.view.component.SummaryICP.a;
import com.miui.zeus.mimo.sdk.view.wave.IconWaveAnimView;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.x5;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoBannerView extends RootICP implements IBindDataView {
    private static final int FLIP_INTERVAL = 3000;
    private MimoAdInfo mAdInfo;
    private CloseICP mCloseICP;
    private CommonActionHandler mCommonActionHandler;
    private DownloadButtonICP mDownloadButtonICP;
    private r3 mIEventHandler;
    private ViewFlipper mViewFlipper;
    public static final String BANNER_TEMPLATE_A2 = s.d(new byte[]{91, 82, 8, 8, 85, 65, 32, 87}, "93ff03");
    public static final String BANNER_TEMPLATE_A2_WAVE = s.d(new byte[]{90, 85, 94, 94, 85, 70, 32, 87, 109, 71, 86, 16, 93}, "840004");
    public static final String BANNER_TEMPLATE_WAVE = s.d(new byte[]{106, 68, 0, 69, 0}, "53a3ea");
    private static final String TAG = MimoBannerView.class.getSimpleName();

    public class a implements SixElementsView.e {
        public a() {
        }

        @Override // com.miui.zeus.mimo.sdk.view.component.SixElementsView.e
        public void a(String str) {
            if (MimoBannerView.this.mIEventHandler != null) {
                MimoBannerView.this.mIEventHandler.onJumpWebView(str);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View findViewById = MimoBannerView.this.findViewById(a0.w);
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            layoutParams.height = MimoBannerView.this.getHeight();
            layoutParams.width = MimoBannerView.this.getWidth();
            findViewById.setLayoutParams(layoutParams);
        }
    }

    public class c implements z7 {

        public class a implements CommonActionHandler.c {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f6558a;
            public final /* synthetic */ ClickAreaType b;

            public a(View view, ClickAreaType clickAreaType) {
                this.f6558a = view;
                this.b = clickAreaType;
            }

            @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
            public void a(boolean z) {
                MimoBannerView.this.notifyViewClicked(this.f6558a, this.b, z);
            }
        }

        public c() {
        }

        @Override // com.miui.zeus.mimo.sdk.z7
        public void onClick(View view, ClickAreaType clickAreaType) {
            if (AdMarkICP.a(view) || ClickAreaType.TYPE_CLOSE == clickAreaType) {
                MimoBannerView.this.notifyViewClosed(view, clickAreaType);
                return;
            }
            if (MimoBannerView.this.mAdInfo == null) {
                m.b(MimoBannerView.TAG, s.d(new byte[]{88, 86, 37, 94, 90, 1, 10, 95, Ascii.DC2, 93, 118, 2, 126, 86, 0, 93, 19, 11, Ascii.DC2, 69, 92, 69, 91, 10}, "78f23b"));
                return;
            }
            if (com.miui.zeus.mimo.sdk.b.b(MimoBannerView.this) < MimoBannerView.this.mAdInfo.U0) {
                m.b(s.d(new byte[]{123, 45, Byte.MAX_VALUE, 118, 47}, "8a65de"), s.d(new byte[]{-124, -77, -37, -35, -31, -39, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -92, -21, -122, -117, -10, 2, -125, -37, -34, Byte.MIN_VALUE, -93, -70, -46, -56, -38, -44, -5, -112, -127, -8, -27, -116, -78, ByteSourceJsonBootstrapper.UTF8_BOM_3, -47, -2, -19, -44, -40, -98, 74, -121, -18, -54, -38, -77, -118, -125, -52, -115, -118, ByteSourceJsonBootstrapper.UTF8_BOM_3, -46, -121, -40, -38, -41, -95, -67, Byte.MIN_VALUE, -12, -111, -124, -117, -13, -121, -48, -16, -43, -108, -115}, "c1b8fb"));
                com.miui.zeus.mimo.sdk.b.a(MimoBannerView.this.mAdInfo, s.d(new byte[]{117, 122, 121, 32, 41, 110, 47, 42, 109, 98, 114, 53, 102, 121, 126, 48, 39}, "660cb1"), s.d(new byte[]{-42, -74, -37, -127, -73, -125, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -92, -21, -44, -114, -10, 94, -43, -127, -34, Byte.MIN_VALUE, -93, -70, -46, -56, -120, -47, -5, -52, -41, -94, -27, -116, -78, ByteSourceJsonBootstrapper.UTF8_BOM_3, -47, -2, ByteSourceJsonBootstrapper.UTF8_BOM_3, -47, -40, -62, Ascii.FS, -35, -18, -54, -38, -77, -118, -125, -98, -120, -118, -29, -124, -35, -40, -38, -41, -95, -67, Byte.MIN_VALUE, -90, -108, -124, -41, -91, -35, -48, -16, -43, -108, -115}, "14bd08"), System.currentTimeMillis(), (String) null, s.d(new byte[]{-41, -120, -113, -124, -93, -70, -124, -53, -117, -43, -82, -50, -43, -85, -76, -120, -78, ByteSourceJsonBootstrapper.UTF8_BOM_3, -121, -3, -68, -43, -115, -64, Ascii.RS, -44, ByteSourceJsonBootstrapper.UTF8_BOM_3, -50, -38, -77, -36, Byte.MIN_VALUE, -99, -116, -33, -31, -122, -44, -119, -34, -41, -95, -21, -125, -91, -112, -47, -43, -89, -44, -127, -12, -43, -108, -37}, "210a20"));
            } else if (MimoBannerView.this.mCommonActionHandler != null) {
                MimoBannerView.this.mCommonActionHandler.b = new a(view, clickAreaType);
                MimoBannerView.this.mCommonActionHandler.a(MimoBannerView.this.mAdInfo, clickAreaType);
            }
        }
    }

    public MimoBannerView(@NonNull Context context) {
        this(context, null);
    }

    private z7 getClickListener() {
        return new c();
    }

    private void handleIcon(MimoAdInfo mimoAdInfo, ViewFlipper viewFlipper, r3 r3Var) {
        ViewOutlineProvider o6Var;
        String trim = mimoAdInfo.p0.trim();
        int minimumWidth = viewFlipper.getMinimumWidth();
        int minimumHeight = viewFlipper.getMinimumHeight();
        if (trim.endsWith(s.d(new byte[]{Base64.padSymbol, 80, Ascii.RS, 4}, "baf594"))) {
            minimumWidth = minimumHeight;
        } else {
            minimumHeight = trim.endsWith(s.d(new byte[]{102, 7, 82, Ascii.GS, 1}, "96de83")) ? (minimumWidth * 9) / 16 : (minimumWidth * 2) / 3;
        }
        viewFlipper.removeAllViews();
        for (int i = 0; i < 2; i++) {
            if (trim.endsWith(s.d(new byte[]{62, 2, Ascii.EM, 9}, "a3a8f0"))) {
                IconICP iconICP = new IconICP(getContext());
                iconICP.setScaleType(ImageView.ScaleType.CENTER_CROP);
                iconICP.setLayoutParams(new FrameLayout.LayoutParams(minimumWidth, minimumHeight));
                String f = trim.endsWith(s.d(new byte[]{58, 3, 75, 85}, "e23d07")) ? mimoAdInfo.A : mimoAdInfo.f();
                if (com.miui.zeus.mimo.sdk.b.g(f)) {
                    f = trim.endsWith(s.d(new byte[]{109, 85, 74, 6}, "2d2738")) ? mimoAdInfo.f() : mimoAdInfo.A;
                }
                String cachedResource = this.mIEventHandler.getCachedResource(f, false);
                if (com.miui.zeus.mimo.sdk.b.h(cachedResource)) {
                    f = cachedResource;
                }
                iconICP.a(f, getClickListener());
                viewFlipper.addView(iconICP);
                o6Var = new o6(w8.a(getContext(), 2.18f));
            } else {
                MimoMediaView mimoMediaView = new MimoMediaView(getContext());
                mimoMediaView.setLayoutParams(new FrameLayout.LayoutParams(minimumWidth, minimumHeight));
                mimoMediaView.setPicStartCountDown(false);
                mimoMediaView.setViewClickAreaType(ClickAreaType.TYPE_PICTURE);
                mimoMediaView.a(mimoAdInfo, r3Var, getClickListener());
                viewFlipper.addView(mimoMediaView);
                o6Var = new o6(w8.a(getContext(), 4.5f));
            }
            viewFlipper.setOutlineProvider(o6Var);
            viewFlipper.setClipToOutline(true);
        }
        viewFlipper.getLayoutParams().height = minimumHeight;
        viewFlipper.getLayoutParams().width = minimumWidth;
        viewFlipper.setFlipInterval(3000);
        viewFlipper.startFlipping();
    }

    private void initView(View view, MimoAdInfo mimoAdInfo, r3 r3Var) {
        this.mViewFlipper = (ViewFlipper) view.findViewById(a0.z1);
        SummaryICP summaryICP = (SummaryICP) view.findViewById(a0.J1);
        this.mDownloadButtonICP = (DownloadButtonICP) view.findViewById(a0.V);
        AdMarkICP adMarkICP = (AdMarkICP) view.findViewById(a0.Z0);
        z7 clickListener = getClickListener();
        adMarkICP.f6948a.setText(mimoAdInfo.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, clickListener));
        this.mCloseICP = (CloseICP) view.findViewById(a0.g3);
        IconWaveAnimView iconWaveAnimView = (IconWaveAnimView) view.findViewById(a0.i3);
        SixElementsView sixElementsView = (SixElementsView) view.findViewById(a0.O1);
        String spannableStringBuilder = mimoAdInfo.a().toString();
        if ((mimoAdInfo.x() && mimoAdInfo.p0.trim().startsWith(BANNER_TEMPLATE_A2)) || mimoAdInfo.p0.trim().startsWith(BANNER_TEMPLATE_A2_WAVE)) {
            int a2 = adMarkICP.a(spannableStringBuilder);
            SpannableString spannableString = new SpannableString(mimoAdInfo.l());
            spannableString.setSpan(new LeadingMarginSpan.Standard(a2, 0), 0, mimoAdInfo.l().length(), 33);
            z7 clickListener2 = getClickListener();
            summaryICP.setText(spannableString);
            if (clickListener2 != null) {
                summaryICP.setOnClickListener(summaryICP.new a(clickListener2));
            }
        } else {
            summaryICP.a(mimoAdInfo.l(), getClickListener());
        }
        setCLickAreaListener(getClickListener());
        this.mDownloadButtonICP.a(mimoAdInfo, false, false, getClickListener());
        this.mCloseICP.setClickAreaListener(getClickListener());
        int parseColor = Color.parseColor(s.d(new byte[]{Ascii.NAK, 81, 114, 7, 7, 82, 81, 85, 2}, "6e677b"));
        ViewFlipper viewFlipper = this.mViewFlipper;
        if (viewFlipper != null) {
            handleIcon(mimoAdInfo, viewFlipper, r3Var);
        } else if (iconWaveAnimView != null) {
            parseColor = Color.parseColor(s.d(new byte[]{Ascii.ESC, 6, 39, 126, 35, 35, 39, 35, 116}, "82c8ee"));
            resizeWaveView(mimoAdInfo, iconWaveAnimView);
        }
        if (sixElementsView != null) {
            sixElementsView.setTextColor(parseColor);
            sixElementsView.a(mimoAdInfo.i, mimoAdInfo.k, mimoAdInfo.e(), mimoAdInfo.m, mimoAdInfo.l, mimoAdInfo.n, mimoAdInfo.p0.trim().startsWith(BANNER_TEMPLATE_A2));
            sixElementsView.setOnItemClickListener(new a());
            sixElementsView.setVisibility(this.mAdInfo.o() ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyViewClicked(View view, ClickAreaType clickAreaType, boolean z) {
        x5 x5Var = new x5(view, getRootView(), this.mCloseICP, null, new View[]{this.mDownloadButtonICP}, this.mViewEventInfo, true, true);
        AdEvent adEvent = AdEvent.CLICK;
        MimoAdInfo mimoAdInfo = this.mAdInfo;
        i6 i6Var = this.mViewEventInfo;
        if (z) {
            clickAreaType = ClickAreaType.TYPE_CPM_BUTTON;
        }
        com.miui.zeus.mimo.sdk.b.a(adEvent, mimoAdInfo, i6Var, f6.a(clickAreaType, x5Var.f6987a));
        r3 r3Var = this.mIEventHandler;
        if (r3Var != null) {
            r3Var.onClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyViewClosed(View view, ClickAreaType clickAreaType) {
        m.a(TAG, s.d(new byte[]{88, 13, 39, 91, 15, 1, 10, 38, 94, 95, 68, 3, 97, 10, 1, SignedBytes.MAX_POWER_OF_TWO}, "7cd7fb"));
        com.miui.zeus.mimo.sdk.b.a(AdEvent.CLOSE, this.mAdInfo, (i6) null, f6.a(null, new x5(view, getRootView(), this.mCloseICP, null, new View[]{this.mDownloadButtonICP}, this.mViewEventInfo, true, true).f6987a, clickAreaType));
        r3 r3Var = this.mIEventHandler;
        if (r3Var != null) {
            r3Var.onClickCloseView();
        }
    }

    private void resizeWaveView(MimoAdInfo mimoAdInfo, IconWaveAnimView iconWaveAnimView) {
        post(new b());
        String trim = this.mAdInfo.p0.trim();
        if (TextUtils.isEmpty(trim)) {
            iconWaveAnimView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        } else {
            int minimumWidth = iconWaveAnimView.getMinimumWidth();
            int minimumHeight = iconWaveAnimView.getMinimumHeight();
            if (trim.endsWith(s.d(new byte[]{106, 7, 73, 5}, "5614d7"))) {
                minimumWidth = minimumHeight;
            } else {
                minimumHeight = trim.endsWith(s.d(new byte[]{103, 85, 87, 74, 9}, "8da206")) ? (minimumWidth * 9) / 16 : (minimumWidth * 2) / 3;
            }
            iconWaveAnimView.getLayoutParams().height = minimumHeight;
            iconWaveAnimView.getLayoutParams().width = minimumWidth;
        }
        if (!trim.endsWith(s.d(new byte[]{59, 5, 65, 2}, "d493b1"))) {
            MimoMediaView mimoMediaView = new MimoMediaView(getContext());
            mimoMediaView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            mimoMediaView.setViewClickAreaType(ClickAreaType.TYPE_PICTURE);
            mimoMediaView.setPicStartCountDown(false);
            mimoMediaView.a(mimoAdInfo, this.mIEventHandler, getClickListener());
            mimoMediaView.setOutlineProvider(new o6(w8.a(getContext(), 4.5f)));
            mimoMediaView.setClipToOutline(true);
            iconWaveAnimView.removeAllViews();
            iconWaveAnimView.addView(mimoMediaView);
            return;
        }
        IconICP iconICP = new IconICP(getContext());
        iconICP.setStyle(4);
        iconICP.setScaleType(ImageView.ScaleType.FIT_XY);
        iconICP.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        String f = trim.endsWith(s.d(new byte[]{108, 6, 78, 0}, "376176")) ? mimoAdInfo.A : mimoAdInfo.f();
        if (com.miui.zeus.mimo.sdk.b.g(f)) {
            f = trim.endsWith(s.d(new byte[]{107, 3, 76, 6}, "4247d9")) ? mimoAdInfo.f() : mimoAdInfo.A;
        }
        iconICP.setOutlineProvider(new o6(w8.a(getContext(), 2.18f)));
        iconICP.setClipToOutline(true);
        String cachedResource = this.mIEventHandler.getCachedResource(f, false);
        if (com.miui.zeus.mimo.sdk.b.h(cachedResource)) {
            f = cachedResource;
        }
        iconICP.a(f, getClickListener());
        iconWaveAnimView.removeAllViews();
        iconWaveAnimView.addView(iconICP);
    }

    public int createBannerView(MimoAdInfo mimoAdInfo) {
        if (mimoAdInfo == null) {
            return 0;
        }
        if (mimoAdInfo.p0.trim().startsWith(BANNER_TEMPLATE_A2_WAVE)) {
            return a0.a4;
        }
        if (mimoAdInfo.p0.trim().contains(BANNER_TEMPLATE_WAVE)) {
            return a0.Y3;
        }
        boolean startsWith = mimoAdInfo.p0.trim().startsWith(BANNER_TEMPLATE_A2);
        boolean x = mimoAdInfo.x();
        return startsWith ? x ? a0.S : a0.O : x ? a0.m2 : a0.z;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        CommonActionHandler commonActionHandler = this.mCommonActionHandler;
        if (commonActionHandler != null) {
            commonActionHandler.a();
        }
        ViewFlipper viewFlipper = this.mViewFlipper;
        if (viewFlipper != null) {
            viewFlipper.stopFlipping();
        }
        DownloadButtonICP downloadButtonICP = this.mDownloadButtonICP;
        if (downloadButtonICP != null) {
            downloadButtonICP.a();
            this.mDownloadButtonICP.clearAnimation();
        }
    }

    @Override // android.view.View, com.miui.zeus.mimo.sdk.view.IBindDataView
    public View getRootView() {
        return this;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        return true;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        this.mIEventHandler = r3Var;
        this.mAdInfo = mimoAdInfo;
        this.mCommonActionHandler = new CommonActionHandler(getContext(), activity, r3Var);
        initView((FrameLayout) LayoutInflater.from(getContext()).inflate(createBannerView(this.mAdInfo), (ViewGroup) this, true), mimoAdInfo, r3Var);
    }

    public MimoBannerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MimoBannerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
