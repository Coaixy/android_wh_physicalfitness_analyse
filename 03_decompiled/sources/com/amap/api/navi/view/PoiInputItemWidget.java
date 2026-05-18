package com.amap.api.navi.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;
import com.amap.api.navi.model.NaviPoi;
import com.amap.api.navi.view.PoiInputSearchWidget;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class PoiInputItemWidget extends RelativeLayout implements View.OnClickListener {
    public static final int SWITCH_ANIMATION_DOWN = 1;
    public static final int SWITCH_ANIMATION_UP = 0;
    public static final int TYPE_DEST = 1;
    public static final int TYPE_MIDDLE = 2;
    public static final int TYPE_START = 0;
    private int animDuration;
    private Callback mCallback;
    private ImageView mDeleteIV;
    private NaviPoi mPoi;
    private TextView mPoiTV;
    private Resources mResources;
    private int mType;
    private TextView mTypeTV;
    public int middle_index;

    public interface Callback {
        void onAddMid();

        void onBack();

        void onClick(PoiInputItemWidget poiInputItemWidget);

        void onDelete(PoiInputItemWidget poiInputItemWidget);
    }

    public PoiInputItemWidget(Context context) {
        super(context);
        this.middle_index = -1;
        this.animDuration = 150;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void down2Mid(View view, PoiInputSearchWidget.AnimationListenerAdapter animationListenerAdapter) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, getHeight(), 0.0f);
        translateAnimation.setDuration(this.animDuration);
        translateAnimation.setAnimationListener(animationListenerAdapter);
        view.startAnimation(translateAnimation);
    }

    private String getHintStr(int i) {
        return i == 0 ? "请输入起点" : "请输入终点";
    }

    private String getTypeStr(int i) {
        return i != 0 ? i != 1 ? "" : this.mResources.getString(R.string.amap_navi_poi_input_type_dest) : this.mResources.getString(R.string.amap_navi_poi_input_type_start);
    }

    private void init() {
        ib.a(getContext(), R.layout.amap_navi_lbs_widget_poi_input_item, this);
        Resources b = ib.b(getContext());
        this.mResources = b;
        setBackgroundDrawable(b.getDrawable(R.drawable.amap_navi_shape));
        this.mTypeTV = (TextView) findViewById(R.id.navi_sdk_type_tv);
        this.mDeleteIV = (ImageView) findViewById(R.id.navi_sdk_delete_iv);
        this.mPoiTV = (TextView) findViewById(R.id.navi_sdk_poi_name_tv);
        this.mTypeTV.setOnClickListener(this);
        this.mPoiTV.setOnClickListener(this);
        this.mDeleteIV.setOnClickListener(this);
    }

    private void mid2Down(View view, PoiInputSearchWidget.AnimationListenerAdapter animationListenerAdapter) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, getHeight());
        translateAnimation.setDuration(this.animDuration);
        translateAnimation.setAnimationListener(animationListenerAdapter);
        view.startAnimation(translateAnimation);
    }

    private void mid2Up(View view, PoiInputSearchWidget.AnimationListenerAdapter animationListenerAdapter) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -getHeight());
        translateAnimation.setDuration(this.animDuration);
        translateAnimation.setAnimationListener(animationListenerAdapter);
        view.startAnimation(translateAnimation);
    }

    private void setPoiForMid(NaviPoi naviPoi) {
        if (naviPoi != null) {
            this.mPoiTV.setText(naviPoi.getName());
            return;
        }
        this.mPoiTV.setText("");
        if (this.middle_index < 0) {
            this.mPoiTV.setHint(this.mResources.getString(R.string.amap_navi_poi_input_mid_hint));
            return;
        }
        this.mPoiTV.setHint(this.mResources.getString(R.string.amap_navi_poi_input_mid_hint) + (this.middle_index + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up2Mid(View view, PoiInputSearchWidget.AnimationListenerAdapter animationListenerAdapter) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -getHeight(), 0.0f);
        translateAnimation.setDuration(this.animDuration);
        translateAnimation.setAnimationListener(animationListenerAdapter);
        view.startAnimation(translateAnimation);
    }

    public NaviPoi getPoi() {
        return this.mPoi;
    }

    public int getType() {
        return this.mType;
    }

    public void initUI(int i, NaviPoi naviPoi) {
        this.mType = i;
        this.mPoi = naviPoi;
        if (i == 2) {
            this.mDeleteIV.setVisibility(0);
            this.mTypeTV.setVisibility(8);
            setPoiForMid(naviPoi);
            return;
        }
        this.mDeleteIV.setVisibility(8);
        this.mTypeTV.setVisibility(0);
        this.mTypeTV.setText(getTypeStr(i));
        if (naviPoi != null && !TextUtils.isEmpty(naviPoi.getName())) {
            this.mPoiTV.setText(naviPoi.getName());
        } else {
            this.mPoiTV.setText("");
            this.mPoiTV.setHint(getHintStr(i));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Callback callback;
        try {
            int id = view.getId();
            if (id != 2147479838 && id != 2147479840) {
                if (id != 2147479839 || (callback = this.mCallback) == null) {
                    return;
                }
                callback.onDelete(this);
                return;
            }
            Callback callback2 = this.mCallback;
            if (callback2 != null) {
                callback2.onClick(this);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setCallback(Callback callback) {
        this.mCallback = callback;
    }

    public void setPoi(NaviPoi naviPoi) {
        initUI(this.mType, naviPoi);
    }

    public void setViaIndex(int i) {
        if (this.mType == 2 && this.mPoi == null) {
            if (i <= 0) {
                this.mPoiTV.setHint(this.mResources.getString(R.string.amap_navi_poi_input_mid_hint));
                return;
            }
            this.mPoiTV.setHint(this.mResources.getString(R.string.amap_navi_poi_input_mid_hint) + i);
        }
    }

    public void switchAnim(int i, final Runnable runnable) {
        final TextView textView = this.mPoiTV;
        if (i == 0) {
            mid2Up(textView, new PoiInputSearchWidget.AnimationListenerAdapter() { // from class: com.amap.api.navi.view.PoiInputItemWidget.1
                @Override // com.amap.api.navi.view.PoiInputSearchWidget.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    PoiInputItemWidget.this.post(runnable);
                    PoiInputItemWidget.this.up2Mid(textView, null);
                }
            });
        } else {
            if (i != 1) {
                return;
            }
            mid2Down(textView, new PoiInputSearchWidget.AnimationListenerAdapter() { // from class: com.amap.api.navi.view.PoiInputItemWidget.2
                @Override // com.amap.api.navi.view.PoiInputSearchWidget.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    PoiInputItemWidget.this.post(runnable);
                    PoiInputItemWidget.this.down2Mid(textView, null);
                }
            });
        }
    }

    public PoiInputItemWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.middle_index = -1;
        this.animDuration = 150;
        init();
    }

    public PoiInputItemWidget(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.middle_index = -1;
        this.animDuration = 150;
        init();
    }
}
