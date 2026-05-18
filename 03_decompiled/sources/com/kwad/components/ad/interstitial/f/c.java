package com.kwad.components.ad.interstitial.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.video.a;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.br;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.utils.i;
import com.kwad.sdk.widget.KSFrameLayout;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.sdk.mvp.a {

    @NonNull
    public KsAdVideoPlayConfig bZ;
    public com.kwad.sdk.core.video.videoview.a cx;

    @NonNull
    public KSFrameLayout gc;
    public com.kwad.components.ad.interstitial.g.b kU;
    public KsInterstitialAd.AdInteractionListener kW;
    public com.kwad.components.ad.interstitial.d lc;
    public AdResultData mAdResultData;
    public com.kwad.components.core.e.d.d mApkDownloadHelper;
    public boolean mB;
    public boolean mC;
    public com.kwad.components.ad.interstitial.h.d mq;
    public boolean mr;

    /* renamed from: ms, reason: collision with root package name */
    public boolean f6455ms;
    public boolean mt;
    public a mu;
    public com.kwad.components.core.webview.tachikoma.f.g mw;
    public e mx;
    public List<b> mv = new CopyOnWriteArrayList();
    private Handler iS = new Handler(Looper.getMainLooper());
    public volatile boolean mA = false;
    public int mD = -1;
    public List<a.c> mz = new CopyOnWriteArrayList();
    public List<d> my = new ArrayList();

    /* renamed from: com.kwad.components.ad.interstitial.f.c$3, reason: invalid class name */
    public class AnonymousClass3 implements ImageLoadingListener {
        final /* synthetic */ Context dx;
        final /* synthetic */ View eB;

        public AnonymousClass3(Context context, View view) {
            this.dx = context;
            this.eB = view;
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
            return false;
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingCancelled(String str, View view) {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingComplete(String str, View view, final DecodedResult decodedResult) {
            i.execute(new bi() { // from class: com.kwad.components.ad.interstitial.f.c.3.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    Bitmap bitmap = decodedResult.mBitmap;
                    com.kwad.sdk.core.d.c.d("InterstitialCallerContext", "onLoadingComplete before blur");
                    Bitmap stackBlur = BlurUtils.stackBlur(bitmap, 50, false);
                    com.kwad.sdk.core.d.c.d("InterstitialCallerContext", "onLoadingComplete after blur");
                    float dimension = AnonymousClass3.this.dx.getResources().getDimension(R.dimen.ksad_interstitial_icon_radius);
                    final RoundedBitmapDrawable create = RoundedBitmapDrawableFactory.create(AnonymousClass3.this.dx.getResources(), stackBlur);
                    create.setCornerRadius(dimension);
                    AnonymousClass3.this.eB.post(new bi() { // from class: com.kwad.components.ad.interstitial.f.c.3.1.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            AnonymousClass3.this.eB.setBackground(create);
                        }
                    });
                }
            });
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingFailed(String str, View view, FailReason failReason) {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingStarted(String str, View view) {
        }
    }

    public interface a {
        void a(long j, long j2, boolean z);
    }

    public interface b {
        void c(long j, long j2);
    }

    /* renamed from: com.kwad.components.ad.interstitial.f.c$c, reason: collision with other inner class name */
    public static class C0654c {
        private final Context context;
        private int mM;
        private boolean mN;
        private int mO;
        private boolean mP;
        private al.a mQ;
        public double mR;
        public boolean mS;

        public C0654c(Context context) {
            this.context = context;
        }

        public final C0654c L(int i) {
            this.mM = i;
            return this;
        }

        public final C0654c M(int i) {
            this.mO = i;
            return this;
        }

        public final C0654c a(al.a aVar) {
            this.mQ = aVar;
            return this;
        }

        public final int dY() {
            return this.mM;
        }

        public final boolean dZ() {
            return this.mN;
        }

        public final boolean ea() {
            return this.mP;
        }

        public final int eb() {
            return this.mO;
        }

        public final double ec() {
            return this.mR;
        }

        public final Context getContext() {
            return this.context;
        }

        public final al.a getTouchCoords() {
            return this.mQ;
        }

        public final C0654c l(boolean z) {
            this.mN = z;
            return this;
        }

        public final C0654c m(boolean z) {
            this.mP = true;
            return this;
        }

        public final C0654c n(boolean z) {
            this.mS = true;
            return this;
        }

        public final C0654c c(double d) {
            this.mR = d;
            return this;
        }
    }

    public interface d {
        void ed();
    }

    public interface e {
        void ee();
    }

    public final boolean M(Context context) {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate != null && context != null) {
            return com.kwad.sdk.core.response.b.a.bO(com.kwad.sdk.core.response.b.e.eM(adTemplate));
        }
        com.kwad.sdk.core.d.c.w("InterstitialCallerContext", "isPlayable illegal params: " + this.mAdTemplate + ", context: " + context);
        return false;
    }

    public final void aa() {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.kW;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClosed();
        }
    }

    public final void b(a.c cVar) {
        this.mz.remove(cVar);
    }

    public final void c(long j, long j2) {
        Iterator<b> it = this.mv.iterator();
        while (it.hasNext()) {
            it.next().c(j, j2);
        }
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.kW;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        a aVar = this.mu;
        if (aVar != null) {
            aVar.a(j, j2, true);
        }
    }

    public final void dV() {
        e eVar = this.mx;
        if (eVar != null) {
            eVar.ee();
        }
    }

    public final void dW() {
        Iterator<d> it = this.my.iterator();
        while (it.hasNext()) {
            it.next().ed();
        }
    }

    public final boolean dX() {
        com.kwad.components.ad.interstitial.h.d dVar = this.mq;
        boolean z = dVar == null || dVar.getParent() == null;
        com.kwad.sdk.core.d.c.d("InterstitialCallerContext", "isH5Interstitial :" + z);
        return z;
    }

    @Override // com.kwad.sdk.mvp.a
    public final void release() {
        this.iS.removeCallbacksAndMessages(null);
        this.mz.clear();
        this.my.clear();
        com.kwad.components.ad.interstitial.g.b bVar = this.kU;
        if (bVar != null) {
            bVar.Aa();
        }
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    public final void a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = com.kwad.sdk.core.response.b.c.r(adResultData);
    }

    public final void b(C0654c c0654c) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        bVar.f(c0654c.getTouchCoords());
        if (!c0654c.dZ() && !c0654c.mP) {
            c0654c.M(153);
        }
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().dS(c0654c.eb()).f(c0654c.getTouchCoords()).eg(as.VD() ? 2 : 1).j(c0654c.ec()), (JSONObject) null);
        com.kwad.sdk.core.video.videoview.a aVar = this.cx;
        if (aVar != null) {
            long a2 = a(aVar);
            int b2 = b(this.cx);
            bVar.az(a2);
            bVar.ea(b2);
        }
        this.mr = true;
        c(1L, c0654c.mO);
    }

    public final void a(a.c cVar) {
        if (this.mz.contains(cVar)) {
            return;
        }
        this.mz.add(cVar);
    }

    public final boolean a(final C0654c c0654c) {
        com.kwad.components.ad.interstitial.report.a.eQ().a(this.mAdTemplate, 1L, c0654c.mO);
        boolean z = c0654c.dY() == 1;
        boolean z2 = com.kwad.components.ad.interstitial.b.b.dM() || z || c0654c.ea() || c0654c.mS;
        if (z2) {
            com.kwad.components.core.e.d.a.a(new a.C0705a(c0654c.getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).as(z).aB(1).aC(c0654c.mO).A(this.cx.getCurrentPosition()).aD(c0654c.dY()).a(new a.b() { // from class: com.kwad.components.ad.interstitial.f.c.1
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    c.this.b(c0654c);
                    c cVar = c.this;
                    if (cVar.lc == null || !com.kwad.components.ad.interstitial.d.b.t(cVar.mAdTemplate)) {
                        return;
                    }
                    c cVar2 = c.this;
                    cVar2.a(false, -1, cVar2.cx);
                    c.this.iS.postDelayed(new bi() { // from class: com.kwad.components.ad.interstitial.f.c.1.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            c.this.lc.dismiss();
                            c.this.aa();
                        }
                    }, 500L);
                }
            }));
        }
        return z2;
    }

    public final void c(Context context, AdTemplate adTemplate) {
        if (this.mA) {
            return;
        }
        com.kwad.components.core.page.a.launch(context, adTemplate);
        this.mA = true;
    }

    public final void b(b bVar) {
        if (bVar == null) {
            return;
        }
        this.mv.remove(bVar);
    }

    private static int b(@Nullable com.kwad.sdk.core.video.videoview.a aVar) {
        if (aVar == null) {
            return -1;
        }
        long duration = aVar.getDuration();
        long currentPosition = aVar.getCurrentPosition();
        if (duration != 0) {
            return Math.round((currentPosition / duration) * 100.0f);
        }
        return -1;
    }

    public final void a(final Context context, final int i, int i2, int i3) {
        com.kwad.components.ad.interstitial.report.a.eQ().a(this.mAdTemplate, 6L, i);
        final int i4 = 9;
        com.kwad.components.core.e.d.a.a(new a.C0705a(context).aF(this.mAdTemplate).b(this.mApkDownloadHelper).as(false).aD(2).aB(6).aC(i).a(new a.b() { // from class: com.kwad.components.ad.interstitial.f.c.2
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                c cVar = c.this;
                int i5 = i4;
                int i6 = i;
                cVar.a(i5, i6, context, 6L, i6);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, Context context, long j, long j2) {
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().dZ(i).dS(i2).eg(as.VD() ? 2 : 1).Jd(), (JSONObject) null);
        this.mr = true;
        c(j, j2);
    }

    public final void a(b bVar) {
        if (bVar == null) {
            return;
        }
        this.mv.add(bVar);
    }

    public static boolean a(Context context, AdInfo adInfo) {
        return com.kwad.sdk.core.response.b.a.ba(adInfo) && !as.VD();
    }

    public final void a(Context context, AdInfo adInfo, AdTemplate adTemplate, @Nullable View view) {
        if (view == null) {
            return;
        }
        String url = com.kwad.sdk.core.response.b.a.by(adInfo).getUrl();
        if (br.isNullString(url)) {
            return;
        }
        KSImageLoader.loadImage(url, adTemplate, KSImageLoader.IMGOPTION_NORMAL, new AnonymousClass3(context, view));
    }

    public final void a(boolean z, int i, @Nullable com.kwad.sdk.core.video.videoview.a aVar) {
        long j;
        int a2;
        com.kwad.components.ad.interstitial.report.a.eQ().a(this.mAdTemplate, cb.k(this.gc, true));
        if (aVar != null) {
            j = a(aVar);
            a2 = b(aVar);
        } else {
            j = i;
            a2 = a(j, this.mAdTemplate);
        }
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, z ? 14 : 1, j, a2, this.lc.getTimerHelper().getTime(), null);
    }

    private static long a(@Nullable com.kwad.sdk.core.video.videoview.a aVar) {
        if (aVar == null) {
            return -1L;
        }
        return aVar.getCurrentPosition();
    }

    private static int a(long j, @NonNull AdTemplate adTemplate) {
        if (j == -1) {
            return -1;
        }
        float O = com.kwad.sdk.core.response.b.a.O(com.kwad.sdk.core.response.b.e.eM(adTemplate)) / 1000.0f;
        if (O != 0.0f) {
            return Math.round((j / O) * 100.0f);
        }
        return -1;
    }
}
