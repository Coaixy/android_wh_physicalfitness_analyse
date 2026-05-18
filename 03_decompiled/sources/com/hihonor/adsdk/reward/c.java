package com.hihonor.adsdk.reward;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.bean.Video;
import com.hihonor.adsdk.base.callback.AdListener;
import com.hihonor.adsdk.base.g.j.d.f;
import com.hihonor.adsdk.base.j.j;
import com.hihonor.adsdk.base.net.glide.GlideLoadBuild;
import com.hihonor.adsdk.base.widget.base.e;
import com.hihonor.adsdk.base.widget.download.HnDownloadButton;
import com.hihonor.adsdk.base.widget.web.WebPermissionsActivity;
import com.hihonor.adsdk.common.f.b0;
import com.hihonor.adsdk.common.f.u;
import com.hihonor.adsdk.reward.c;
import java.text.MessageFormat;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5001a = "RewardUtil";
    private static final String b = "00";
    private static final String c = ":";
    private static final String d = "v";
    private static final int e = 8;

    public static boolean a(@NonNull Video video) {
        if (!Objects.isNull(video)) {
            return video.getVideoWidth() >= video.getVideoHeight();
        }
        com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "isHorizontalVideo,video is invalid", new Object[0]);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(View view, View view2) {
        b0.hnadsb(view.getResources().getString(R.string.ads_developer_not_provide_privacy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(View view, View view2) {
        b0.hnadsb(view.getResources().getString(R.string.ads_reserve_developer_not_provide_privacy));
    }

    public static void d(@NonNull final View view, @NonNull final BaseAd baseAd, boolean z) {
        if (Objects.isNull(view)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initPrivacyText,rootView is null", new Object[0]);
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.ad_reward_privacy);
        if (textView == null || Objects.isNull(baseAd)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initPrivacyText,view or baseAd is null", new Object[0]);
            return;
        }
        if (!TextUtils.isEmpty(baseAd.getPrivacyAgreementUrl())) {
            textView.setVisibility(0);
            textView.setOnClickListener(new View.OnClickListener() { // from class: lj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.a(1, BaseAd.this);
                }
            });
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "privacyAgreement is empty", new Object[0]);
        if (com.hihonor.adsdk.base.j.c.hnadsc(baseAd)) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: jj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.c(view, view2);
                }
            });
        } else {
            textView.setOnClickListener(new View.OnClickListener() { // from class: kj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.d(view, view2);
                }
            });
        }
    }

    public static void e(@NonNull View view, @NonNull BaseAd baseAd, boolean z) {
        if (Objects.isNull(view)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initTitleView,context is null", new Object[0]);
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.ad_reward_title);
        if (textView == null || Objects.isNull(baseAd)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initTitleView,view or baseAd is null", new Object[0]);
        } else if (TextUtils.isEmpty(baseAd.getTitle())) {
            com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "title is empty", new Object[0]);
            textView.setVisibility(z ? 4 : 8);
        } else {
            textView.setVisibility(0);
            textView.setText(baseAd.getTitle());
        }
    }

    public static void f(@NonNull View view, @NonNull BaseAd baseAd, boolean z) {
        if (Objects.isNull(view)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initVersionText,rootView is null", new Object[0]);
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.ad_reward_version);
        if (textView == null || Objects.isNull(baseAd)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initVersionText,view or baseAd is null", new Object[0]);
        } else if (TextUtils.isEmpty(baseAd.getAppVersion())) {
            com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "appVersion is empty", new Object[0]);
            textView.setVisibility(z ? 4 : 8);
        } else {
            textView.setVisibility(0);
            textView.setText(MessageFormat.format("{0}{1}", "v", baseAd.getAppVersion()));
        }
    }

    public static void b(@NonNull View view, @NonNull final BaseAd baseAd, boolean z) {
        if (Objects.isNull(view)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initIntroduceText,rootView is null", new Object[0]);
            return;
        }
        final TextView textView = (TextView) view.findViewById(R.id.ad_reward_source);
        if (textView == null || Objects.isNull(baseAd)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initIntroduceText,view or baseAd is null", new Object[0]);
            return;
        }
        if (!TextUtils.isEmpty(baseAd.getIntroUrl())) {
            textView.setVisibility(0);
            textView.setText(textView.getContext().getText(com.hihonor.adsdk.base.R.string.ads_introduce_cn));
            textView.setOnClickListener(new View.OnClickListener() { // from class: aj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.a(4, BaseAd.this);
                }
            });
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "introUrl is empty", new Object[0]);
        if (baseAd.getPkgType() != 0) {
            textView.setVisibility(0);
            textView.setText(textView.getContext().getText(com.hihonor.adsdk.base.R.string.ads_introduce_cn));
            if (com.hihonor.adsdk.base.j.c.hnadsc(baseAd)) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: nj1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        c.a(textView, view2);
                    }
                });
                return;
            } else {
                textView.setOnClickListener(new View.OnClickListener() { // from class: oj1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        c.b(textView, view2);
                    }
                });
                return;
            }
        }
        if (TextUtils.isEmpty(baseAd.getHomePage())) {
            com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "homePage is empty", new Object[0]);
            textView.setVisibility(z ? 4 : 8);
        } else {
            textView.setVisibility(0);
            textView.setText(textView.getContext().getText(com.hihonor.adsdk.base.R.string.ads_source_cn));
            textView.setOnClickListener(new View.OnClickListener() { // from class: mj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.a(3, BaseAd.this);
                }
            });
        }
    }

    public static void c(@NonNull final View view, @NonNull final BaseAd baseAd, boolean z) {
        if (Objects.isNull(view)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initPermissionText,rootView is null", new Object[0]);
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.ad_reward_permissions);
        if (textView == null || Objects.isNull(baseAd)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initPermissionText,view or baseAd is null", new Object[0]);
            return;
        }
        if (!TextUtils.isEmpty(baseAd.getPermissionsUrl())) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: fj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.a(2, BaseAd.this);
                }
            });
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "permissionsUrl is empty", new Object[0]);
        if (com.hihonor.adsdk.base.j.c.hnadsc(baseAd)) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: xi1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.a(view, view2);
                }
            });
        } else {
            textView.setOnClickListener(new View.OnClickListener() { // from class: cj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.b(view, view2);
                }
            });
        }
    }

    public static boolean a() {
        boolean hnadsf = j.hnadsf(HnAds.get().getContext());
        com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "isLargeFoldingScreenFullOrPad,isPad:" + hnadsf, new Object[0]);
        return j.hnadso() || hnadsf;
    }

    public static void a(Window window) {
        com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "Set dialog window full screen.", new Object[0]);
        if (window == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "window is null.", new Object[0]);
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        } else {
            window.setFlags(1024, 1024);
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            decorView.setSystemUiVisibility(5382);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(View view, View view2) {
        b0.hnadsb(view.getResources().getString(R.string.ads_developer_not_provide_privacy));
    }

    public static String a(long j, long j2) {
        Object valueOf;
        Object valueOf2;
        Object valueOf3;
        long j3 = j2 - j;
        if (j3 >= 60000) {
            long j4 = j3 / 60000;
            long j5 = (j3 - (60000 * j4)) / 1000;
            StringBuilder sb = new StringBuilder();
            if (j4 < 10) {
                valueOf2 = "0" + j4;
            } else {
                valueOf2 = Long.valueOf(j4);
            }
            sb.append(valueOf2);
            sb.append(":");
            if (j5 < 10) {
                valueOf3 = "0" + j5;
            } else {
                valueOf3 = Long.valueOf(j5);
            }
            sb.append(valueOf3);
            return sb.toString();
        }
        long j6 = j3 / 1000;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("00:");
        if (j6 < 10) {
            valueOf = "0" + j6;
        } else {
            valueOf = Long.valueOf(j6);
        }
        sb2.append(valueOf);
        return sb2.toString();
    }

    public static void a(Context context, String str, int i, int i2, View view) {
        try {
            if (Objects.isNull(view)) {
                com.hihonor.adsdk.common.b.b.hnadsb(f5001a, "setHwColumnSystem,view is null,return", new Object[0]);
                return;
            }
            float hnadsb = u.hnadsb();
            com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "setColumnSystem,columnsDefine:" + str + ",width: " + i + ",height:" + i2 + ",density:" + hnadsb + ",breakPointValue: " + (i / hnadsb), new Object[0]);
            com.hihonor.adsdk.common.e.c.a.c cVar = new com.hihonor.adsdk.common.e.c.a.c(context, str, i, i2, hnadsb);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int hnadsh = cVar.hnadsh();
                int hnadsd = cVar.hnadsd();
                com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "setHwColumnSystem,suggestWidth: " + hnadsh + ",margin: " + hnadsd, new Object[0]);
                marginLayoutParams.width = hnadsh;
                marginLayoutParams.setMarginStart(hnadsd);
                marginLayoutParams.setMarginEnd(hnadsd);
                view.setLayoutParams(marginLayoutParams);
            }
        } catch (Exception e2) {
            com.hihonor.adsdk.common.b.b.hnadsb(f5001a, "setHwColumnSystem,exception: " + e2.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(TextView textView, View view) {
        b0.hnadsb(textView.getContext().getString(R.string.ads_developer_not_provide_introduce));
    }

    public static void a(@NonNull View view, @NonNull final BaseAd baseAd, @NonNull final e eVar, final int i, @NonNull final Point point, @NonNull final Point point2, @NonNull final AdListener adListener, final float f) {
        if (!Objects.isNull(view) && !Objects.isNull(baseAd)) {
            view.setOnClickListener(new View.OnClickListener() { // from class: hj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.a(BaseAd.this, eVar, i, point, point2, adListener, f);
                }
            });
        } else {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initPictureTextViewClick,view or baseAd is null", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(@NonNull BaseAd baseAd, e eVar, int i, @NonNull Point point, @NonNull Point point2, @NonNull AdListener adListener, float f) {
        Point point3;
        Point point4;
        if (Objects.nonNull(eVar)) {
            eVar.hnadsa(baseAd);
            eVar.hnadsd();
        }
        if (Objects.isNull(baseAd)) {
            com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "triggerAndReportClickEvent,mBaseAd is null", new Object[0]);
            return;
        }
        if (Objects.isNull(point)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "triggerAndReportClickEvent,new downTouchPoint", new Object[0]);
            point3 = new Point();
        } else {
            point3 = point;
        }
        if (Objects.isNull(point2)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "triggerAndReportClickEvent,new upTouchPoint", new Object[0]);
            point4 = new Point();
        } else {
            point4 = point2;
        }
        new f(baseAd, baseAd.getAdUnitId(), com.hihonor.adsdk.base.g.j.g.b.hnadsa(baseAd), i, 0).hnadse();
        com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "triggerAndReportClickEvent,clickType:" + i + ",downX:" + point3.x + ",downY:" + point3.y + ",upX:" + point4.x + ",upY:" + point4.y, new Object[0]);
        new com.hihonor.adsdk.base.g.k.c.b(point3.x, point3.y, point4.x, point4.y, i, f, 0).hnadsa(baseAd, baseAd.getTrackUrl().getClicks());
        if (Objects.nonNull(adListener)) {
            adListener.onAdClicked();
        }
    }

    public static void a(@NonNull View view, @NonNull BaseAd baseAd) {
        if (Objects.isNull(view)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initDownLoadButton,rootView is null", new Object[0]);
            return;
        }
        HnDownloadButton hnDownloadButton = (HnDownloadButton) view.findViewById(R.id.ad_reward_download);
        if (hnDownloadButton != null && !Objects.isNull(baseAd)) {
            hnDownloadButton.setVisibility(0);
            hnDownloadButton.setBaseAd(baseAd, 1);
        } else {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initDownLoadButton,view or baseAd is null", new Object[0]);
        }
    }

    public static void a(@NonNull Context context, @NonNull View view, @NonNull BaseAd baseAd, @NonNull e eVar, @NonNull Point point, @NonNull Point point2, @NonNull AdListener adListener, float f) {
        if (Objects.isNull(view)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initLogo,rootView is null", new Object[0]);
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.ad_reward_image);
        if (imageView != null && !Objects.isNull(baseAd)) {
            int hnadsa = com.hihonor.adsdk.common.f.j.hnadsa(HnAds.get().getContext(), 8.0f);
            String logo = baseAd.getLogo();
            if (TextUtils.isEmpty(logo) && baseAd.getImages() != null && baseAd.getImages().size() > 0) {
                logo = baseAd.getImages().get(0);
            }
            GlideLoadBuild.Builder imageView2 = new GlideLoadBuild.Builder().setContext(context).setNeedReport(true).setUrl(logo).setBaseEventBean(com.hihonor.adsdk.base.g.j.g.b.hnadsa(baseAd)).setAdUnitId(baseAd.getAdUnitId()).setCornerRadius(hnadsa).setImageView(imageView);
            if (baseAd.getTrackUrl() != null) {
                imageView2.setCommonTrackUrls(baseAd.getTrackUrl().getCommons());
            }
            imageView2.build().loadImage();
            a(imageView, baseAd, eVar, 0, point, point2, adListener, f);
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initLogo,view or baseAd is null", new Object[0]);
    }

    public static void a(@NonNull View view, @NonNull BaseAd baseAd, @NonNull e eVar, @NonNull Point point, @NonNull Point point2, @NonNull AdListener adListener, boolean z, float f) {
        if (Objects.isNull(view)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initBrand,rootView is null", new Object[0]);
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.ad_reward_brand);
        if (textView != null && !Objects.isNull(baseAd)) {
            if (TextUtils.isEmpty(baseAd.getBrand())) {
                com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "brand is empty", new Object[0]);
                textView.setVisibility(z ? 4 : 8);
                return;
            } else {
                textView.setVisibility(0);
                textView.setText(baseAd.getBrand());
                a(textView, baseAd, eVar, 2, point, point2, adListener, f);
                return;
            }
        }
        com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initBrand,view or baseAd is null", new Object[0]);
    }

    public static void a(@NonNull View view, @NonNull BaseAd baseAd, boolean z) {
        if (Objects.isNull(view)) {
            com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initDeveloperText,rootView is null", new Object[0]);
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.ad_reward_company_name);
        if (textView != null && !Objects.isNull(baseAd)) {
            if (TextUtils.isEmpty(baseAd.getDeveloperName())) {
                com.hihonor.adsdk.common.b.b.hnadsc(f5001a, "developName is empty", new Object[0]);
                textView.setVisibility(z ? 4 : 8);
                return;
            } else {
                textView.setVisibility(0);
                textView.setText(baseAd.getDeveloperName());
                return;
            }
        }
        com.hihonor.adsdk.common.b.b.hnadse(f5001a, "initDeveloperText,view or baseAd is null", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(View view, View view2) {
        b0.hnadsb(view.getResources().getString(R.string.ads_reserve_developer_not_provide_privacy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(TextView textView, View view) {
        b0.hnadsb(textView.getContext().getString(R.string.ads_reserve_developer_not_provide_introduce));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(int i, BaseAd baseAd) {
        com.hihonor.adsdk.common.b.b.hnadsa(f5001a, (Object) ("handleStartPage type = " + i));
        com.hihonor.adsdk.base.g.b.hnadsa(i, baseAd);
        WebPermissionsActivity.hnadsb(baseAd, i);
    }
}
