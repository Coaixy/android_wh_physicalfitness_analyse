package com.amap.api.navi.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.CrossOverlay;
import com.amap.api.maps.model.CrossOverlayOptions;
import com.amap.api.navi.R;
import com.autonavi.base.ae.gmap.gloverlay.AVectorCrossAttr;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapModeCrossOverlay {
    private AVectorCrossAttr attr;
    private CrossOverlay bitmapExtractCross;
    private CrossOverlay crossOverlay;
    private CrossOverlay.GenerateCrossImageListener imageListener = new CrossOverlay.GenerateCrossImageListener() { // from class: com.amap.api.navi.view.AMapModeCrossOverlay.1
        @Override // com.amap.api.maps.model.CrossOverlay.GenerateCrossImageListener
        public final void onGenerateComplete(Bitmap bitmap, int i) {
            if (bitmap == null) {
                return;
            }
            try {
                if (AMapModeCrossOverlay.this.mMainHandler != null) {
                    Message obtain = Message.obtain();
                    obtain.obj = bitmap;
                    obtain.arg1 = i;
                    AMapModeCrossOverlay.this.mMainHandler.sendMessage(obtain);
                }
                if (AMapModeCrossOverlay.this.bitmapExtractCross != null) {
                    AMapModeCrossOverlay.this.bitmapExtractCross.remove();
                    AMapModeCrossOverlay.this.bitmapExtractCross = null;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };
    private AMap mAMap;
    private Context mContext;
    private OnCreateBitmapFinish mCrossImageListener;
    private a mMainHandler;

    public interface OnCreateBitmapFinish {
        void onGenerateComplete(Bitmap bitmap, int i);
    }

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                Bitmap bitmap = (Bitmap) message.obj;
                int i = message.arg1;
                if (AMapModeCrossOverlay.this.mCrossImageListener != null) {
                    AMapModeCrossOverlay.this.mCrossImageListener.onGenerateComplete(bitmap, i);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public AMapModeCrossOverlay(Context context, AMap aMap) {
        this.mAMap = aMap;
        this.mContext = context;
        this.mMainHandler = new a(context.getMainLooper());
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        AVectorCrossAttr aVectorCrossAttr = new AVectorCrossAttr();
        this.attr = aVectorCrossAttr;
        aVectorCrossAttr.stAreaRect = new Rect(0, 0, i, (i * 6) / 11);
        this.attr.stAreaColor = Color.argb(TbsListener.ErrorCode.INCR_UPDATE_FAIL, 95, 95, 95);
        this.attr.stArrowBorderColor = Color.argb(0, 0, 50, 20);
        this.attr.fArrowBorderWidth = hx.a(this.mContext, 22);
        this.attr.fArrowLineWidth = hx.a(this.mContext, 18);
        this.attr.stArrowLineColor = Color.argb(255, 255, 253, 65);
        this.attr.dayMode = true;
    }

    public void createModelCrossBitMap(byte[] bArr, OnCreateBitmapFinish onCreateBitmapFinish) {
        if (onCreateBitmapFinish != null) {
            try {
                this.mCrossImageListener = onCreateBitmapFinish;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        CrossOverlay crossOverlay = this.bitmapExtractCross;
        if (crossOverlay != null) {
            crossOverlay.remove();
        }
        CrossOverlay addCrossOverlay = this.mAMap.addCrossOverlay(new CrossOverlayOptions().setAttribute(this.attr).setRes(BitmapFactory.decodeResource(ib.b(this.mContext), R.drawable.amap_navi_vector3d_arrow_in)));
        this.bitmapExtractCross = addCrossOverlay;
        addCrossOverlay.setGenerateCrossImageListener(this.imageListener);
        this.bitmapExtractCross.setImageMode(true);
        this.bitmapExtractCross.setData(bArr);
    }

    public int getHeight() {
        return this.attr.stAreaRect.bottom;
    }

    public int getWidth() {
        return this.attr.stAreaRect.right;
    }

    public void hideCrossOverlay() {
        CrossOverlay crossOverlay = this.crossOverlay;
        if (crossOverlay != null) {
            crossOverlay.remove();
            this.crossOverlay = null;
        }
    }

    public boolean isDayMode() {
        return this.attr.dayMode;
    }

    public void setCrossOverlayLocation(Rect rect) {
        if (rect != null) {
            this.attr.stAreaRect = rect;
        }
    }

    public void setDayMode(boolean z) {
        this.attr.dayMode = z;
    }

    public void setHeight(int i) {
        this.attr.stAreaRect.bottom = i;
    }

    public void setWidth(int i) {
        this.attr.stAreaRect.right = i;
    }

    public void showCrossOverlay(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            CrossOverlay addCrossOverlay = this.mAMap.addCrossOverlay(new CrossOverlayOptions().setAttribute(this.attr).setRes(BitmapFactory.decodeResource(ib.b(this.mContext), R.drawable.amap_navi_vector3d_arrow_in)));
            this.crossOverlay = addCrossOverlay;
            addCrossOverlay.setData(bArr);
            this.crossOverlay.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
