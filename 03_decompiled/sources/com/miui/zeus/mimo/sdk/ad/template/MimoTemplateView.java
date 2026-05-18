package com.miui.zeus.mimo.sdk.ad.template;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.b8;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.e6;
import com.miui.zeus.mimo.sdk.e7;
import com.miui.zeus.mimo.sdk.f6;
import com.miui.zeus.mimo.sdk.f7;
import com.miui.zeus.mimo.sdk.g6;
import com.miui.zeus.mimo.sdk.g7;
import com.miui.zeus.mimo.sdk.i;
import com.miui.zeus.mimo.sdk.i6;
import com.miui.zeus.mimo.sdk.j7;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.o6;
import com.miui.zeus.mimo.sdk.o7;
import com.miui.zeus.mimo.sdk.p7;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.MimoGiftBoxView;
import com.miui.zeus.mimo.sdk.view.MimoUniversalSlideView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;
import com.miui.zeus.mimo.sdk.view.component.CloseICP;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;
import com.miui.zeus.mimo.sdk.view.component.IconICP;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import com.miui.zeus.mimo.sdk.view.component.SummaryICP;
import com.miui.zeus.mimo.sdk.view.wave.WaveView;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.x5;
import com.miui.zeus.mimo.sdk.y6;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoTemplateView extends RootICP implements IBindDataView, y6 {
    private final int INPENDANT_POSITION_MIDDLE;
    private MimoAdInfo mAdInfo;
    private CloseICP mCloseICP;
    private CommonActionHandler mCommonActionHandler;
    private DownloadButtonICP mDownloadButtonICP;
    private r3 mIEventHandler;
    private b8 mShakeView;
    private ImageView mVolumeBtnView;
    private MimoMediaView mimoMediaView;
    private Runnable showRedPacketRainViewRunnable;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MimoGiftBoxView f6606a;

        public a(MimoGiftBoxView mimoGiftBoxView) {
            this.f6606a = mimoGiftBoxView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MimoGiftBoxView mimoGiftBoxView = this.f6606a;
            MimoAdInfo mimoAdInfo = MimoTemplateView.this.mAdInfo;
            r3 r3Var = MimoTemplateView.this.mIEventHandler;
            z7 clickListener = MimoTemplateView.this.getClickListener();
            int width = mimoGiftBoxView.getChildAt(0).getWidth() + w8.a(mimoGiftBoxView.getContext(), 10.0f);
            ImageView imageView = new ImageView(mimoGiftBoxView.getContext());
            imageView.setBackgroundResource(a0.t0);
            mimoGiftBoxView.addView(imageView, 0, new RelativeLayout.LayoutParams(-1, -1));
            imageView.setOnClickListener(new e7(mimoGiftBoxView, clickListener, imageView));
            mimoGiftBoxView.b = LayoutInflater.from(mimoGiftBoxView.getContext()).inflate(a0.D2, (ViewGroup) mimoGiftBoxView, false);
            mimoGiftBoxView.addView(mimoGiftBoxView.b, mimoGiftBoxView.getChildCount(), new RelativeLayout.LayoutParams(-1, -1));
            mimoGiftBoxView.e = (LinearLayout) mimoGiftBoxView.b.findViewById(a0.b1);
            TextView textView = (TextView) mimoGiftBoxView.b.findViewById(a0.c1);
            IconICP iconICP = (IconICP) mimoGiftBoxView.b.findViewById(a0.I1);
            mimoGiftBoxView.f = iconICP;
            iconICP.setOutlineProvider(new o6(w8.a(mimoGiftBoxView.getContext(), 12.0f)));
            mimoGiftBoxView.f.setClipToOutline(true);
            if (com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.i) && com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.A)) {
                textView.setText(mimoAdInfo.i);
                mimoGiftBoxView.f.a(com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.b(r3Var)) ? mimoAdInfo.b(r3Var) : mimoAdInfo.A, clickListener);
            } else {
                textView.setVisibility(8);
                mimoGiftBoxView.f.setVisibility(8);
                mimoGiftBoxView.b.setBackgroundResource(a0.w4);
            }
            mimoGiftBoxView.b.setOnClickListener(new f7(mimoGiftBoxView, clickListener));
            ValueAnimator ofInt = ValueAnimator.ofInt(0, width);
            mimoGiftBoxView.f6927a = ofInt;
            ofInt.setDuration(1500L);
            mimoGiftBoxView.f6927a.setRepeatCount(0);
            mimoGiftBoxView.f6927a.addUpdateListener(new g7(mimoGiftBoxView));
            mimoGiftBoxView.f6927a.start();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MimoTemplateView.this.mimoMediaView != null) {
                MimoTemplateView.this.setMute(!r2.mimoMediaView.e);
            }
        }
    }

    public class c implements SixElementsView.e {
        public c() {
        }

        @Override // com.miui.zeus.mimo.sdk.view.component.SixElementsView.e
        public void a(String str) {
            if (MimoTemplateView.this.mIEventHandler != null) {
                MimoTemplateView.this.mIEventHandler.onJumpWebView(str);
            }
        }
    }

    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f6609a;

        public d(ViewGroup viewGroup) {
            this.f6609a = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            MimoTemplateView mimoTemplateView = MimoTemplateView.this;
            mimoTemplateView.showRedPacketRainView(mimoTemplateView.mAdInfo, this.f6609a, MimoTemplateView.this.mAdInfo.L0);
        }
    }

    public class e implements j7.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j7 f6610a;
        public final /* synthetic */ ViewGroup b;

        public e(j7 j7Var, ViewGroup viewGroup) {
            this.f6610a = j7Var;
            this.b = viewGroup;
        }

        @Override // com.miui.zeus.mimo.sdk.j7.d
        public void a(ClickAreaType clickAreaType, i6 i6Var) {
            MimoTemplateView.this.mViewEventInfo = i6Var;
            MimoTemplateView.this.getClickListener().onClick(this.f6610a, clickAreaType);
            this.f6610a.b();
            this.f6610a.setVisibility(8);
            this.b.removeView(this.f6610a);
        }
    }

    public class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6611a;
        public final /* synthetic */ DownloadButtonICP b;

        public f(View view, DownloadButtonICP downloadButtonICP) {
            this.f6611a = view;
            this.b = downloadButtonICP;
        }

        @Override // java.lang.Runnable
        public void run() {
            View findViewById = this.f6611a.findViewById(a0.h5);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams.leftMargin = w8.a(MimoTemplateView.this.getContext(), 7.0f);
            layoutParams.rightMargin = w8.a(MimoTemplateView.this.getContext(), 7.0f);
            layoutParams.width = findViewById.getWidth() - w8.a(MimoTemplateView.this.getContext(), 14.0f);
        }
    }

    public class g implements z7 {

        public class a implements CommonActionHandler.c {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f6613a;
            public final /* synthetic */ ClickAreaType b;
            public final /* synthetic */ g6 c;

            public a(View view, ClickAreaType clickAreaType, g6 g6Var) {
                this.f6613a = view;
                this.b = clickAreaType;
                this.c = g6Var;
            }

            @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
            public void a(boolean z) {
                MimoTemplateView.this.notifyViewClicked(this.f6613a, this.b, z, this.c);
            }
        }

        public g() {
        }

        @Override // com.miui.zeus.mimo.sdk.z7
        public void onClick(View view, ClickAreaType clickAreaType) {
            if (MimoTemplateView.this.mAdInfo == null) {
                m.b(s.d(new byte[]{125, 10, 90, 91, 54, 87, 12, Ascii.NAK, 94, 81, 67, 3, 102, 10, 82, 67}, "0c74b2"), s.d(new byte[]{-46, -78, -35, -36, -28, -125, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -92, -21, -48, -118, -16, 3, -122, -127, -34, Byte.MIN_VALUE, -93, -70, -45, -39, -108, -42, -27, -106, -121, Byte.MIN_VALUE, -37, -126, -101, -118}, "50d9c8"));
                return;
            }
            if (com.miui.zeus.mimo.sdk.b.b(MimoTemplateView.this) < MimoTemplateView.this.mAdInfo.U0) {
                m.b(s.d(new byte[]{116, 122, 124, 33, 114}, "765b97"), s.d(new byte[]{-33, -31, -35, -42, -26, -125, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -92, -21, -35, -39, -16, 9, -124, -127, -34, Byte.MIN_VALUE, -93, -70, -46, -56, -127, -122, -3, -101, -122, -94, -27, -116, -78, ByteSourceJsonBootstrapper.UTF8_BOM_3, -47, -2, -74, -122, -34, -107, 77, -35, -18, -54, -38, -77, -118, -125, -105, -33, -116, -76, -43, -35, -40, -38, -41, -95, -67, Byte.MIN_VALUE, -81, -61, -126, Byte.MIN_VALUE, -12, -35, -48, -16, -43, -108, -115}, "8cd3a8"));
                com.miui.zeus.mimo.sdk.b.a(MimoTemplateView.this.mAdInfo, s.d(new byte[]{123, 121, 40, 112, 122, 102, 47, 42, 109, 98, 114, 53, 104, 122, 47, 96, 116}, "85a319"), s.d(new byte[]{-33, -77, -114, -41, -27, -33, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -92, -21, -35, -117, -93, 8, -121, -35, -34, Byte.MIN_VALUE, -93, -70, -46, -56, -127, -44, -82, -102, -123, -2, -27, -116, -78, ByteSourceJsonBootstrapper.UTF8_BOM_3, -47, -2, -74, -44, -115, -108, 78, -127, -18, -54, -38, -77, -118, -125, -105, -115, -33, -75, -42, -127, -40, -38, -41, -95, -67, Byte.MIN_VALUE, -81, -111, -47, -127, -9, -127, -48, -16, -43, -108, -115}, "8172bd"), System.currentTimeMillis(), (String) null, s.d(new byte[]{-125, -119, -115, -45, -93, -67, -124, -53, -117, -43, -82, -50, -127, -86, -74, -33, -78, -72, -121, -3, -68, -43, -115, -64, 74, -43, -67, -103, -38, -76, -36, Byte.MIN_VALUE, -99, -116, -33, -31, -46, -43, -117, -119, -41, -90, -21, -125, -91, -112, -47, -43, -13, -43, -125, -93, -43, -109, -37}, "f02627"));
                return;
            }
            if (AdMarkICP.a(view) || ClickAreaType.TYPE_CLOSE == clickAreaType) {
                MimoTemplateView.this.notifyViewClosed(view, clickAreaType);
                return;
            }
            g6 g6Var = null;
            if (MimoTemplateView.this.mShakeView != null) {
                g6 extShakeInfo = MimoTemplateView.this.mShakeView.getExtShakeInfo();
                MimoTemplateView.this.mShakeView.a();
                if (MimoTemplateView.this.mShakeView.getParent() != null) {
                    ((ViewGroup) MimoTemplateView.this.mShakeView.getParent()).removeView(MimoTemplateView.this.mShakeView);
                }
                MimoTemplateView.this.mShakeView = null;
                g6Var = extShakeInfo;
            }
            if (MimoTemplateView.this.mCommonActionHandler != null) {
                MimoTemplateView.this.mCommonActionHandler.b = new a(view, clickAreaType, g6Var);
                MimoTemplateView.this.mCommonActionHandler.a(MimoTemplateView.this.mAdInfo, clickAreaType);
            }
        }
    }

    public MimoTemplateView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public z7 getClickListener() {
        return new g();
    }

    private e6 getClickViewInfo(View view) {
        return new x5(view, this, this.mCloseICP, null, new View[]{this.mDownloadButtonICP}, this.mViewEventInfo, true, true).f6987a;
    }

    private String getIconPath(MimoAdInfo mimoAdInfo) {
        String b2 = mimoAdInfo.b(this.mIEventHandler);
        String str = mimoAdInfo.A;
        return !TextUtils.isEmpty(b2) ? b2 : !TextUtils.isEmpty(str) ? str : "";
    }

    private void getOriginWave(MimoAdInfo mimoAdInfo) {
        ViewGroup viewGroup = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.C2, (ViewGroup) this, true);
        initMarkView(viewGroup);
        initCloseView(viewGroup);
        initIconView(viewGroup);
        initSummaryView(viewGroup);
        initSixElementsView(viewGroup);
        initWaveView(viewGroup);
        resizeAdViewSize(mimoAdInfo, viewGroup, w8.a(getContext(), 257.0f));
    }

    private void getTemplateAd1() {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.p0, (ViewGroup) this, true);
        initMarkView(frameLayout);
        initCloseView(frameLayout);
        initIconView(frameLayout);
        initSixElementsView(frameLayout);
        initBrandView(frameLayout);
        resizeAdViewSize(this.mAdInfo, frameLayout, w8.a(getContext(), 257.0f));
    }

    private void getTemplateAd2() {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.V0, (ViewGroup) this, true);
        initMarkView(frameLayout);
        initCloseView(frameLayout);
        initSummaryView(frameLayout);
        initImageView(frameLayout);
        initSixElementsView(frameLayout);
        resizeAdViewSize(this.mAdInfo, frameLayout, w8.a(getContext(), 128.0f));
    }

    private void getTemplateAd3() {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.v1, (ViewGroup) this, true);
        initMarkView(frameLayout);
        initImageView(frameLayout);
        initCloseView(frameLayout);
        initSummaryView(frameLayout);
        initDownloadView(frameLayout);
        initSixElementsView(frameLayout);
        resizeAdViewSize(this.mAdInfo, frameLayout, w8.a(getContext(), 115.0f));
    }

    private void getTemplateAd4() {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.U1, (ViewGroup) this, true);
        initMarkView(frameLayout);
        initImageView(frameLayout);
        initCloseView(frameLayout);
        initSummaryView(frameLayout);
        initDownloadView(frameLayout);
        initSixElementsView(frameLayout);
        resizeAdViewSize(this.mAdInfo, frameLayout, w8.a(getContext(), 227.0f));
    }

    private void getTemplateAd5(boolean z) {
        View view = (FrameLayout) LayoutInflater.from(getContext()).inflate(z ? a0.f4 : a0.j2, (ViewGroup) this, true);
        initMarkView(view);
        initImageView(view);
        initCloseView(view);
        initSummaryView(view);
        initDownloadView(view);
        initSixElementsView(view, Color.parseColor(s.d(new byte[]{Ascii.ETB, 95, 5, 81, 83, 83, 7}, "49c755")), true);
        ViewGroup viewGroup = (RelativeLayout) view.findViewById(a0.G3);
        if (z) {
            MimoGiftBoxView mimoGiftBoxView = (MimoGiftBoxView) view.findViewById(a0.e);
            mimoGiftBoxView.post(new a(mimoGiftBoxView));
            initInPendantView(this.mAdInfo, mimoGiftBoxView, 0, true);
        } else {
            initInPendantView(this.mAdInfo, viewGroup, 0, true);
        }
        initBubble4View(this.mAdInfo, viewGroup, z);
        initTiltAngle(this.mAdInfo, viewGroup);
        initRedPacketRainView(this.mAdInfo, viewGroup);
        resizeAdViewSize(this.mAdInfo, view, w8.a(getContext(), 287.0f));
        initUniversalSlideView(viewGroup);
        initShakeView(this.mAdInfo, viewGroup);
    }

    private void getTemplateAd6() {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.G2, (ViewGroup) this, true);
        initMarkView(frameLayout);
        initCloseView(frameLayout);
        initBrandView(frameLayout);
        initSummaryView(frameLayout);
        initImagesView(this.mAdInfo.h(), frameLayout);
        initDownloadView(frameLayout);
        initSixElementsView(frameLayout);
        resizeAdViewSize(this.mAdInfo, frameLayout, w8.a(getContext(), 227.0f));
        resizeBrandViewWidth(frameLayout);
    }

    private void getTemplateAd7() {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.e3, (ViewGroup) this, true);
        initMarkView(frameLayout);
        initCloseView(frameLayout);
        initIconView(frameLayout);
        initSixElementsView(frameLayout);
        initBrandView(frameLayout);
        initDownloadView(frameLayout);
        resizeBrandViewWidth(frameLayout);
        resizeAdViewSize(this.mAdInfo, frameLayout, w8.a(getContext(), 265.0f));
    }

    private void getTemplateIcon() {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.W, (ViewGroup) this, true);
        initMarkView(frameLayout);
        initCloseView(frameLayout);
        initIconView(frameLayout);
    }

    private void getTextFloatingAd1(MimoAdInfo mimoAdInfo) {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.e1, (ViewGroup) this, true);
        RelativeLayout relativeLayout = (RelativeLayout) frameLayout.findViewById(a0.G3);
        initMarkView(frameLayout);
        initCloseView(frameLayout);
        initIconView(frameLayout);
        initVideoView(frameLayout, relativeLayout);
        initBrandView(frameLayout);
        initSixElementsView(frameLayout, Color.parseColor(s.d(new byte[]{19, 123, 5, 80, 3, 80, 7, 3, 84}, "0976e6")), false);
        initSummaryView(frameLayout);
        initDownloadView(frameLayout);
        initInPendantView(mimoAdInfo, (RelativeLayout) frameLayout.findViewById(a0.a5), 0, false);
        initBubble4View(mimoAdInfo, relativeLayout, false);
        resizeAdViewSize(mimoAdInfo, frameLayout, w8.a(getContext(), 221.0f));
        resizeFloatingDownloadBtnView(frameLayout, false);
        initRedPacketRainView(mimoAdInfo, relativeLayout);
        initUniversalSlideView(relativeLayout);
        initShakeView(mimoAdInfo, relativeLayout);
    }

    private void getTextFloatingAd2(MimoAdInfo mimoAdInfo) {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.D1, (ViewGroup) this, true);
        RelativeLayout relativeLayout = (RelativeLayout) frameLayout.findViewById(a0.G3);
        initVideoView(frameLayout, relativeLayout);
        initMarkView(frameLayout);
        initCloseView(frameLayout);
        initIconView(frameLayout);
        initBrandView(frameLayout);
        initSixElementsView(frameLayout, Color.parseColor(s.d(new byte[]{70, 113, 10, 87, 83, 85, 7, 3, 84}, "e38153")), false);
        initSummaryView(frameLayout);
        initDownloadView(frameLayout);
        initInPendantView(mimoAdInfo, (RelativeLayout) frameLayout.findViewById(a0.a5), 0, false);
        initBubble4View(mimoAdInfo, relativeLayout, false);
        resizeAdViewSize(mimoAdInfo, frameLayout, w8.a(getContext(), 272.3f));
        resizeFloatingDownloadBtnView(frameLayout, true);
        initRedPacketRainView(mimoAdInfo, relativeLayout);
        initUniversalSlideView(relativeLayout);
        initShakeView(mimoAdInfo, relativeLayout);
    }

    private void getVerticalTemplate1(MimoAdInfo mimoAdInfo) {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.h1, (ViewGroup) this, true);
        RelativeLayout relativeLayout = (RelativeLayout) frameLayout.findViewById(a0.G3);
        RelativeLayout relativeLayout2 = (RelativeLayout) frameLayout.findViewById(a0.c0);
        initVideoView(frameLayout, relativeLayout);
        initMarkView(frameLayout);
        initCloseView(frameLayout);
        initIconView(frameLayout);
        initBrandView(frameLayout);
        initSummaryView(frameLayout);
        initDownloadView(frameLayout);
        initSixElementsView(frameLayout, Color.parseColor(s.d(new byte[]{70, 84, 95, 94, 7, 3, 7}, "e298ae")), false);
        initInPendantView(mimoAdInfo, (RelativeLayout) frameLayout.findViewById(a0.a5), 0, false);
        initBubble6View(mimoAdInfo, relativeLayout);
        resizeVertical(mimoAdInfo, frameLayout);
        initRedPacketRainView(mimoAdInfo, relativeLayout);
        initUniversalSlideView(relativeLayout2);
        initShakeView(mimoAdInfo, relativeLayout2);
    }

    private void getVerticalTemplate2(MimoAdInfo mimoAdInfo) {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(a0.G0, (ViewGroup) this, true);
        RelativeLayout relativeLayout = (RelativeLayout) frameLayout.findViewById(a0.G3);
        initVideoView(frameLayout, relativeLayout);
        initMarkView(frameLayout);
        initCloseView(frameLayout);
        initIconView(frameLayout);
        initBrandView(frameLayout);
        initSummaryView(frameLayout);
        initDownloadView(frameLayout);
        initSixElementsView(frameLayout);
        initInPendantView(mimoAdInfo, (RelativeLayout) frameLayout.findViewById(a0.a5), 0, false);
        initBubble6View(mimoAdInfo, relativeLayout);
        resizeVertical(mimoAdInfo, frameLayout);
        initRedPacketRainView(mimoAdInfo, relativeLayout);
        initUniversalSlideView(relativeLayout);
        initShakeView(mimoAdInfo, relativeLayout);
    }

    private void initBrandView(View view) {
        BrandICP brandICP = (BrandICP) view.findViewById(a0.D0);
        if (com.miui.zeus.mimo.sdk.b.g(this.mAdInfo.i)) {
            brandICP.setVisibility(8);
        } else {
            brandICP.setVisibility(0);
            brandICP.a(this.mAdInfo.i, getClickListener());
        }
    }

    private void initBubble4View(MimoAdInfo mimoAdInfo, View view, boolean z) {
        int id;
        int i;
        if (com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.K0, s.d(new byte[]{81, 76, 1, 90, 95, 81}, "39c834"))) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int indexOfChild = viewGroup.indexOfChild(view);
            o7 o7Var = new o7(viewGroup.getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            if (z) {
                id = view.getId();
                i = 7;
            } else {
                layoutParams.addRule(6, view.getId());
                id = view.getId();
                i = 8;
            }
            layoutParams.addRule(i, id);
            if (indexOfChild >= 0) {
                viewGroup.addView(o7Var, indexOfChild + 1, layoutParams);
            } else {
                viewGroup.addView(o7Var, layoutParams);
            }
            o7Var.a(mimoAdInfo.L0, getClickListener());
        }
    }

    private void initBubble6View(MimoAdInfo mimoAdInfo, View view) {
        if (com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.K0, s.d(new byte[]{87, 65, 81, 84, 90, 83}, "543666"))) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int indexOfChild = viewGroup.indexOfChild(view);
            getResources().getConfiguration();
            p7 p7Var = new p7(viewGroup.getContext(), 1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(7, view.getId());
            if (indexOfChild >= 0) {
                viewGroup.addView(p7Var, indexOfChild + 1, layoutParams);
            } else {
                viewGroup.addView(p7Var, layoutParams);
            }
            p7Var.a(mimoAdInfo.L0, getClickListener());
        }
    }

    private void initCloseView(View view) {
        CloseICP closeICP = (CloseICP) view.findViewById(a0.E1);
        this.mCloseICP = closeICP;
        closeICP.setClickAreaListener(getClickListener());
    }

    private void initDownloadView(View view) {
        DownloadButtonICP downloadButtonICP = (DownloadButtonICP) view.findViewById(a0.s3);
        this.mDownloadButtonICP = downloadButtonICP;
        downloadButtonICP.a(this.mAdInfo, getClickListener());
    }

    private void initIconView(View view) {
        if (this.mAdInfo == null) {
            return;
        }
        IconICP iconICP = (IconICP) view.findViewById(a0.U);
        String iconPath = getIconPath(this.mAdInfo);
        if (!com.miui.zeus.mimo.sdk.b.h(iconPath)) {
            iconICP.setVisibility(8);
        } else {
            iconICP.setVisibility(0);
            iconICP.a(iconPath, getClickListener());
        }
    }

    private void initImageView(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(a0.G3);
        relativeLayout.removeAllViews();
        initVideoView(view, relativeLayout);
    }

    private void initImagesView(List<String> list, View view) {
        ImageICP imageICP = (ImageICP) view.findViewById(a0.F);
        ImageICP imageICP2 = (ImageICP) view.findViewById(a0.k);
        ImageICP imageICP3 = (ImageICP) view.findViewById(a0.s0);
        for (int i = 0; i < list.size(); i++) {
            if (i == 0) {
                imageICP.a(list.get(i), getClickListener());
            }
            if (i == 1) {
                imageICP2.a(list.get(i), getClickListener());
            }
            if (i == 2) {
                imageICP3.a(list.get(i), getClickListener());
            }
        }
    }

    private void initInPendantView(MimoAdInfo mimoAdInfo, ViewGroup viewGroup, int i, boolean z) {
        if (!com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.K0, s.d(new byte[]{91, 11, 52, 80, 10, 93, 0, 11, 70}, "2ed5d9")) || mimoAdInfo.L0.isEmpty() || getContext() == null) {
            return;
        }
        ImageICP imageICP = new ImageICP(getContext());
        imageICP.setClickAreaType(ClickAreaType.TYPE_MOD);
        imageICP.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageICP.a(mimoAdInfo.L0.get(0), getClickListener());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), 61.0f), w8.a(getContext(), 61.0f));
        layoutParams.rightMargin = w8.a(getContext(), 4.0f);
        layoutParams.addRule(z ? 20 : 21);
        if (i == 0) {
            layoutParams.addRule(15);
        } else {
            layoutParams.addRule(12);
            layoutParams.bottomMargin = w8.a(getContext(), 4.0f);
        }
        viewGroup.addView(imageICP, layoutParams);
    }

    private void initMarkView(View view) {
        if (this.mAdInfo == null) {
            return;
        }
        AdMarkICP adMarkICP = (AdMarkICP) view.findViewById(a0.y1);
        adMarkICP.setGravity(17);
        adMarkICP.a(this.mAdInfo, getClickListener());
    }

    private void initRedPacketRainView(MimoAdInfo mimoAdInfo, ViewGroup viewGroup) {
        String str = mimoAdInfo.K0;
        if (TextUtils.isEmpty(str) || !s.d(new byte[]{86, 74, 86, 19, 19, 11, 15, 2}, "289ccb").equals(str) || mimoAdInfo.L0.isEmpty()) {
            return;
        }
        Runnable runnable = this.showRedPacketRainViewRunnable;
        if (runnable != null) {
            p8.b.removeCallbacks(runnable);
        }
        d dVar = new d(viewGroup);
        this.showRedPacketRainViewRunnable = dVar;
        p8.b.postDelayed(dVar, mimoAdInfo.j());
    }

    private void initShakeView(MimoAdInfo mimoAdInfo, ViewGroup viewGroup) {
        if (!mimoAdInfo.a1 || mimoAdInfo.a(ClickAreaType.TYPE_NATIVE_SHAKE) == ClickEventType.CLICK_DISABLE) {
            return;
        }
        b8 b8Var = this.mShakeView;
        if (b8Var != null) {
            b8Var.a();
            viewGroup.removeView(this.mShakeView);
        }
        this.mShakeView = new b8(getContext(), null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        viewGroup.addView(this.mShakeView, layoutParams);
        this.mShakeView.a(mimoAdInfo, getClickListener());
        this.mShakeView.c();
    }

    private void initSixElementsView(View view) {
        initSixElementsView(view, Color.parseColor(s.d(new byte[]{19, 90, 7, 80, 0, 87, 82, 86, 1}, "0b7c3d")), false);
    }

    private void initSummaryView(View view) {
        String l = this.mAdInfo.l();
        SummaryICP summaryICP = (SummaryICP) view.findViewById(a0.K2);
        if (com.miui.zeus.mimo.sdk.b.g(l)) {
            summaryICP.setVisibility(8);
        } else {
            summaryICP.setVisibility(0);
            summaryICP.a(l, getClickListener());
        }
    }

    private void initTiltAngle(MimoAdInfo mimoAdInfo, View view) {
        if (!com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.K0, s.d(new byte[]{69, 12, 14, 65, 35, 11, 6, 9, 87}, "1eb5be")) || mimoAdInfo.L0.isEmpty()) {
            return;
        }
        ImageICP imageICP = new ImageICP(view.getContext());
        imageICP.setScaleType(ImageView.ScaleType.FIT_XY);
        imageICP.setClickAreaType(ClickAreaType.TYPE_MOD);
        imageICP.a(mimoAdInfo.L0.get(0), getClickListener());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(view.getContext(), 82.0f), w8.a(view.getContext(), 82.0f));
        layoutParams.addRule(8, view.getId());
        layoutParams.addRule(7, view.getId());
        ((ViewGroup) view.getParent()).addView(imageICP, layoutParams);
        SixElementsView sixElementsView = (SixElementsView) ((ViewGroup) view.getParent()).findViewById(a0.O1);
        if (sixElementsView != null) {
            sixElementsView.bringToFront();
        }
    }

    private void initUniversalSlideView(ViewGroup viewGroup) {
        MimoAdInfo mimoAdInfo = this.mAdInfo;
        if (mimoAdInfo == null || mimoAdInfo.a(ClickAreaType.TYPE_UNIVERSAL_SLIDE) == ClickEventType.CLICK_DISABLE) {
            return;
        }
        MimoUniversalSlideView mimoUniversalSlideView = new MimoUniversalSlideView(getContext(), null);
        mimoUniversalSlideView.a(this.mAdInfo, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        viewGroup.addView(mimoUniversalSlideView, layoutParams);
    }

    private void initVideoView(View view, RelativeLayout relativeLayout) {
        this.mVolumeBtnView = (ImageView) view.findViewById(a0.Q2);
        MimoMediaView mimoMediaView = new MimoMediaView(getContext());
        this.mimoMediaView = mimoMediaView;
        relativeLayout.addView(mimoMediaView, new FrameLayout.LayoutParams(-1, -1, 17));
        this.mimoMediaView.a(s.d(new byte[]{19, 87, 17, Ascii.NAK, 8, 1, 0, 9}, "e2caab").equalsIgnoreCase(this.mAdInfo.I) ? 1 : 2);
        this.mimoMediaView.setProgressViewVisibility(this.mAdInfo.y() ? 0 : 8);
        this.mimoMediaView.setPicStartCountDown(false);
        this.mimoMediaView.setLooping(true);
        this.mimoMediaView.setOnVideoAdListener(this);
        this.mimoMediaView.setMute(this.mIEventHandler.isMuted());
        this.mimoMediaView.a(this.mAdInfo, this.mIEventHandler, getClickListener());
        this.mVolumeBtnView.setOnClickListener(new b());
    }

    private void initWaveView(ViewGroup viewGroup) {
        WaveView waveView = (WaveView) viewGroup.findViewById(a0.n);
        waveView.setWavePositionLevel(1);
        waveView.w = (-1600) + (2000 / 5.0f);
        waveView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyViewClicked(View view, ClickAreaType clickAreaType, boolean z, g6 g6Var) {
        AdEvent adEvent = AdEvent.CLICK;
        MimoAdInfo mimoAdInfo = this.mAdInfo;
        i6 i6Var = this.mViewEventInfo;
        String d2 = s.d(new byte[]{51}, "c6b931");
        if (z) {
            clickAreaType = ClickAreaType.TYPE_CPM_BUTTON;
        }
        com.miui.zeus.mimo.sdk.b.a(adEvent, mimoAdInfo, i6Var, f6.a(d2, clickAreaType, getClickViewInfo(view), g6Var));
        r3 r3Var = this.mIEventHandler;
        if (r3Var != null) {
            r3Var.onClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyViewClosed(View view, ClickAreaType clickAreaType) {
        com.miui.zeus.mimo.sdk.b.a(AdEvent.CLOSE, this.mAdInfo, this.mViewEventInfo, f6.a(null, getClickViewInfo(view), clickAreaType));
        r3 r3Var = this.mIEventHandler;
        if (r3Var != null) {
            r3Var.onClickCloseView();
        }
    }

    private void resizeAdViewSize(MimoAdInfo mimoAdInfo, View view, int i) {
        RelativeLayout relativeLayout;
        int a2;
        if (mimoAdInfo == null || view == null || com.miui.zeus.mimo.sdk.b.g(mimoAdInfo.h0) || com.miui.zeus.mimo.sdk.b.g(mimoAdInfo.i0) || (relativeLayout = (RelativeLayout) view.findViewById(a0.a5)) == null) {
            return;
        }
        int a3 = com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.h0, 0);
        int a4 = com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.i0, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, i);
        }
        if (a3 != 0) {
            layoutParams.width = Math.min(w8.a(getContext(), a3), w8.d(getContext()));
        }
        if (a4 == 0) {
            int i2 = layoutParams.width;
            if (i2 <= 0) {
                layoutParams.height = i;
                relativeLayout.setLayoutParams(layoutParams);
            }
            a2 = Math.min(Math.max((int) (i2 / ((w8.a(getContext(), 392.0f) * 1.0f) / i)), i), w8.d(getContext()));
        } else {
            a2 = w8.a(getContext(), a4);
        }
        layoutParams.height = a2;
        relativeLayout.setLayoutParams(layoutParams);
    }

    private static void resizeBrandViewWidth(FrameLayout frameLayout) {
        com.miui.zeus.mimo.sdk.b.a((LinearLayout) frameLayout.findViewById(a0.F1), (AdMarkICP) frameLayout.findViewById(a0.y1), (BrandICP) frameLayout.findViewById(a0.D0));
    }

    private void resizeFloatingDownloadBtnView(View view, boolean z) {
        if (!z || (TextUtils.isEmpty(this.mAdInfo.i) && TextUtils.isEmpty(this.mAdInfo.A))) {
            if (z || (TextUtils.isEmpty(this.mAdInfo.l()) && TextUtils.isEmpty(this.mAdInfo.i) && TextUtils.isEmpty(this.mAdInfo.A))) {
                DownloadButtonICP downloadButtonICP = (DownloadButtonICP) view.findViewById(a0.s3);
                downloadButtonICP.post(new f(view, downloadButtonICP));
                requestLayout();
            }
        }
    }

    private void resizeVertical(MimoAdInfo mimoAdInfo, View view) {
        if (mimoAdInfo == null || view == null || com.miui.zeus.mimo.sdk.b.g(mimoAdInfo.h0) || com.miui.zeus.mimo.sdk.b.g(mimoAdInfo.i0)) {
            return;
        }
        int a2 = w8.a(getContext(), 393.0f);
        int a3 = w8.a(getContext(), 220.7f);
        int a4 = TextUtils.isEmpty(mimoAdInfo.h0) ? 0 : com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.h0, 0);
        int a5 = TextUtils.isEmpty(mimoAdInfo.i0) ? 0 : com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.i0, 0);
        View findViewById = view.findViewById(a0.a5);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        findViewById.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ViewGroup.LayoutParams layoutParams3 = layoutParams2;
        if (layoutParams2 == null) {
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(a3, a2);
            layoutParams4.addRule(13);
            layoutParams3 = layoutParams4;
        }
        Context context = getContext();
        int a6 = a4 == 0 ? w8.a(context, 220.7f) : Math.min(w8.a(context, a4), w8.d(getContext()));
        layoutParams3.width = a6;
        layoutParams3.height = a5 == 0 ? (int) (a6 / 0.56f) : Math.min(w8.a(getContext(), a5), (int) (w8.d(getContext()) / 0.56f));
        view.setLayoutParams(layoutParams3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMute(boolean z) {
        MimoMediaView mimoMediaView = this.mimoMediaView;
        if (mimoMediaView != null) {
            mimoMediaView.setMute(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRedPacketRainView(MimoAdInfo mimoAdInfo, ViewGroup viewGroup, List<String> list) {
        j7 j7Var = new j7(getContext(), null);
        j7Var.setDuration(mimoAdInfo.J0 * 1000);
        j7Var.setImages(list);
        j7Var.setRedPacketItemClickListener(new e(j7Var, viewGroup));
        j7Var.a();
        viewGroup.addView(j7Var, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        MimoMediaView mimoMediaView = this.mimoMediaView;
        if (mimoMediaView != null) {
            mimoMediaView.b();
        }
        CommonActionHandler commonActionHandler = this.mCommonActionHandler;
        if (commonActionHandler != null) {
            commonActionHandler.a();
        }
        DownloadButtonICP downloadButtonICP = this.mDownloadButtonICP;
        if (downloadButtonICP != null) {
            downloadButtonICP.a();
        }
        Runnable runnable = this.showRedPacketRainViewRunnable;
        if (runnable != null) {
            p8.b.removeCallbacks(runnable);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onCreateViewSuccess(i iVar) {
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onPicEnd() {
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onPicMode() {
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoEnd() {
        MimoMediaView mimoMediaView = this.mimoMediaView;
        if (mimoMediaView == null) {
            return;
        }
        mimoMediaView.setProgress(100);
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoError() {
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoPause() {
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoProgressUpdate(int i, int i2) {
        MimoMediaView mimoMediaView = this.mimoMediaView;
        if (mimoMediaView == null) {
            return;
        }
        mimoMediaView.setProgress((i * 100) / i2);
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoResume() {
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoStart() {
        if (this.mimoMediaView == null) {
            return;
        }
        ImageView imageView = this.mVolumeBtnView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.mimoMediaView.setProgress(0);
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVolumeChanged(boolean z) {
        ImageView imageView = this.mVolumeBtnView;
        if (imageView != null) {
            imageView.setSelected(!z);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
        if (this.mAdInfo == null) {
            return;
        }
        MimoMediaView mimoMediaView = this.mimoMediaView;
        if (mimoMediaView != null) {
            mimoMediaView.a();
        }
        b8 b8Var = this.mShakeView;
        if (b8Var != null) {
            b8Var.a();
        }
        Runnable runnable = this.showRedPacketRainViewRunnable;
        if (runnable != null) {
            p8.b.removeCallbacks(runnable);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
        if (this.mAdInfo == null) {
            return;
        }
        MimoMediaView mimoMediaView = this.mimoMediaView;
        if (mimoMediaView != null) {
            mimoMediaView.c();
        }
        b8 b8Var = this.mShakeView;
        if (b8Var != null) {
            b8Var.c();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        if (mimoAdInfo == null || getContext() == null) {
            return;
        }
        this.mAdInfo = mimoAdInfo;
        setCLickAreaListener(getClickListener());
        this.mIEventHandler = r3Var;
        this.mCommonActionHandler = new CommonActionHandler(getContext(), activity, r3Var);
        removeAllViews();
        if (s.d(new byte[]{94, SignedBytes.MAX_POWER_OF_TWO, 10, 6, 94, 13, 53, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 69, 87, 82}, "12ca7c").equals(mimoAdInfo.p0.trim())) {
            getTemplateAd1();
            return;
        }
        if (s.d(new byte[]{9, 70, 80, 4, 93, 88, 53, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 91, 7, Ascii.DC2, 81, 11}, "f49c46").equals(mimoAdInfo.p0.trim())) {
            getTemplateAd2();
            return;
        }
        if (s.d(new byte[]{87, 19, 12, 83, 8, 87, 53, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 76, 4, 86}, "8ae4a9").equals(mimoAdInfo.p0.trim())) {
            getTemplateAd3();
            return;
        }
        if (s.d(new byte[]{9, 19, 94, 4, 81, 11, 53, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 91, 7, Ascii.DC2, 4, 3}, "fa7c8e").equals(mimoAdInfo.p0.trim())) {
            getTemplateAd4();
            return;
        }
        if (!s.d(new byte[]{86, 69, 10, 85, 92, 15, 53, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 77, 82, 86}, "97c25a").equals(mimoAdInfo.p0.trim())) {
            if (s.d(new byte[]{9, Ascii.ETB, 89, 80, 13, 8, 53, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 91, 7, Ascii.DC2, 0, 6}, "fe07df").equals(mimoAdInfo.p0.trim())) {
                getTemplateAd6();
                return;
            }
            if (s.d(new byte[]{94, Ascii.SYN, 15, 2, 95, 94, 53, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 69, 1, 94}, "1dfe60").equals(mimoAdInfo.p0.trim())) {
                getTemplateAd7();
                return;
            }
            if (s.d(new byte[]{14, 12, 68, 95, 75, 10, 15, 17, 83, 92, 112, 15, 0, Ascii.ETB}, "fc661e").equals(mimoAdInfo.p0.trim())) {
                getTemplateAd5(true);
                return;
            }
            if (s.d(new byte[]{94, 83, 70, 91, 78, 85, 40, 6, 93, 94}, "022280").equals(mimoAdInfo.p0.trim())) {
                getTemplateIcon();
                return;
            }
            if (s.d(new byte[]{Ascii.DC2, 84, Ascii.EM, Ascii.SYN, 115, 84, 14, 4, 70, 89, 89, 1, 87}, "f1ab58").equals(mimoAdInfo.p0.trim())) {
                getTextFloatingAd1(mimoAdInfo);
                return;
            }
            if (s.d(new byte[]{17, 81, Ascii.FS, 16, 119, 15, 14, 4, 70, 89, 89, 1, 87}, "e4dd1c").equals(mimoAdInfo.p0.trim())) {
                getTextFloatingAd2(mimoAdInfo);
                return;
            }
            if (s.d(new byte[]{Ascii.ETB, 93, Ascii.DC4, 67, 89, 2, 0, 9, 102, 85, 90, Ascii.SYN, 13, 89, Ascii.DC2, 82, 1}, "a8f70a").equals(mimoAdInfo.p0.trim())) {
                getVerticalTemplate1(mimoAdInfo);
                return;
            } else if (s.d(new byte[]{19, 7, 70, 76, 80, 83, 0, 9, 102, 85, 90, Ascii.SYN, 9, 3, SignedBytes.MAX_POWER_OF_TWO, 93, 11}, "eb4890").equals(mimoAdInfo.p0.trim())) {
                getVerticalTemplate2(mimoAdInfo);
                return;
            } else if (s.d(new byte[]{94, 69, 81, 87, 93, 10, 53, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 69, 82, 9, 111, 67, 5, Ascii.ETB, 0}, "17804d").equals(mimoAdInfo.p0.trim())) {
                getOriginWave(mimoAdInfo);
                return;
            }
        }
        getTemplateAd5(false);
    }

    public MimoTemplateView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void initSixElementsView(View view, int i, boolean z) {
        SixElementsView sixElementsView = (SixElementsView) view.findViewById(a0.O1);
        sixElementsView.setVisibility(this.mAdInfo.x() ? 0 : 4);
        sixElementsView.setTextColor(i);
        MimoAdInfo mimoAdInfo = this.mAdInfo;
        String str = mimoAdInfo.i;
        String str2 = mimoAdInfo.k;
        String e2 = mimoAdInfo.e();
        MimoAdInfo mimoAdInfo2 = this.mAdInfo;
        sixElementsView.a(str, str2, e2, mimoAdInfo2.m, mimoAdInfo2.l, mimoAdInfo2.n, z);
        sixElementsView.setOnItemClickListener(new c());
        View findViewById = view.findViewById(a0.I);
        if (findViewById != null) {
            findViewById.setVisibility(this.mAdInfo.x() ? 0 : 4);
        }
    }

    public MimoTemplateView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.INPENDANT_POSITION_MIDDLE = 0;
        this.showRedPacketRainViewRunnable = null;
    }
}
