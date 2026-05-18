package com.byazt.aji;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.tmb.au;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class i {
    public int dm;
    public String eb;
    public int ix;
    public int k;
    public List<com.byazt.tmb.e> l;
    public NativeExpressView lg;
    public boolean mi = true;
    public List<com.byazt.lr.l<View>> re;
    public double st;

    public i(zw zwVar, JSONObject jSONObject, NativeExpressView nativeExpressView) {
        com.byazt.tmb.e st;
        this.k = -1;
        this.dm = -1;
        this.lg = nativeExpressView;
        this.dm = uh.st(zwVar);
        if (jSONObject != null) {
            this.st = jSONObject.optDouble("slide_threshold", 0.0d);
            this.ix = jSONObject.optInt(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, 30);
            this.k = jSONObject.optInt("type", -1);
            this.eb = jSONObject.optString("rgb_color");
            JSONArray optJSONArray = jSONObject.optJSONArray("rects");
            if (optJSONArray != null) {
                this.l = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null && (st = com.byazt.tmb.e.st(optJSONObject)) != null) {
                        this.l.add(st);
                    }
                }
            }
        }
        List<com.byazt.tmb.e> list = this.l;
        com.byazt.hd.ax.st("xdy", "priority:" + this.dm + " dirction:" + this.ix + " type:" + this.k + " hold:" + this.st + " size:" + (list != null ? list.size() : 0));
    }

    public void ix() {
        this.lg.q();
    }

    public void k() {
        this.mi = false;
    }

    public boolean l() {
        return this.mi;
    }

    public void st(NativeExpressView nativeExpressView) {
        if (this.l != null) {
            Context context = nativeExpressView.getContext();
            for (com.byazt.tmb.e eVar : this.l) {
                View siteGestureView = new SiteGestureView(context, new au(this.k, this.st, this.ix, this.dm), this);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(tp.l(context, (float) eVar.l), tp.l(context, (float) eVar.k));
                layoutParams.leftMargin = tp.l(context, (float) eVar.st);
                layoutParams.topMargin = tp.l(context, (float) eVar.ix);
                try {
                    if (!TextUtils.isEmpty(this.eb) && com.byazt.hd.ax.l()) {
                        siteGestureView.setBackgroundColor(Color.parseColor(this.eb));
                    }
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                }
                nativeExpressView.addView(siteGestureView, layoutParams);
                com.byazt.hd.ax.st("xdy", "(" + eVar.st + "," + eVar.ix + "," + eVar.l + "," + eVar.k + ")");
            }
        }
    }

    public boolean st() {
        View lg;
        List<com.byazt.lr.l<View>> list = this.re;
        if (list == null || list.size() == 0) {
            return false;
        }
        for (com.byazt.lr.l<View> lVar : this.re) {
            if (lVar != null && (lg = lVar.lg()) != null && lg.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public void st(List<com.byazt.lr.l<View>> list) {
        this.re = list;
    }

    public void st(MotionEvent motionEvent) {
        this.lg.st(motionEvent);
    }

    public void st(View view, int i, com.byazt.xf.l lVar, au auVar) {
        NativeExpressView nativeExpressView = this.lg;
        if (nativeExpressView != null) {
            nativeExpressView.st(view, i, lVar, auVar);
        }
    }
}
