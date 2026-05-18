package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardPSkipCountDownView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.click.MarketDownloadHandler;
import com.miui.zeus.mimo.sdk.download.AutoDownloadController;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.MimoUniversalSlideView;
import com.miui.zeus.mimo.sdk.view.MimoVideoTipsView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class f2 extends RootICP implements IBindDataView, y6, z7, SixElementsView.e, n, CommonActionHandler.b {
    public static final String F = "f2";
    public boolean A;
    public final Runnable B;
    public Runnable C;
    public final Runnable D;
    public final Runnable E;

    /* renamed from: a, reason: collision with root package name */
    public ImageView f6696a;
    public MimoMediaView b;
    public SixElementsView c;
    public MimoVideoTipsView d;
    public a2 e;
    public MimoAdInfo f;
    public r3 g;
    public Activity h;
    public RewardPSkipCountDownView i;
    public long j;
    public int k;
    public boolean l;
    public boolean m;
    public c7 n;
    public i7 o;
    public AutoDownloadController p;
    public FrameLayout q;
    public boolean r;
    public long s;
    public b7 t;
    public b8 u;
    public Runnable v;
    public boolean w;
    public long x;
    public boolean y;
    public CommonActionHandler z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f2.this.a();
        }
    }

    public class b implements DialogInterface.OnShowListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            f2.this.i();
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            f2.this.h();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f2.this.a();
        }
    }

    public class e implements CommonActionHandler.c {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ClickAreaType f6701a;
        public final /* synthetic */ e6 b;
        public final /* synthetic */ g6 c;

        public e(ClickAreaType clickAreaType, e6 e6Var, g6 g6Var) {
            this.f6701a = clickAreaType;
            this.b = e6Var;
            this.c = g6Var;
        }

        @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
        public void a(boolean z) {
            f2.this.b(5);
            f2.this.a(AdEvent.CLICK, f6.a(ijiami_1011.s.s.s.d(new byte[]{96}, "06bff4"), z ? ClickAreaType.TYPE_CPM_BUTTON : this.f6701a, this.b, this.c));
            r3 r3Var = f2.this.g;
            if (r3Var != null) {
                r3Var.onClicked();
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a2 a2Var = f2.this.e;
            if (a2Var != null) {
                a2Var.dismiss();
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f2.this.w = false;
            f2 f2Var = f2.this;
            if (f2Var.y || f2Var.f.i() == null) {
                return;
            }
            f2.this.b(2);
            RewardPSkipCountDownView rewardPSkipCountDownView = f2.this.i;
            if (rewardPSkipCountDownView != null) {
                rewardPSkipCountDownView.a();
                f2.this.i.h = true;
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b7 b7Var = f2.this.t;
            if (b7Var != null) {
                b7Var.dismiss();
            }
            f2 f2Var = f2.this;
            if (f2Var.y) {
                f2Var.b();
            }
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f2.this.setMute(!r2.c());
        }
    }

    public class j implements RewardPSkipCountDownView.c {
        public j() {
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f2.this.getContext() != null) {
                Toast.makeText(f2.this.getContext(), ijiami_1011.s.s.s.d(new byte[]{-35, -109, -66, -37, -58, -9, -124, ByteSourceJsonBootstrapper.UTF8_BOM_1, -110, -40, -118, -37, -47, -116, -107, Ascii.RS, -116, -55, -42, -126, -102, -67, -46, -10, ByteSourceJsonBootstrapper.UTF8_BOM_2}, "5482df"), 0).show();
            }
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Activity activity;
            String d;
            String[] strArr;
            f2 f2Var = f2.this;
            a2 a2Var = f2Var.e;
            if (a2Var == null || (activity = f2Var.h) == null) {
                return;
            }
            MimoAdInfo mimoAdInfo = f2Var.f;
            if (mimoAdInfo.o()) {
                if (!r6.a(p8.f6839a, mimoAdInfo)) {
                    d = com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.A0) ? mimoAdInfo.A0 : ijiami_1011.s.s.s.d(new byte[]{-44, -56, ByteSourceJsonBootstrapper.UTF8_BOM_2, -36, -102, -74, -124, -53, -66, -42, ByteSourceJsonBootstrapper.UTF8_BOM_3, -10, 10, Byte.MIN_VALUE, -67, -92, -36, -70, -20, -115, -107, -109, -34, -14, -80, -125, -105, -94, -36, -71, -48, 68}, "1f2493");
                } else if (com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.D0)) {
                    d = mimoAdInfo.D0;
                } else {
                    d = ijiami_1011.s.s.s.d(new byte[]{-42, -19, -9, -47, -115, -29, -124, -33, -90, -41, -93, -50, 11, -116, -61, -74, -42, -1, -22}, "0dd41c") + mimoAdInfo.C0 + ijiami_1011.s.s.s.d(new byte[]{-48, -97, -96, -116, -112, -78, -124, -22, -92, -43, -110, -16, -46, -78, -125, 68}, "782e24");
                }
            } else if (com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.B0)) {
                d = mimoAdInfo.B0;
            } else {
                d = ijiami_1011.s.s.s.d(new byte[]{-34, -20, -85, -124, -115, -28, -124, -36, -115, -43, -90, -20, 3, -115, -97, -29, -42, -8, -22}, "8e8a1d") + mimoAdInfo.C0 + ijiami_1011.s.s.s.d(new byte[]{-47, -63, -95, -48, -112, -29, -124, -22, -92, -43, -110, -16, -45, -20, -126, Ascii.CAN}, "6f392e");
            }
            if (!TextUtils.isEmpty(d)) {
                String[] split = d.split(ijiami_1011.s.s.s.d(new byte[]{9}, "2d561c"));
                if (split.length != 0) {
                    String str = split[0];
                    String str2 = split.length > 1 ? split[1] : null;
                    if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                        if (TextUtils.isEmpty(str)) {
                            str = "";
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "";
                        }
                        strArr = new String[]{str, str2};
                        a2Var.a(activity, strArr, f2.this.getGuideTargetView(), null);
                    }
                }
            }
            strArr = null;
            a2Var.a(activity, strArr, f2.this.getGuideTargetView(), null);
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f2.this.g();
        }
    }

    public f2(@NonNull Context context) {
        this(context, null);
    }

    public void a() {
        com.miui.zeus.mimo.sdk.m.a(F, ijiami_1011.s.s.s.d(new byte[]{84, 89, 13, 80, 67, 94, 32, 1}, "20c906"));
        c7 c7Var = this.n;
        if (c7Var != null) {
            c7Var.dismiss();
            this.n = null;
        }
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.b();
            this.b = null;
        }
        r3 r3Var = this.g;
        if (r3Var != null) {
            r3Var.onClickCloseView();
        }
        Activity activity = this.h;
        if (activity != null) {
            activity.finish();
        }
    }

    public void b() {
        a2 a2Var = this.e;
        if (a2Var != null) {
            a2Var.dismiss();
            this.e = null;
        }
        i7 i7Var = this.o;
        if (i7Var != null) {
            i7Var.onNeedEndPage();
        }
    }

    public boolean c() {
        return this.b.e;
    }

    public boolean d() {
        return true;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        CommonActionHandler commonActionHandler = this.z;
        if (commonActionHandler != null) {
            commonActionHandler.a();
        }
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.b();
            this.b = null;
        }
        AutoDownloadController autoDownloadController = this.p;
        if (autoDownloadController != null) {
            autoDownloadController.c();
            this.p = null;
        }
        a2 a2Var = this.e;
        if (a2Var != null) {
            a2Var.dismiss();
        }
        Runnable runnable = this.D;
        if (runnable != null) {
            p8.b.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.E;
        if (runnable2 != null) {
            p8.b.removeCallbacks(runnable2);
        }
        Runnable runnable3 = this.B;
        if (runnable3 != null) {
            p8.b.removeCallbacks(runnable3);
        }
        removeShakeView();
        Runnable runnable4 = this.C;
        if (runnable4 != null) {
            p8.b.removeCallbacks(runnable4);
            this.C = null;
        }
    }

    public void e() {
    }

    public void f() {
    }

    public void g() {
        a2 a2Var = this.e;
        if (a2Var != null) {
            a2Var.dismiss();
            this.e = null;
        }
    }

    public e6 getClickViewInfo(View view) {
        return new x5(view, this, getCloseView(), null, getDownloadViews(), this.mViewEventInfo, false, false).f6987a;
    }

    public View getCloseView() {
        RewardPSkipCountDownView rewardPSkipCountDownView = this.i;
        if (rewardPSkipCountDownView == null) {
            return null;
        }
        return rewardPSkipCountDownView.getSkipView();
    }

    public abstract View[] getDownloadViews();

    public abstract View getGuideTargetView();

    public abstract int getLayoutId();

    public MimoMediaView getVideoView() {
        return this.b;
    }

    public FrameLayout getVideoViewContainer() {
        return this.q;
    }

    public void h() {
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.c();
        }
    }

    public void i() {
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.a();
        }
    }

    public void j() {
        if (com.miui.zeus.mimo.sdk.b.a(this.h)) {
            return;
        }
        com.miui.zeus.mimo.sdk.m.a(F, ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 81, 13, 69, 49, 11, 17, Ascii.SYN, 118, 89, 86, 10, 92, 94}, "39b2eb"));
        c7 c7Var = this.n;
        if (c7Var == null || !c7Var.isShowing()) {
            r3 r3Var = this.g;
            int dialogThemeId = (r3Var == null || r3Var.getDialogThemeId() == 0) ? a0.K4 : this.g.getDialogThemeId();
            this.n = this.f.E0 == 1 ? new d7(this.h, getContext(), this.g, this.f, dialogThemeId) : new c7(this.h, getContext(), this.f, dialogThemeId);
            c7 c7Var2 = this.n;
            c7Var2.c = this;
            c7Var2.b = new a();
            c7Var2.setOnShowListener(new b());
            this.n.setOnDismissListener(new c());
            this.n.show();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        Toast.makeText(getContext(), getResources().getString(a0.K1), 0).show();
        return false;
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onCancelDownload(String str) {
    }

    @Override // com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        g6 g6Var;
        boolean z = true;
        ClickEventType a2 = this.f.a(clickAreaType);
        if (AdMarkICP.a(view) || ClickAreaType.TYPE_CLOSE == clickAreaType) {
            a(AdEvent.CLOSE, f6.a(ijiami_1011.s.s.s.d(new byte[]{54}, "fc78b6"), getClickViewInfo(view), clickAreaType));
            a();
            return;
        }
        a2 a2Var = this.e;
        if (a2Var != null) {
            a2Var.dismiss();
        }
        e6 clickViewInfo = getClickViewInfo(view);
        c7 c7Var = this.n;
        if (c7Var != null && c7Var.isShowing()) {
            this.n.dismiss();
        }
        com.miui.zeus.mimo.sdk.m.a(F, ijiami_1011.s.s.s.d(new byte[]{89, 11, 34, 14, 95, 5, 10, 77, Ascii.ESC, 16, 84, 10, 95, 6, 10, 39, SignedBytes.MAX_POWER_OF_TWO, 3, 15, 17, 102, 73, 71, 3, 11}, "6eab6f") + a2 + ijiami_1011.s.s.s.d(new byte[]{77, 5, 8, 81, 6, 94, 32, Ascii.ETB, 87, 81, 99, Ascii.US, 17, 3, 89}, "afd8e5") + clickAreaType);
        if (a2 == ClickEventType.CLICK_DISABLE) {
            return;
        }
        if (clickAreaType != ClickAreaType.TYPE_FULL_VIDEO && (!this.f.r() || clickAreaType != ClickAreaType.TYPE_PICTURE)) {
            z = false;
        }
        if (this.f.H0 > 0 && z) {
            if (a2 == ClickEventType.CLICK_AUTO_DOWNLOAD || this.z.b()) {
                return;
            }
            if (a2 == ClickEventType.CLICK_NO_AUTO_DOWNLOAD) {
                MimoMediaView mimoMediaView = this.b;
                if (mimoMediaView != null) {
                    mimoMediaView.a();
                }
                a2 a2Var2 = this.e;
                if (a2Var2 != null) {
                    a2Var2.dismiss();
                }
                f();
                this.d.a(this.f, this, this, this.g, new g2(this));
                this.d.c();
                p8.b.removeCallbacks(this.D);
                p8.b.post(this.E);
                return;
            }
        }
        b8 b8Var = this.u;
        if (b8Var != null) {
            g6Var = b8Var.getExtShakeInfo();
            removeShakeView();
        } else {
            g6Var = null;
        }
        CommonActionHandler commonActionHandler = this.z;
        if (commonActionHandler != null) {
            commonActionHandler.b = new e(clickAreaType, clickViewInfo, g6Var);
            commonActionHandler.c = this;
            commonActionHandler.a(this.f, clickAreaType);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onCreateViewSuccess(com.miui.zeus.mimo.sdk.i iVar) {
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadFailed(String str, int i2) {
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadFinished(String str) {
        b(3);
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadPaused(String str) {
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadProgressUpdated(String str, int i2) {
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadStarted(String str) {
        o8.d(new f());
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onExistDownload(String str) {
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallFailed(String str, int i2) {
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallStart(String str) {
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallSuccess(String str) {
        o8.d(new g());
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onPicEnd() {
        com.miui.zeus.mimo.sdk.m.a(F, ijiami_1011.s.s.s.d(new byte[]{10, 88, 104, 92, 81, 32, 15, 1, 26, Ascii.EM}, "e6852e"));
        this.l = false;
        this.m = true;
        r3 r3Var = this.g;
        if (r3Var != null) {
            r3Var.onPicAdEnd();
        }
        b(1);
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.b();
            this.b = null;
        }
        b();
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onPicMode() {
        com.miui.zeus.mimo.sdk.m.a(F, ijiami_1011.s.s.s.d(new byte[]{93, 89, 100, 92, 2, 47, 14, 1, 87, Ascii.CAN, Ascii.RS}, "2745ab"));
        this.k = 2;
        this.y = false;
        this.l = false;
        this.m = false;
        ImageView imageView = this.f6696a;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoEnd() {
        com.miui.zeus.mimo.sdk.m.a(F, ijiami_1011.s.s.s.d(new byte[]{91, 93, 96, 94, 87, 6, 14, 32, 92, 84, Ascii.US, 79}, "43673c"));
        this.l = true;
        this.m = false;
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.setProgress(100);
        }
        r3 r3Var = this.g;
        if (r3Var != null) {
            r3Var.onVideoComplete();
        }
        b(1);
        MimoMediaView mimoMediaView2 = this.b;
        if (mimoMediaView2 != null) {
            mimoMediaView2.b();
            this.b = null;
        }
        b();
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoError() {
        com.miui.zeus.mimo.sdk.m.b(F, ijiami_1011.s.s.s.d(new byte[]{12, 87, 51, 12, 85, 3, 14, 32, SignedBytes.MAX_POWER_OF_TWO, 66, 88, Ascii.DC4, 75, 16}, "c9ee1f"));
        o8.d(new d());
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoPause() {
        r3 r3Var = this.g;
        if (r3Var != null) {
            r3Var.onVideoPause();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoProgressUpdate(int i2, int i3) {
        this.j = i2;
        this.x = i3;
        String valueOf = String.valueOf(Math.round(Math.round(Math.max(i3 - i2, 0) / 1000.0d)));
        if (i3 > 30000 && i2 >= 30000) {
            b(1);
        }
        if (this.i != null) {
            MimoAdInfo mimoAdInfo = this.f;
            if (mimoAdInfo != null ? mimoAdInfo.a(this.j, this.x) : false) {
                RewardPSkipCountDownView rewardPSkipCountDownView = this.i;
                rewardPSkipCountDownView.d.setVisibility(0);
                rewardPSkipCountDownView.g.setVisibility(0);
            } else {
                RewardPSkipCountDownView rewardPSkipCountDownView2 = this.i;
                rewardPSkipCountDownView2.d.setVisibility(8);
                rewardPSkipCountDownView2.g.setVisibility(8);
            }
            if (i3 <= 30000) {
                this.i.a(valueOf);
            } else if (this.y) {
                this.i.a();
                this.i.h = true;
            } else {
                this.i.a(String.valueOf((30000 - i2) / 1000));
            }
            this.i.setVisibility(0);
        }
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.setProgressViewVisibility(0);
            this.b.setProgress((i2 * 100) / i3);
        }
        Runnable runnable = this.C;
        if (runnable != null) {
            p8.b.removeCallbacks(runnable);
            this.C = null;
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoResume() {
        r3 r3Var = this.g;
        if (r3Var != null) {
            r3Var.onVideoResume();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoStart() {
        this.k = 1;
        this.y = false;
        this.l = false;
        this.m = false;
        r3 r3Var = this.g;
        if (r3Var != null) {
            r3Var.onVideoStart();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVolumeChanged(boolean z) {
        ImageView imageView = this.f6696a;
        if (imageView != null) {
            imageView.setSelected(!z);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.a();
        }
        removeShakeView();
        Runnable runnable = this.v;
        if (runnable != null) {
            p8.b.removeCallbacks(runnable);
        }
    }

    public final void removeShakeView() {
        b8 b8Var = this.u;
        if (b8Var != null) {
            b8Var.a();
            removeView(this.u);
            this.u = null;
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
        RewardPSkipCountDownView rewardPSkipCountDownView;
        if (getVisibility() == 0) {
            if (this.b != null) {
                c7 c7Var = this.n;
                boolean z = c7Var != null && c7Var.isShowing();
                MimoVideoTipsView mimoVideoTipsView = this.d;
                boolean z2 = mimoVideoTipsView != null && mimoVideoTipsView.getVisibility() == 0;
                if (!z && !z2) {
                    this.b.c();
                }
            }
            b8 b8Var = this.u;
            if (b8Var != null) {
                b8Var.c();
            }
            if (this.s <= 0 || this.w || this.y || !this.r || this.f == null) {
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.s;
            this.s = 0L;
            this.r = false;
            b7 b7Var = this.t;
            if (b7Var != null) {
                b7Var.dismiss();
            }
            r3 r3Var = this.g;
            b7 b7Var2 = new b7(this.h, getContext(), (r3Var == null || r3Var.getDialogThemeId() == 0) ? a0.K4 : this.g.getDialogThemeId());
            this.t = b7Var2;
            b7Var2.setOnShowListener(new i2(this));
            this.t.setOnDismissListener(new j2(this));
            o8.d(new h2(this, 4, elapsedRealtime));
            b7 b7Var3 = this.t;
            b7Var3.f6641a = this.y;
            b7Var3.show();
            if (this.y && (rewardPSkipCountDownView = this.i) != null) {
                rewardPSkipCountDownView.a();
                this.i.h = true;
            }
            p8.b.postDelayed(this.B, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            String d2 = this.y ? ijiami_1011.s.s.s.d(new byte[]{92, SignedBytes.MAX_POWER_OF_TWO, 12, 67, Base64.padSymbol, 9, Ascii.DC4, 17, 109, 67, 66, 5, 85, 80, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO}, "65a3bf") : ijiami_1011.s.s.s.d(new byte[]{89, 65, 11, Ascii.DC4, 102, 93, Ascii.DC4, 17, 109, 86, 86, 15, 95}, "34fd92");
            MimoAdInfo mimoAdInfo = this.f;
            String str = mimoAdInfo != null ? mimoAdInfo.u : null;
            String valueOf = mimoAdInfo != null ? String.valueOf(mimoAdInfo.d) : null;
            MimoAdInfo mimoAdInfo2 = this.f;
            com.miui.zeus.mimo.sdk.b.a(str, valueOf, mimoAdInfo2 != null ? mimoAdInfo2.e0 : null, ijiami_1011.s.s.s.d(new byte[]{124, 55, Byte.MAX_VALUE, 96, 111, 42, 52, 49}, "6b200e"), d2, null, System.currentTimeMillis() - elapsedRealtime, null, null);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        RewardPSkipCountDownView rewardPSkipCountDownView;
        Context context;
        float f2;
        MimoAdInfo mimoAdInfo2;
        this.f = mimoAdInfo;
        this.g = r3Var;
        a(LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true));
        if (d()) {
            setCLickAreaListener(this);
        }
        this.h = activity;
        CommonActionHandler commonActionHandler = new CommonActionHandler(getContext(), activity, r3Var);
        this.z = commonActionHandler;
        p3 p3Var = commonActionHandler.d;
        if (p3Var instanceof MarketDownloadHandler) {
            ((MarketDownloadHandler) p3Var).e = this;
        }
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.setOnVideoAdListener(this);
            this.b.setProgress(0);
            this.b.setMute(r3Var.isMuted());
            this.b.a(this.h.getResources().getConfiguration().orientation);
            this.b.a(this.f, this.g, this);
        }
        this.c.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{65, 11, 15, 39, 126, 126, 39, 35, 116}, "b26a88")));
        SixElementsView sixElementsView = this.c;
        MimoAdInfo mimoAdInfo3 = this.f;
        String str = mimoAdInfo3.i;
        String str2 = mimoAdInfo3.k;
        String e2 = mimoAdInfo3.e();
        MimoAdInfo mimoAdInfo4 = this.f;
        sixElementsView.a(str, str2, e2, mimoAdInfo4.m, mimoAdInfo4.l, mimoAdInfo4.n, false);
        this.c.setVisibility(this.f.x() ? 0 : 4);
        this.c.setOnItemClickListener(this);
        AutoDownloadController autoDownloadController = new AutoDownloadController(getContext());
        this.p = autoDownloadController;
        autoDownloadController.b();
        a2 i2 = this.f.i();
        this.e = i2;
        if (i2 != null) {
            MimoAdInfo mimoAdInfo5 = this.f;
            if (mimoAdInfo5.C0 > 0 || (mimoAdInfo5.o() && !r6.a(p8.f6839a, this.f))) {
                p8.b.postDelayed(this.D, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                p8.b.postDelayed(this.E, 6000L);
            }
        }
        MimoAdInfo mimoAdInfo6 = this.f;
        if (mimoAdInfo6.a1) {
            ClickAreaType clickAreaType = ClickAreaType.TYPE_NATIVE_SHAKE;
            ClickEventType a2 = mimoAdInfo6.a(clickAreaType);
            ClickEventType clickEventType = ClickEventType.CLICK_DISABLE;
            if (a2 != clickEventType && (mimoAdInfo2 = this.f) != null && mimoAdInfo2.a1 && mimoAdInfo2.a(clickAreaType) != clickEventType) {
                removeShakeView();
                this.u = new b8(getContext(), null);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                addView(this.u, layoutParams);
                this.u.a(this.f, this);
                this.u.c();
            }
        }
        if ((a(this.f) || this.f.p()) && (rewardPSkipCountDownView = this.i) != null) {
            rewardPSkipCountDownView.setVisibility(0);
        }
        if (a(this.f)) {
            this.f6696a.setVisibility(8);
        }
        if (this.b != null && this.f.y()) {
            if (!this.A) {
                return;
            } else {
                p8.b.postDelayed(this.C, 3000L);
            }
        }
        String str3 = mimoAdInfo.K0;
        if (com.miui.zeus.mimo.sdk.b.a(str3, ijiami_1011.s.s.s.d(new byte[]{6, 75, 90, 17, SignedBytes.MAX_POWER_OF_TWO, 88, 15, 2}, "b95a01"))) {
            Runnable runnable = this.v;
            if (runnable != null) {
                p8.b.removeCallbacks(runnable);
            }
            k2 k2Var = new k2(this, mimoAdInfo);
            this.v = k2Var;
            p8.b.postDelayed(k2Var, mimoAdInfo.j());
        } else if (com.miui.zeus.mimo.sdk.b.a(str3, ijiami_1011.s.s.s.d(new byte[]{1, 69, 6, 86, 84, 87}, "c0d482"))) {
            p7 p7Var = new p7(getContext(), getContext().getResources().getConfiguration().orientation);
            int indexOfChild = ((ViewGroup) this.d.getParent()).indexOfChild(this.d);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            if (activity.getResources().getConfiguration().orientation == 1) {
                layoutParams2.topMargin = w8.a(getContext(), mimoAdInfo.v() ? 90.0f : 32.0f);
                layoutParams2.bottomMargin = w8.a(getContext(), 52.0f);
            }
            ((ViewGroup) this.d.getParent()).addView(p7Var, indexOfChild, layoutParams2);
            p7Var.a(mimoAdInfo.L0, this);
        }
        MimoAdInfo mimoAdInfo7 = this.f;
        if (mimoAdInfo7 == null || mimoAdInfo7.a(ClickAreaType.TYPE_UNIVERSAL_SLIDE) == ClickEventType.CLICK_DISABLE) {
            return;
        }
        MimoUniversalSlideView mimoUniversalSlideView = new MimoUniversalSlideView(getContext(), null);
        mimoUniversalSlideView.a(mimoAdInfo, this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        if (this.f.u()) {
            layoutParams3.gravity = 17;
        } else {
            layoutParams3.gravity = 81;
            if (activity.getResources().getConfiguration().orientation == 1) {
                context = getContext();
                f2 = 260.0f;
            } else {
                context = getContext();
                f2 = 121.0f;
            }
            layoutParams3.bottomMargin = w8.a(context, f2);
        }
        addView(mimoUniversalSlideView, layoutParams3);
    }

    public void setMute(boolean z) {
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.setMute(z);
        }
    }

    public void setOnNeedEndPageListener(i7 i7Var) {
        this.o = i7Var;
    }

    public f2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    public void a(int i2) {
    }

    public void b(int i2) {
        o8.d(new h2(this, i2, 0L));
    }

    public f2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.r = false;
        this.s = 0L;
        this.w = false;
        this.A = true;
        this.B = new h();
        this.C = new k();
        this.D = new l();
        this.E = new m();
    }

    public void a(View view) {
        this.f6696a = (ImageView) view.findViewById(a0.X3);
        this.q = (FrameLayout) view.findViewById(a0.l5);
        MimoMediaView mimoMediaView = (MimoMediaView) view.findViewById(a0.z3);
        this.b = mimoMediaView;
        if (mimoMediaView != null) {
            mimoMediaView.setBackgroundScaleType(ImageView.ScaleType.FIT_CENTER);
            this.b.setViewClickAreaType(ClickAreaType.TYPE_FULL_VIDEO);
        }
        this.i = (RewardPSkipCountDownView) view.findViewById(a0.B0);
        this.c = (SixElementsView) view.findViewById(a0.h);
        this.d = (MimoVideoTipsView) view.findViewById(a0.P1);
        this.f6696a.setOnClickListener(new i());
        RewardPSkipCountDownView rewardPSkipCountDownView = this.i;
        if (rewardPSkipCountDownView != null) {
            rewardPSkipCountDownView.setVisibility(8);
            this.i.setOnItemClickListener(new j());
        }
    }

    public void a(AdEvent adEvent, f6 f6Var) {
        com.miui.zeus.mimo.sdk.b.a(adEvent, this.f, this.mViewEventInfo, f6Var);
    }

    @Override // com.miui.zeus.mimo.sdk.view.component.SixElementsView.e
    public void a(String str) {
        r3 r3Var = this.g;
        if (r3Var != null) {
            r3Var.onJumpWebView(str);
        }
    }

    public static boolean a(f2 f2Var) {
        MimoAdInfo mimoAdInfo = f2Var.f;
        if (mimoAdInfo != null) {
            return mimoAdInfo.a(f2Var.j, f2Var.x);
        }
        return false;
    }

    public boolean a(int i2, long j2) {
        if (this.y || i2 == 5 || i2 == 3) {
            return true;
        }
        return i2 == 4 && j2 < ((long) this.f.C0) * 1000;
    }

    public final boolean a(MimoAdInfo mimoAdInfo) {
        return mimoAdInfo.p0.trim().startsWith(ijiami_1011.s.s.s.d(new byte[]{12, 12, 6, 93, 93, 65, 8, 19, 87, 121, 90, 1, 51, 7, Ascii.ETB, 103, 99, 4}, "ebe835")) || mimoAdInfo.p0.trim().startsWith(ijiami_1011.s.s.s.d(new byte[]{89, 92, 80, 3, 94, 16, 8, 19, 87, 121, 90, 1, 120, 93, 65, 57, 96, 85}, "023f0d"));
    }
}
