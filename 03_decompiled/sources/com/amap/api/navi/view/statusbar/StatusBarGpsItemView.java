package com.amap.api.navi.view.statusbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.col.p0003nsl.hc;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class StatusBarGpsItemView extends RelativeLayout {
    private ImageView mIcon;
    private TextView mTxt;

    public StatusBarGpsItemView(Context context) {
        this(context, null);
        init(context);
    }

    public void init(Context context) {
        ib.a(context, R.layout.amap_navi_lbs_gps_view, this);
        this.mIcon = (ImageView) findViewById(R.id.gps_icon);
        this.mTxt = (TextView) findViewById(R.id.gps_txt);
    }

    public void updateGpsStatus(hc hcVar) {
        if (hcVar == hc.STRONG) {
            this.mIcon.setImageResource(R.drawable.status_bar_gps_strong);
            this.mTxt.setText("");
        } else if (hcVar == hc.NETWORK) {
            this.mIcon.setImageResource(R.drawable.status_bar_gps_network);
            this.mTxt.setTextColor(-144849);
            this.mTxt.setText("智能定位");
        } else {
            this.mIcon.setImageResource(R.drawable.status_bar_gps_weak);
            this.mTxt.setTextColor(-238497);
            this.mTxt.setText("卫星信号弱");
        }
    }

    public StatusBarGpsItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        init(context);
    }

    public StatusBarGpsItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }
}
