package com.amap.api.navi;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.navi.model.AMapCalcRouteResult;
import com.amap.api.navi.model.AMapLaneInfo;
import com.amap.api.navi.model.AMapModelCross;
import com.amap.api.navi.model.AMapNaviCameraInfo;
import com.amap.api.navi.model.AMapNaviCross;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.AMapNaviRouteNotifyData;
import com.amap.api.navi.model.AMapNaviTrafficFacilityInfo;
import com.amap.api.navi.model.AMapServiceAreaInfo;
import com.amap.api.navi.model.AimLessModeCongestionInfo;
import com.amap.api.navi.model.AimLessModeStat;
import com.amap.api.navi.model.NaviInfo;
import com.amap.api.navi.view.AutoNaviHudMirrorImage;
import com.autonavi.amap.mapcore.tools.GlMapUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapHudView extends FrameLayout implements View.OnClickListener, View.OnTouchListener, AMapNaviListener {
    private static final long DELAY_MILLIS = 2000;
    static final int[] HUD_IMG_ACTIONS = {R.drawable.amap_navi_hud_sou9, R.drawable.amap_navi_hud_sou9, R.drawable.amap_navi_hud_sou2, R.drawable.amap_navi_hud_sou3, R.drawable.amap_navi_hud_sou4, R.drawable.amap_navi_hud_sou5, R.drawable.amap_navi_hud_sou6, R.drawable.amap_navi_hud_sou7, R.drawable.amap_navi_hud_sou8, R.drawable.amap_navi_hud_sou9, R.drawable.amap_navi_hud_sou10, R.drawable.amap_navi_hud_sou11, R.drawable.amap_navi_hud_sou12, R.drawable.amap_navi_hud_sou13, R.drawable.amap_navi_hud_sou14, R.drawable.amap_navi_hud_sou15, R.drawable.amap_navi_hud_sou16, R.drawable.amap_navi_lbs_sou17, R.drawable.amap_navi_lbs_sou18, R.drawable.amap_navi_lbs_sou7, R.drawable.amap_navi_lbs_sou20};
    private AMapHudViewListener aMapHudVewListener;
    private AutoNaviHudMirrorImage autonaviHudMirrorImage;
    private Handler disappearHudHandler;
    private Runnable disappearHudTitleRunnable;
    private View frameLayout;
    private int hudMode;
    private boolean isHudMenu;
    private TextView limitSpeedTextView;
    private AMapNavi mAMapNavi;
    private int mHeight;
    private View mHudMirrorTitle;
    private NaviInfo mLastNaviInfo;
    private CheckBox mMirrorModeCheckBox;
    private CompoundButton.OnCheckedChangeListener mOnCheckedChangeListener;
    private int mWidth;
    private SpannableString nextRoadDisTextSpannableStr;
    private TextView nextRoadDistanceText;
    private TextView nextRoadNameText;
    private String nextRoadNameTextStr;
    private ImageView nextTurnImg;
    private int resId;
    private TextView restDistanceText;
    private String restDistanceTextStr;
    private TextView restDistanceTime;
    private String restTimeTextStr;
    private View titleBtnGoBack;

    public AMapHudView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mWidth = GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH;
        this.mHeight = 800;
        this.hudMode = 1;
        this.isHudMenu = true;
        this.disappearHudHandler = new Handler();
        this.disappearHudTitleRunnable = new Runnable() { // from class: com.amap.api.navi.AMapHudView.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    AMapHudView.this.loadHideHudTitleAnimation();
                } catch (Throwable th) {
                    th.printStackTrace();
                    nv.c(th, "AMapHudView", "disappearHudTitleRunnable");
                }
            }
        };
        this.mOnCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.amap.api.navi.AMapHudView.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                try {
                    if (AMapHudView.this.autonaviHudMirrorImage == null) {
                        return;
                    }
                    if (z) {
                        AMapHudView.this.hudMode = 2;
                    } else {
                        AMapHudView.this.hudMode = 1;
                    }
                    AMapHudView.this.setCheckBoxAndMirrorImageState(z);
                    AMapHudView.this.removeCallbacks();
                    AMapHudView.this.disappearHudHandler.postDelayed(AMapHudView.this.disappearHudTitleRunnable, 2000L);
                } catch (Throwable th) {
                    th.printStackTrace();
                    nv.c(th, "AMapHudView", "mOnCheckedChangeListener");
                }
            }
        };
        this.nextRoadDisTextSpannableStr = null;
        try {
            init(context);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "AMapHudView(Context context, AttributeSet attrs, int defStyle) ");
        }
    }

    private void getScreenInfo() {
        AutoNaviHudMirrorImage autoNaviHudMirrorImage = this.autonaviHudMirrorImage;
        if (autoNaviHudMirrorImage == null) {
            return;
        }
        autoNaviHudMirrorImage.mWidth = this.mWidth;
        autoNaviHudMirrorImage.mHeight = this.mHeight - 50;
    }

    private SpannableString getSpanableString(Context context, String str, String str2) {
        SpannableString spannableString = new SpannableString(str + str2);
        try {
            int a2 = hx.a(context, 60);
            int a3 = hx.a(context, 30);
            int length = str.length();
            spannableString.setSpan(new AbsoluteSizeSpan(a2), 0, length, 33);
            spannableString.setSpan(new ForegroundColorSpan(-1), 0, length, 33);
            int length2 = str2.length() + length;
            spannableString.setSpan(new AbsoluteSizeSpan(a3), length, length2, 33);
            spannableString.setSpan(new ForegroundColorSpan(-1), length, length2, 33);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return spannableString;
    }

    private void init(Context context) {
        try {
            AMapNavi aMapNavi = AMapNavi.getInstance(context);
            this.mAMapNavi = aMapNavi;
            aMapNavi.addAMapNaviListener(this);
            initLayout();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "init(Context context)");
        }
    }

    private void initLayout() {
        View a2 = ib.a(getContext(), ((Activity) getContext()).getRequestedOrientation() == 0 || getResources().getConfiguration().orientation == 2 ? R.layout.amap_navi_api_hudlayout_land : R.layout.amap_navi_api_hudlayout, null);
        this.frameLayout = a2;
        addView(a2);
        initResolution();
        initWidget();
    }

    private void initResolution() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        this.mWidth = displayMetrics.widthPixels;
        this.mHeight = displayMetrics.heightPixels;
    }

    private void initWidget() {
        this.mHudMirrorTitle = this.frameLayout.findViewById(R.id.navi_sdk_hudmirrortitle);
        this.autonaviHudMirrorImage = (AutoNaviHudMirrorImage) this.frameLayout.findViewById(R.id.navi_sdk_autonaviHudMirrosImage);
        this.mMirrorModeCheckBox = (CheckBox) this.frameLayout.findViewById(R.id.navi_sdk_save);
        this.nextRoadNameText = (TextView) this.frameLayout.findViewById(R.id.navi_sdk_nextRoadNameText);
        this.restDistanceText = (TextView) this.frameLayout.findViewById(R.id.navi_sdk_restDistanceText);
        this.nextTurnImg = (ImageView) this.frameLayout.findViewById(R.id.navi_sdk_roadsignimg);
        this.nextRoadDistanceText = (TextView) this.frameLayout.findViewById(R.id.navi_sdk_nextRoadDistanceText);
        this.titleBtnGoBack = this.frameLayout.findViewById(R.id.navi_sdk_title_btn_goback);
        this.restDistanceTime = (TextView) this.frameLayout.findViewById(R.id.navi_sdk_restDistanceTime);
        this.limitSpeedTextView = (TextView) this.frameLayout.findViewById(R.id.navi_sdk_limitSpeedTextView);
        getScreenInfo();
        setWidgetListener();
        updateHudWidgetContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadHideHudTitleAnimation() {
        View view = this.mHudMirrorTitle;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        Animation a2 = ib.a(getContext(), R.anim.amap_navi_autonavi_bottom_out);
        a2.setAnimationListener(new Animation.AnimationListener() { // from class: com.amap.api.navi.AMapHudView.3
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                AMapHudView.this.mHudMirrorTitle.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }
        });
        this.mHudMirrorTitle.startAnimation(a2);
    }

    private void loadShowHudTitleAnimation() {
        View view = this.mHudMirrorTitle;
        if (view == null || view.getVisibility() != 8) {
            return;
        }
        Animation a2 = ib.a(getContext(), R.anim.amap_navi_autonavi_bottom_in);
        this.mHudMirrorTitle.setVisibility(0);
        this.mHudMirrorTitle.startAnimation(a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCallbacks() {
        Runnable runnable;
        Handler handler = this.disappearHudHandler;
        if (handler == null || (runnable = this.disappearHudTitleRunnable) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckBoxAndMirrorImageState(boolean z) {
        CheckBox checkBox = this.mMirrorModeCheckBox;
        if (checkBox != null) {
            checkBox.setChecked(z);
        }
        AutoNaviHudMirrorImage autoNaviHudMirrorImage = this.autonaviHudMirrorImage;
        if (autoNaviHudMirrorImage != null) {
            autoNaviHudMirrorImage.setMirrorState(z);
            this.autonaviHudMirrorImage.invalidate();
            this.autonaviHudMirrorImage.postInvalidate();
        }
    }

    private void setWidgetListener() {
        AutoNaviHudMirrorImage autoNaviHudMirrorImage = this.autonaviHudMirrorImage;
        if (autoNaviHudMirrorImage != null) {
            autoNaviHudMirrorImage.setAMapHudView(this);
            setOnTouchListener(this);
        }
        CheckBox checkBox = this.mMirrorModeCheckBox;
        if (checkBox != null) {
            checkBox.setOnCheckedChangeListener(this.mOnCheckedChangeListener);
        }
        View view = this.titleBtnGoBack;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    private SpannableString switchStrFromMeter(int i) {
        if (i < 1000) {
            return getSpanableString(getContext(), String.valueOf(i), "米");
        }
        return getSpanableString(getContext(), String.valueOf(Math.round((i / 1000.0f) * 10.0f) / 10.0f), "公里");
    }

    private void updateHudUI(NaviInfo naviInfo) {
        if (naviInfo == null) {
            return;
        }
        try {
            this.nextRoadNameTextStr = naviInfo.getNextRoadName();
            this.restDistanceTextStr = hx.a(naviInfo.getPathRetainDistance());
            this.nextRoadDisTextSpannableStr = switchStrFromMeter(naviInfo.getCurStepRetainDistance());
            this.restTimeTextStr = hx.b(naviInfo.getPathRetainTime());
            this.resId = naviInfo.getIconType();
            updateHudWidgetContent();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "updateHudUI(NaviInfo naviInfo)");
        }
    }

    private void updateHudWidgetContent() {
        TextView textView = this.nextRoadNameText;
        if (textView != null) {
            textView.setText(this.nextRoadNameTextStr);
        }
        TextView textView2 = this.nextRoadDistanceText;
        if (textView2 != null) {
            textView2.setText(this.nextRoadDisTextSpannableStr);
        }
        TextView textView3 = this.restDistanceText;
        if (textView3 != null) {
            textView3.setText(this.restDistanceTextStr);
        }
        TextView textView4 = this.restDistanceTime;
        if (textView4 != null) {
            textView4.setText(this.restTimeTextStr);
        }
        if (this.nextTurnImg != null) {
            this.nextTurnImg.setBackgroundDrawable(ib.b(getContext()).getDrawable(HUD_IMG_ACTIONS[this.resId]));
            AutoNaviHudMirrorImage autoNaviHudMirrorImage = this.autonaviHudMirrorImage;
            if (autoNaviHudMirrorImage != null) {
                autoNaviHudMirrorImage.invalidate();
                this.autonaviHudMirrorImage.postInvalidate();
            }
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void OnUpdateTrafficFacility(AMapNaviTrafficFacilityInfo aMapNaviTrafficFacilityInfo) {
    }

    public boolean getHudMenuEnabled() {
        return this.isHudMenu;
    }

    public int getHudViewMode() {
        return this.hudMode;
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void hideCross() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void hideLaneInfo() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void hideModeCross() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void notifyParallelRoad(int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onArriveDestination() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onArrivedWayPoint(int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onCalculateRouteFailure(int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onCalculateRouteSuccess(AMapCalcRouteResult aMapCalcRouteResult) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AMapHudViewListener aMapHudViewListener;
        try {
            if (this.titleBtnGoBack != view || (aMapHudViewListener = this.aMapHudVewListener) == null) {
                return;
            }
            aMapHudViewListener.onHudViewCancel();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "onClick(View v)");
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        try {
            AutoNaviHudMirrorImage autoNaviHudMirrorImage = this.autonaviHudMirrorImage;
            if (autoNaviHudMirrorImage != null) {
                autoNaviHudMirrorImage.recycleMirrorBitmap();
                this.autonaviHudMirrorImage = null;
            }
            removeAllViews();
            initLayout();
            updateHudUI(this.mLastNaviInfo);
            setCheckBoxAndMirrorImageState(this.hudMode == 2);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "onConfigurationChanged(Configuration newConfig)");
        }
    }

    public final void onCreate(Bundle bundle) {
    }

    public final void onDestroy() {
        try {
            AutoNaviHudMirrorImage autoNaviHudMirrorImage = this.autonaviHudMirrorImage;
            if (autoNaviHudMirrorImage != null) {
                autoNaviHudMirrorImage.recycleMirrorBitmap();
            }
            Handler handler = this.disappearHudHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.disappearHudHandler = null;
            }
            this.mAMapNavi.removeAMapNaviListener(this);
            AMapNavi.destroy();
            ib.a();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "onDestroy()");
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onEndEmulatorNavi() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onGetNavigationText(int i, String str) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onGpsOpenStatus(boolean z) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onGpsSignalWeak(boolean z) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onInitNaviFailure() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onInitNaviSuccess() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onLocationChange(AMapNaviLocation aMapNaviLocation) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onNaviInfoUpdate(NaviInfo naviInfo) {
        try {
            this.mLastNaviInfo = naviInfo;
            updateHudUI(naviInfo);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "onNaviInfoUpdate(NaviInfo naviinfo)");
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onNaviRouteNotify(AMapNaviRouteNotifyData aMapNaviRouteNotifyData) {
    }

    public final void onPause() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onPlayRing(int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onReCalculateRouteForTrafficJam() {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onReCalculateRouteForYaw() {
    }

    public final void onResume() {
    }

    public final void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onServiceAreaUpdate(AMapServiceAreaInfo[] aMapServiceAreaInfoArr) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onStartNavi(int i) {
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            onTouchHudMirrorEvent(motionEvent);
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "onTouch(View arg0, MotionEvent arg1)");
            return false;
        }
    }

    public boolean onTouchHudMirrorEvent(MotionEvent motionEvent) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "onTouchHudMirrorEvent(MotionEvent event)");
        }
        if (!this.isHudMenu) {
            return true;
        }
        loadShowHudTitleAnimation();
        removeCallbacks();
        this.disappearHudHandler.postDelayed(this.disappearHudTitleRunnable, 2000L);
        return true;
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onTrafficStatusUpdate() {
    }

    public void setHudMenuEnabled(Boolean bool) {
        this.isHudMenu = bool.booleanValue();
    }

    public void setHudViewListener(AMapHudViewListener aMapHudViewListener) {
        this.aMapHudVewListener = aMapHudViewListener;
    }

    public void setHudViewMode(int i) {
        try {
            this.hudMode = i;
            setCheckBoxAndMirrorImageState(i == 2);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "setHudViewMode(int mode)");
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void showCross(AMapNaviCross aMapNaviCross) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void showLaneInfo(AMapLaneInfo aMapLaneInfo) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void showModeCross(AMapModelCross aMapModelCross) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void updateAimlessModeCongestionInfo(AimLessModeCongestionInfo aimLessModeCongestionInfo) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void updateAimlessModeStatistics(AimLessModeStat aimLessModeStat) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void updateCameraInfo(AMapNaviCameraInfo[] aMapNaviCameraInfoArr) {
        if (this.limitSpeedTextView == null || aMapNaviCameraInfoArr == null || aMapNaviCameraInfoArr.length == 0) {
            return;
        }
        if (!this.mAMapNavi.getNaviSetting().isMonitorCameraEnabled() || this.mAMapNavi.getEngineType() != 0 || aMapNaviCameraInfoArr[0].getCameraSpeed() <= 0) {
            this.limitSpeedTextView.setVisibility(8);
        } else {
            this.limitSpeedTextView.setText(String.valueOf(aMapNaviCameraInfoArr[0].getCameraSpeed()));
            this.limitSpeedTextView.setVisibility(0);
        }
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void updateIntervalCameraInfo(AMapNaviCameraInfo aMapNaviCameraInfo, AMapNaviCameraInfo aMapNaviCameraInfo2, int i) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void OnUpdateTrafficFacility(AMapNaviTrafficFacilityInfo[] aMapNaviTrafficFacilityInfoArr) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onCalculateRouteFailure(AMapCalcRouteResult aMapCalcRouteResult) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onCalculateRouteSuccess(int[] iArr) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void onGetNavigationText(String str) {
    }

    @Override // com.amap.api.navi.AMapNaviListener
    public void showLaneInfo(AMapLaneInfo[] aMapLaneInfoArr, byte[] bArr, byte[] bArr2) {
    }

    public AMapHudView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mWidth = GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH;
        this.mHeight = 800;
        this.hudMode = 1;
        this.isHudMenu = true;
        this.disappearHudHandler = new Handler();
        this.disappearHudTitleRunnable = new Runnable() { // from class: com.amap.api.navi.AMapHudView.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    AMapHudView.this.loadHideHudTitleAnimation();
                } catch (Throwable th) {
                    th.printStackTrace();
                    nv.c(th, "AMapHudView", "disappearHudTitleRunnable");
                }
            }
        };
        this.mOnCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.amap.api.navi.AMapHudView.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                try {
                    if (AMapHudView.this.autonaviHudMirrorImage == null) {
                        return;
                    }
                    if (z) {
                        AMapHudView.this.hudMode = 2;
                    } else {
                        AMapHudView.this.hudMode = 1;
                    }
                    AMapHudView.this.setCheckBoxAndMirrorImageState(z);
                    AMapHudView.this.removeCallbacks();
                    AMapHudView.this.disappearHudHandler.postDelayed(AMapHudView.this.disappearHudTitleRunnable, 2000L);
                } catch (Throwable th) {
                    th.printStackTrace();
                    nv.c(th, "AMapHudView", "mOnCheckedChangeListener");
                }
            }
        };
        this.nextRoadDisTextSpannableStr = null;
        try {
            init(context);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AMapHudView", "AMapHudView(Context context, AttributeSet attrs) ");
        }
    }

    public AMapHudView(Context context) {
        super(context);
        this.mWidth = GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH;
        this.mHeight = 800;
        this.hudMode = 1;
        this.isHudMenu = true;
        this.disappearHudHandler = new Handler();
        this.disappearHudTitleRunnable = new Runnable() { // from class: com.amap.api.navi.AMapHudView.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    AMapHudView.this.loadHideHudTitleAnimation();
                } catch (Throwable th) {
                    th.printStackTrace();
                    nv.c(th, "AMapHudView", "disappearHudTitleRunnable");
                }
            }
        };
        this.mOnCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.amap.api.navi.AMapHudView.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                try {
                    if (AMapHudView.this.autonaviHudMirrorImage == null) {
                        return;
                    }
                    if (z) {
                        AMapHudView.this.hudMode = 2;
                    } else {
                        AMapHudView.this.hudMode = 1;
                    }
                    AMapHudView.this.setCheckBoxAndMirrorImageState(z);
                    AMapHudView.this.removeCallbacks();
                    AMapHudView.this.disappearHudHandler.postDelayed(AMapHudView.this.disappearHudTitleRunnable, 2000L);
                } catch (Throwable th) {
                    th.printStackTrace();
                    nv.c(th, "AMapHudView", "mOnCheckedChangeListener");
                }
            }
        };
        this.nextRoadDisTextSpannableStr = null;
        try {
            init(context);
        } catch (Exception e) {
            e.printStackTrace();
            nv.c(e, "AMapHudView", "AMapHudView(Context context) ");
        }
    }
}
