package com.amap.api.navi.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;
import com.amap.api.navi.model.NaviPoi;
import com.amap.api.navi.view.PoiInputItemWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class PoiInputSearchWidget extends RelativeLayout implements View.OnClickListener {
    public static final int DEF_ANIMATION_DURATION = 150;
    private AtomicBoolean isChooseMid;
    private AtomicBoolean isInAnim;
    private AtomicBoolean isInCalRoute;
    private View mAddBtn;
    private View mBackBtn;
    private Callback mCallback;
    private PoiInputItemWidget mDestInputWidget;
    private NaviPoi mDestPoi;
    private View mFinishChooseMidBtn;
    private PoiInputItemWidget.Callback mInputItemCallback;
    private int mMaxMidNum;
    private ArrayList<PoiInputItemWidget> mMidInputWidgets;
    private LinearLayout mMidItemWidgetGroup;
    private ArrayList<NaviPoi> mMidPois;
    private PoiInputResWidget mPoiInputResWidget;
    private Resources mResources;
    private PoiInputItemWidget mStartInputWidget;
    private NaviPoi mStartPoi;
    private View mSwitchBtn;

    public static class AnimationListenerAdapter implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public interface Callback {
        void onBack();

        void onClick(int i, int i2, NaviPoi naviPoi);

        void onDelete(int i, NaviPoi naviPoi);

        void onFinishChooseMid();

        void onStartChooseMid();

        boolean onSwitch();

        void onSwitchFail();
    }

    public PoiInputSearchWidget(Context context) {
        super(context);
        this.mMidInputWidgets = new ArrayList<>();
        this.mMidPois = new ArrayList<>();
        this.mMaxMidNum = 3;
        this.mInputItemCallback = new PoiInputItemWidget.Callback() { // from class: com.amap.api.navi.view.PoiInputSearchWidget.1
            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onAddMid() {
                if (PoiInputSearchWidget.this.isInAnim.get()) {
                    return;
                }
                PoiInputSearchWidget.this.appendMidInputWidget(null, true);
            }

            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onBack() {
                if (PoiInputSearchWidget.this.mCallback != null) {
                    PoiInputSearchWidget.this.mCallback.onBack();
                }
            }

            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onClick(PoiInputItemWidget poiInputItemWidget) {
                try {
                    if (PoiInputSearchWidget.this.mCallback != null) {
                        PoiInputSearchWidget.this.mCallback.onClick(poiInputItemWidget.getType(), poiInputItemWidget.getType() == 2 ? PoiInputSearchWidget.this.mMidInputWidgets.indexOf(poiInputItemWidget) : -1, poiInputItemWidget.getPoi());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onDelete(PoiInputItemWidget poiInputItemWidget) {
                int indexOf;
                if (!PoiInputSearchWidget.this.isInAnim.get() && (indexOf = PoiInputSearchWidget.this.mMidInputWidgets.indexOf(poiInputItemWidget)) >= 0) {
                    if (PoiInputSearchWidget.this.mCallback != null) {
                        PoiInputSearchWidget.this.mCallback.onDelete(indexOf, (NaviPoi) PoiInputSearchWidget.this.mMidPois.get(indexOf));
                    }
                    PoiInputSearchWidget.this.mMidPois.remove(indexOf);
                    PoiInputSearchWidget poiInputSearchWidget = PoiInputSearchWidget.this;
                    poiInputSearchWidget.applyRemoveAnim((PoiInputItemWidget) poiInputSearchWidget.mMidInputWidgets.get(indexOf), indexOf);
                    PoiInputSearchWidget.this.mMidInputWidgets.remove(indexOf);
                    PoiInputSearchWidget.this.checkMidInputHintPosAndAddBtn();
                }
            }
        };
        this.isChooseMid = new AtomicBoolean(false);
        this.isInCalRoute = new AtomicBoolean(false);
        this.isInAnim = new AtomicBoolean(false);
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void appendMidInputWidget(NaviPoi naviPoi, boolean z) {
        PoiInputItemWidget poiInputItemWidget = new PoiInputItemWidget(getContext());
        poiInputItemWidget.initUI(2, naviPoi);
        poiInputItemWidget.setCallback(this.mInputItemCallback);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) this.mResources.getDimension(R.dimen.amap_navi_search_input_widget_height));
        layoutParams.setMargins(0, (int) this.mResources.getDimension(R.dimen.amap_navi_search_input_item_margin_v), 0, 0);
        this.mMidInputWidgets.add(poiInputItemWidget);
        this.mMidPois.add(naviPoi);
        this.mMidItemWidgetGroup.addView(poiInputItemWidget, layoutParams);
        if (z) {
            applyAddAnim(poiInputItemWidget, this.mMidInputWidgets.size() == this.mMaxMidNum);
        }
        checkMidInputHintPosAndAddBtn();
    }

    private void applyAddAnim(PoiInputItemWidget poiInputItemWidget, boolean z) {
        this.isInAnim.set(true);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(150L);
        alphaAnimation.setStartOffset(150L);
        poiInputItemWidget.setAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new AnimationListenerAdapter() { // from class: com.amap.api.navi.view.PoiInputSearchWidget.2
            @Override // com.amap.api.navi.view.PoiInputSearchWidget.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                PoiInputSearchWidget.this.isInAnim.set(false);
            }
        });
        Animation createTransDownAnim = createTransDownAnim(-getInputWidgetHeightWithMargin());
        this.mDestInputWidget.setAnimation(createTransDownAnim);
        this.mFinishChooseMidBtn.setAnimation(createTransDownAnim);
        this.mSwitchBtn.setAnimation(createTransDownAnimForSwitchBtn());
        if (z) {
            return;
        }
        this.mAddBtn.setAnimation(createTransDownAnim);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyRemoveAnim(final PoiInputItemWidget poiInputItemWidget, int i) {
        this.isInAnim.set(true);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(150L);
        alphaAnimation.setFillAfter(true);
        poiInputItemWidget.startAnimation(alphaAnimation);
        Animation createTransUpAnim = createTransUpAnim();
        this.mDestInputWidget.startAnimation(createTransUpAnim);
        this.mFinishChooseMidBtn.startAnimation(createTransUpAnim());
        this.mAddBtn.startAnimation(createTransUpAnim());
        this.mSwitchBtn.startAnimation(createTransUpAnimForSwitchBtn());
        for (int i2 = i + 1; i2 < this.mMidInputWidgets.size(); i2++) {
            this.mMidInputWidgets.get(i2).setAnimation(createTransUpAnim());
        }
        createTransUpAnim.setAnimationListener(new AnimationListenerAdapter() { // from class: com.amap.api.navi.view.PoiInputSearchWidget.3
            @Override // com.amap.api.navi.view.PoiInputSearchWidget.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                PoiInputSearchWidget.this.mMidItemWidgetGroup.postDelayed(new Runnable() { // from class: com.amap.api.navi.view.PoiInputSearchWidget.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            PoiInputSearchWidget.this.isInAnim.set(false);
                            PoiInputSearchWidget.this.mMidItemWidgetGroup.removeView(poiInputItemWidget);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }, 0L);
            }
        });
    }

    private void applySwitchAnim() {
        Callback callback = this.mCallback;
        if (callback == null || callback.onSwitch()) {
            this.isInAnim.set(true);
            if (this.mPoiInputResWidget.getVisibility() == 0) {
                applySwitchData();
                this.mPoiInputResWidget.setPoi(this.mStartPoi, this.mDestPoi, this.mMidPois);
                return;
            }
            this.mStartInputWidget.switchAnim(1, new Runnable() { // from class: com.amap.api.navi.view.PoiInputSearchWidget.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        PoiInputSearchWidget.this.applySwitchData();
                    } catch (Throwable unused) {
                    }
                }
            });
            this.mDestInputWidget.switchAnim(0, null);
            for (int i = 0; i < this.mMidInputWidgets.size(); i++) {
                int size = (this.mMidInputWidgets.size() - 1) - i;
                if (size != i) {
                    if (i < size) {
                        this.mMidInputWidgets.get(i).switchAnim(1, null);
                    } else {
                        this.mMidInputWidgets.get(i).switchAnim(0, null);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applySwitchData() {
        this.mStartInputWidget.setPoi(this.mDestPoi);
        this.mDestInputWidget.setPoi(this.mStartPoi);
        NaviPoi naviPoi = this.mStartPoi;
        this.mStartPoi = this.mDestPoi;
        this.mDestPoi = naviPoi;
        ArrayList<NaviPoi> arrayList = new ArrayList<>();
        for (int i = 0; i < this.mMidInputWidgets.size(); i++) {
            this.mMidInputWidgets.get(i).setPoi(this.mMidPois.get((r4.size() - 1) - i));
            arrayList.add(this.mMidPois.get((r3.size() - 1) - i));
        }
        checkMidInputHintPos();
        this.mMidPois = arrayList;
        this.isInAnim.set(false);
    }

    private void changePoiInputWidgets(boolean z) {
        this.mStartInputWidget.setVisibility(z ? 0 : 8);
        this.mDestInputWidget.setVisibility(z ? 0 : 8);
        ArrayList<PoiInputItemWidget> arrayList = new ArrayList<>();
        ArrayList<NaviPoi> arrayList2 = new ArrayList<>();
        for (int i = 0; i < this.mMidInputWidgets.size(); i++) {
            if (this.mMidPois.get(i) == null) {
                this.mMidItemWidgetGroup.removeView(this.mMidInputWidgets.get(i));
            } else {
                arrayList2.add(this.mMidPois.get(i));
                arrayList.add(this.mMidInputWidgets.get(i));
                this.mMidInputWidgets.get(i).setVisibility(z ? 0 : 8);
            }
        }
        this.mMidInputWidgets = arrayList;
        this.mMidPois = arrayList2;
    }

    private void checkAddBtnVisible() {
        if (this.mMidInputWidgets.size() >= this.mMaxMidNum) {
            this.mAddBtn.setVisibility(8);
        } else {
            this.mAddBtn.setVisibility(0);
        }
    }

    private void checkIsToShowChooseRes() {
        Iterator<NaviPoi> it = this.mMidPois.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() != null) {
                i++;
            }
        }
        if (i <= 0) {
            this.mAddBtn.setVisibility(0);
            changePoiInputWidgets(true);
        } else {
            this.mPoiInputResWidget.setVisibility(0);
            this.mPoiInputResWidget.setPoi(this.mStartPoi, this.mDestPoi, this.mMidPois);
            this.mAddBtn.setVisibility(8);
            changePoiInputWidgets(false);
        }
    }

    private void checkMidInputHintPos() {
        int i = 0;
        if (this.mMidInputWidgets.size() <= 1) {
            if (this.mMidInputWidgets.size() == 1) {
                this.mMidInputWidgets.get(0).setViaIndex(-1);
            }
        } else {
            while (i < this.mMidInputWidgets.size()) {
                PoiInputItemWidget poiInputItemWidget = this.mMidInputWidgets.get(i);
                i++;
                poiInputItemWidget.setViaIndex(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkMidInputHintPosAndAddBtn() {
        checkMidInputHintPos();
        checkAddBtnVisible();
    }

    private Animation createTransDownAnim(float f) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, f, 0.0f);
        translateAnimation.setDuration(150L);
        return translateAnimation;
    }

    private Animation createTransDownAnimForSwitchBtn() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (-getInputWidgetHeightWithMargin()) / 2.0f, 0.0f);
        translateAnimation.setDuration(150L);
        return translateAnimation;
    }

    private Animation createTransUpAnim() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -getInputWidgetHeightWithMargin());
        translateAnimation.setDuration(150L);
        translateAnimation.setStartOffset(150L);
        return translateAnimation;
    }

    private Animation createTransUpAnimForSwitchBtn() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, (-getInputWidgetHeightWithMargin()) / 2.0f);
        translateAnimation.setDuration(150L);
        translateAnimation.setStartOffset(150L);
        return translateAnimation;
    }

    private PoiInputItemWidget findInputItemWidget(int i, int i2) {
        if (i == 0) {
            return this.mStartInputWidget;
        }
        if (i == 1) {
            return this.mDestInputWidget;
        }
        if (i != 2 || i2 < 0 || i2 >= this.mMidInputWidgets.size()) {
            return null;
        }
        PoiInputItemWidget poiInputItemWidget = this.mMidInputWidgets.get(i2);
        if (this.mMidInputWidgets.size() > 1) {
            poiInputItemWidget.middle_index = i2;
        } else {
            poiInputItemWidget.middle_index = -1;
        }
        return poiInputItemWidget;
    }

    private float getInputWidgetHeightWithMargin() {
        int height = this.mDestInputWidget.getHeight();
        float dimension = this.mResources.getDimension(R.dimen.amap_navi_search_input_item_margin_v);
        try {
            dimension = ((RelativeLayout.LayoutParams) this.mDestInputWidget.getLayoutParams()).topMargin;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return height + dimension;
    }

    private void init() {
        ib.a(getContext(), R.layout.amap_navi_lbs_widget_poi_input_search, this);
        this.mResources = ib.b(getContext());
        this.mStartInputWidget = (PoiInputItemWidget) findViewById(R.id.navi_sdk_poi_input_start);
        this.mDestInputWidget = (PoiInputItemWidget) findViewById(R.id.navi_sdk_poi_input_dest);
        this.mMidItemWidgetGroup = (LinearLayout) findViewById(R.id.navi_sdk_poi_input_mids);
        this.mFinishChooseMidBtn = findViewById(R.id.navi_sdk_finish_choose_mid_btn);
        this.mPoiInputResWidget = (PoiInputResWidget) findViewById(R.id.navi_sdk_poi_input_res_widget);
        this.mBackBtn = findViewById(R.id.navi_sdk_rl_iv_back);
        this.mAddBtn = findViewById(R.id.navi_sdk_rl_iv_add);
        this.mSwitchBtn = findViewById(R.id.navi_sdk_rl_iv_switch);
        this.mBackBtn.setOnClickListener(this);
        this.mAddBtn.setOnClickListener(this);
        this.mSwitchBtn.setOnClickListener(this);
        this.mFinishChooseMidBtn.setOnClickListener(this);
        this.mPoiInputResWidget.setOnClickListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public void initUI(NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list, int i) {
        this.mStartPoi = naviPoi;
        this.mDestPoi = naviPoi2;
        this.mStartInputWidget.initUI(0, naviPoi);
        this.mDestInputWidget.initUI(1, this.mDestPoi);
        this.mStartInputWidget.setCallback(this.mInputItemCallback);
        this.mDestInputWidget.setCallback(this.mInputItemCallback);
        this.mMidInputWidgets.clear();
        Iterator<NaviPoi> it = list.iterator();
        while (it.hasNext()) {
            appendMidInputWidget(it.next(), false);
        }
        checkIsToShowChooseRes();
        this.mMaxMidNum = i;
    }

    public boolean isAllInputItemsFilled() {
        if (this.mStartPoi == null || this.mDestPoi == null) {
            return false;
        }
        Iterator<NaviPoi> it = this.mMidPois.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    public boolean isFinishBtnVisible() {
        return this.mFinishChooseMidBtn.getVisibility() == 0;
    }

    public void isInRouteCal(boolean z) {
        this.isInCalRoute.set(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (this.isInAnim.get()) {
                return;
            }
            int id = view.getId();
            if (id == 2147479831) {
                Callback callback = this.mCallback;
                if (callback != null) {
                    callback.onBack();
                    return;
                }
                return;
            }
            if (id == 2147479848) {
                appendMidInputWidget(null, true);
                if (this.mFinishChooseMidBtn.getVisibility() != 0) {
                    this.mFinishChooseMidBtn.setVisibility(0);
                }
                if (this.mCallback == null || this.isChooseMid.get()) {
                    return;
                }
                this.mCallback.onStartChooseMid();
                this.isChooseMid.set(true);
                return;
            }
            if (id == 2147479849) {
                setShowChooseRes();
                Callback callback2 = this.mCallback;
                if (callback2 != null) {
                    callback2.onFinishChooseMid();
                    return;
                }
                return;
            }
            if (id == 2147479847) {
                if (!this.isInCalRoute.get()) {
                    applySwitchAnim();
                    return;
                }
                Callback callback3 = this.mCallback;
                if (callback3 != null) {
                    callback3.onSwitchFail();
                    return;
                }
                return;
            }
            if (id == 2147479844) {
                this.mFinishChooseMidBtn.setVisibility(0);
                Callback callback4 = this.mCallback;
                if (callback4 != null) {
                    callback4.onStartChooseMid();
                    this.isChooseMid.set(false);
                }
                this.mPoiInputResWidget.setVisibility(8);
                changePoiInputWidgets(true);
                checkAddBtnVisible();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setCallback(Callback callback) {
        this.mCallback = callback;
    }

    public void setPoi(int i, int i2, NaviPoi naviPoi) {
        PoiInputItemWidget findInputItemWidget = findInputItemWidget(i, i2);
        if (findInputItemWidget == null) {
            return;
        }
        findInputItemWidget.setPoi(naviPoi);
        if (i == 0) {
            this.mStartPoi = naviPoi;
        } else if (i == 1) {
            this.mDestPoi = naviPoi;
        } else {
            this.mMidPois.set(i2, naviPoi);
        }
    }

    public void setShowChooseRes() {
        if (this.mFinishChooseMidBtn.getVisibility() != 8) {
            this.mFinishChooseMidBtn.setVisibility(8);
        }
        if (this.mCallback != null) {
            this.isChooseMid.set(false);
        }
        checkIsToShowChooseRes();
    }

    public PoiInputSearchWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMidInputWidgets = new ArrayList<>();
        this.mMidPois = new ArrayList<>();
        this.mMaxMidNum = 3;
        this.mInputItemCallback = new PoiInputItemWidget.Callback() { // from class: com.amap.api.navi.view.PoiInputSearchWidget.1
            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onAddMid() {
                if (PoiInputSearchWidget.this.isInAnim.get()) {
                    return;
                }
                PoiInputSearchWidget.this.appendMidInputWidget(null, true);
            }

            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onBack() {
                if (PoiInputSearchWidget.this.mCallback != null) {
                    PoiInputSearchWidget.this.mCallback.onBack();
                }
            }

            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onClick(PoiInputItemWidget poiInputItemWidget) {
                try {
                    if (PoiInputSearchWidget.this.mCallback != null) {
                        PoiInputSearchWidget.this.mCallback.onClick(poiInputItemWidget.getType(), poiInputItemWidget.getType() == 2 ? PoiInputSearchWidget.this.mMidInputWidgets.indexOf(poiInputItemWidget) : -1, poiInputItemWidget.getPoi());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onDelete(PoiInputItemWidget poiInputItemWidget) {
                int indexOf;
                if (!PoiInputSearchWidget.this.isInAnim.get() && (indexOf = PoiInputSearchWidget.this.mMidInputWidgets.indexOf(poiInputItemWidget)) >= 0) {
                    if (PoiInputSearchWidget.this.mCallback != null) {
                        PoiInputSearchWidget.this.mCallback.onDelete(indexOf, (NaviPoi) PoiInputSearchWidget.this.mMidPois.get(indexOf));
                    }
                    PoiInputSearchWidget.this.mMidPois.remove(indexOf);
                    PoiInputSearchWidget poiInputSearchWidget = PoiInputSearchWidget.this;
                    poiInputSearchWidget.applyRemoveAnim((PoiInputItemWidget) poiInputSearchWidget.mMidInputWidgets.get(indexOf), indexOf);
                    PoiInputSearchWidget.this.mMidInputWidgets.remove(indexOf);
                    PoiInputSearchWidget.this.checkMidInputHintPosAndAddBtn();
                }
            }
        };
        this.isChooseMid = new AtomicBoolean(false);
        this.isInCalRoute = new AtomicBoolean(false);
        this.isInAnim = new AtomicBoolean(false);
        init();
    }

    public PoiInputSearchWidget(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMidInputWidgets = new ArrayList<>();
        this.mMidPois = new ArrayList<>();
        this.mMaxMidNum = 3;
        this.mInputItemCallback = new PoiInputItemWidget.Callback() { // from class: com.amap.api.navi.view.PoiInputSearchWidget.1
            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onAddMid() {
                if (PoiInputSearchWidget.this.isInAnim.get()) {
                    return;
                }
                PoiInputSearchWidget.this.appendMidInputWidget(null, true);
            }

            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onBack() {
                if (PoiInputSearchWidget.this.mCallback != null) {
                    PoiInputSearchWidget.this.mCallback.onBack();
                }
            }

            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onClick(PoiInputItemWidget poiInputItemWidget) {
                try {
                    if (PoiInputSearchWidget.this.mCallback != null) {
                        PoiInputSearchWidget.this.mCallback.onClick(poiInputItemWidget.getType(), poiInputItemWidget.getType() == 2 ? PoiInputSearchWidget.this.mMidInputWidgets.indexOf(poiInputItemWidget) : -1, poiInputItemWidget.getPoi());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.amap.api.navi.view.PoiInputItemWidget.Callback
            public final void onDelete(PoiInputItemWidget poiInputItemWidget) {
                int indexOf;
                if (!PoiInputSearchWidget.this.isInAnim.get() && (indexOf = PoiInputSearchWidget.this.mMidInputWidgets.indexOf(poiInputItemWidget)) >= 0) {
                    if (PoiInputSearchWidget.this.mCallback != null) {
                        PoiInputSearchWidget.this.mCallback.onDelete(indexOf, (NaviPoi) PoiInputSearchWidget.this.mMidPois.get(indexOf));
                    }
                    PoiInputSearchWidget.this.mMidPois.remove(indexOf);
                    PoiInputSearchWidget poiInputSearchWidget = PoiInputSearchWidget.this;
                    poiInputSearchWidget.applyRemoveAnim((PoiInputItemWidget) poiInputSearchWidget.mMidInputWidgets.get(indexOf), indexOf);
                    PoiInputSearchWidget.this.mMidInputWidgets.remove(indexOf);
                    PoiInputSearchWidget.this.checkMidInputHintPosAndAddBtn();
                }
            }
        };
        this.isChooseMid = new AtomicBoolean(false);
        this.isInCalRoute = new AtomicBoolean(false);
        this.isInAnim = new AtomicBoolean(false);
        init();
    }
}
