package com.amap.api.navi.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class NextTurnTipView extends ImageView {
    public static int[] defaultIconTypes = {R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou2, R.drawable.amap_navi_lbs_sou3, R.drawable.amap_navi_lbs_sou4, R.drawable.amap_navi_lbs_sou5, R.drawable.amap_navi_lbs_sou6, R.drawable.amap_navi_lbs_sou7, R.drawable.amap_navi_lbs_sou8, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou10, R.drawable.amap_navi_lbs_sou11, R.drawable.amap_navi_lbs_sou12, R.drawable.amap_navi_lbs_sou13, R.drawable.amap_navi_lbs_sou14, R.drawable.amap_navi_lbs_sou15, R.drawable.amap_navi_lbs_sou16, R.drawable.amap_navi_lbs_sou17, R.drawable.amap_navi_lbs_sou18, R.drawable.amap_navi_lbs_sou7, R.drawable.amap_navi_lbs_sou20, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_travel_29, R.drawable.amap_navi_lbs_travel_30, R.drawable.amap_navi_lbs_travel_31, R.drawable.amap_navi_lbs_travel_32, R.drawable.amap_navi_lbs_travel_33, R.drawable.amap_navi_lbs_travel_34, R.drawable.amap_navi_lbs_travel_35, R.drawable.amap_navi_lbs_travel_36, R.drawable.amap_navi_lbs_travel_37, R.drawable.amap_navi_lbs_travel_38, R.drawable.amap_navi_lbs_travel_39, R.drawable.amap_navi_lbs_travel_40, R.drawable.amap_navi_lbs_travel_41, R.drawable.amap_navi_lbs_travel_42, R.drawable.amap_navi_lbs_travel_43, R.drawable.amap_navi_lbs_travel_44, R.drawable.amap_navi_lbs_travel_45, R.drawable.amap_navi_lbs_travel_46, R.drawable.amap_navi_lbs_travel_47, R.drawable.amap_navi_lbs_travel_48, R.drawable.amap_navi_lbs_travel_49, R.drawable.amap_navi_lbs_travel_50, R.drawable.amap_navi_lbs_travel_51, R.drawable.amap_navi_lbs_travel_52, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_sou9, R.drawable.amap_navi_lbs_travel_65, R.drawable.amap_navi_lbs_travel_66};
    private int[] customIconTypeDrawables;
    private Resources customRes;
    private long mLastIconType;
    private Bitmap nextTurnBitmap;

    public NextTurnTipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLastIconType = -1L;
    }

    public int[] getCustomIconTypeDrawables() {
        return this.customIconTypeDrawables;
    }

    public Resources getCustomResources() {
        return this.customRes;
    }

    public void recycleResource() {
        try {
            Bitmap bitmap = this.nextTurnBitmap;
            if (bitmap != null) {
                bitmap.recycle();
                this.nextTurnBitmap = null;
            }
            this.mLastIconType = -1L;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setCustomIconTypes(Resources resources, int[] iArr) {
        if (resources == null || iArr == null) {
            return;
        }
        try {
            this.customRes = resources;
            int[] iArr2 = new int[iArr.length + 2];
            this.customIconTypeDrawables = iArr2;
            System.arraycopy(iArr, 0, iArr2, 2, iArr.length);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setIconBitmap(Bitmap bitmap) {
        this.mLastIconType = -1L;
        setImageBitmap(bitmap);
    }

    public void setIconType(int i) {
        Resources resources;
        try {
            if (this.mLastIconType == i) {
                return;
            }
            if (i >= defaultIconTypes.length) {
                i = 9;
            }
            recycleResource();
            int[] iArr = this.customIconTypeDrawables;
            if (iArr == null || (resources = this.customRes) == null || i > iArr.length) {
                this.nextTurnBitmap = BitmapFactory.decodeResource(ib.b(getContext()), defaultIconTypes[i]);
            } else {
                this.nextTurnBitmap = BitmapFactory.decodeResource(resources, iArr[i]);
            }
            setImageBitmap(this.nextTurnBitmap);
            this.mLastIconType = i;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public NextTurnTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastIconType = -1L;
    }

    public NextTurnTipView(Context context) {
        super(context);
        this.mLastIconType = -1L;
    }
}
