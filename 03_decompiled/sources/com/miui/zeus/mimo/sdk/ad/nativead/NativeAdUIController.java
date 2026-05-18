package com.miui.zeus.mimo.sdk.ad.nativead;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.NativeAd;
import com.miui.zeus.mimo.sdk.ad.nativead.view.NativeAdView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.common.CommonEventImpl;
import com.miui.zeus.mimo.sdk.common.ViewEventHelper;
import com.miui.zeus.mimo.sdk.common.ViewMeasureHelper;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.e6;
import com.miui.zeus.mimo.sdk.f6;
import com.miui.zeus.mimo.sdk.g6;
import com.miui.zeus.mimo.sdk.h4;
import com.miui.zeus.mimo.sdk.i6;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.utils.ApkTools;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.AdImpressMonitor;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.x5;
import com.xiaomi.mediationannotation.HideMethod;
import ijiami_1011.s.s.s;
import java.util.Map;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class NativeAdUIController {

    /* renamed from: a, reason: collision with root package name */
    public View f6565a;
    public NativeAdViewBinder b;
    public CommonActionHandler c;
    public MimoAdInfo d;
    public final CommonEventImpl e;
    public b f;
    public final Handler g;
    public AdImpressMonitor h;
    public String i;
    public String j;
    public boolean k;
    public ViewEventHelper l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final float q;
    public ImageView r;
    public TextView s;
    public SixElementsView t;
    public View u;
    public View v;
    public View w;
    public MimoMediaView x;
    public Map<String, String> y;

    public class a implements CommonActionHandler.c {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ClickAreaType f6566a;
        public final /* synthetic */ i6 b;
        public final /* synthetic */ x5 c;

        public a(ClickAreaType clickAreaType, i6 i6Var, x5 x5Var) {
            this.f6566a = clickAreaType;
            this.b = i6Var;
            this.c = x5Var;
        }

        @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
        public void a(boolean z) {
            Map<String, String> map;
            ClickAreaType clickAreaType = this.f6566a;
            if (clickAreaType != ClickAreaType.TYPE_NATIVE_SHAKE || (map = NativeAdUIController.this.y) == null) {
                NativeAdUIController nativeAdUIController = NativeAdUIController.this;
                AdEvent adEvent = AdEvent.CLICK;
                i6 i6Var = this.b;
                if (z) {
                    clickAreaType = ClickAreaType.TYPE_CPM_BUTTON;
                }
                com.miui.zeus.mimo.sdk.b.a(adEvent, nativeAdUIController.d, i6Var, f6.a(clickAreaType, this.c.f6987a));
            } else {
                String str = map.get(s.d(new byte[]{58, 104, 40, 116, 60, Base64.padSymbol, 32, 38, 113}, "b7e5db"));
                String str2 = NativeAdUIController.this.y.get(s.d(new byte[]{Base64.padSymbol, 59, 46, 117, 105, 106, 32, 38, 113}, "ddc415"));
                String str3 = NativeAdUIController.this.y.get(s.d(new byte[]{111, 60, 40, 117, 105, 110, 32, 38, 113}, "5ce411"));
                NativeAdUIController nativeAdUIController2 = NativeAdUIController.this;
                AdEvent adEvent2 = AdEvent.CLICK;
                i6 i6Var2 = this.b;
                ClickAreaType clickAreaType2 = z ? ClickAreaType.TYPE_CPM_BUTTON : this.f6566a;
                e6 e6Var = this.c.f6987a;
                g6 g6Var = new g6();
                g6Var.f6723a = str;
                g6Var.b = str2;
                g6Var.c = str3;
                g6Var.i = s.d(new byte[]{54, 9, 87, 10, 1}, "ea6ad0");
                com.miui.zeus.mimo.sdk.b.a(adEvent2, nativeAdUIController2.d, i6Var2, f6.a(null, clickAreaType2, e6Var, g6Var));
            }
            b bVar = NativeAdUIController.this.f;
            if (bVar != null) {
                bVar.onAdClick();
            }
        }
    }

    public interface b extends NativeAd.NativeAdInteractionListener {
    }

    public NativeAdUIController() {
        Handler handler = new Handler(Looper.getMainLooper());
        this.g = handler;
        this.e = new CommonEventImpl(p8.a());
        this.m = w8.a(p8.a(), 18.0f);
        this.n = w8.a(p8.a(), 60.0f);
        this.o = w8.a(p8.a(), 70.0f);
        this.p = w8.a(p8.a(), 7.0f);
        this.q = w8.a(p8.a(), 41.0f);
        this.h = new AdImpressMonitor(handler);
    }

    public final SixElementsView a(NativeAdView nativeAdView) {
        SixElementsView sixElementsView = new SixElementsView(nativeAdView.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = w8.a(nativeAdView.getContext(), 20.0f);
        layoutParams.rightMargin = w8.a(nativeAdView.getContext(), 20.0f);
        sixElementsView.setTextColor(-2144128205);
        layoutParams.gravity = 8388691;
        layoutParams.bottomMargin = w8.a(nativeAdView.getContext(), 8.0f);
        nativeAdView.addView(sixElementsView, layoutParams);
        return sixElementsView;
    }

    public void a() {
        CommonActionHandler commonActionHandler = this.c;
        if (commonActionHandler != null) {
            commonActionHandler.a();
        }
        AdImpressMonitor adImpressMonitor = this.h;
        if (adImpressMonitor != null) {
            this.g.removeCallbacks(adImpressMonitor);
        }
        View view = this.f6565a;
        if (view == null || !(view instanceof NativeAdView)) {
            return;
        }
        ((NativeAdView) view).removeAllViews();
        NativeAdViewBinder nativeAdViewBinder = this.b;
        if (nativeAdViewBinder != null) {
            nativeAdViewBinder.destroy();
            this.b = null;
        }
        this.f6565a = null;
        this.d = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
    }

    public final void a(MimoAdError mimoAdError) {
        b bVar = this.f;
        if (bVar != null) {
            ((NativeAdImpl) bVar).b(mimoAdError, h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_SHOW_AD, mimoAdError));
        }
    }

    public final boolean a(View view, int i) {
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            if (gradientDrawable.getColor() != null) {
                int colorForState = gradientDrawable.getColor().getColorForState(view.getDrawableState(), 0);
                return Color.alpha(colorForState) < 255 ? ((double) (Color.alpha(i) - Color.alpha(colorForState))) < 102.0d : ColorUtils.calculateContrast(i, colorForState) <= 1.5d;
            }
        } else if (background instanceof ColorDrawable) {
            int color = ((ColorDrawable) background).getColor();
            return Color.alpha(color) < 255 ? ((double) (Color.alpha(i) - Color.alpha(color))) < 102.0d : ColorUtils.calculateContrast(i, color) <= 1.5d;
        }
        return false;
    }

    public static void a(NativeAdUIController nativeAdUIController) {
        ViewMeasureHelper viewMeasureHelper = new ViewMeasureHelper(nativeAdUIController.f6565a, nativeAdUIController.v, nativeAdUIController.w, new View[]{nativeAdUIController.u}, true, true, false);
        nativeAdUIController.d.V = true;
        nativeAdUIController.f6565a.setTag(Boolean.TRUE);
        com.miui.zeus.mimo.sdk.b.a(AdEvent.VIEW, nativeAdUIController.d, (i6) null, f6.a(nativeAdUIController.j, viewMeasureHelper.f6668a));
        com.miui.zeus.mimo.sdk.b.c(nativeAdUIController.i);
        b bVar = nativeAdUIController.f;
        if (bVar != null) {
            bVar.onAdShow();
        }
    }

    @HideMethod(false)
    public boolean a(int i) {
        ClickAreaType clickAreaType;
        if (this.f6565a == null) {
            return true;
        }
        if (i != 1) {
            if (i == 2) {
                clickAreaType = ClickAreaType.TYPE_NATIVE_SCROLL;
            }
            return false;
        }
        clickAreaType = ClickAreaType.TYPE_NATIVE_SHAKE;
        MimoAdInfo mimoAdInfo = this.d;
        if (mimoAdInfo != null) {
            return mimoAdInfo.a(mimoAdInfo.Y, clickAreaType.getTag());
        }
        return false;
    }

    public final void a(View view, ClickAreaType clickAreaType) {
        i6 i6Var;
        if (ApkTools.a() || clickAreaType == ClickAreaType.TYPE_NATIVE_SHAKE || clickAreaType == ClickAreaType.TYPE_NATIVE_SCROLL || clickAreaType == ClickAreaType.TYPE_UNIVERSAL_SLIDE || clickAreaType == ClickAreaType.TYPE_SWIPEUP) {
            if (this.d == null) {
                m.b(s.d(new byte[]{119, 81, 69, 91, 16, 87, 32, 1, 103, 121, 116, 9, 87, 68, 67, 93, 10, 94, 4, Ascii.ETB}, "9012f2"), s.d(new byte[]{19, 85, 68, 94, 12, 66, 12, 38, 94, 89, 84, 13, 67, 93, 119, 92, 42, 94, 7, 10, Ascii.DC2, 89, 68, 70, 13, 69, 90, 84}, "c068c0"));
                return;
            }
            if (com.miui.zeus.mimo.sdk.b.b(this.f6565a) < this.d.U0) {
                m.b(s.d(new byte[]{43, 5, Ascii.ETB, 12, 79, 3, 32, 1, 103, 121, 116, 9, 11, 16, 17, 10, 85, 10, 4, Ascii.ETB}, "edce9f"), s.d(new byte[]{-126, -73, -38, -45, -73, -117, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -92, -21, Byte.MIN_VALUE, -113, -9, 12}, "e5c600") + MimoAdError.ERROR_9003.getErrorMsg());
                com.miui.zeus.mimo.sdk.b.a(this.d, s.d(new byte[]{122, 117, 43, 115, 42, Base64.padSymbol, 47, 42, 109, 98, 114, 53, 105, 118, 44, 99, 36}, "99b0ab"), s.d(new byte[]{-124, -70, Byte.MIN_VALUE, -125, ByteSourceJsonBootstrapper.UTF8_BOM_3, -125, -123, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -92, -21, -122, -126, -83, 92, -35, -127, -34, Byte.MIN_VALUE, -93, -70, -46, -56, -38, -35, -96, -50, -33, -94, -27, -116, -78, ByteSourceJsonBootstrapper.UTF8_BOM_3, -47, -2, -19, -35, -125, -64, Ascii.DC4, -35, -18, -54, -38, -77, -118, -125, -52, -124, -47, -31, -116, -35, -40, -38, -41, -95, -67, Byte.MIN_VALUE, -12, -104, -33, -43, -83, -35, -48, -16, -43, -108, -115}, "c89f88"), System.currentTimeMillis(), (String) null, s.d(new byte[]{Byte.MIN_VALUE, -35, -35, -36, -90, -72, -124, -53, -117, -43, -82, -50, -126, -2, -26, -48, -73, -67, -121, -3, -68, -43, -115, -64, 73, -127, -19, -106, -33, -79, -36, Byte.MIN_VALUE, -99, -116, -33, -31, -47, -127, -37, -122, -46, -93, -21, -125, -91, -112, -47, -43, -16, -127, -45, -84, -48, -106, -37}, "edb972"));
                return;
            }
            View view2 = this.f6565a;
            i6 i6Var2 = null;
            if (view2 instanceof NativeAdView) {
                i6Var = ((NativeAdView) view2).getViewEventInfo();
                if (!this.c.c(this.d, clickAreaType)) {
                    return;
                }
                if (clickAreaType != ClickAreaType.TYPE_NATIVE_SHAKE) {
                    View view3 = this.f6565a;
                    if ((view3 instanceof NativeAdView) && ((NativeAdView) view3).getEvent() == 0) {
                        return;
                    }
                }
            } else {
                i6Var = null;
            }
            if (i6Var == null) {
                ViewEventHelper viewEventHelper = this.l;
                if (viewEventHelper != null) {
                    i6Var2 = viewEventHelper.f6667a;
                }
            } else {
                i6Var2 = i6Var;
            }
            x5 x5Var = new x5(view, this.f6565a, this.v, this.w, new View[]{this.u}, i6Var2, true, true);
            m.a(s.d(new byte[]{118, 85, Ascii.NAK, 89, 79, 6, 32, 1, 103, 121, 116, 9, 86, SignedBytes.MAX_POWER_OF_TWO, 19, 95, 85, 15, 4, Ascii.ETB}, "84a09c"), s.d(new byte[]{90, 10, 37, 91, 93, 85, 10, 0, 86}, "5df746"));
            View view4 = this.f6565a;
            if (view4 instanceof NativeAdView) {
                ((NativeAdView) view4).resetEvent();
            }
            CommonActionHandler commonActionHandler = this.c;
            commonActionHandler.b = new a(clickAreaType, i6Var2, x5Var);
            commonActionHandler.a(this.d, clickAreaType);
        }
    }
}
