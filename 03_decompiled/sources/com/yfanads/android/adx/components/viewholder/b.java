package com.yfanads.android.adx.components.viewholder;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.yfanads.android.adx.R;
import com.yfanads.android.adx.components.base.i;
import com.yfanads.android.adx.components.viewholder.b;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class b extends i {
    public final LinearLayout s;
    public final TextView t;
    public final ImageView u;
    public final RelativeLayout v;
    public final FrameLayout w;
    public final ImageView x;
    public final ImageView y;

    public b(View view) {
        super(view);
        this.x = (ImageView) view.findViewById(R.id.iv_reward_dialog_cancel);
        this.y = (ImageView) view.findViewById(R.id.iv_reward_dialog_button);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.fl_reward_dialog_root);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.s = (LinearLayout) view.findViewById(R.id.layout_receive_reward);
        this.t = (TextView) view.findViewById(R.id.tev_receive_reward);
        this.u = (ImageView) view.findViewById(R.id.ad_image);
        this.v = (RelativeLayout) view.findViewById(R.id.ad_image_area);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        YFLog.debug("AdxRewardVideoViewHolder hideRewardDialogView");
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public final void b() {
        YFLog.debug("AdxRewardVideoViewHolder showRewardDialogView");
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        ImageView imageView = this.x;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: ag1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.a(view);
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r1.cte == 1) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.yfanads.android.adx.core.impl.AbstractNativeAd r1, com.yfanads.android.adx.components.template.AdxRewardVideoTemplateData r2) {
        /*
            java.lang.String r1 = r1.getDeepLink()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L14
            com.yfanads.android.model.TemplateConf r1 = r2.conf
            if (r1 == 0) goto L14
            int r1 = r1.cte
            r2 = 1
            if (r1 != r2) goto L14
            goto L15
        L14:
            r2 = 0
        L15:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "AdxRewardVideoViewHolder needShowRewardDialogView: "
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.yfanads.android.utils.YFLog.debug(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.components.viewholder.b.a(com.yfanads.android.adx.core.impl.AbstractNativeAd, com.yfanads.android.adx.components.template.AdxRewardVideoTemplateData):boolean");
    }
}
