package com.huawei.openalliance.ad.views.dialog;

import android.content.Context;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.huawei.hms.ads.fh;
import com.huawei.openalliance.ad.utils.z;
import com.huawei.openalliance.ad.views.PPSBaseDialogContentView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    public static final int B = 0;
    private static final String C = "PPSDialogUtil";
    public static final float Code = 16.0f;
    public static final int I = 16;
    public static final float V = 6.0f;
    protected static final int Z = 36;

    public static void Code(Context context, int i, ImageView imageView, PPSBaseDialogContentView pPSBaseDialogContentView, int i2) {
        Code(context, i, imageView, pPSBaseDialogContentView, i2, 0);
    }

    public static void Code(Context context, int i, ImageView imageView, PPSBaseDialogContentView pPSBaseDialogContentView, int i2, int i3) {
        int i4;
        int V2;
        int viewWith;
        fh.V(C, "getRealOrientation orientation %s", Integer.valueOf(i));
        if (context == null || pPSBaseDialogContentView == null || imageView == null) {
            fh.I(C, "param is invalid, return");
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) pPSBaseDialogContentView.getLayoutParams();
        int abs = Math.abs((int) imageView.getX());
        int V3 = z.V(context, 36.0f);
        int i5 = (V3 >> 1) + abs;
        double d = V3 * 0.5d;
        int viewWidthPercent = (int) ((i2 * (1.0f - pPSBaseDialogContentView.getViewWidthPercent()) * 0.5d) + z.V(context, 16.0f) + d);
        int viewWidthPercent2 = (int) (((i2 * ((pPSBaseDialogContentView.getViewWidthPercent() * 0.5d) + 0.5d)) - z.V(context, 16.0f)) - d);
        fh.Code(C, "locationX: %s, locationX2: %s", Integer.valueOf(viewWidthPercent), Integer.valueOf(viewWidthPercent2));
        fh.Code(C, "curImgX: %s, curImgWidth: %s, curImgCenter: %s", Integer.valueOf(abs), Integer.valueOf(V3), Integer.valueOf(i5));
        if (1 == i || 9 == i) {
            i4 = i3;
            if (i5 < viewWidthPercent) {
                fh.Code(C, "curImgCenter < locationX");
                layoutParams.removeRule(14);
                pPSBaseDialogContentView.setLayoutParams(layoutParams);
                V2 = abs - z.V(context, 16.0f);
            } else if (i5 <= viewWidthPercent2) {
                fh.Code(C, "locationX =< curImgCenter =< locationX2");
                layoutParams.addRule(14);
                pPSBaseDialogContentView.setLayoutParams(layoutParams);
                return;
            } else {
                fh.Code(C, "curImgCenter > locationX2");
                layoutParams.removeRule(14);
                pPSBaseDialogContentView.setLayoutParams(layoutParams);
                V2 = ((abs + V3) + z.V(context, 16.0f)) - pPSBaseDialogContentView.getViewWith();
                fh.Code(C, "paddingStart: %s", Integer.valueOf(V2));
            }
        } else {
            layoutParams.removeRule(14);
            pPSBaseDialogContentView.setLayoutParams(layoutParams);
            if (i5 < i2 / 3) {
                viewWith = z.V(context, 16.0f);
            } else if (i5 < (i2 * 2) / 3) {
                V2 = i5 - (pPSBaseDialogContentView.getViewWith() >> 1);
                i4 = i3;
            } else {
                abs = abs + V3 + z.V(context, 16.0f);
                viewWith = pPSBaseDialogContentView.getViewWith();
            }
            V2 = abs - viewWith;
            i4 = i3;
        }
        pPSBaseDialogContentView.setPaddingStart(V2 - z.V(context, i4));
    }
}
