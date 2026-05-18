package com.amap.api.navi.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;
import com.amap.api.navi.model.AMapTrafficStatus;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class TrafficProgressBar extends FrameLayout {
    private ImageView mDefaultTmcBarCarView;
    private TmcBarView mDefaultTmcBarView;
    private TextView mTmcBarTxt;

    public TrafficProgressBar(Context context) {
        this(context, null);
    }

    private void init() {
        try {
            ib.a(getContext(), R.layout.amap_navi_api_trafficbar, this);
            this.mDefaultTmcBarView = (TmcBarView) findViewById(R.id.navi_sdk_apiTmcBarView);
            this.mDefaultTmcBarCarView = (ImageView) findViewById(R.id.navi_sdk_apiTmcBarCar);
            this.mTmcBarTxt = (TextView) findViewById(R.id.navi_sdk_tmc_bar_txt);
            this.mDefaultTmcBarView.setCarView(this.mDefaultTmcBarCarView);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setJamTrafficColor(int i) {
        try {
            TmcBarView tmcBarView = this.mDefaultTmcBarView;
            if (tmcBarView != null) {
                tmcBarView.setJamTrafficColor(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setSlowTrafficColor(int i) {
        try {
            TmcBarView tmcBarView = this.mDefaultTmcBarView;
            if (tmcBarView != null) {
                tmcBarView.setSlowTrafficColor(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setSmoothTrafficColor(int i) {
        try {
            TmcBarView tmcBarView = this.mDefaultTmcBarView;
            if (tmcBarView != null) {
                tmcBarView.setSmoothTrafficColor(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setUnknownTrafficColor(int i) {
        try {
            TmcBarView tmcBarView = this.mDefaultTmcBarView;
            if (tmcBarView != null) {
                tmcBarView.setUnknownTrafficColor(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setVeryJamTrafficColor(int i) {
        try {
            TmcBarView tmcBarView = this.mDefaultTmcBarView;
            if (tmcBarView != null) {
                tmcBarView.setVeryJamTrafficColor(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void update(int i, int i2, List<AMapTrafficStatus> list) {
        try {
            this.mDefaultTmcBarView.setData(list, i);
            this.mDefaultTmcBarView.setCursorPos(i2);
            this.mDefaultTmcBarView.invalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void updateTmcBarTxtColor(boolean z) {
        this.mTmcBarTxt.setTextColor(ib.b(getContext()).getColor(z ? R.color.amap_navi_white : R.color.amap_navi_black));
    }

    public TrafficProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }
}
