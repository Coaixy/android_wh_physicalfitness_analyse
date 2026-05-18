package com.kwad.components.ad.c.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.ad.c.c;
import com.kwad.components.ad.c.c.b;
import com.kwad.components.ad.c.e;
import com.kwad.components.ad.c.f;
import com.kwad.components.core.n.d;
import com.kwad.components.core.video.a;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.a;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.mvp.Presenter;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends d<c> implements View.OnClickListener, com.kwad.sdk.widget.d {
    private KsAdVideoPlayConfig bZ;
    private TextView cA;
    private TextView cB;
    private TextView cC;
    private ImageView cD;
    private KsLogoView cE;
    public InterfaceC0638a cF;
    private a.InterfaceC0796a cG;
    private a.b cH;
    private OfflineOnAudioConflictListener cI;
    private f cl;
    private List<Integer> cr;
    private FrameLayout cs;
    private ImageView ct;
    private LinearLayout cu;
    private ImageView cv;
    private boolean cw;
    private com.kwad.sdk.core.video.videoview.a cx;
    private e cy;
    private LinearLayout cz;
    private AdInfo mAdInfo;
    private SceneImpl mAdScene;
    private AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private Context mContext;
    private boolean mIsAudioEnable;

    /* renamed from: com.kwad.components.ad.c.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0638a {
        void a(int i, int i2, AdTemplate adTemplate);

        void as();

        void d(AdTemplate adTemplate);

        void e(AdTemplate adTemplate);
    }

    public a(Context context, AdTemplate adTemplate, InterfaceC0638a interfaceC0638a) {
        super(context);
        this.mIsAudioEnable = true;
        this.cH = new a.b() { // from class: com.kwad.components.ad.c.b.a.1
            @Override // com.kwad.components.core.video.a.c
            public final void aq() {
                com.kwad.sdk.core.video.videoview.a aVar = a.this.cx;
                a aVar2 = a.this;
                aVar.setVideoSoundEnable(aVar2.f(aVar2.mIsAudioEnable));
            }

            @Override // com.kwad.components.core.video.a.c
            public final void ar() {
                com.kwad.sdk.core.adlog.c.cq(((c) a.this.aaN).mAdTemplate);
            }

            @Override // com.kwad.components.core.video.a.c
            public final void d(long j) {
                a.this.c(j);
            }

            @Override // com.kwad.components.core.video.a.b
            public final void onVideoPlayError(int i, int i2) {
                InterfaceC0638a interfaceC0638a2 = a.this.cF;
                if (interfaceC0638a2 != null) {
                    interfaceC0638a2.as();
                }
            }

            @Override // com.kwad.components.core.video.a.c
            public final void onVideoPlayStart() {
                com.kwad.sdk.core.adlog.c.cp(a.this.mAdTemplate);
            }
        };
        this.cI = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.c.b.a.2
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                a.b(a.this, false);
                if (a.this.cx != null) {
                    a.this.cx.setVideoSoundEnable(false);
                }
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }
        };
        this.mAdTemplate = adTemplate;
        this.mAdScene = adTemplate.mAdScene;
        this.cF = interfaceC0638a;
        this.mContext = getContext();
        to();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.n.d
    /* renamed from: am, reason: merged with bridge method [inline-methods] */
    public c al() {
        f fVar = new f(this.oe, (int) (com.kwad.sdk.core.config.e.JY() * 100.0f));
        this.cl = fVar;
        fVar.zZ();
        c cVar = new c();
        cVar.setAdTemplate(this.mAdTemplate);
        cVar.mAdScene = this.mAdScene;
        cVar.mApkDownloadHelper = this.mApkDownloadHelper;
        return cVar;
    }

    private static Presenter an() {
        Presenter presenter = new Presenter();
        presenter.a(new b());
        return presenter;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean ap() {
        /*
            r3 = this;
            boolean r0 = com.kwad.sdk.core.config.e.Kc()
            r1 = 1
            if (r0 != 0) goto L14
            android.content.Context r0 = r3.mContext
            com.kwad.components.core.t.a r0 = com.kwad.components.core.t.a.aN(r0)
            boolean r0 = r0.wC()
            if (r0 == 0) goto L14
            goto L34
        L14:
            com.kwad.sdk.api.KsAdVideoPlayConfig r0 = r3.bZ
            boolean r2 = r0 instanceof com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl
            if (r2 == 0) goto L2a
            com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl r0 = (com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl) r0
            int r0 = r0.getVideoSoundValue()
            if (r0 == 0) goto L2a
            com.kwad.sdk.api.KsAdVideoPlayConfig r0 = r3.bZ
            boolean r0 = r0.isVideoSoundEnable()
            r0 = r0 ^ r1
            goto L35
        L2a:
            com.kwad.sdk.core.response.model.AdInfo r0 = r3.mAdInfo
            boolean r0 = com.kwad.sdk.core.response.b.a.cc(r0)
            if (r0 != 0) goto L33
            goto L34
        L33:
            r1 = 0
        L34:
            r0 = r1
        L35:
            com.kwad.sdk.core.response.model.AdTemplate r1 = r3.mAdTemplate
            if (r1 == 0) goto L3d
            r2 = r0 ^ 1
            r1.mIsAudioEnable = r2
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.c.b.a.ap():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(boolean z) {
        if (!z) {
            return false;
        }
        if (!com.kwad.sdk.core.config.e.Kc()) {
            return !com.kwad.components.core.t.a.aN(this.mContext).wD() ? com.kwad.components.core.t.a.aN(this.mContext).bd(false) : !com.kwad.components.core.t.a.aN(this.mContext).wC();
        }
        if (!this.cw) {
            this.cw = com.kwad.components.core.t.a.aN(this.mContext).bd(true);
        }
        return this.cw;
    }

    @Override // com.kwad.components.core.n.d, com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        super.ac();
    }

    @Override // com.kwad.components.core.n.d
    public final boolean aj() {
        return true;
    }

    public final void ao() {
        this.cs.setVisibility(0);
        this.cF.d(this.mAdTemplate);
    }

    @Override // com.kwad.components.core.n.d
    public final int getLayoutId() {
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.widthPixels > displayMetrics.heightPixels ? R.layout.ksad_banner_item_land : R.layout.ksad_banner_item;
    }

    @Override // com.kwad.components.core.n.d
    public final void initData() {
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        this.mApkDownloadHelper = new com.kwad.components.core.e.d.d(this.mAdTemplate);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.cs || view == this.ct || view == this.cx || view == this.cv) {
            this.cF.a(100, 3, this.mAdTemplate);
            return;
        }
        if (view == this.cz || view == this.cu) {
            this.cF.a(53, 2, this.mAdTemplate);
            return;
        }
        if (view == this.cA) {
            this.cF.a(32, 2, this.mAdTemplate);
            return;
        }
        if (view == this.cB) {
            this.cF.a(31, 2, this.mAdTemplate);
        } else if (view == this.cC) {
            this.cF.a(29, 1, this.mAdTemplate);
        } else if (view == this.cD) {
            this.cF.e(this.mAdTemplate);
        }
    }

    @Override // com.kwad.components.core.n.d
    @NonNull
    public final Presenter onCreatePresenter() {
        getContext();
        return an();
    }

    public static /* synthetic */ boolean b(a aVar, boolean z) {
        aVar.cw = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j) {
        int ceil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.cr;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.cr.iterator();
        while (it.hasNext()) {
            if (ceil >= it.next().intValue()) {
                com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, ceil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            onClick(view);
        }
    }

    @Override // com.kwad.components.core.n.d
    public final void a(@NonNull ViewGroup viewGroup) {
        FrameLayout frameLayout = (FrameLayout) this.oe.findViewById(R.id.ksad_banner_item_content);
        this.cs = frameLayout;
        frameLayout.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) this.oe.findViewById(R.id.ksad_banner_item_info);
        this.cz = linearLayout;
        linearLayout.setOnClickListener(this);
        TextView textView = (TextView) this.oe.findViewById(R.id.ksad_banner_item_des);
        this.cA = textView;
        textView.setText(com.kwad.sdk.core.response.b.a.ay(this.mAdInfo));
        this.cA.setOnClickListener(this);
        TextView textView2 = (TextView) this.oe.findViewById(R.id.ksad_banner_item_title);
        this.cB = textView2;
        textView2.setText(com.kwad.sdk.core.response.b.a.cq(this.mAdInfo));
        this.cB.setOnClickListener(this);
        LinearLayout linearLayout2 = (LinearLayout) this.oe.findViewById(R.id.ksad_banner_button_base);
        this.cu = linearLayout2;
        linearLayout2.setOnClickListener(this);
        TextView textView3 = (TextView) this.oe.findViewById(R.id.ksad_banner_item_button);
        this.cC = textView3;
        textView3.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
        this.cC.setOnClickListener(this);
        ImageView imageView = (ImageView) this.oe.findViewById(R.id.ksad_banner_item_close);
        this.cD = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) this.oe.findViewById(R.id.ksad_banner_item_image);
        this.ct = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) this.oe.findViewById(R.id.ksad_banner_item_image_bg);
        this.cv = imageView3;
        imageView3.setOnClickListener(this);
        this.cE = (KsLogoView) this.oe.findViewById(R.id.ksad_banner_logo);
        if (TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.M(this.mAdInfo)) && TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.aY(this.mAdInfo).materialUrl)) {
            int i = (int) ((this.mContext.getResources().getDisplayMetrics().density * 40.0f) + 0.5f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
            layoutParams.gravity = 17;
            this.ct.setLayoutParams(layoutParams);
            KSImageLoader.loadImage(this.ct, com.kwad.sdk.core.response.b.a.ct(this.mAdInfo), this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setCornerRound(8).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.c.b.a.3
                @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                    decodedResult.mBitmap = BitmapFactory.decodeStream(inputStream);
                    return true;
                }
            });
        } else if (!com.kwad.sdk.core.response.b.a.bh(this.mAdInfo)) {
            this.ct.setScaleType(ImageView.ScaleType.CENTER_CROP);
            KSImageLoader.loadImage(this.ct, com.kwad.sdk.core.response.b.a.by(this.mAdInfo).getUrl(), this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.c.b.a.4
                @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                    decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                    return true;
                }
            });
            this.ct.setOnClickListener(this);
        } else {
            DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
            AdInfo.AdMaterialInfo.MaterialFeature aY = com.kwad.sdk.core.response.b.a.aY(this.mAdInfo);
            if (!TextUtils.isEmpty(aY.materialUrl)) {
                int i2 = aY.width;
                int i3 = aY.height;
                if (i2 > 0 && i2 < i3) {
                    this.cv.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    KSImageLoader.loadImage(this.cv, com.kwad.sdk.core.response.b.a.Q(this.mAdInfo), this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.c.b.a.5
                        @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                        public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                            decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                            return true;
                        }
                    });
                    int i4 = (int) ((displayMetrics.density * 54.0f) + 0.5f);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((i4 / 16) * 9, i4);
                    layoutParams2.gravity = 5;
                    layoutParams2.rightMargin = (int) ((displayMetrics.density * 14.0f) + 0.5f);
                    this.ct.setLayoutParams(layoutParams2);
                }
            }
            KSImageLoader.loadImage(this.ct, com.kwad.sdk.core.response.b.a.aY(this.mAdInfo).materialUrl, this.mAdTemplate);
        }
        this.cE.bh(this.mAdTemplate);
        this.cs.setVisibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.kwad.sdk.api.KsAdVideoPlayConfig r10) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.c.b.a.a(com.kwad.sdk.api.KsAdVideoPlayConfig):void");
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        onClick(view);
    }
}
