package com.kwad.components.core.page;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.c.h;
import com.kwad.components.core.innerEc.a.k;
import com.kwad.components.core.page.widget.a;
import com.kwad.components.core.webview.tachikoma.d.e;
import com.kwad.sdk.R;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.AdWebViewActivity;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.l;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.br;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

@KsAdSdkDynamicImpl(AdWebViewActivity.class)
@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AdWebViewActivityProxy extends com.kwad.components.core.proxy.f {
    public static final String KEY_AD_RESULT_CACHE_IDX = "key_ad_result_cache_idx";
    public static final String KEY_AUTH_INNER_EC_CACHE_LISTENER_IDX = "key_auth_inner_ec_cache_listener_idx";
    private static final String KEY_H5_AUTH_URL = "key_h5_auth_url";
    public static final String KEY_IS_AUTO_SHOW = "key_is_auto_show";
    public static final String KEY_IS_HALF_PAGE = "key_is_half_page";
    public static final String KEY_LANDING_PAGE_TYPE = "key_landing_page_type";
    public static final String KEY_PAGE_TITLE = "key_page_title";
    public static final String KEY_PAGE_URL = "key_page_url";
    public static final String KEY_SHOW_PERMISSION = "key_show_permission";
    private static final String KEY_SHOW_TK_CONFIRM_DIALOG = "key_show_tk_confirm_dialog";
    public static final String KEY_TEMPLATE = "key_template_json";
    private static final String TAG = "AdWebViewActivityProxy";
    private AdResultData mAdResultData;
    private AdTemplate mAdTemplate;
    private h mAuthInnerEcCacheListener;
    private boolean mAutoShow;
    private com.kwad.components.core.r.b mDialogFragment;
    private boolean mDisableShowConfirmDialog;
    private View mFinalLandingView;
    private String mH5AuthUrl;
    private c mH5LoginPageView;
    private boolean mHasShowShowConfirmDialog;
    private boolean mIsHalfPage;
    private Dialog mKsExitInterceptDialog;
    private Dialog mKsExitInterceptDialogV2;
    private int mLandingPageType;
    private d mLandingPageView;
    private f mMerchantLandingPageView;
    private String mPageTitle;
    private String mPageUrl;
    private ViewGroup mRootContainer;
    private boolean mShowPermission;
    private volatile boolean destroyed = false;
    private com.kwad.sdk.core.webview.d.a.b mWebCardCloseListener = new com.kwad.sdk.core.webview.d.a.b() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.4
        @Override // com.kwad.sdk.core.webview.d.a.b
        public final void b(WebCloseStatus webCloseStatus) {
            AdWebViewActivityProxy.this.finish();
        }
    };
    private com.kwad.components.core.page.a.b mLandPageViewListener = new com.kwad.components.core.page.a.b() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.5
        @Override // com.kwad.components.core.page.a.b
        public final void tP() {
            AdWebViewActivityProxy.this.onBackPressed();
        }

        @Override // com.kwad.components.core.page.a.b
        public final void tQ() {
            if (AdWebViewActivityProxy.this.mLandingPageView != null && AdWebViewActivityProxy.this.mLandingPageView.getCanInterceptBackClick()) {
                AdWebViewActivityProxy.this.mLandingPageView.ub();
                return;
            }
            if (AdWebViewActivityProxy.this.mDisableShowConfirmDialog) {
                AdWebViewActivityProxy.this.finish();
                return;
            }
            if (AdWebViewActivityProxy.this.handleMiddlePageDialog()) {
                return;
            }
            if (AdWebViewActivityProxy.this.mAdTemplate != null && AdWebViewActivityProxy.this.mAdTemplate.mIsForceJumpLandingPage) {
                AdWebViewActivityProxy.this.finish();
                return;
            }
            if (AdWebViewActivityProxy.this.mAdTemplate == null || !com.kwad.sdk.core.response.b.a.aS(com.kwad.sdk.core.response.b.e.eM(AdWebViewActivityProxy.this.mAdTemplate)) || com.kwad.components.core.r.a.wl().wm() != 1 || !com.kwad.components.core.r.a.wl().wr() || com.kwad.components.core.r.a.wl().wo()) {
                if (AdWebViewActivityProxy.this.isFormAdExitInterceptEnable()) {
                    AdWebViewActivityProxy.this.showDialog();
                    return;
                } else {
                    AdWebViewActivityProxy.this.finish();
                    return;
                }
            }
            if (com.kwad.components.core.r.a.wl().wn() || !com.kwad.sdk.core.config.e.JH()) {
                AdWebViewActivityProxy.this.finish();
                return;
            }
            AdWebViewActivityProxy adWebViewActivityProxy = AdWebViewActivityProxy.this;
            adWebViewActivityProxy.mDialogFragment = adWebViewActivityProxy.getTkDialogFragment();
            com.kwad.components.core.r.b.a(AdWebViewActivityProxy.this.mDialogFragment, AdWebViewActivityProxy.this.getActivity(), AdWebViewActivityProxy.this.mBaseDialogListener);
        }
    };
    private com.kwad.components.core.webview.tachikoma.f.c mBaseDialogListener = new com.kwad.components.core.webview.tachikoma.f.c() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.6
        @Override // com.kwad.components.core.webview.tachikoma.f.c
        public final void H(boolean z) {
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.c
        public final void hh() {
            com.kwad.components.core.r.a.wl().bb(true);
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.c
        public final void hp() {
            com.kwad.components.core.r.a.wl().bb(false);
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.c
        public final void hq() {
        }
    };

    public static class a {
        private String acI;
        private String acJ;
        private AdResultData acK;
        private boolean acL;
        private boolean acM;
        private int acN;
        private boolean acO;
        private String acP;
        private boolean acQ;
        private k acR;
        private AdTemplate adTemplate;

        /* renamed from: com.kwad.components.core.page.AdWebViewActivityProxy$a$a, reason: collision with other inner class name */
        public static class C0726a {
            private String acI;
            private String acJ;
            private AdResultData acK;
            private boolean acM;
            private int acN = 0;
            private boolean acO;
            private String acP;
            private boolean acQ;
            private k acR;
            private boolean acS;
            private AdTemplate adTemplate;

            public final C0726a aQ(boolean z) {
                this.acS = z;
                return this;
            }

            public final C0726a aR(boolean z) {
                this.acM = z;
                return this;
            }

            public final C0726a aS(boolean z) {
                this.acO = z;
                return this;
            }

            public final C0726a aU(AdTemplate adTemplate) {
                this.adTemplate = adTemplate;
                return this;
            }

            public final C0726a aW(String str) {
                this.acI = str;
                return this;
            }

            public final C0726a aX(String str) {
                this.acJ = str;
                return this;
            }

            public final C0726a aY(String str) {
                this.acP = str;
                return this;
            }

            public final C0726a b(k kVar) {
                this.acR = kVar;
                return this;
            }

            public final C0726a bl(int i) {
                this.acN = i;
                return this;
            }

            public final C0726a q(AdResultData adResultData) {
                this.acK = adResultData;
                return this;
            }

            public final a tZ() {
                AdResultData adResultData = this.acK;
                a aVar = adResultData != null ? new a(this.acI, this.acJ, adResultData, this.acS, this.acM, this.acO, this.acN, (byte) 0) : new a(this.acI, this.acJ, this.adTemplate, this.acS, this.acM, this.acO, this.acN, (byte) 0);
                aVar.acP = this.acP;
                aVar.acQ = this.acQ;
                k kVar = this.acR;
                if (kVar != null) {
                    aVar.a(kVar);
                }
                return aVar;
            }
        }

        public /* synthetic */ a(String str, String str2, AdResultData adResultData, boolean z, boolean z2, boolean z3, int i, byte b) {
            this(str, str2, adResultData, z, z2, z3, i);
        }

        public final AdTemplate getAdTemplate() {
            return this.adTemplate;
        }

        public final String tR() {
            return this.acI;
        }

        public final String tS() {
            return this.acJ;
        }

        public final int tT() {
            return this.acN;
        }

        public final boolean tU() {
            return this.acL;
        }

        public final boolean tV() {
            return this.acO;
        }

        public final boolean tW() {
            return this.acM;
        }

        public final String tX() {
            return this.acP;
        }

        public final k tY() {
            return this.acR;
        }

        public /* synthetic */ a(String str, String str2, AdTemplate adTemplate, boolean z, boolean z2, boolean z3, int i, byte b) {
            this(str, str2, adTemplate, z, z2, z3, i);
        }

        private a(String str, String str2, AdTemplate adTemplate, boolean z, boolean z2, boolean z3, int i) {
            this(str, str2, z, z2, z3, i);
            this.adTemplate = adTemplate;
        }

        public final void a(k kVar) {
            this.acR = kVar;
        }

        private a(String str, String str2, AdResultData adResultData, boolean z, boolean z2, boolean z3, int i) {
            this(str, str2, z, z2, z3, i);
            this.acK = adResultData;
            this.adTemplate = com.kwad.sdk.core.response.b.c.r(adResultData);
        }

        private a(String str, String str2, boolean z, boolean z2, boolean z3, int i) {
            this.acI = str;
            this.acJ = str2;
            this.acL = z;
            this.acM = z2;
            this.acO = z3;
            this.acN = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLandingPageView(View view) {
        ViewGroup viewGroup = this.mRootContainer;
        if (viewGroup == null || view == null) {
            return;
        }
        viewGroup.addView(view);
    }

    private com.kwad.components.core.page.widget.a buildDialog() {
        return new com.kwad.components.core.page.widget.a(getActivity(), new a.InterfaceC0730a() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.8
            @Override // com.kwad.components.core.page.widget.a.InterfaceC0730a
            public final void a(DialogInterface dialogInterface) {
                com.kwad.sdk.core.adlog.c.s(AdWebViewActivityProxy.this.mAdTemplate, 104);
                dialogInterface.dismiss();
            }

            @Override // com.kwad.components.core.page.widget.a.InterfaceC0730a
            public final void b(DialogInterface dialogInterface) {
                try {
                    AdWebViewActivityProxy.super.onBackPressed();
                } catch (Throwable unused) {
                }
                com.kwad.sdk.core.adlog.c.s(AdWebViewActivityProxy.this.mAdTemplate, 105);
            }

            @Override // com.kwad.components.core.page.widget.a.InterfaceC0730a
            public final void c(DialogInterface dialogInterface) {
                com.kwad.sdk.core.adlog.c.s(AdWebViewActivityProxy.this.mAdTemplate, 106);
                dialogInterface.dismiss();
            }
        });
    }

    private int getLandingPageTypeFromIntent() {
        return getIntent().getIntExtra(KEY_LANDING_PAGE_TYPE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.kwad.components.core.r.b getTkDialogFragment() {
        e.b bVar = new e.b();
        bVar.a(this.mAdResultData);
        bVar.bN(com.kwad.sdk.core.response.b.b.en(this.mAdTemplate));
        bVar.bo(false);
        bVar.bp(true);
        return com.kwad.components.core.r.b.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMiddlePageDialog() {
        boolean z = false;
        if (this.mAdTemplate == null || !com.kwad.sdk.core.config.e.JH()) {
            return false;
        }
        if (!br.isNullString(com.kwad.sdk.core.response.b.a.cH(this.mAdTemplate)) && com.kwad.sdk.core.response.b.a.cG(this.mAdTemplate)) {
            z = true;
            if (this.mHasShowShowConfirmDialog) {
                try {
                    super.onBackPressed();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                }
            } else {
                com.kwad.components.core.r.b tkDialogFragment = getTkDialogFragment();
                this.mDialogFragment = tkDialogFragment;
                com.kwad.components.core.r.b.a(tkDialogFragment, getActivity(), this.mBaseDialogListener);
                this.mHasShowShowConfirmDialog = true;
            }
        }
        return z;
    }

    private void initContentView() {
        com.kwad.sdk.core.d.c.d(TAG, "initContentView call mLandingPageType: " + this.mLandingPageType);
        this.mRootContainer = (ViewGroup) findViewById(R.id.ksad_land_page_root);
        int i = this.mLandingPageType;
        boolean z = i == 2 || i == 3;
        a tZ = new a.C0726a().aW(this.mPageTitle).aX(this.mPageUrl).aY(this.mH5AuthUrl).aU(this.mAdTemplate).aQ(this.mShowPermission).aR(this.mAutoShow).bl(this.mLandingPageType).aS(this.mDisableShowConfirmDialog).tZ();
        if (z) {
            f fVar = new f(this.mContext);
            fVar.c(this.mContext, tZ);
            fVar.b(getActivity());
            this.mFinalLandingView = fVar;
            this.mMerchantLandingPageView = fVar;
        } else {
            d b = d.b(this.mContext, tZ);
            this.mLandingPageView = b;
            b.setLandPageViewListener(this.mLandPageViewListener);
            this.mLandingPageView.setWebCardCloseListener(this.mWebCardCloseListener);
            this.mFinalLandingView = this.mLandingPageView;
        }
        if (this.mLandingPageType == 3) {
            c a2 = c.a(this.mContext, tZ);
            this.mH5LoginPageView = a2;
            a2.setH5AuthListener(new com.kwad.components.core.page.a.a() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.3
                @Override // com.kwad.components.core.page.a.a
                public final void aP(boolean z2) {
                    com.kwad.sdk.core.d.c.d(AdWebViewActivityProxy.TAG, "mH5LoginPageView onGetUserInfoFail");
                    if (AdWebViewActivityProxy.this.mAuthInnerEcCacheListener != null) {
                        AdWebViewActivityProxy.this.mAuthInnerEcCacheListener.k(z2 ? 2001 : 2000, "h5 get code error");
                    }
                }

                @Override // com.kwad.components.core.page.a.a
                public final void tM() {
                    com.kwad.sdk.core.d.c.d(AdWebViewActivityProxy.TAG, "mH5LoginPageView onGetCodeSuccess");
                    if (AdWebViewActivityProxy.this.mAuthInnerEcCacheListener != null) {
                        AdWebViewActivityProxy.this.mAuthInnerEcCacheListener.oG();
                    }
                }

                @Override // com.kwad.components.core.page.a.a
                public final void tN() {
                    com.kwad.sdk.core.d.c.d(AdWebViewActivityProxy.TAG, "mH5LoginPageView onGetUserInfoSuccess");
                    AdWebViewActivityProxy.this.mAdTemplate.isDoAuth = true;
                    if (AdWebViewActivityProxy.this.mAuthInnerEcCacheListener != null) {
                        AdWebViewActivityProxy.this.mAuthInnerEcCacheListener.oH();
                    }
                    if (TextUtils.isEmpty(AdWebViewActivityProxy.this.mPageUrl)) {
                        AdWebViewActivityProxy.this.finish();
                        return;
                    }
                    AdWebViewActivityProxy.this.mH5LoginPageView.setVisibility(8);
                    AdWebViewActivityProxy.this.mRootContainer.removeView(AdWebViewActivityProxy.this.mH5LoginPageView);
                    com.kwad.sdk.core.d.c.d(AdWebViewActivityProxy.TAG, "after loading auth load landingView :" + AdWebViewActivityProxy.this.mFinalLandingView);
                    AdWebViewActivityProxy adWebViewActivityProxy = AdWebViewActivityProxy.this;
                    adWebViewActivityProxy.addLandingPageView(adWebViewActivityProxy.mFinalLandingView);
                }

                @Override // com.kwad.components.core.page.a.a
                public final void tO() {
                    com.kwad.sdk.core.d.c.d(AdWebViewActivityProxy.TAG, "mH5LoginPageView onGetUserInfoCancel");
                    if (AdWebViewActivityProxy.this.mAuthInnerEcCacheListener != null) {
                        AdWebViewActivityProxy.this.mAuthInnerEcCacheListener.oI();
                    }
                }
            });
            this.mRootContainer.addView(this.mH5LoginPageView);
            return;
        }
        com.kwad.sdk.core.d.c.d(TAG, "direct add landingView :" + this.mFinalLandingView);
        addLandingPageView(this.mFinalLandingView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFormAdExitInterceptEnable() {
        AdTemplate adTemplate;
        if (this.mShowPermission || (adTemplate = this.mAdTemplate) == null || com.kwad.sdk.core.response.b.e.O(adTemplate)) {
            return false;
        }
        if (com.kwad.sdk.core.config.e.JP() && this.mAdTemplate.mIsFromContent) {
            return true;
        }
        return com.kwad.sdk.core.config.e.JQ() && !this.mAdTemplate.mIsFromContent;
    }

    private boolean isMerchantH5() {
        int landingPageTypeFromIntent = getLandingPageTypeFromIntent();
        com.kwad.sdk.core.d.c.d(TAG, "isMerchantH5: " + landingPageTypeFromIntent);
        return landingPageTypeFromIntent == 2;
    }

    private boolean isNeedAndroid15Adapt(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 35) {
                if (context.getApplicationInfo().targetSdkVersion >= 35) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void launch(Context context, a aVar) {
        com.kwad.sdk.core.d.c.d(TAG, "launch: pageUrl: " + aVar.acJ);
        boolean z = TextUtils.isEmpty(aVar.acJ) && TextUtils.isEmpty(aVar.acP);
        if (context == null || z) {
            return;
        }
        try {
            com.kwad.sdk.commercial.f.a.k(aVar.getAdTemplate(), aVar.tT(), aVar.tS());
            com.kwad.sdk.service.c.putComponentProxy(AdWebViewActivity.class, AdWebViewActivityProxy.class);
            Intent intent = new Intent(context, (Class<?>) AdWebViewActivity.class);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            intent.putExtra(KEY_PAGE_TITLE, aVar.acI);
            intent.putExtra(KEY_LANDING_PAGE_TYPE, aVar.acN);
            intent.putExtra(KEY_PAGE_URL, aVar.acJ);
            intent.putExtra(KEY_H5_AUTH_URL, aVar.acP);
            intent.putExtra(KEY_IS_HALF_PAGE, aVar.acQ);
            intent.putExtra(KEY_IS_AUTO_SHOW, aVar.acM);
            intent.putExtra(KEY_SHOW_PERMISSION, aVar.acL);
            intent.putExtra(KEY_SHOW_TK_CONFIRM_DIALOG, aVar.tV());
            final k tY = aVar.tY();
            if (tY != null) {
                intent.putExtra(KEY_AUTH_INNER_EC_CACHE_LISTENER_IDX, com.kwad.components.core.c.f.oE().a(new h() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.1
                    @Override // com.kwad.components.core.c.h
                    public final void k(int i, String str) {
                        k.this.k(i, str);
                    }

                    @Override // com.kwad.components.core.c.h
                    public final void oG() {
                        k.this.oG();
                    }

                    @Override // com.kwad.components.core.c.h
                    public final void oH() {
                        k.this.oH();
                    }

                    @Override // com.kwad.components.core.c.h
                    public final void oI() {
                        k.this.oI();
                    }
                }));
            }
            AdResultData adResultData = aVar.acK;
            if (adResultData == null) {
                adResultData = com.kwad.sdk.core.response.b.c.ex(aVar.adTemplate);
            }
            intent.putExtra("key_ad_result_cache_idx", com.kwad.components.core.c.f.oE().l(adResultData));
            context.startActivity(intent);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            com.kwad.sdk.commercial.f.a.a(aVar.getAdTemplate(), aVar.tT(), aVar.tS(), by.y(th));
            if (!l.Gq().Ft()) {
                throw th;
            }
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @InvokeBy(invokerClass = com.kwad.sdk.service.c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        com.kwad.sdk.service.c.putComponentProxy(AdWebViewActivity.class, AdWebViewActivityProxy.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDialog() {
        if (this.mKsExitInterceptDialog == null) {
            this.mKsExitInterceptDialog = buildDialog();
        }
        com.kwad.sdk.core.adlog.c.b(this.mAdTemplate, 103, (JSONObject) null);
        this.mKsExitInterceptDialog.show();
    }

    @Override // com.kwad.components.core.proxy.f
    public boolean checkIntentData(@Nullable Intent intent) {
        AdResultData d = com.kwad.components.core.c.f.oE().d(getIntent().getIntExtra("key_ad_result_cache_idx", 0), true);
        this.mAdResultData = d;
        if (d == null) {
            return false;
        }
        AdTemplate r = com.kwad.sdk.core.response.b.c.r(d);
        this.mAdTemplate = r;
        return r != null;
    }

    @Override // com.kwad.components.core.proxy.f
    public int getLayoutId() {
        return 0;
    }

    @Override // com.kwad.components.core.proxy.f
    public String getPageName() {
        return TAG;
    }

    @Override // com.kwad.components.core.proxy.f
    public void initData() {
        this.destroyed = false;
        this.mPageTitle = getIntent().getStringExtra(KEY_PAGE_TITLE);
        this.mLandingPageType = getIntent().getIntExtra(KEY_LANDING_PAGE_TYPE, 0);
        this.mPageUrl = getIntent().getStringExtra(KEY_PAGE_URL);
        this.mAutoShow = getIntent().getBooleanExtra(KEY_IS_AUTO_SHOW, false);
        this.mShowPermission = getIntent().getBooleanExtra(KEY_SHOW_PERMISSION, false);
        this.mDisableShowConfirmDialog = getIntent().getBooleanExtra(KEY_SHOW_TK_CONFIRM_DIALOG, false);
        this.mH5AuthUrl = getIntent().getStringExtra(KEY_H5_AUTH_URL);
        this.mIsHalfPage = getIntent().getBooleanExtra(KEY_IS_HALF_PAGE, false);
        this.mAuthInnerEcCacheListener = com.kwad.components.core.c.f.oE().e(getIntent().getIntExtra(KEY_AUTH_INNER_EC_CACHE_LISTENER_IDX, 0), true);
    }

    @Override // com.kwad.components.core.proxy.f
    public void initView() {
        setContentView(isMerchantH5() ? R.layout.ksad_activity_merchant : R.layout.ksad_activity_landpage);
        initContentView();
        if (isMerchantH5() && this.mRootView != null && isNeedAndroid15Adapt(this.mContext)) {
            this.mRootView.post(new bi() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (com.kwad.sdk.utils.e.r(AdWebViewActivityProxy.this.getActivity())) {
                        AdWebViewActivityProxy.this.mRootView.setPadding(0, 0, 0, com.kwad.sdk.utils.e.q(AdWebViewActivityProxy.this.getActivity()));
                    }
                }
            });
        }
    }

    @Override // com.kwad.components.core.proxy.f
    public boolean needAdaptionScreen() {
        return isMerchantH5();
    }

    @Override // com.kwad.components.core.proxy.f
    public void onActivityCreate() {
        super.onActivityCreate();
        if (isMerchantH5()) {
            getActivity().setTheme(android.R.style.Theme.Light.NoTitleBar);
        }
        com.kwad.sdk.commercial.f.a.l(this.mAdTemplate, this.mLandingPageType, this.mPageUrl);
    }

    @Override // com.kwad.components.core.proxy.f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        c cVar = this.mH5LoginPageView;
        if (cVar != null && cVar.getVisibility() == 0) {
            finish();
            return;
        }
        int i = this.mLandingPageType;
        if (i == 2 || i == 3) {
            finish();
            return;
        }
        d dVar = this.mLandingPageView;
        if (dVar != null && dVar.getCanInterceptBackClick()) {
            this.mLandingPageView.ub();
            return;
        }
        if (this.mDisableShowConfirmDialog) {
            finish();
            return;
        }
        if (handleMiddlePageDialog()) {
            return;
        }
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null || adTemplate.mIsForceJumpLandingPage) {
            super.onBackPressed();
            return;
        }
        if (com.kwad.sdk.core.response.b.a.aS(com.kwad.sdk.core.response.b.e.eM(adTemplate)) && com.kwad.components.core.r.a.wl().wm() == 1 && com.kwad.components.core.r.a.wl().wr() && !com.kwad.components.core.r.a.wl().wo()) {
            if (com.kwad.components.core.r.a.wl().wn() || !com.kwad.sdk.core.config.e.JH()) {
                super.onBackPressed();
                return;
            }
            com.kwad.components.core.r.b tkDialogFragment = getTkDialogFragment();
            this.mDialogFragment = tkDialogFragment;
            com.kwad.components.core.r.b.a(tkDialogFragment, getActivity(), this.mBaseDialogListener);
            return;
        }
        if (isFormAdExitInterceptEnable()) {
            try {
                if (this.mKsExitInterceptDialogV2 == null) {
                    this.mKsExitInterceptDialogV2 = new com.kwad.components.core.page.widget.a(getActivity(), new a.InterfaceC0730a() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.7
                        @Override // com.kwad.components.core.page.widget.a.InterfaceC0730a
                        public final void a(DialogInterface dialogInterface) {
                            com.kwad.sdk.core.adlog.c.s(AdWebViewActivityProxy.this.mAdTemplate, 104);
                            dialogInterface.dismiss();
                        }

                        @Override // com.kwad.components.core.page.widget.a.InterfaceC0730a
                        public final void b(DialogInterface dialogInterface) {
                            if (!AdWebViewActivityProxy.this.destroyed) {
                                try {
                                    AdWebViewActivityProxy.super.onBackPressed();
                                } catch (Throwable th) {
                                    com.kwad.sdk.core.d.c.printStackTrace(th);
                                }
                            }
                            com.kwad.sdk.core.adlog.c.s(AdWebViewActivityProxy.this.mAdTemplate, 105);
                        }

                        @Override // com.kwad.components.core.page.widget.a.InterfaceC0730a
                        public final void c(DialogInterface dialogInterface) {
                            com.kwad.sdk.core.adlog.c.s(AdWebViewActivityProxy.this.mAdTemplate, 106);
                            dialogInterface.dismiss();
                        }
                    });
                }
                com.kwad.sdk.core.adlog.c.b(this.mAdTemplate, 103, (JSONObject) null);
                this.mKsExitInterceptDialogV2.show();
                return;
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        }
        super.onBackPressed();
    }

    @Override // com.kwad.components.core.proxy.f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (isMerchantH5()) {
            e.b(getWindow());
        }
    }

    @Override // com.kwad.components.core.proxy.f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            this.destroyed = true;
            com.kwad.components.core.r.b bVar = this.mDialogFragment;
            if (bVar != null) {
                bVar.dismiss();
                this.mDialogFragment = null;
            }
            Dialog dialog = this.mKsExitInterceptDialog;
            if (dialog != null && dialog.isShowing()) {
                this.mKsExitInterceptDialog.dismiss();
            }
            Dialog dialog2 = this.mKsExitInterceptDialogV2;
            if (dialog2 != null && dialog2.isShowing()) {
                this.mKsExitInterceptDialogV2.dismiss();
            }
            super.onDestroy();
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate != null) {
                adTemplate.interactLandingPageShowing = false;
                adTemplate.mIsForceJumpLandingPage = false;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.core.proxy.f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        super.onPause();
        overridePendingTransition(0, 0);
    }

    @Override // com.kwad.components.core.proxy.f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPreCreate(@Nullable Bundle bundle) {
        super.onPreCreate(bundle);
        try {
            getIntent().removeExtra("key_template");
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.core.proxy.f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
    }

    @Override // com.kwad.components.core.proxy.f
    public int onSetActivityTheme() {
        if (isMerchantH5()) {
            return -1;
        }
        return super.onSetActivityTheme();
    }

    public static void launch(Context context, AdTemplate adTemplate) {
        launch(context, new a.C0726a().aX(com.kwad.sdk.core.response.b.b.dh(adTemplate)).aU(adTemplate).tZ());
    }
}
