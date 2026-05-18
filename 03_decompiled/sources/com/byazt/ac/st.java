package com.byazt.ac;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.byazt.hd.i;
import com.byazt.ka.TTProgressBar;
import com.byazt.r.ix;
import com.byazt.sq.eb;
import com.byazt.sq.k;
import com.byazt.sq.re;
import com.byazt.sts.LayoutVideoDetail;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.EnumSet;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends k {
    public st(Context context, ViewGroup viewGroup, zw zwVar, String str, boolean z, boolean z2, boolean z3) {
        super(context, viewGroup, zwVar, str, z, z2, z3);
    }

    @Override // com.byazt.sq.k
    public re st(Context context, EnumSet<ix.st> enumSet) {
        View st = this.sl ? st(context) : new LayoutVideoDetail(context);
        if (st == null) {
            return null;
        }
        return this.sl ? new re(context, st, true, enumSet, this.re, this, ut(), null) : new eb(context, st, true, enumSet, this.re, this, false);
    }

    private View st(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(2114387714);
        relativeLayout.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout2.setId(2114387900);
        relativeLayout2.setBackgroundColor(0);
        relativeLayout2.setGravity(17);
        relativeLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(relativeLayout2);
        TTProgressBar tTProgressBar = new TTProgressBar(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        tTProgressBar.setId(2114387631);
        layoutParams2.addRule(13, -1);
        tTProgressBar.setLayoutParams(layoutParams2);
        tTProgressBar.setIndeterminateDrawable(i.l(context, "tt_video_loading_progress_bar"));
        relativeLayout2.addView(tTProgressBar);
        return relativeLayout;
    }
}
