package com.amap.api.navi.view;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.col.p0003nsl.gn;
import com.amap.api.col.p0003nsl.hz;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.AMapNavi;
import com.amap.api.navi.R;
import com.amap.api.navi.view.ForbiddenTipView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SuggestPathPopView extends RelativeLayout implements View.OnClickListener {
    public static int TIP_HEIGHT = 108;
    Button cancel;
    Button change;
    TextView detailView;
    Context mContext;
    long newPathid;
    a timeCount;
    ForbiddenTipView.TipVisibleListener tipListener;
    TextView titleView;

    public class a extends CountDownTimer {
        public a(long j) {
            super(j, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            SuggestPathPopView.this.finish();
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }
    }

    public SuggestPathPopView(Context context) {
        super(context);
        this.mContext = null;
        this.newPathid = 0L;
        init(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finish() {
        ForbiddenTipView.TipVisibleListener tipVisibleListener = this.tipListener;
        if (tipVisibleListener != null) {
            tipVisibleListener.onTipHide();
        }
    }

    private void init(Context context) {
        if (context instanceof hz) {
            this.mContext = ((hz) context).getBaseContext();
        } else {
            this.mContext = context;
        }
        ib.a(this.mContext, R.layout.amap_navi_lbs_route_foot_view_suggestpath, this);
        this.titleView = (TextView) findViewById(R.id.navi_sdk_lbs_tv_suggestpath_title);
        this.detailView = (TextView) findViewById(R.id.navi_sdk_lbs_tv_suggestpath_detail);
        this.cancel = (Button) findViewById(R.id.navi_sdk_lbs_tv_suggestpath_cancle);
        this.change = (Button) findViewById(R.id.navi_sdk_lbs_tv_suggestpath_ok);
        this.cancel.setOnClickListener(this);
        this.change.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (view.getId() == 2147479803) {
                finish();
            } else if (view.getId() == 2147479804) {
                if (this.newPathid != 0) {
                    gn.a("composite", "action:suggestChangePath,isChange:1");
                    AMapNavi.getInstance(this.mContext).selectMainPathID(this.newPathid);
                }
                finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setTipListener(ForbiddenTipView.TipVisibleListener tipVisibleListener) {
        this.tipListener = tipVisibleListener;
    }

    public void startTimer(int i) {
        a aVar = this.timeCount;
        if (aVar != null) {
            aVar.cancel();
        }
        a aVar2 = new a(i);
        this.timeCount = aVar2;
        aVar2.start();
    }

    public void updatePathInfo(String str, String str2, long j) {
        this.titleView.setText(str);
        this.detailView.setText(str2);
        this.newPathid = j;
        startTimer(10000);
    }

    public SuggestPathPopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = null;
        this.newPathid = 0L;
        init(context);
    }

    public SuggestPathPopView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = null;
        this.newPathid = 0L;
        init(context);
    }
}
