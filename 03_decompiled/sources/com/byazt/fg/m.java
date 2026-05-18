package com.byazt.fg;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.hd.wy;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.DynamicLottieView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import com.tencent.connect.common.Constants;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m implements mi<ViewGroup> {
    public final FrameLayout ix;
    public final DynamicLottieView st;

    public m(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar, String str, String str2) {
        DynamicLottieView dynamicLottieView = new DynamicLottieView(context);
        this.st = dynamicLottieView;
        dynamicLottieView.setAnimationsLoop(true);
        dynamicLottieView.setOnlyLoadNetImage(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.ix = frameLayout;
        frameLayout.addView(dynamicLottieView, new FrameLayout.LayoutParams(-2, -2));
        double d = miVar.d();
        d = d == 0.0d ? 1.0d : d;
        double o = miVar.o();
        double d2 = o != 0.0d ? o : 1.0d;
        if (Constants.VIA_REPORT_TYPE_CHAT_AIO.equals(str2)) {
            dynamicLottieView.setImageLottieTosPath(TextUtils.isEmpty(str) ? "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/swiper_up_star.json" : str);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.byazt.qh.dm.st(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) com.byazt.qh.dm.st(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        if (!BaseWrapper.ENTER_ID_SYSTEM_HELPER.equals(str2)) {
            dynamicLottieView.setImageLottieTosPath(str);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (dynamicBaseWidget.getDynamicWidth() * 0.32d * d), (int) (dynamicBaseWidget.getDynamicWidth() * 0.32d * d2));
            layoutParams2.gravity = 17;
            frameLayout.setLayoutParams(layoutParams2);
            return;
        }
        dynamicLottieView.setImageLottieTosPath(TextUtils.isEmpty(str) ? "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/brush_mask.json" : str);
        st(context, frameLayout, miVar);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.byazt.qh.dm.st(context, miVar.oj() > 0 ? miVar.oj() : com.byazt.xf.k.st() ? 0 : 120);
        frameLayout.setLayoutParams(layoutParams3);
        frameLayout.setClipChildren(false);
    }

    private void st(Context context, FrameLayout frameLayout, com.byazt.ft.mi miVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -wy.st(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(context.getString(i.ix(context, "tt_splash_brush_mask_title")));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, wy.st(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText(context.getString(i.ix(context, "tt_splash_brush_mask_hint")));
        if (miVar != null && !TextUtils.isEmpty(miVar.ja())) {
            textView2.setText(miVar.ja());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    @Override // com.byazt.fg.mi
    public void ix() {
        try {
            this.st.mi();
            ViewParent parent = this.ix.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.ix);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.fg.mi
    public ViewGroup l() {
        return this.ix;
    }

    @Override // com.byazt.fg.mi
    public void st() {
        DynamicLottieView dynamicLottieView = this.st;
        if (dynamicLottieView != null) {
            dynamicLottieView.lg();
        }
    }
}
