package com.byazt.rj;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.jm.eb;
import com.byazt.ka.TTRatingBar;
import com.byazt.ka.TTRoundRectImageView;
import com.byazt.od.st;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.byazt.va.ix;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

@st(st = {0, 1, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 1376})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DownloadItemView extends FrameLayout {
    public DownloadItemView(Context context) {
        super(context);
    }

    public void st(zw zwVar) {
        String valueOf;
        if (zwVar == null) {
            return;
        }
        Context context = getContext();
        addView(eb.vr(context));
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView) findViewById(2114387793);
        TextView textView = (TextView) findViewById(2114387875);
        TextView textView2 = (TextView) findViewById(2114387637);
        TextView textView3 = (TextView) findViewById(2114387830);
        TextView textView4 = (TextView) findViewById(2114387630);
        TTRatingBar tTRatingBar = (TTRatingBar) findViewById(2114387609);
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            tTRatingBar.setStarFillNum(4);
            tTRatingBar.setStarImageWidth(tp.l(context, 12.0f));
            tTRatingBar.setStarImageHeight(tp.l(context, 12.0f));
            tTRatingBar.setStarImagePadding(tp.l(context, 4.0f));
            tTRatingBar.st();
        }
        if (textView4 != null) {
            int re = zwVar.iv() != null ? zwVar.iv().re() : 6870;
            String st = i.st(context, "tt_comment_num");
            if (re > 10000) {
                valueOf = (re / 10000) + "万";
            } else {
                valueOf = String.valueOf(re);
            }
            textView4.setText(String.format(st, valueOf));
        }
        if (tTRoundRectImageView != null) {
            mp nx = zwVar.nx();
            if (nx == null || TextUtils.isEmpty(nx.st())) {
                i.st(context, "tt_ad_logo_small", (ImageView) tTRoundRectImageView);
            } else {
                ix.st(nx).to(tTRoundRectImageView);
            }
        }
        if (textView != null) {
            textView.setText(uh.g(zwVar));
        }
        if (textView2 != null) {
            textView2.setText(uh.jf(zwVar));
        }
        if (textView3 != null) {
            textView3.setText(TextUtils.isEmpty(zwVar.vf()) ? zwVar.hb() != 4 ? "查看详情" : "立即下载" : zwVar.vf());
        }
    }
}
