package com.amap.api.col.p0003nsl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.amap.api.col.p0003nsl.gh;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.navi.AMapNavi;
import com.amap.api.navi.AMapNaviMarkerOptions;
import com.amap.api.navi.AMapNaviViewListener;
import com.amap.api.navi.AMapNaviViewOptions;
import com.amap.api.navi.AmapNaviPage;
import com.amap.api.navi.AmapRouteActivity;
import com.amap.api.navi.INaviInfoCallback;
import com.amap.api.navi.MyNaviViewListener;
import com.amap.api.navi.R;
import com.amap.api.navi.enums.AMapNaviParallelRoadStatus;
import com.amap.api.navi.enums.MapStyle;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.AMapNaviRouteNotifyData;
import com.amap.api.navi.model.AMapNaviToViaInfo;
import com.amap.api.navi.model.AMapNotAvoidInfo;
import com.amap.api.navi.model.AMapServiceAreaInfo;
import com.amap.api.navi.model.InnerNaviInfo;
import com.amap.api.navi.model.NaviInfo;
import com.amap.api.navi.model.RouteOverlayOptions;
import com.amap.api.navi.view.AbstractNaviView;
import com.amap.api.navi.view.DirectionView;
import com.amap.api.navi.view.DriveWayView;
import com.amap.api.navi.view.NaviInfoLayout_L;
import com.amap.api.navi.view.NaviInfoLayout_P;
import com.amap.api.navi.view.NextTurnTipView;
import com.amap.api.navi.view.OverviewButtonView;
import com.amap.api.navi.view.TrafficButtonView;
import com.amap.api.navi.view.TrafficProgressBar;
import com.amap.api.navi.view.ZoomButtonView;
import com.amap.api.navi.view.ZoomInIntersectionView;
import com.amap.api.navi.view.nightmode.NightModeImageView;
import com.amap.api.navi.view.nightmode.NightModeLinearLayout;
import com.amap.api.navi.view.nightmode.NightModeTextView;
import com.amap.api.navi.view.nightmode.NightModeView;
import com.amap.api.navi.view.statusbar.NavigationStatusBarView;
import com.amap.api.navi.view.statusbar.TimeChangeBroadcastReceiver;
import com.autonavi.ae.maps.CoreMapViewPadding;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.autonavi.amap.navicore.AMapNaviCoreManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

@SuppressLint({"NewApi"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ev implements View.OnClickListener, View.OnLongClickListener, MyNaviViewListener, AbstractNaviView.OnViewChangeListener, TimeChangeBroadcastReceiver.OnTimeChangeCallBack {

    /* renamed from: a, reason: collision with root package name */
    public static int f2588a = 540;
    public static int b = 220;
    public static int c = 342;
    public static int d = 120;
    public static int e = 0;
    public static int f = 500;
    private View D;
    private RelativeLayout E;
    private LinearLayout F;
    private TextView G;
    private NightModeTextView H;
    private TrafficProgressBar I;
    private NightModeImageView J;
    private TextView K;
    private ZoomInIntersectionView L;
    private TextView M;
    private LinearLayout N;
    private LinearLayout O;
    private LinearLayout P;
    private NightModeLinearLayout Q;
    private NightModeLinearLayout R;
    private RelativeLayout S;
    private RelativeLayout T;
    private LinearLayout U;
    private TextView V;
    private NightModeImageView W;
    private NightModeImageView X;
    private TrafficButtonView Y;
    private RelativeLayout Z;
    private FrameLayout aA;
    private FrameLayout aB;
    private FrameLayout aC;
    private FrameLayout aD;
    private FrameLayout aE;
    private NaviInfoLayout_L aF;
    private NaviInfoLayout_P aG;
    private NavigationStatusBarView aH;
    private NightModeImageView aI;
    private NightModeImageView aJ;
    private RelativeLayout aK;
    private DriveWayView aL;
    private DriveWayView aM;
    private DirectionView aN;
    private DirectionView aO;
    private NextTurnTipView aP;
    private Context aW;
    private Resources aX;
    private Activity aY;
    private ViewGroup aZ;
    private NightModeTextView aa;
    private NightModeTextView ab;
    private NightModeTextView ac;
    private NightModeTextView ad;
    private NightModeTextView ae;
    private NightModeTextView af;
    private NightModeTextView ag;
    private NightModeTextView ah;
    private NightModeTextView ai;
    private NightModeTextView aj;
    private NightModeTextView ak;
    private NightModeTextView al;
    private NightModeTextView am;
    private NightModeImageView an;
    private NightModeLinearLayout ao;
    private RelativeLayout ap;
    private NightModeLinearLayout aq;
    private NightModeImageView ar;
    private NightModeImageView as;
    private NightModeImageView at;
    private NightModeImageView au;
    private NightModeView av;
    private NightModeView aw;
    private FrameLayout ax;
    private NightModeImageView ay;
    private NightModeImageView az;
    private a bC;
    private TimeChangeBroadcastReceiver bD;
    private AbstractNaviView ba;
    private AMap bb;
    private AMapNavi bc;
    private eu bd;
    private int bf;
    private long bg;
    private AMapNotAvoidInfo bj;
    private boolean bk;
    private gd bo;
    private gh bp;
    private gi bq;
    private AMapNaviViewListener br;
    private OverviewButtonView bt;
    LinearLayout g;
    LinearLayout i;
    LinearLayout j;
    TextView k;
    LinearLayout l;
    LinearLayout n;
    LinearLayout o;
    TextView p;
    LinearLayout q;
    TextView r;
    Drawable s;
    Drawable t;
    Drawable u;
    Drawable v;
    Drawable w;
    Drawable x;
    Drawable y;
    Drawable z;
    ImageView[] h = new ImageView[6];
    ImageView[] m = new ImageView[6];
    private int aQ = GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH;
    private int aR = 800;
    private int aS = 0;
    private int aT = 0;
    private double aU = 0.5d;
    private double aV = 0.75d;
    private AMapNaviViewOptions be = null;
    private boolean bh = false;
    int A = 1;
    private int bi = 0;
    private boolean bl = true;
    private boolean bm = false;
    private int bn = 2;
    private boolean bs = false;
    private int bu = -1;
    private int bv = -1;
    private int bw = -1;
    private int bx = -1;
    public int B = 12;
    private boolean by = true;
    private boolean bz = false;
    private int bA = 0;
    private Map<AMapNaviMarkerOptions, Marker> bB = new HashMap();
    InnerNaviInfo C = null;
    private ScaleAnimation bE = new ScaleAnimation(0.0f, 1.0f, 1.0f, 1.0f, 1, 0.0f, 1, 0.0f);
    private ScaleAnimation bF = new ScaleAnimation(1.0f, 0.0f, 1.0f, 1.0f, 1, 1.0f, 1, 0.0f);
    private ScaleAnimation bG = new ScaleAnimation(1.0f, 0.0f, 1.0f, 1.0f, 1, 0.0f, 1, 0.0f);
    private ScaleAnimation bH = new ScaleAnimation(0.0f, 1.0f, 1.0f, 1.0f, 1, 1.0f, 1, 0.0f);
    private ScaleAnimation bI = new ScaleAnimation(0.0f, 1.0f, 1.0f, 1.0f, 1, 1.0f, 1, 0.0f);
    private final gh.a bJ = new gh.a() { // from class: com.amap.api.col.3nsl.ev.1
        @Override // com.amap.api.col.3nsl.gh.a
        public final void a(MapStyle mapStyle) {
            try {
                ev.this.a(mapStyle);
                INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
                if (callback != null) {
                    callback.onDayAndNightModeChanged(mapStyle.getValue());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.amap.api.col.3nsl.gh.a
        public final void b(int i) {
            try {
                INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
                if (callback != null) {
                    callback.onBroadcastModeChanged(i);
                    if (3 == i) {
                        callback.onStopSpeaking();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.amap.api.col.3nsl.gh.a
        public final void a(int i) {
            try {
                ev.this.a(i);
                INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
                if (callback != null) {
                    callback.onNaviDirectionChanged(i);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.amap.api.col.3nsl.gh.a
        public final void b(boolean z) {
            if (ev.this.ba instanceof he) {
                ((he) ev.this.ba).g(z);
            }
            ev.this.ak();
        }

        @Override // com.amap.api.col.3nsl.gh.a
        public final void a(boolean z) {
            try {
                ev.this.f(z);
                INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
                if (callback != null) {
                    callback.onScaleAutoChanged(z);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    };

    public static class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference<ev> f2594a;

        public a(ev evVar) {
            super(Looper.getMainLooper());
            this.f2594a = new WeakReference<>(evVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                ev evVar = this.f2594a.get();
                if (evVar == null) {
                    return;
                }
                int i = message.what;
                if (i != 1) {
                    if (i == 2) {
                        gh.a();
                        ev.c(evVar);
                        return;
                    } else {
                        if (i != 3) {
                            return;
                        }
                        evVar.ae();
                        return;
                    }
                }
                gh.c();
                if (gh.b() == 0) {
                    removeCallbacksAndMessages(null);
                    evVar.bp.dismiss();
                }
                if (evVar.by) {
                    sendEmptyMessageDelayed(1, 1000L);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public ev(ViewGroup viewGroup) {
        this.aZ = viewGroup;
        Context context = viewGroup.getContext();
        this.aW = context;
        this.aX = ib.b(context);
    }

    private void C() {
        try {
            gd gdVar = this.bo;
            if (gdVar != null && gdVar.isShowing()) {
                a(this.bo);
            }
            gi giVar = this.bq;
            if (giVar != null && giVar.isShowing()) {
                a(this.bq);
            }
            gh ghVar = this.bp;
            if (ghVar == null || !ghVar.isShowing()) {
                return;
            }
            if (this.bh) {
                this.bp.update(f2588a + hx.a(this.aW, 5), 0, (this.aQ - f2588a) - hx.a(this.aW, 5), this.aR - hx.a(this.aW, 22));
            } else {
                this.bp.update(0, 0, this.aQ, (this.aR - c) - hx.a(this.aW, 50));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void D() {
        this.be.setRouteOverlayOptions(new RouteOverlayOptions());
        if (this.ba instanceof ii) {
            RouteOverlayOptions routeOverlayOptions = this.be.getRouteOverlayOptions();
            routeOverlayOptions.setSmoothTraffic(BitmapFactory.decodeResource(this.aX, R.drawable.amap_navi_lbs_custtexture_green));
            routeOverlayOptions.setUnknownTraffic(BitmapFactory.decodeResource(this.aX, R.drawable.amap_navi_lbs_custtexture));
            routeOverlayOptions.setSlowTraffic(BitmapFactory.decodeResource(this.aX, R.drawable.amap_navi_lbs_custtexture_slow));
            routeOverlayOptions.setJamTraffic(BitmapFactory.decodeResource(this.aX, R.drawable.amap_navi_lbs_custtexture_bad));
            routeOverlayOptions.setVeryJamTraffic(BitmapFactory.decodeResource(this.aX, R.drawable.amap_navi_lbs_custtexture_grayred));
            routeOverlayOptions.setPassRoute(BitmapFactory.decodeResource(this.aX, R.drawable.amap_navi_lbs_pass_custtexture));
            this.be.setStartPointBitmap(ib.c());
            this.be.setEndPointBitmap(BitmapFactory.decodeResource(this.aX, R.drawable.amap_navi_end_point));
            this.be.setCarBitmap(BitmapFactory.decodeResource(this.aX, R.drawable.amap_navi_lbs_navi_car));
        }
        boolean a2 = ga.a(this.aW, "SCALE_AUTO_CHANGE", true);
        this.be.setAutoChangeZoom(a2);
        boolean isShowCrossImage = AmapNaviPage.getInstance().isShowCrossImage();
        this.be.setRealCrossDisplayShow(isShowCrossImage);
        this.be.setModeCrossDisplayShow(isShowCrossImage);
        this.be.setEyrieCrossDisplay(isShowCrossImage);
        this.be.setTrafficLine(AmapNaviPage.getInstance().isTrafficEnable());
        this.be.setAutoLockCar(true);
        if (!this.bs) {
            this.be.setLeaderLineEnabled(SupportMenu.CATEGORY_MASK);
        }
        int a3 = ga.a(this.aW, "DAY_NIGHT_MODE", MapStyle.AUTO.getValue());
        this.be.setMapStyle(MapStyle.getEnum(a3), null);
        this.be.setAfterRouteAutoGray(true);
        this.be.setTilt(35);
        this.be.setDrawBackUpOverlay(AmapNaviPage.getInstance().isDrawBackUpOverlay());
        this.ba.setViewOptions(this.be);
        this.ba.showArrowOnRoute(false);
        int i = 3;
        int a4 = AmapRouteActivity.isMuteMode ? 3 : ga.a(this.aW, "SCALE_BROADCAST_CHANGE", 2);
        h(a4);
        int a5 = ga.a(this.aW, "CAR_DIRECTION_MODE", 2);
        a(a5);
        INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
        if (callback != null) {
            try {
                callback.onScaleAutoChanged(a2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                callback.onDayAndNightModeChanged(a3);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            try {
                callback.onNaviDirectionChanged(a5);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            try {
                if (!AmapRouteActivity.isMuteMode) {
                    i = a4;
                }
                callback.onBroadcastModeChanged(i);
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            try {
                if (AmapRouteActivity.isMuteMode) {
                    callback.onStopSpeaking();
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    private void E() {
        this.bf = id.a(this.aW);
        f2588a = hx.a(this.aW, 180);
        b = hx.a(this.aW, 74);
        c = (int) this.aX.getDimension(R.dimen.navi_header_height_p);
        d = hx.a(this.aW, 40);
        this.bE.setDuration(300L);
        this.bF.setDuration(300L);
        this.bG.setDuration(300L);
        this.bH.setDuration(300L);
        this.bI.setDuration(300L);
    }

    @SuppressLint({"NewApi", "ResourceType"})
    private void F() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.bs) {
            try {
                boolean isOrientationLandscape = this.ba.isOrientationLandscape();
                this.bh = isOrientationLandscape;
                this.ba.setIsLandscapeScreen(isOrientationLandscape);
                gh ghVar = this.bp;
                if (ghVar != null) {
                    ghVar.a(this.bh);
                }
                J();
                M();
                if (this.bh) {
                    a((AMapServiceAreaInfo[]) null);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            J();
        }
        int dimension = (int) this.aX.getDimension(this.bh ? R.dimen.drive_common_margin_small : R.dimen.navi_below_margin_footer);
        LinearLayout linearLayout = this.U;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), this.U.getPaddingTop(), this.U.getPaddingRight(), dimension);
        if (!this.bs) {
            NavigationStatusBarView navigationStatusBarView = this.aH;
            Context context = this.aW;
            navigationStatusBarView.layoutView(context, hx.d(context));
        }
        if (!this.bs || (i = this.bu) < 0 || (i2 = this.bv) < 0 || (i3 = this.bw) < 0 || (i4 = this.bx) < 0) {
            this.ba.layoutTMC(this.bh, this.aT, this.aS);
        } else {
            this.ba.setTMCRouteLayout(i, i2, i3, i4);
        }
        if (this.ba instanceof he) {
            CoreMapViewPadding coreMapViewPadding = new CoreMapViewPadding();
            coreMapViewPadding.screenWidth = this.aT;
            coreMapViewPadding.screenHeight = this.aS;
            ((he) this.ba).a(coreMapViewPadding);
            ((he) this.ba).c(this.aT - 15, this.aS - dimension);
        }
        Z();
        C();
        W();
        if (this.bs) {
            Y();
            an();
        }
    }

    private void G() {
        RelativeLayout relativeLayout;
        int i = 8;
        if (this.bm) {
            this.Q.setVisibility(8);
            this.R.setVisibility(8);
            relativeLayout = this.S;
        } else if (!this.bs || this.be.isLayoutVisible()) {
            this.Q.setVisibility((this.bh || this.T.isShown() || this.A == 2) ? 8 : 0);
            this.R.setVisibility((this.bh || this.T.isShown() || this.A != 2) ? 8 : 0);
            relativeLayout = this.S;
            if (this.bh) {
                i = 0;
            }
        } else {
            this.Q.setVisibility(8);
            this.R.setVisibility(8);
            relativeLayout = this.S;
        }
        relativeLayout.setVisibility(i);
    }

    private void H() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.Z.getLayoutParams();
        if (this.bh) {
            layoutParams.leftMargin = (int) (this.aQ * ((this.aU * 2.0d) - 1.0d));
            layoutParams.bottomMargin = hx.a(this.aW, 10);
        } else {
            if (this.bm) {
                layoutParams.bottomMargin = hx.a(this.aW, 10);
            } else {
                layoutParams.bottomMargin = hx.a(this.aW, 64);
            }
            layoutParams.leftMargin = 0;
        }
        this.Z.setLayoutParams(layoutParams);
    }

    private void I() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.aK.getLayoutParams();
        if (this.bh) {
            layoutParams.topMargin = hx.a(this.aW, 20);
            layoutParams.leftMargin = (int) (this.aQ * ((this.aU * 2.0d) - 1.0d));
        } else {
            if (this.bm) {
                layoutParams.topMargin = (hx.a(this.aW, 41) + ((this.aR / 10) * 4)) - hx.a(this.aW, 51);
            } else {
                layoutParams.topMargin = hx.a(this.aW, 140);
            }
            layoutParams.leftMargin = 0;
        }
        this.aK.setLayoutParams(layoutParams);
    }

    private void J() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.aW.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        this.aQ = displayMetrics.widthPixels;
        int i = displayMetrics.heightPixels;
        this.aR = i;
        f = (i / 10) * 4;
    }

    private void K() {
        try {
            this.M.setOnClickListener(this);
            this.ag.setOnClickListener(this);
            this.ai.setOnClickListener(this);
            this.af.setOnClickListener(this);
            this.ah.setOnClickListener(this);
            this.ak.setOnClickListener(this);
            this.aj.setOnClickListener(this);
            this.ay.setOnClickListener(this);
            this.az.setOnClickListener(this);
            this.J.setOnClickListener(this);
            this.al.setOnClickListener(this);
            this.am.setOnClickListener(this);
            this.V.setOnClickListener(this);
            this.X.setOnClickListener(this);
            this.W.setOnClickListener(this);
            this.ar.setOnClickListener(this);
            this.as.setOnClickListener(this);
            this.at.setOnClickListener(this);
            this.au.setOnClickListener(this);
            this.aI.setOnClickListener(this);
            this.aJ.setOnClickListener(this);
            this.aF.getContinueButton().setOnClickListener(this);
            this.aF.getSimSpeedButton().setOnClickListener(this);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "initListener()");
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void L() {
        try {
            this.ax = (FrameLayout) this.D.findViewById(R.id.navigation_road_switches_container);
            this.ay = (NightModeImageView) this.D.findViewById(R.id.navigation_road_switches);
            this.az = (NightModeImageView) this.D.findViewById(R.id.navigation_elevate_switches);
            this.aF = (NaviInfoLayout_L) this.D.findViewById(R.id.navi_sdk_lbs_navi_expand_land);
            this.aG = (NaviInfoLayout_P) this.D.findViewById(R.id.navi_sdk_lbs_navi_expand_port);
            hc a2 = hc.a(AMapNaviCoreManager.getCurrentGpsStrength());
            this.aF.updateGpsStatus(a2);
            this.aG.updateGpsStatus(a2);
            this.K = (TextView) this.D.findViewById(R.id.navi_sdk_lbs_navi_speed);
            this.F = (LinearLayout) this.D.findViewById(R.id.navi_sdk_lbs_navi_forbidden);
            this.G = (TextView) this.D.findViewById(R.id.navi_sdk_lbs_navi_text_forbidden);
            this.H = (NightModeTextView) this.D.findViewById(R.id.navi_sdk_lbs_navi_text_forbidden_label);
            this.I = (TrafficProgressBar) this.D.findViewById(R.id.navi_sdk_lbs_navi_traffic_bar);
            this.J = (NightModeImageView) this.D.findViewById(R.id.btn_port_navi_refresh);
            this.L = (ZoomInIntersectionView) this.aZ.findViewById(R.id.navi_sdk_enlarge_road_layout);
            this.T = (RelativeLayout) this.D.findViewById(R.id.exit_layout);
            this.ao = (NightModeLinearLayout) this.D.findViewById(R.id.navi_alert_layout);
            this.aK = (RelativeLayout) this.D.findViewById(R.id.navi_sdk_lbs_driveway_container);
            this.aL = (DriveWayView) this.D.findViewById(R.id.navi_sdk_driveway);
            this.aa = (NightModeTextView) this.D.findViewById(R.id.remaining_distance_portrait);
            this.ab = (NightModeTextView) this.D.findViewById(R.id.remaining_time_portrait);
            this.ad = (NightModeTextView) this.D.findViewById(R.id.expect_date_portrait);
            this.ae = (NightModeTextView) this.D.findViewById(R.id.traffic_light_count_portrait);
            this.an = (NightModeImageView) this.D.findViewById(R.id.traffic_light);
            this.M = (TextView) this.D.findViewById(R.id.keep_on_navigation_caption_portrait);
            this.N = (LinearLayout) this.D.findViewById(R.id.remaining_info_portrait);
            this.O = (LinearLayout) this.D.findViewById(R.id.expect_info_portrait);
            this.aC = (FrameLayout) this.D.findViewById(R.id.lbs_navi_middle);
            this.ag = (NightModeTextView) this.D.findViewById(R.id.navigation_settings_portrait);
            this.ai = (NightModeTextView) this.D.findViewById(R.id.navigation_settings_land);
            this.af = (NightModeTextView) this.D.findViewById(R.id.exit_navigation_portrait);
            this.ah = (NightModeTextView) this.D.findViewById(R.id.exit_navigation_land);
            this.ak = (NightModeTextView) this.D.findViewById(R.id.exit_navigation_sim);
            this.aj = (NightModeTextView) this.D.findViewById(R.id.autonavi_continue_navi);
            this.al = (NightModeTextView) this.D.findViewById(R.id.exit_navi_tv);
            this.am = (NightModeTextView) this.D.findViewById(R.id.cancel_navi_tv);
            this.V = (TextView) this.D.findViewById(R.id.autonavi_speed_mode);
            this.X = (NightModeImageView) this.D.findViewById(R.id.navi_sdk_lbs_navi_route_tmc);
            this.W = (NightModeImageView) this.D.findViewById(R.id.navigation_preview);
            this.aN = (DirectionView) this.D.findViewById(R.id.navi_sdk_directionView);
            hx.a(this.bC, this.W, this);
            this.ar = (NightModeImageView) this.D.findViewById(R.id.navi_sdk_lbs_broadcast);
            RelativeLayout relativeLayout = (RelativeLayout) this.D.findViewById(R.id.top_layer);
            this.ap = relativeLayout;
            relativeLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.col.3nsl.ev.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (ev.b(ev.this.aq, (int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                        return false;
                    }
                    ev.this.R();
                    return true;
                }
            });
            this.aq = (NightModeLinearLayout) this.D.findViewById(R.id.broadcast_btn_group);
            this.as = (NightModeImageView) this.D.findViewById(R.id.navi_lbs_silence);
            this.at = (NightModeImageView) this.D.findViewById(R.id.navi_lbs_concise);
            this.au = (NightModeImageView) this.D.findViewById(R.id.navi_lbs_detail);
            this.av = (NightModeView) this.D.findViewById(R.id.broadcast_divider_1);
            this.aw = (NightModeView) this.D.findViewById(R.id.broadcast_divider_2);
            this.P = (LinearLayout) this.D.findViewById(R.id.navigation_zoom_layout);
            this.aI = (NightModeImageView) this.D.findViewById(R.id.navigation_zoom_out);
            this.aJ = (NightModeImageView) this.D.findViewById(R.id.navigation_zoom_in);
            this.aA = (FrameLayout) this.D.findViewById(R.id.lbs_navi_time_and_km);
            this.aB = (FrameLayout) this.D.findViewById(R.id.lbs_navi_custom_bottom_view);
            this.Z = (RelativeLayout) this.D.findViewById(R.id.navi_sdk_lbs_road_name_container);
            this.ac = (NightModeTextView) this.D.findViewById(R.id.navi_sdk_lbs_road_name);
            this.Q = (NightModeLinearLayout) this.D.findViewById(R.id.navigation_info_layout);
            this.R = (NightModeLinearLayout) this.D.findViewById(R.id.navigation_info_layout_sim);
            this.S = (RelativeLayout) this.D.findViewById(R.id.navigation_footer_land_container);
            this.U = (LinearLayout) this.D.findViewById(R.id.bottom_layout);
            if (!this.bs) {
                NavigationStatusBarView navigationStatusBarView = (NavigationStatusBarView) this.D.findViewById(R.id.status_bar_container);
                this.aH = navigationStatusBarView;
                navigationStatusBarView.onCreate();
            }
            this.aG.setSecondActionVisible(AmapNaviPage.getInstance().isSecondActionVisible());
            this.ac.setPadding(hx.a(this.aW, 15), this.ac.getPaddingTop(), hx.a(this.aW, 15), this.ac.getPaddingBottom());
            this.ba.setZoomInIntersectionView(this.L, true);
            this.ba.setTrafficProgressBar(this.I, true);
            this.ba.setDriveWayView(this.aL, true);
            this.ba.setDirectionView(this.aN, true);
            this.ba.setNaviSpeedView(this.K);
            FrameLayout frameLayout = (FrameLayout) this.D.findViewById(R.id.navigation_service_ly);
            this.aD = frameLayout;
            this.i = (LinearLayout) frameLayout.findViewById(R.id.rest_front_info);
            this.j = (LinearLayout) this.aD.findViewById(R.id.rest_front_info_inner);
            LinearLayout linearLayout = (LinearLayout) this.aD.findViewById(R.id.service_ly_icon);
            this.g = linearLayout;
            this.h[0] = (ImageView) linearLayout.findViewById(R.id.service_area_navi_icon_petrol);
            this.h[1] = (ImageView) this.g.findViewById(R.id.service_area_navi_icon_catering);
            this.h[2] = (ImageView) this.g.findViewById(R.id.service_area_navi_icon_toilet);
            this.h[3] = (ImageView) this.g.findViewById(R.id.service_area_navi_icon_repair);
            this.h[4] = (ImageView) this.g.findViewById(R.id.service_area_navi_icon_shopping);
            this.h[5] = (ImageView) this.g.findViewById(R.id.service_area_navi_icon_hotel);
            this.k = (TextView) this.aD.findViewById(R.id.service_name);
            FrameLayout frameLayout2 = (FrameLayout) this.D.findViewById(R.id.navigation_service_more_ly);
            this.aE = frameLayout2;
            this.n = (LinearLayout) frameLayout2.findViewById(R.id.rest_front_info_more);
            this.o = (LinearLayout) this.aE.findViewById(R.id.rest_front_info_inner_more);
            this.q = (LinearLayout) this.aE.findViewById(R.id.service_container);
            LinearLayout linearLayout2 = (LinearLayout) this.aE.findViewById(R.id.service_more_ly_icon);
            this.l = linearLayout2;
            this.m[0] = (ImageView) linearLayout2.findViewById(R.id.service_area_navi_icon_petrol_more);
            this.m[1] = (ImageView) this.l.findViewById(R.id.service_area_navi_icon_catering_more);
            this.m[2] = (ImageView) this.l.findViewById(R.id.service_area_navi_icon_toilet_more);
            this.m[3] = (ImageView) this.l.findViewById(R.id.service_area_navi_icon_repair_more);
            this.m[4] = (ImageView) this.l.findViewById(R.id.service_area_navi_icon_shopping_more);
            this.m[5] = (ImageView) this.l.findViewById(R.id.service_area_navi_icon_hotel_more);
            this.p = (TextView) this.aE.findViewById(R.id.service_name_more);
            this.r = (TextView) this.aE.findViewById(R.id.service_distance);
            this.s = ib.b(this.aW).getDrawable(R.drawable.autonavi_corner_blue);
            this.t = ib.b(this.aW).getDrawable(R.drawable.autonavi_corner_small_blue);
            this.u = ib.b(this.aW).getDrawable(R.drawable.autonavi_corner);
            this.v = ib.b(this.aW).getDrawable(R.drawable.autonavi_corner_small);
            this.w = ib.b(this.aW).getDrawable(R.drawable.autonavi_corner_light);
            this.x = ib.b(this.aW).getDrawable(R.drawable.autonavi_corner_small_light);
            this.y = ib.b(this.aW).getDrawable(R.drawable.navi_icon_rest);
            this.z = ib.b(this.aW).getDrawable(R.drawable.ic_navi_service_fee);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "findView()");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        Rect rect;
        RouteOverlayOptions routeOverlayOptions = this.be.getRouteOverlayOptions();
        if (routeOverlayOptions != null && routeOverlayOptions.getRect() != null && this.ba.getMapShowMode() == 2) {
            rect = routeOverlayOptions.getRect();
        } else if (this.bh) {
            rect = new Rect(f2588a + hx.a(this.aW, 68), hx.a(this.aW, 58), hx.a(this.aW, 40), hx.a(this.aW, 65));
        } else {
            rect = new Rect(hx.a(this.aW, 65), c + hx.a(this.aW, 68) + (this.bm ? f : 0), hx.a(this.aW, 65), hx.a(this.aW, 120));
        }
        this.ba.setMapViewPadding(rect, this.aT, this.aS);
    }

    private void N() {
        this.bC.removeCallbacksAndMessages(null);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 2);
        bundle.putInt("route_id", this.B);
        Activity activity = this.aY;
        if (activity instanceof AmapRouteActivity) {
            ((AmapRouteActivity) activity).closeScr(bundle);
        }
    }

    private void O() {
        try {
            if (this.bh) {
                this.bp.setHeight(this.aR - hx.a(this.aW, 22));
                this.bp.setWidth((this.aQ - f2588a) - hx.a(this.aW, 5));
                this.bp.showAtLocation(this.aZ, 80, f2588a + hx.a(this.aW, 5), 0);
            } else {
                this.bp.setHeight((this.aR - c) - hx.a(this.aW, 50));
                this.bp.setWidth(this.aQ);
                this.bp.showAtLocation(this.aZ, 80, 0, 0);
            }
            final WindowManager.LayoutParams attributes = this.aY.getWindow().getAttributes();
            attributes.alpha = 0.7f;
            this.aY.getWindow().setAttributes(attributes);
            this.bp.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.amap.api.col.3nsl.ev.3
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    try {
                        ev.this.bC.sendEmptyMessage(2);
                        attributes.alpha = 1.0f;
                        ev.this.aY.getWindow().setAttributes(attributes);
                        ev.this.P();
                        int a2 = id.a(ev.this.aY.getApplicationContext());
                        if (a2 == ev.this.bf) {
                            return;
                        }
                        gn.a("composite", "strategy:".concat(String.valueOf(a2)));
                        ev.this.bf = a2;
                        ev.this.i(a2);
                        INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
                        if (callback != null) {
                            callback.onStrategyChanged(a2);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            this.by = true;
            this.bC.sendEmptyMessage(1);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        h(AmapRouteActivity.isMuteMode ? 3 : ga.a(this.aW, "SCALE_BROADCAST_CHANGE", 2));
        NavigationStatusBarView navigationStatusBarView = this.aH;
        if (navigationStatusBarView == null || navigationStatusBarView.getVolumeView() == null) {
            return;
        }
        this.aH.getVolumeView().updateMuteMode();
    }

    private void Q() {
        this.ar.setVisibility(8);
        this.aq.setVisibility(0);
        this.aq.startAnimation(this.bI);
        this.ap.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        this.ar.setVisibility(this.ba.getMapShowMode() != 3 ? 8 : 0);
        this.aq.setVisibility(8);
        this.ap.setVisibility(8);
    }

    private void S() {
        if (System.currentTimeMillis() - this.bg > 6000) {
            i(this.bf);
        } else {
            gb.a(this.aY, "当前为最优路线");
        }
    }

    private void T() {
        a(!this.bb.isTrafficEnabled());
    }

    private void U() {
        if ((this.bs && !this.be.isLayoutVisible()) || TextUtils.isEmpty(this.ac.getText().toString()) || "无名道路".equals(this.ac.getText().toString()) || this.A != 1 || this.bk || this.ba.getMapShowMode() == 3) {
            this.ac.setVisibility(8);
        } else {
            this.ac.setVisibility(0);
        }
    }

    private void V() {
        int i = 8;
        this.M.setVisibility(8);
        this.N.setVisibility(0);
        this.O.setVisibility(0);
        this.ai.setText(this.A == 2 ? "暂停" : "设置");
        this.J.setVisibility((this.ba.getMapShowMode() == 3 && this.A == 1) ? 0 : 8);
        AbstractNaviView abstractNaviView = this.ba;
        if (abstractNaviView.getMapShowMode() != 3 && this.A == 1) {
            i = 0;
        }
        abstractNaviView.setSpeedViewVisibility(i);
        this.aF.updateEmulatorInfo(this.bn);
        this.aF.updateLandContinueLayout(this.ba.getMapShowMode() != 3, this.A);
        this.aF.setGPSViewVisible(2 != this.A);
        this.aG.setGPSViewVisible(2 != this.A);
        U();
        G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        this.aF.expandNaviInfo(!this.bm);
        this.aG.expandNaviInfo(!this.bm);
        if (this.bs) {
            this.bh = this.ba.isOrientationLandscape();
        }
        if (this.bm) {
            this.ax.setVisibility(8);
            if (this.bh) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.aF.getLayoutParams();
                layoutParams.width = this.aQ / 2;
                layoutParams.height = b;
                this.aF.setVisibility(0);
                this.aF.setLayoutParams(layoutParams);
                this.aG.setVisibility(8);
                if (this.aR > this.aQ) {
                    gn.a("layoutErr", "onCrossOrOrientationChange err");
                }
            } else {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.aG.getLayoutParams();
                layoutParams2.height = d;
                this.aG.setVisibility(0);
                this.aG.setLayoutParams(layoutParams2);
                this.aF.setVisibility(8);
            }
        } else {
            this.ax.setVisibility(0);
            if (this.bh) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.aF.getLayoutParams();
                layoutParams3.height = -1;
                layoutParams3.width = f2588a;
                this.aF.setLayoutParams(layoutParams3);
                this.aF.setVisibility(0);
                this.aG.setVisibility(8);
            } else {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.aG.getLayoutParams();
                layoutParams4.height = c;
                this.aG.setVisibility(0);
                this.aG.setLayoutParams(layoutParams4);
                this.aF.setVisibility(8);
            }
        }
        if (this.bs) {
            an();
            ao();
        }
        X();
        I();
        G();
        H();
        aa();
        ab();
        aj();
        ak();
        Y();
        this.ba.layoutSpeed(this.bm, this.bh, this.aQ, this.aR);
        this.aZ.requestLayout();
    }

    private void X() {
        if (this.bs && this.be.getMapCenter_X() > 0.0d) {
            this.aU = this.be.getMapCenter_X();
        } else if (!this.bh) {
            this.aU = 0.5d;
        } else if (this.bm) {
            this.aU = 0.75d;
        } else {
            this.aU = 0.65d;
        }
        if (this.bs && this.be.getMapCenter_Y() > 0.0d) {
            this.aV = this.be.getMapCenter_Y();
        } else if (this.ba.getNaviMode() == 0) {
            this.aV = 0.75d;
        } else if (!this.bm || this.bh) {
            this.aV = 0.5d;
        } else {
            this.aV = 0.7d;
        }
        this.ba.setCustomizedLockCenter(this.aU, this.aV);
    }

    private void Y() {
        int a2;
        int a3;
        int width;
        int a4;
        if (this.bs && !this.be.isLayoutVisible()) {
            a2 = hx.a(this.aW, 12);
            a3 = hx.a(this.aW, 5);
        } else if (this.bm) {
            if (this.bh) {
                a2 = hx.a(this.aW, 12);
                width = this.aQ / 2;
                a4 = hx.a(this.aW, 12);
                a3 = width + a4;
            } else {
                a2 = hx.a(this.aW, 10);
                a3 = hx.a(this.aW, 5);
            }
        } else if (this.bh) {
            if (this.bi == 0) {
                a2 = hx.a(this.aW, 72);
                width = f2588a;
                a4 = hx.a(this.aW, 12);
            } else {
                a2 = hx.a(this.aW, 72);
                width = f2588a + this.az.getWidth();
                a4 = hx.a(this.aW, 12);
            }
            a3 = width + a4;
        } else if (this.bi == 0) {
            a2 = hx.a(this.aW, 80);
            a3 = hx.a(this.aW, 5);
        } else {
            a2 = hx.a(this.aW, 80);
            a3 = hx.a(this.aW, 5) + this.az.getWidth();
        }
        this.bb.getUiSettings().setLogoBottomMargin(a2);
        this.bb.getUiSettings().setLogoLeftMargin(a3);
    }

    private void Z() {
        if (this.bh) {
            if (this.az.getWidth() != 0 && f2588a != 0) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = hx.a(this.aW, 20) + f2588a + (this.az.getWidth() * 2);
                layoutParams.bottomMargin = hx.a(this.aW, 2);
                layoutParams.rightMargin = hx.a(this.aW, 10) + this.az.getWidth();
                layoutParams.height = this.az.getHeight();
                layoutParams.addRule(2, R.id.iv);
                this.aA.setLayoutParams(layoutParams);
            }
        } else if (this.az.getWidth() != 0 && this.Q.getHeight() != 0) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = hx.a(this.aW, 10) + this.az.getWidth();
            layoutParams2.rightMargin = hx.a(this.aW, 10) + this.az.getWidth();
            layoutParams2.bottomMargin = hx.a(this.aW, 5) + this.Q.getHeight();
            layoutParams2.height = this.az.getHeight();
            layoutParams2.addRule(14);
            layoutParams2.addRule(2, R.id.iv);
            this.aA.setLayoutParams(layoutParams2);
        }
        aa();
        ab();
        ac();
        U();
    }

    private void aa() {
        if (this.bk) {
            this.aA.setVisibility(!this.bm ? 0 : 8);
        }
    }

    private void ab() {
        if (this.aC.getChildCount() > 0) {
            this.aC.setVisibility((this.bh || this.bm) ? 8 : 0);
        }
    }

    private void ac() {
        if (this.aB.getChildCount() > 0) {
            this.aB.setVisibility(!this.bh ? 0 : 8);
        }
    }

    private void ad() {
        AMapNaviViewListener aMapNaviViewListener;
        try {
            if (this.ba.getMapShowMode() == 2) {
                this.ba.updateMapShowMode(1);
            } else {
                this.ba.updateMapShowMode(2);
            }
            if (!this.bs || (aMapNaviViewListener = this.br) == null) {
                return;
            }
            aMapNaviViewListener.onScanViewButtonClick();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae() {
        this.bC.removeMessages(3);
        this.T.setVisibility(8);
        this.T.startAnimation(this.bG);
        if (this.bh) {
            return;
        }
        this.Q.setVisibility(0);
        this.Q.startAnimation(this.bH);
    }

    private void af() {
        if (this.bs) {
            this.Q.setVisibility(8);
            this.R.setVisibility(8);
            this.S.setVisibility(8);
        }
        this.Q.setVisibility(8);
        this.Q.startAnimation(this.bF);
        this.T.setVisibility(0);
        this.T.startAnimation(this.bE);
        this.bC.sendEmptyMessageDelayed(3, 10000L);
    }

    private void ag() {
        int i = this.bn;
        if (i == 1) {
            this.bc.setEmulatorNaviSpeed(80);
            this.bn = 2;
            this.V.setText("中速");
        } else if (i == 2) {
            this.bc.setEmulatorNaviSpeed(120);
            this.bn = 3;
            this.V.setText("高速");
        } else if (i == 3) {
            this.bc.setEmulatorNaviSpeed(40);
            this.bn = 1;
            this.V.setText("低速");
        }
        this.aF.updateEmulatorInfo(this.bn);
    }

    private void ah() {
        AMapNaviViewListener aMapNaviViewListener;
        if (this.A != 2) {
            if (!this.bs) {
                O();
            }
            if (!this.bs || (aMapNaviViewListener = this.br) == null) {
                return;
            }
            aMapNaviViewListener.onNaviSetting();
            return;
        }
        if (this.bl) {
            this.ai.setText("开始");
            this.aj.setText("开始");
            this.bc.pauseNavi();
            this.bl = false;
            return;
        }
        this.aj.setText("暂停");
        this.ai.setText("暂停");
        this.bc.resumeNavi();
        this.bl = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ai() {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.F.getLayoutParams();
        if (!this.bm || this.bh) {
            i = 0;
        } else {
            Rect eyrieCrossVertical = this.be.getEyrieCrossVertical();
            i = eyrieCrossVertical != null ? eyrieCrossVertical.bottom : ((int) (this.aR * 0.4d)) - hx.a(this.aW, 1);
        }
        if (this.bz) {
            marginLayoutParams.topMargin = hx.a(this.aW, this.bA + 6) + i;
        } else {
            marginLayoutParams.topMargin = hx.a(this.aW, 6) + i;
        }
        marginLayoutParams.leftMargin = hx.a(this.aW, 18);
        this.F.setLayoutParams(marginLayoutParams);
    }

    private void aj() {
        if (this.ba.getMapShowMode() == 3 || this.bm || this.ba.isArrivedEnd() || this.bj == null) {
            this.F.setVisibility(8);
        } else {
            this.F.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ak() {
        OverviewButtonView overviewButtonView;
        if (this.W != null) {
            AbstractNaviView abstractNaviView = this.ba;
            if ((abstractNaviView instanceof he) && ((he) abstractNaviView).f()) {
                this.W.setVisibility(8);
                if (!this.bs || (overviewButtonView = this.bt) == null) {
                    return;
                }
                overviewButtonView.setVisibility(8);
                return;
            }
            if (!this.bs) {
                this.W.setVisibility(this.ba.getMapShowMode() != 3 ? 0 : 8);
                return;
            }
            NightModeImageView nightModeImageView = this.W;
            if (this.be.isLayoutVisible() && this.be.isRouteListButtonShow() && this.ba.getMapShowMode() != 3) {
                r2 = 0;
            }
            nightModeImageView.setVisibility(r2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void al() {
        DirectionView directionView;
        if (this.bs && (directionView = this.aN) != null) {
            directionView.setVisibility((!this.be.isCompassEnabled() || this.bm) ? 8 : 0);
        }
    }

    private void am() {
        NightModeImageView nightModeImageView;
        if (this.bs && (nightModeImageView = this.X) != null) {
            nightModeImageView.setVisibility((this.be.isTrafficLayerEnabled() && this.ba.getMapShowMode() == 3 && this.be.isLayoutVisible()) ? 0 : 8);
        }
    }

    private void an() {
        boolean isOrientationLandscape = this.ba.isOrientationLandscape();
        int i = 8;
        this.aF.setVisibility((this.be.isLayoutVisible() && isOrientationLandscape) ? 0 : 8);
        NaviInfoLayout_P naviInfoLayout_P = this.aG;
        if (this.be.isLayoutVisible() && !isOrientationLandscape) {
            i = 0;
        }
        naviInfoLayout_P.setVisibility(i);
    }

    private void ao() {
        FrameLayout frameLayout;
        if (this.bs && (frameLayout = this.ax) != null) {
            frameLayout.setVisibility((!this.be.isLayoutVisible() || this.bm) ? 8 : 0);
        }
    }

    private void ap() {
        if (this.bs) {
            AMapNaviCoreManager.setOpenNextRoadInfo(this.be.isSecondActionVisible());
            NaviInfoLayout_P naviInfoLayout_P = this.aG;
            if (naviInfoLayout_P != null) {
                naviInfoLayout_P.setSecondActionVisible(this.be.isSecondActionVisible());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void aq() {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ev.aq():void");
    }

    public static /* synthetic */ boolean c(ev evVar) {
        evVar.by = false;
        return false;
    }

    public final boolean A() {
        return this.ba.getMapShowMode() == 2;
    }

    public final boolean B() {
        return this.bs;
    }

    @Override // com.amap.api.navi.MyNaviViewListener
    public final void onCameraChange(CameraPosition cameraPosition) {
        float f2 = cameraPosition.zoom;
        if (f2 == 20.0f) {
            this.aJ.setEnabled(false);
        } else if (f2 == 3.0f) {
            this.aI.setEnabled(false);
        } else {
            this.aJ.setEnabled(true);
            this.aI.setEnabled(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AMapNaviViewListener aMapNaviViewListener;
        try {
            int id = view.getId();
            if (2147479604 == id) {
                if (this.ba.isArrivedEnd()) {
                    gb.a(this.aW, "已到达目的地");
                    return;
                } else {
                    this.bc.switchParallelRoad(1);
                    return;
                }
            }
            if (2147479603 == id) {
                if (this.ba.isArrivedEnd()) {
                    gb.a(this.aW, "已到达目的地");
                    return;
                } else {
                    this.bc.switchParallelRoad(2);
                    return;
                }
            }
            if (2147479564 != id && 2147479724 != id) {
                if (2147479566 != id && 2147479600 != id && 2147479570 != id) {
                    if (2147479554 != id && 2147479599 != id && 2147479567 != id) {
                        if (2147479686 == id) {
                            S();
                            return;
                        }
                        if (2147479569 != id && 2147479723 != id) {
                            if (2147479885 == id) {
                                N();
                                if (!this.bs || (aMapNaviViewListener = this.br) == null) {
                                    return;
                                }
                                aMapNaviViewListener.onNaviCancel();
                                return;
                            }
                            if (2147479887 == id) {
                                ae();
                                return;
                            }
                            if (2147479688 == id) {
                                this.ba.zoomOut();
                                return;
                            }
                            if (2147479687 == id) {
                                this.ba.zoomIn();
                                return;
                            }
                            if (2147479689 == id) {
                                ad();
                                return;
                            }
                            if (2147479591 == id) {
                                T();
                                return;
                            }
                            if (2147479680 == id) {
                                Q();
                                return;
                            } else {
                                if (2147479675 == id || 2147479677 == id || 2147479679 == id) {
                                    g(id);
                                    return;
                                }
                                return;
                            }
                        }
                        ag();
                        return;
                    }
                    if (this.bs) {
                        AMapNaviViewListener aMapNaviViewListener2 = this.br;
                        if (aMapNaviViewListener2 != null ? aMapNaviViewListener2.onNaviBackClick() : false) {
                            return;
                        }
                        af();
                        return;
                    }
                    if (this.A != 2 && AmapNaviPage.getInstance().showExitNaviDialog()) {
                        if (this.T.getVisibility() == 0) {
                            ae();
                            return;
                        } else {
                            af();
                            return;
                        }
                    }
                    N();
                    return;
                }
                ah();
                return;
            }
            this.ba.updateMapShowMode(1);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "onClick(View v)");
        }
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final void onLockMap(boolean z) {
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.W != view) {
            return false;
        }
        hx.c = true;
        return true;
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final void onMapTypeChanged(int i) {
        boolean z = i == 6;
        NavigationStatusBarView navigationStatusBarView = this.aH;
        if (navigationStatusBarView != null) {
            navigationStatusBarView.processNightMode(z);
        }
        NightModeImageView nightModeImageView = this.X;
        if (nightModeImageView != null) {
            nightModeImageView.processNightMode(z);
        }
        NightModeImageView nightModeImageView2 = this.ar;
        if (nightModeImageView2 != null) {
            nightModeImageView2.processNightMode(z);
        }
        NightModeTextView nightModeTextView = this.ag;
        if (nightModeTextView != null) {
            nightModeTextView.processNightMode(z);
        }
        NightModeTextView nightModeTextView2 = this.af;
        if (nightModeTextView2 != null) {
            nightModeTextView2.processNightMode(z);
        }
        NightModeTextView nightModeTextView3 = this.aa;
        if (nightModeTextView3 != null) {
            nightModeTextView3.processNightMode(z);
        }
        NightModeTextView nightModeTextView4 = this.ae;
        if (nightModeTextView4 != null) {
            nightModeTextView4.processNightMode(z);
        }
        NightModeImageView nightModeImageView3 = this.an;
        if (nightModeImageView3 != null) {
            nightModeImageView3.processNightMode(z);
        }
        NightModeTextView nightModeTextView5 = this.ab;
        if (nightModeTextView5 != null) {
            nightModeTextView5.processNightMode(z);
        }
        NightModeTextView nightModeTextView6 = this.ah;
        if (nightModeTextView6 != null) {
            nightModeTextView6.processNightMode(z);
        }
        NightModeTextView nightModeTextView7 = this.ai;
        if (nightModeTextView7 != null) {
            nightModeTextView7.processNightMode(z);
        }
        NightModeTextView nightModeTextView8 = this.aj;
        if (nightModeTextView8 != null) {
            nightModeTextView8.processNightMode(z);
        }
        NightModeTextView nightModeTextView9 = this.ak;
        if (nightModeTextView9 != null) {
            nightModeTextView9.processNightMode(z);
        }
        NightModeTextView nightModeTextView10 = this.al;
        if (nightModeTextView10 != null) {
            nightModeTextView10.processNightMode(z);
        }
        NightModeTextView nightModeTextView11 = this.am;
        if (nightModeTextView11 != null) {
            nightModeTextView11.processNightMode(z);
        }
        NightModeTextView nightModeTextView12 = this.ac;
        if (nightModeTextView12 != null) {
            nightModeTextView12.processNightMode(z);
            this.ac.setPadding(hx.a(this.aW, 15), this.ac.getPaddingTop(), hx.a(this.aW, 15), this.ac.getPaddingBottom());
        }
        gh ghVar = this.bp;
        if (ghVar != null) {
            ghVar.processNightMode(z);
        }
        NightModeImageView nightModeImageView4 = this.aJ;
        if (nightModeImageView4 != null) {
            nightModeImageView4.processNightMode(z);
        }
        NightModeImageView nightModeImageView5 = this.aI;
        if (nightModeImageView5 != null) {
            nightModeImageView5.processNightMode(z);
        }
        NightModeImageView nightModeImageView6 = this.J;
        if (nightModeImageView6 != null) {
            nightModeImageView6.processNightMode(z);
        }
        NightModeImageView nightModeImageView7 = this.W;
        if (nightModeImageView7 != null) {
            nightModeImageView7.processNightMode(z);
        }
        NightModeLinearLayout nightModeLinearLayout = this.ao;
        if (nightModeLinearLayout != null) {
            nightModeLinearLayout.processNightMode(z);
        }
        NightModeLinearLayout nightModeLinearLayout2 = this.Q;
        if (nightModeLinearLayout2 != null) {
            nightModeLinearLayout2.processNightMode(z);
        }
        NightModeLinearLayout nightModeLinearLayout3 = this.R;
        if (nightModeLinearLayout3 != null) {
            nightModeLinearLayout3.processNightMode(z);
        }
        NightModeImageView nightModeImageView8 = this.ay;
        if (nightModeImageView8 != null) {
            nightModeImageView8.processNightMode(z);
        }
        NightModeImageView nightModeImageView9 = this.az;
        if (nightModeImageView9 != null) {
            nightModeImageView9.processNightMode(z);
        }
        NightModeTextView nightModeTextView13 = this.H;
        if (nightModeTextView13 != null) {
            nightModeTextView13.processNightMode(z);
        }
        NightModeLinearLayout nightModeLinearLayout4 = this.aq;
        if (nightModeLinearLayout4 != null) {
            nightModeLinearLayout4.processNightMode(z);
        }
        NightModeImageView nightModeImageView10 = this.at;
        if (nightModeImageView10 != null) {
            nightModeImageView10.processNightMode(z);
        }
        NightModeImageView nightModeImageView11 = this.au;
        if (nightModeImageView11 != null) {
            nightModeImageView11.processNightMode(z);
        }
        NightModeImageView nightModeImageView12 = this.as;
        if (nightModeImageView12 != null) {
            nightModeImageView12.processNightMode(z);
        }
        NightModeView nightModeView = this.av;
        if (nightModeView != null) {
            nightModeView.processNightMode(z);
        }
        NightModeView nightModeView2 = this.aw;
        if (nightModeView2 != null) {
            nightModeView2.processNightMode(z);
        }
        INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
        if (callback != null) {
            callback.onMapTypeChanged(i);
        }
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final boolean onNaviBackClick() {
        return false;
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final void onNaviCancel() {
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final void onNaviMapMode(int i) {
        X();
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final void onNaviSetting() {
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final void onNaviTurnClick() {
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final void onNaviViewLoaded() {
        if (!this.bs) {
            hx.b(this.aY);
        }
        this.aS = this.ba.getHeight();
        this.aT = this.ba.getWidth();
        e = this.aG.getWidth();
        boolean isOrientationLandscape = this.ba.isOrientationLandscape();
        this.bh = isOrientationLandscape;
        gh ghVar = this.bp;
        if (ghVar != null) {
            ghVar.a(isOrientationLandscape);
        }
        J();
        M();
        this.ba.layoutIntersectionView(this.bh, this.aQ, this.aR);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0065 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:2:0x0000, B:5:0x000a, B:8:0x0015, B:10:0x0020, B:14:0x002f, B:16:0x0036, B:19:0x003d, B:21:0x0044, B:24:0x004b, B:26:0x0052, B:30:0x005e, B:32:0x0065, B:35:0x006c, B:37:0x006f, B:40:0x0076, B:43:0x0080, B:46:0x0088, B:48:0x008d, B:49:0x0090, B:52:0x00a7, B:54:0x00ac, B:55:0x00b0, B:57:0x00b4, B:59:0x00b8, B:62:0x00c2, B:65:0x00c9), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:2:0x0000, B:5:0x000a, B:8:0x0015, B:10:0x0020, B:14:0x002f, B:16:0x0036, B:19:0x003d, B:21:0x0044, B:24:0x004b, B:26:0x0052, B:30:0x005e, B:32:0x0065, B:35:0x006c, B:37:0x006f, B:40:0x0076, B:43:0x0080, B:46:0x0088, B:48:0x008d, B:49:0x0090, B:52:0x00a7, B:54:0x00ac, B:55:0x00b0, B:57:0x00b4, B:59:0x00b8, B:62:0x00c2, B:65:0x00c9), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ac A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:2:0x0000, B:5:0x000a, B:8:0x0015, B:10:0x0020, B:14:0x002f, B:16:0x0036, B:19:0x003d, B:21:0x0044, B:24:0x004b, B:26:0x0052, B:30:0x005e, B:32:0x0065, B:35:0x006c, B:37:0x006f, B:40:0x0076, B:43:0x0080, B:46:0x0088, B:48:0x008d, B:49:0x0090, B:52:0x00a7, B:54:0x00ac, B:55:0x00b0, B:57:0x00b4, B:59:0x00b8, B:62:0x00c2, B:65:0x00c9), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:2:0x0000, B:5:0x000a, B:8:0x0015, B:10:0x0020, B:14:0x002f, B:16:0x0036, B:19:0x003d, B:21:0x0044, B:24:0x004b, B:26:0x0052, B:30:0x005e, B:32:0x0065, B:35:0x006c, B:37:0x006f, B:40:0x0076, B:43:0x0080, B:46:0x0088, B:48:0x008d, B:49:0x0090, B:52:0x00a7, B:54:0x00ac, B:55:0x00b0, B:57:0x00b4, B:59:0x00b8, B:62:0x00c2, B:65:0x00c9), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {all -> 0x002b, blocks: (B:2:0x0000, B:5:0x000a, B:8:0x0015, B:10:0x0020, B:14:0x002f, B:16:0x0036, B:19:0x003d, B:21:0x0044, B:24:0x004b, B:26:0x0052, B:30:0x005e, B:32:0x0065, B:35:0x006c, B:37:0x006f, B:40:0x0076, B:43:0x0080, B:46:0x0088, B:48:0x008d, B:49:0x0090, B:52:0x00a7, B:54:0x00ac, B:55:0x00b0, B:57:0x00b4, B:59:0x00b8, B:62:0x00c2, B:65:0x00c9), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0075  */
    @Override // com.amap.api.navi.AMapNaviViewListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNaviViewShowMode(int r8) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ev.onNaviViewShowMode(int):void");
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final void onNextRoadClick() {
    }

    @Override // com.amap.api.navi.AMapNaviViewListener
    public final void onScanViewButtonClick() {
    }

    @Override // com.amap.api.navi.view.statusbar.TimeChangeBroadcastReceiver.OnTimeChangeCallBack
    public final void onUpdate() {
        b(this.C);
    }

    @Override // com.amap.api.navi.view.AbstractNaviView.OnViewChangeListener
    public final void showOrHideCrossImage(final boolean z) {
        this.aY.runOnUiThread(new Runnable() { // from class: com.amap.api.col.3nsl.ev.4
            @Override // java.lang.Runnable
            public final void run() {
                ev.this.bm = z;
                ev.this.W();
                ev.this.al();
                NaviInfoLayout_L naviInfoLayout_L = ev.this.aF;
                ev evVar = ev.this;
                boolean z2 = false;
                naviInfoLayout_L.setGPSViewVisible((2 == evVar.A || evVar.bm) ? false : true);
                NaviInfoLayout_P naviInfoLayout_P = ev.this.aG;
                ev evVar2 = ev.this;
                if (2 != evVar2.A && !evVar2.bm) {
                    z2 = true;
                }
                naviInfoLayout_P.setGPSViewVisible(z2);
                if (ev.this.bm) {
                    ev.this.a((AMapServiceAreaInfo[]) null);
                }
                ev.this.M();
            }
        });
    }

    @Override // com.amap.api.navi.view.AbstractNaviView.OnViewChangeListener
    public final void speedViewShowOrHideIntervalSegment(boolean z, float f2) {
        if (this.bz != z) {
            this.bz = z;
            this.bA = (int) f2;
            if (this.F.isShown()) {
                this.aY.runOnUiThread(new Runnable() { // from class: com.amap.api.col.3nsl.ev.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        ev.this.ai();
                    }
                });
            }
        }
    }

    public final boolean t() {
        return this.be.isAutoChangeZoom();
    }

    public final AMap u() {
        return this.bb;
    }

    public final void v() {
        this.ba.updateMapShowMode(2);
    }

    public final void w() {
        this.ba.updateMapShowMode(1);
    }

    public final boolean x() {
        return this.bm;
    }

    public final void y() {
        this.ba.zoomIn();
    }

    public final void z() {
        this.ba.zoomOut();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(boolean z) {
        this.be.setAutoChangeZoom(z);
        this.ba.updateAutoChangeZoom();
    }

    public final void c() {
        try {
            boolean isOrientationLandscape = this.ba.isOrientationLandscape();
            this.bh = isOrientationLandscape;
            this.ba.setIsLandscapeScreen(isOrientationLandscape);
            gh ghVar = this.bp;
            if (ghVar != null) {
                ghVar.a(this.bh);
            }
            J();
            M();
            if (this.bh) {
                a((AMapServiceAreaInfo[]) null);
            }
            if (!this.bh || this.aR <= this.aQ) {
                return;
            }
            gn.a("layoutErr", "onConfigurationChanged err");
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "onConfigurationChanged(Configuration newConfig)");
        }
    }

    public final void d() {
        try {
            this.ba.onResume();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "onResume()");
        }
    }

    public final void e() {
        try {
            this.ba.onPause();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "onPause()");
        }
    }

    public final void g() {
        if (this.bs) {
            hx.b(this.aY);
        }
    }

    public final void h() {
        if (this.bs) {
            hx.b(this.aY);
        }
    }

    public final void i() {
        N();
    }

    public final boolean j() {
        return this.bb.isTrafficEnabled();
    }

    public final void k() {
        this.M.setVisibility(8);
        this.X.setVisibility(8);
        this.ar.setVisibility(8);
        this.ac.setVisibility(8);
        this.N.setVisibility(8);
        this.O.setVisibility(8);
        this.ba.onArrivedEnd();
        aj();
    }

    public final boolean l() {
        return this.bh;
    }

    public final void m() {
        try {
            if (this.aS == this.ba.getHeight() && this.aT == this.ba.getWidth()) {
                return;
            }
            this.aS = this.ba.getHeight();
            this.aT = this.ba.getWidth();
            F();
            X();
            M();
            if (this.bs) {
                this.ba.layoutIntersectionView(this.bh, this.aT, this.aS);
                return;
            }
            this.bh = this.ba.isOrientationLandscape();
            J();
            this.ba.layoutIntersectionView(this.bh, this.aQ, this.aR);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "onLayout(boolean changed, int left, int top, int right, int bottom)");
        }
    }

    public final void n() {
        NightModeTextView nightModeTextView = this.af;
        if (nightModeTextView != null && nightModeTextView.isShown()) {
            this.af.performClick();
        }
        NightModeTextView nightModeTextView2 = this.ah;
        if (nightModeTextView2 != null && nightModeTextView2.isShown()) {
            this.ah.performClick();
        }
        NightModeTextView nightModeTextView3 = this.ak;
        if (nightModeTextView3 != null && nightModeTextView3.isShown()) {
            this.ak.performClick();
        }
        gd gdVar = this.bo;
        if (gdVar != null && gdVar.isShowing()) {
            this.bo.dismiss();
        }
        gi giVar = this.bq;
        if (giVar == null || !giVar.isShowing()) {
            return;
        }
        this.bq.dismiss();
    }

    public final double o() {
        return this.aU;
    }

    public final double p() {
        return this.aV;
    }

    public final int q() {
        return this.ba.getLockZoom();
    }

    public final int r() {
        return this.ba.getLockTilt();
    }

    public final int s() {
        return this.ba.getNaviMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(int i) {
        try {
            if (this.ba.isArrivedEnd()) {
                gb.a(this.aW, "已到达目的地");
                return;
            }
            gn.a("composite", "action:recalculate");
            if (gr.a(this.aY.getApplicationContext()).c() == 0) {
                hx.a(this.aY);
            }
            this.bc.reCalculateRoute(i);
            this.bg = System.currentTimeMillis();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void g(int i) {
        R();
        int i2 = 2147479675 == i ? 3 : 2147479677 == i ? 1 : 2;
        gh ghVar = this.bp;
        if (ghVar != null) {
            ghVar.a(i2);
        }
        h(i2);
        NavigationStatusBarView navigationStatusBarView = this.aH;
        if (navigationStatusBarView != null && navigationStatusBarView.getVolumeView() != null) {
            this.aH.getVolumeView().updateMuteMode();
        }
        gn.a("composite", "broadcast:".concat(String.valueOf(i2)));
    }

    private void h(int i) {
        this.as.setSelected(i == 3);
        this.au.setSelected(i == 2);
        this.at.setSelected(i == 1);
        if (i == 3) {
            this.ar.setDayNightModeImageResource(R.drawable.btn_broadcast_silence_selected, R.drawable.btn_broadcast_silence_selected);
        } else if (i == 2) {
            this.ar.setDayNightModeImageResource(R.drawable.btn_broadcast_detail_day, R.drawable.btn_broadcast_detail_night);
        } else if (i == 1) {
            this.ar.setDayNightModeImageResource(R.drawable.btn_broadcast_concise_day, R.drawable.btn_broadcast_concise_night);
        }
    }

    public final void b() {
        if (this.bs) {
            return;
        }
        this.ba.updateMapShowMode(1);
    }

    public final void f() {
        try {
            if (!this.bs) {
                hx.b(this.aY);
            }
            TimeChangeBroadcastReceiver timeChangeBroadcastReceiver = this.bD;
            if (timeChangeBroadcastReceiver != null) {
                timeChangeBroadcastReceiver.removeOnTimeChangeCallBack(this.aW, this);
            }
            if (this.bk) {
                this.aA.removeAllViews();
            }
            gd gdVar = this.bo;
            if (gdVar != null) {
                gdVar.a();
                this.bo = null;
            }
            gi giVar = this.bq;
            if (giVar != null) {
                giVar.dismiss();
                this.bq = null;
            }
            eu euVar = this.bd;
            if (euVar != null) {
                euVar.a();
            }
            NavigationStatusBarView navigationStatusBarView = this.aH;
            if (navigationStatusBarView != null) {
                navigationStatusBarView.onDestroy();
            }
            ViewGroup viewGroup = this.aZ;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            Map<AMapNaviMarkerOptions, Marker> map = this.bB;
            if (map != null) {
                Iterator<AMapNaviMarkerOptions> it = map.keySet().iterator();
                while (it.hasNext()) {
                    c(it.next());
                }
                this.bB.clear();
            }
            if (!this.bs && this.bc.getIsUseInnerVoice()) {
                this.bc.stopSpeak();
            }
            try {
                INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
                if (callback != null) {
                    callback.onStopSpeaking();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.ba.onDestroy();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "onDestroy()");
        }
    }

    public final void d(int i) {
        this.ba.setLockZoom(i);
    }

    public final void e(int i) {
        this.ba.setLockTilt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(View view, int i, int i2) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return i2 >= i4 && i2 <= view.getMeasuredHeight() + i4 && i >= i3 && i <= view.getMeasuredWidth() + i3;
    }

    public final void a(AMapNaviViewOptions aMapNaviViewOptions) {
        this.be = aMapNaviViewOptions;
        this.bs = true;
    }

    public final void d(boolean z) {
        this.ba.setShowDriveCongestion(z);
    }

    public final void e(boolean z) {
        this.ba.setShowTrafficLightView(z);
    }

    public final AMapNaviViewOptions a() {
        return this.be;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MapStyle mapStyle) {
        this.be.setMapStyle(mapStyle, null);
        this.ba.updateDayNightMode();
    }

    public final void a(int i) {
        if (this.bs) {
            this.ba.setNaviMode(i);
        } else if (i == 1) {
            this.ba.setNaviMode(1);
        } else if (i == 2) {
            this.ba.setNaviMode(0);
        }
        M();
    }

    public final void b(int i) {
        try {
            this.A = i;
            this.ba.onNaviStart();
            if (!this.bs) {
                this.ba.updateMapShowMode(1);
            }
            V();
            aq();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void c(NaviInfo naviInfo) {
        int pathRetainDistance;
        int routeRemainLightCount;
        int i;
        try {
            AMapNaviToViaInfo b2 = b(naviInfo);
            if (AMapNavi.getInstance(this.aW).getNaviSetting().getEtaShowMode() == 1 && b2 != null) {
                i = b2.getTime();
                pathRetainDistance = b2.getDistance();
                routeRemainLightCount = b2.getTrafficlightNum();
            } else {
                int pathRetainTime = naviInfo.getPathRetainTime();
                pathRetainDistance = naviInfo.getPathRetainDistance();
                routeRemainLightCount = naviInfo.getRouteRemainLightCount();
                i = pathRetainTime;
            }
            String b3 = hx.b(i);
            int length = b3.length() + String.valueOf(pathRetainDistance).length();
            int i2 = length >= 15 ? 4 : length > 13 ? 2 : 0;
            if (this.aa != null) {
                this.aa.setText(hx.a(pathRetainDistance, 23 - i2, 15 - i2));
            }
            if (this.ab != null) {
                this.ab.setText(hx.a(b3, 23 - i2, 15 - i2));
            }
            NightModeTextView nightModeTextView = this.ae;
            if (nightModeTextView != null) {
                if (routeRemainLightCount > 0 && pathRetainDistance < 100000) {
                    nightModeTextView.setVisibility(0);
                    this.an.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = this.an.getLayoutParams();
                    int a2 = hx.a(this.aW, 18 - i2);
                    layoutParams.height = a2;
                    layoutParams.width = a2;
                    this.an.setLayoutParams(layoutParams);
                    this.ae.setText(hx.a(String.valueOf(routeRemainLightCount), 23 - i2, "", 0));
                    return;
                }
                nightModeTextView.setVisibility(8);
                this.an.setVisibility(8);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(AMapNaviRouteNotifyData aMapNaviRouteNotifyData) {
        if (this.bo == null) {
            gd gdVar = new gd(this.aW);
            this.bo = gdVar;
            gdVar.setAnimationStyle(R.style.amap_navi_anim_tip_pop_bottom);
        }
        this.bo.a(aMapNaviRouteNotifyData);
        a(this.bo);
        gi giVar = this.bq;
        if (giVar != null) {
            giVar.dismiss();
        }
    }

    private static AMapNaviToViaInfo b(NaviInfo naviInfo) {
        if (naviInfo == null || naviInfo.getToViaInfo() == null || naviInfo.getToViaInfo().length <= 0) {
            return null;
        }
        return naviInfo.getToViaInfo()[0];
    }

    private synchronized void b(InnerNaviInfo innerNaviInfo) {
        if (innerNaviInfo == null) {
            return;
        }
        try {
            AMapNaviToViaInfo b2 = b((NaviInfo) innerNaviInfo);
            if (AMapNavi.getInstance(this.aW).getNaviSetting().getEtaShowMode() == 1 && b2 != null) {
                this.ad.setVisibility(8);
                return;
            }
            boolean is24HourFormat = DateFormat.is24HourFormat(this.aW);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(hx.a(innerNaviInfo.getPathRetainTime()));
            String a2 = hx.a(is24HourFormat, innerNaviInfo.getPathRetainTime());
            if (a2 != null) {
                stringBuffer.append(a2);
            }
            stringBuffer.append(hx.a(innerNaviInfo.getPathRetainTime(), is24HourFormat));
            this.ad.setVisibility(0);
            this.ad.setText(stringBuffer.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void a(PopupWindow popupWindow) {
        if (popupWindow == null) {
            return;
        }
        FrameLayout frameLayout = this.aB;
        int height = frameLayout != null ? 20 + frameLayout.getHeight() : 20;
        if (popupWindow.isShowing()) {
            if (this.bh) {
                if (this.bm) {
                    int i = this.aQ;
                    popupWindow.update(i / 2, height, i / 2, -1);
                    return;
                } else {
                    int i2 = f2588a;
                    popupWindow.update(i2, height, this.aQ - i2, -1);
                    return;
                }
            }
            popupWindow.update(0, height, this.aQ, -1);
            return;
        }
        if (this.bh) {
            if (this.bm) {
                popupWindow.setWidth(this.aQ / 2);
                popupWindow.showAtLocation(this.D, 80, this.aQ / 2, height);
                return;
            } else {
                popupWindow.setWidth(this.aQ - f2588a);
                popupWindow.showAtLocation(this.D, 80, f2588a, height);
                return;
            }
        }
        popupWindow.setWidth(this.aQ);
        popupWindow.showAtLocation(this.D, 80, 0, height);
    }

    public final void f(int i) {
        this.ba.updateMapShowMode(i);
    }

    public final void b(View view) {
        FrameLayout frameLayout;
        if (view == null || (frameLayout = this.aC) == null) {
            return;
        }
        frameLayout.addView(view, new FrameLayout.LayoutParams(-2, -2));
    }

    public final void b(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        Marker marker;
        if (aMapNaviMarkerOptions == null || (marker = this.bB.get(aMapNaviMarkerOptions)) == null) {
            return;
        }
        if (aMapNaviMarkerOptions.getPosition() != null) {
            marker.setPosition(new LatLng(aMapNaviMarkerOptions.getPosition().getLatitude(), aMapNaviMarkerOptions.getPosition().getLongitude()));
        }
        if (aMapNaviMarkerOptions.getzIndex() != 0.0f) {
            marker.setZIndex(aMapNaviMarkerOptions.getzIndex());
        }
        if (aMapNaviMarkerOptions.getBitmapDescriptor() != null) {
            marker.setIcon(aMapNaviMarkerOptions.getBitmapDescriptor());
        }
    }

    public final void a(long j, long j2, int i, String str) {
        if (j == 0 || j == j2) {
            return;
        }
        try {
            String str2 = "新路线大约节省" + hx.c(i);
            if (this.bq == null) {
                gi giVar = new gi(this.aW);
                this.bq = giVar;
                giVar.setAnimationStyle(R.style.amap_navi_anim_tip_pop_bottom);
            }
            this.bq.a(str, str2, j);
            a(this.bq);
            gd gdVar = this.bo;
            if (gdVar != null) {
                gdVar.dismiss();
            }
            gn.a("composite", "action:suggestChangePath");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(int i) {
        hc a2 = hc.a(i);
        this.aF.updateGpsStatus(a2);
        this.aG.updateGpsStatus(a2);
    }

    public final void c(View view) {
        FrameLayout frameLayout;
        if (view != null) {
            try {
                if (view.getLayoutParams() == null || (frameLayout = this.aB) == null) {
                    return;
                }
                frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, view.getLayoutParams().height));
                this.aB.addView(view, new FrameLayout.LayoutParams(-1, view.getLayoutParams().height));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:6:0x0019, B:8:0x001d, B:11:0x0059, B:13:0x0060, B:17:0x0073, B:19:0x007e, B:20:0x0083, B:23:0x008f), top: B:5:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(com.amap.api.navi.AMapNaviViewOptions r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            r4.be = r5
            com.amap.api.navi.view.AbstractNaviView r0 = r4.ba
            r0.setViewOptions(r5)
            r4.am()
            r4.ap()
            r4.ak()
            r4.ao()
            r4.al()
            boolean r5 = r4.bs     // Catch: java.lang.Exception -> L70
            if (r5 == 0) goto L9b
            r4.X()     // Catch: java.lang.Exception -> L70
            r4.M()     // Catch: java.lang.Exception -> L70
            android.content.Context r5 = r4.aW     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.AMapNavi r5 = com.amap.api.navi.AMapNavi.getInstance(r5)     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.NaviSetting r5 = r5.getNaviSetting()     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.AMapNaviViewOptions r0 = r4.be     // Catch: java.lang.Exception -> L70
            boolean r0 = r0.isScreenAlwaysBright()     // Catch: java.lang.Exception -> L70
            r5.setScreenAlwaysBright(r0)     // Catch: java.lang.Exception -> L70
            android.content.Context r5 = r4.aW     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.AMapNavi r5 = com.amap.api.navi.AMapNavi.getInstance(r5)     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.NaviSetting r5 = r5.getNaviSetting()     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.AMapNaviViewOptions r0 = r4.be     // Catch: java.lang.Exception -> L70
            boolean r0 = r0.isEyrieCrossDisplay()     // Catch: java.lang.Exception -> L70
            r5.SetFilterShowCrossMessageStatus(r0)     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.AMapNaviViewOptions r5 = r4.be     // Catch: java.lang.Exception -> L70
            boolean r5 = r5.isSettingMenuEnabled()     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.view.nightmode.NightModeTextView r0 = r4.ag     // Catch: java.lang.Exception -> L70
            r1 = 0
            r2 = 8
            if (r5 == 0) goto L58
            r3 = r1
            goto L59
        L58:
            r3 = r2
        L59:
            r0.setVisibility(r3)     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.view.nightmode.NightModeTextView r0 = r4.ai     // Catch: java.lang.Exception -> L70
            if (r5 != 0) goto L72
            android.content.Context r5 = r4.aW     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.AMapNavi r5 = com.amap.api.navi.AMapNavi.getInstance(r5)     // Catch: java.lang.Exception -> L70
            int r5 = r5.getNaviType()     // Catch: java.lang.Exception -> L70
            r3 = 2
            if (r5 != r3) goto L6e
            goto L72
        L6e:
            r5 = r2
            goto L73
        L70:
            r5 = move-exception
            goto L9c
        L72:
            r5 = r1
        L73:
            r0.setVisibility(r5)     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.AMapNaviViewOptions r5 = r4.be     // Catch: java.lang.Exception -> L70
            boolean r5 = r5.isLayoutVisible()     // Catch: java.lang.Exception -> L70
            if (r5 != 0) goto L83
            android.widget.LinearLayout r5 = r4.P     // Catch: java.lang.Exception -> L70
            r5.setVisibility(r2)     // Catch: java.lang.Exception -> L70
        L83:
            android.widget.FrameLayout r5 = r4.aC     // Catch: java.lang.Exception -> L70
            com.amap.api.navi.AMapNaviViewOptions r0 = r4.be     // Catch: java.lang.Exception -> L70
            boolean r0 = r0.isLayoutVisible()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L8e
            goto L8f
        L8e:
            r1 = r2
        L8f:
            r5.setVisibility(r1)     // Catch: java.lang.Exception -> L70
            r4.an()     // Catch: java.lang.Exception -> L70
            r4.G()     // Catch: java.lang.Exception -> L70
            r4.Y()     // Catch: java.lang.Exception -> L70
        L9b:
            return
        L9c:
            r5.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ev.b(com.amap.api.navi.AMapNaviViewOptions):void");
    }

    public final void c(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        Marker marker;
        if (aMapNaviMarkerOptions == null || (marker = this.bB.get(aMapNaviMarkerOptions)) == null) {
            return;
        }
        marker.remove();
        marker.destroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0083 A[Catch: Exception -> 0x005d, TryCatch #0 {Exception -> 0x005d, blocks: (B:7:0x000e, B:9:0x0011, B:11:0x0015, B:13:0x0019, B:15:0x0025, B:17:0x002e, B:20:0x0034, B:22:0x003e, B:24:0x004c, B:26:0x0056, B:29:0x0065, B:31:0x006f, B:33:0x0075, B:34:0x007d, B:36:0x0083, B:37:0x0090, B:39:0x00a2, B:41:0x00af, B:45:0x00ba, B:47:0x00be, B:50:0x00ce, B:51:0x00c3, B:58:0x00d6, B:59:0x0189, B:60:0x0133, B:61:0x008a, B:62:0x0060, B:63:0x019f, B:65:0x01a3, B:67:0x01ac, B:69:0x01b6, B:71:0x01c1, B:73:0x01c7, B:74:0x01d4, B:78:0x01e9, B:82:0x01f3, B:85:0x01f8, B:88:0x0208, B:89:0x01fd, B:96:0x020e, B:97:0x022d, B:99:0x021e, B:100:0x01ce, B:101:0x01bc, B:3:0x023f), top: B:6:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2 A[Catch: Exception -> 0x005d, TryCatch #0 {Exception -> 0x005d, blocks: (B:7:0x000e, B:9:0x0011, B:11:0x0015, B:13:0x0019, B:15:0x0025, B:17:0x002e, B:20:0x0034, B:22:0x003e, B:24:0x004c, B:26:0x0056, B:29:0x0065, B:31:0x006f, B:33:0x0075, B:34:0x007d, B:36:0x0083, B:37:0x0090, B:39:0x00a2, B:41:0x00af, B:45:0x00ba, B:47:0x00be, B:50:0x00ce, B:51:0x00c3, B:58:0x00d6, B:59:0x0189, B:60:0x0133, B:61:0x008a, B:62:0x0060, B:63:0x019f, B:65:0x01a3, B:67:0x01ac, B:69:0x01b6, B:71:0x01c1, B:73:0x01c7, B:74:0x01d4, B:78:0x01e9, B:82:0x01f3, B:85:0x01f8, B:88:0x0208, B:89:0x01fd, B:96:0x020e, B:97:0x022d, B:99:0x021e, B:100:0x01ce, B:101:0x01bc, B:3:0x023f), top: B:6:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0133 A[Catch: Exception -> 0x005d, TryCatch #0 {Exception -> 0x005d, blocks: (B:7:0x000e, B:9:0x0011, B:11:0x0015, B:13:0x0019, B:15:0x0025, B:17:0x002e, B:20:0x0034, B:22:0x003e, B:24:0x004c, B:26:0x0056, B:29:0x0065, B:31:0x006f, B:33:0x0075, B:34:0x007d, B:36:0x0083, B:37:0x0090, B:39:0x00a2, B:41:0x00af, B:45:0x00ba, B:47:0x00be, B:50:0x00ce, B:51:0x00c3, B:58:0x00d6, B:59:0x0189, B:60:0x0133, B:61:0x008a, B:62:0x0060, B:63:0x019f, B:65:0x01a3, B:67:0x01ac, B:69:0x01b6, B:71:0x01c1, B:73:0x01c7, B:74:0x01d4, B:78:0x01e9, B:82:0x01f3, B:85:0x01f8, B:88:0x0208, B:89:0x01fd, B:96:0x020e, B:97:0x022d, B:99:0x021e, B:100:0x01ce, B:101:0x01bc, B:3:0x023f), top: B:6:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008a A[Catch: Exception -> 0x005d, TryCatch #0 {Exception -> 0x005d, blocks: (B:7:0x000e, B:9:0x0011, B:11:0x0015, B:13:0x0019, B:15:0x0025, B:17:0x002e, B:20:0x0034, B:22:0x003e, B:24:0x004c, B:26:0x0056, B:29:0x0065, B:31:0x006f, B:33:0x0075, B:34:0x007d, B:36:0x0083, B:37:0x0090, B:39:0x00a2, B:41:0x00af, B:45:0x00ba, B:47:0x00be, B:50:0x00ce, B:51:0x00c3, B:58:0x00d6, B:59:0x0189, B:60:0x0133, B:61:0x008a, B:62:0x0060, B:63:0x019f, B:65:0x01a3, B:67:0x01ac, B:69:0x01b6, B:71:0x01c1, B:73:0x01c7, B:74:0x01d4, B:78:0x01e9, B:82:0x01f3, B:85:0x01f8, B:88:0x0208, B:89:0x01fd, B:96:0x020e, B:97:0x022d, B:99:0x021e, B:100:0x01ce, B:101:0x01bc, B:3:0x023f), top: B:6:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.amap.api.navi.model.AMapServiceAreaInfo[] r20) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ev.a(com.amap.api.navi.model.AMapServiceAreaInfo[]):void");
    }

    public final void c(boolean z) {
        this.ba.setTrafficLightsVisible(z);
    }

    public final void b(boolean z) {
        this.ba.setCarOverlayVisible(z);
    }

    public final void a(Activity activity, Bundle bundle) {
        try {
            if (activity != null) {
                this.aY = activity;
            } else {
                this.aY = hx.c(this.aW);
            }
            if (!this.bs) {
                hx.a(this.aY);
            }
            if (this.be == null) {
                this.be = new AMapNaviViewOptions();
            }
            AMapNavi aMapNavi = AMapNavi.getInstance(this.aW);
            this.bc = aMapNavi;
            this.A = aMapNavi.getNaviType();
            View a2 = ib.a(this.aW, R.layout.amap_navi_lbs_navi_fragment_textture, null);
            this.D = a2;
            this.aZ.addView(a2);
            boolean b2 = fz.b(this.aW, "eyrie_view_able", true);
            boolean z = AmapNaviPage.getInstance().getEngineType() == 0;
            if (b2 && z) {
                he heVar = new he(this.aY.getApplicationContext());
                this.ba = heVar;
                heVar.setNaviViewModel(this.bs);
            } else {
                this.ba = new ii(this.aW);
            }
            RelativeLayout relativeLayout = (RelativeLayout) this.D.findViewById(R.id.navi_sdk_navi_container);
            this.E = relativeLayout;
            relativeLayout.addView(this.ba, 0);
            this.ba.onCreate(bundle);
            this.ba.addAMapNaviViewListener(this);
            this.ba.setNaviViewChangeListener(this);
            this.bd = new eu(this.aW, this);
            this.bC = new a(this);
            E();
            L();
            K();
            AMap map = this.ba.getMap();
            this.bb = map;
            map.getUiSettings().setZoomControlsEnabled(false);
            this.bb.getUiSettings().setGestureScaleByMapCenter(true);
            this.bb.getUiSettings().setScaleControlsEnabled(false);
            a(AmapNaviPage.getInstance().isTrafficEnable());
            boolean a3 = ga.a(this.aW, "SCALE_MUTA_CHANGE", false);
            AmapRouteActivity.isMuteMode = a3;
            if (this.bc.getIsUseInnerVoice()) {
                if (a3) {
                    this.bc.stopSpeak();
                } else {
                    this.bc.startSpeak();
                }
            }
            gh ghVar = new gh(this.aW, true);
            this.bp = ghVar;
            ghVar.a(this.bJ);
            V();
            D();
            pj pjVar = new pj(this.aW, "navi", "10.0.700", "O011");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_viewType", "2");
            jSONObject.put("amap_navi_eyrie", b2 ? "1" : "0");
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, this.aW);
            TimeChangeBroadcastReceiver timeChangeBroadcastReceiver = TimeChangeBroadcastReceiver.getInstance();
            this.bD = timeChangeBroadcastReceiver;
            timeChangeBroadcastReceiver.addOnTimeChangeCallBack(this.aW, this);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "onCreate(Bundle bundle)");
        }
    }

    public final void a(Bundle bundle) {
        try {
            this.ba.onSaveInstanceState(bundle);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "LbsNaviView", "onSaveInstanceState(android.os.Bundle paramBundle)");
        }
    }

    public final void a(boolean z) {
        this.bb.setTrafficEnabled(z);
        NightModeImageView nightModeImageView = this.X;
        if (nightModeImageView != null) {
            nightModeImageView.setSelected(z);
        }
    }

    public final void a(InnerNaviInfo innerNaviInfo) {
        if (innerNaviInfo == null) {
            return;
        }
        try {
            this.C = innerNaviInfo;
            c(innerNaviInfo);
            this.aF.updateNaviInfo(innerNaviInfo);
            this.aG.updateNaviInfo(innerNaviInfo);
            this.ac.setText(innerNaviInfo.getCurrentRoadName());
            U();
            b(innerNaviInfo);
            if (!this.bs || this.aP == null) {
                return;
            }
            if (innerNaviInfo.getIconBitmap() != null) {
                this.aP.setIconBitmap(innerNaviInfo.getIconBitmap());
            } else {
                this.aP.setIconType(innerNaviInfo.getIconType());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(DriveWayView driveWayView) {
        if (driveWayView == null) {
            return;
        }
        this.aM = driveWayView;
        this.ba.setDriveWayView(driveWayView, false);
    }

    public final void a(DirectionView directionView) {
        if (directionView == null) {
            return;
        }
        this.aO = directionView;
        this.ba.setDirectionView(directionView, false);
    }

    public final void a(TrafficButtonView trafficButtonView) {
        if (trafficButtonView == null) {
            return;
        }
        this.Y = trafficButtonView;
        this.ba.setTrafficButtonView(trafficButtonView, false);
    }

    public final void a(NextTurnTipView nextTurnTipView) {
        if (nextTurnTipView == null) {
            return;
        }
        this.aP = nextTurnTipView;
    }

    public final void a(AMapNaviParallelRoadStatus aMapNaviParallelRoadStatus) {
        if (aMapNaviParallelRoadStatus == null) {
            return;
        }
        try {
            if (this.A == 2) {
                this.ay.setVisibility(8);
                this.az.setVisibility(4);
                return;
            }
            int i = aMapNaviParallelRoadStatus.getmParallelRoadStatusFlag() + aMapNaviParallelRoadStatus.getmElevatedRoadStatusFlag();
            this.bi = i;
            if (i == 0) {
                this.ay.setVisibility(8);
            } else {
                a((AMapServiceAreaInfo[]) null);
                if (aMapNaviParallelRoadStatus.getmParallelRoadStatusFlag() != 0) {
                    this.ay.setVisibility(0);
                    if (aMapNaviParallelRoadStatus.getmParallelRoadStatusFlag() == 1) {
                        this.ay.setSelected(true);
                    }
                    if (aMapNaviParallelRoadStatus.getmParallelRoadStatusFlag() == 2) {
                        this.ay.setSelected(false);
                    }
                } else {
                    this.ay.setVisibility(8);
                }
                if (aMapNaviParallelRoadStatus.getmElevatedRoadStatusFlag() != 0) {
                    this.az.setVisibility(0);
                    if (aMapNaviParallelRoadStatus.getmElevatedRoadStatusFlag() == 1) {
                        this.az.setSelected(true);
                    }
                    if (aMapNaviParallelRoadStatus.getmElevatedRoadStatusFlag() == 2) {
                        this.az.setSelected(false);
                    }
                    Y();
                }
            }
            this.az.setVisibility(4);
            Y();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(View view) {
        if (view != null) {
            try {
                FrameLayout frameLayout = this.aA;
                if (frameLayout != null) {
                    this.bk = true;
                    frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        this.bk = false;
    }

    public final void a(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        if (aMapNaviMarkerOptions == null) {
            return;
        }
        try {
            this.bB.put(aMapNaviMarkerOptions, this.bb.addMarker(new MarkerOptions().position(new LatLng(aMapNaviMarkerOptions.getPosition().getLatitude(), aMapNaviMarkerOptions.getPosition().getLongitude())).icon(aMapNaviMarkerOptions.getBitmapDescriptor()).zIndex(aMapNaviMarkerOptions.getzIndex()).title(aMapNaviMarkerOptions.getTitle())));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void a(AMapNaviLocation aMapNaviLocation) {
        try {
            if (1 == aMapNaviLocation.getLocationType()) {
                this.ba.setSpeed("--");
            } else {
                this.ba.setSpeed(String.valueOf((int) aMapNaviLocation.getSpeed()));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(NaviInfo naviInfo) {
        if (naviInfo != null) {
            try {
                if (naviInfo.getNotAvoidInfo() != null && naviInfo.getNotAvoidInfo().isValid()) {
                    AMapNotAvoidInfo notAvoidInfo = naviInfo.getNotAvoidInfo();
                    this.bj = notAvoidInfo;
                    String limitText = AMapNotAvoidInfo.getLimitText(notAvoidInfo.type);
                    if (!TextUtils.isEmpty(limitText)) {
                        this.G.setText(limitText);
                    }
                    if (this.bj.distToCar > 0) {
                        this.H.setVisibility(0);
                        this.H.setText(hx.a(this.bj.distToCar));
                    } else {
                        this.H.setVisibility(8);
                    }
                    aj();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        this.bj = null;
        aj();
    }

    public final void a(AMapNaviViewListener aMapNaviViewListener) {
        if (aMapNaviViewListener == null) {
            return;
        }
        this.ba.addAMapNaviViewListener(aMapNaviViewListener);
        this.br = aMapNaviViewListener;
    }

    public final void a(ZoomButtonView zoomButtonView) {
        if (zoomButtonView == null) {
            return;
        }
        this.ba.setZoomButtonView(zoomButtonView, false);
    }

    public final void a(OverviewButtonView overviewButtonView) {
        if (overviewButtonView == null) {
            return;
        }
        this.bt = overviewButtonView;
        this.ba.setOverviewButtonView(overviewButtonView, false);
    }

    public final void a(TrafficProgressBar trafficProgressBar) {
        if (trafficProgressBar == null) {
            return;
        }
        this.ba.setTrafficProgressBar(trafficProgressBar, false);
    }

    public final void a(AMap.OnMapLoadedListener onMapLoadedListener) {
        this.ba.setOnMapLoadedListener(onMapLoadedListener);
    }

    public final void a(AMap.OnCameraChangeListener onCameraChangeListener) {
        this.ba.setOnCameraChangeListener(onCameraChangeListener);
    }

    public final void a(AMap.OnMapTouchListener onMapTouchListener) {
        this.ba.setOnMapTouchListener(onMapTouchListener);
    }

    public final void a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.ba.setRouteMarkerVisible(z, z2, z3, z4, z5);
    }

    public final void a(AMap.OnMarkerClickListener onMarkerClickListener) {
        this.ba.setOnMarkerClickListener(onMarkerClickListener);
    }

    public final void a(AMap.OnPolylineClickListener onPolylineClickListener) {
        this.ba.setOnPolylineClickListener(onPolylineClickListener);
    }

    public final void a(int i, int i2, int i3, int i4) {
        this.bu = i;
        this.bv = i2;
        this.bw = i3;
        this.bx = i4;
        if (!this.bs || i < 0 || i2 < 0 || i3 < 0 || i4 < 0) {
            return;
        }
        this.ba.setTMCRouteLayout(i, i2, i3, i4);
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
        this.ba.setTMCRouteColor(i, i2, i3, i4, i5, i6);
    }

    public final boolean a(String str) {
        if (this.bs) {
            return this.ba.setCommonOverlayData(str);
        }
        return false;
    }
}
