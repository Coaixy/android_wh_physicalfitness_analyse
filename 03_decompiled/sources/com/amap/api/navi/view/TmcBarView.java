package com.amap.api.navi.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.amap.api.col.p0003nsl.fc;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.navi.model.AMapTrafficStatus;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class TmcBarView extends View {
    private static final int DISTANCE_MAX = 50000;
    private static final int DISTANCE_MID = 5000;
    private static final int DISTANCE_MIN = 10;
    private int jamTrafficColor;
    private int mCarHeight;
    private float mCursorPos;
    private float mCursorRatio;
    private ImageView mDefaultTmcBarCarView;
    private Paint mPaint;
    private Path mPath;
    private int mPathHeight;
    private int mRouteTotalLength;
    private final TmcTag mTagCache;
    private List<AMapTrafficStatus> mTmcBarItems;
    private TmcBarListener mTmcBarListener;
    private float[] radiusArray;
    private int slowTrafficColor;
    private int smoothTrafficColor;
    private int unknownTrafficColor;
    private int veryJamTrafficColor;

    public interface TmcBarListener {
        void dismissBottomTag();

        void showBottomTag(TmcTag tmcTag);
    }

    public static class TmcTag {
        public int bgResId;
        public int index;
        public int roadLength;
        public int status;
        public int textColor;
        public int translationY;
        public float viewHeight;
    }

    public TmcBarView(Context context) {
        super(context);
        this.mTagCache = new TmcTag();
        this.mPath = new Path();
        this.radiusArray = new float[8];
        this.mDefaultTmcBarCarView = null;
        this.mCarHeight = 0;
        this.mCursorRatio = 1.0f;
        init();
    }

    private int getColor(int i) {
        if (i == 0) {
            int i2 = this.unknownTrafficColor;
            if (i2 != 0) {
                return i2;
            }
            fc fcVar = fc.UNKNOWN;
            return Color.rgb(fcVar.a(), fcVar.b(), fcVar.c());
        }
        if (i == 1) {
            int i3 = this.smoothTrafficColor;
            if (i3 != 0) {
                return i3;
            }
            fc fcVar2 = fc.UNBLOCK;
            return Color.rgb(fcVar2.a(), fcVar2.b(), fcVar2.c());
        }
        if (i == 2) {
            int i4 = this.slowTrafficColor;
            if (i4 != 0) {
                return i4;
            }
            fc fcVar3 = fc.SLOW;
            return Color.rgb(fcVar3.a(), fcVar3.b(), fcVar3.c());
        }
        if (i == 3) {
            int i5 = this.jamTrafficColor;
            if (i5 != 0) {
                return i5;
            }
            fc fcVar4 = fc.BLOCK;
            return Color.rgb(fcVar4.a(), fcVar4.b(), fcVar4.c());
        }
        if (i != 4) {
            fc fcVar5 = fc.NOTRAFFIC;
            return Color.rgb(fcVar5.a(), fcVar5.b(), fcVar5.c());
        }
        int i6 = this.veryJamTrafficColor;
        if (i6 != 0) {
            return i6;
        }
        fc fcVar6 = fc.GRIDLOCKED;
        return Color.rgb(fcVar6.a(), fcVar6.b(), fcVar6.c());
    }

    private Paint getPaintInColor(int i) {
        if (this.mPaint == null) {
            Paint paint = new Paint();
            this.mPaint = paint;
            paint.setAntiAlias(true);
            this.mPaint.setStyle(Paint.Style.FILL);
        }
        this.mPaint.setColor(i);
        return this.mPaint;
    }

    private void init() {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        try {
            int width = getWidth();
            int height = getHeight();
            int i = height - this.mCarHeight;
            if (this.mCursorRatio > 1.0f) {
                this.mCursorRatio = 1.0f;
            }
            float f = i;
            float f2 = this.mCursorRatio * f;
            this.mCursorPos = f2;
            ImageView imageView = this.mDefaultTmcBarCarView;
            if (imageView != null) {
                imageView.setTranslationY(f2);
                this.mDefaultTmcBarCarView.invalidate();
            }
            if (this.mTmcBarItems == null || height <= 0) {
                return;
            }
            if (this.mPathHeight != height) {
                this.mPath.reset();
                float f3 = width;
                Arrays.fill(this.radiusArray, f3 / 2.0f);
                this.mPath.addRoundRect(new RectF(0.0f, 0.0f, f3, height), this.radiusArray, Path.Direction.CW);
                this.mPathHeight = height;
            }
            canvas.save();
            canvas.clipPath(this.mPath);
            float f4 = (f * 1.0f) / (this.mRouteTotalLength * 1.0f);
            int size = this.mTmcBarItems.size() - 1;
            float f5 = 0.0f;
            while (size >= 0) {
                float round = Math.round(r5.getLength() * f4 * 100.0f) * 0.01f;
                float f6 = f5 + round;
                canvas.drawRect(0.0f, f6 - round, width, f6, getPaintInColor(getColor(this.mTmcBarItems.get(size).getStatus())));
                size--;
                f5 = f6;
            }
            float f7 = i + (this.mCarHeight >> 1);
            if (f5 < f7) {
                canvas.drawRect(0.0f, f5, width, f7, getPaintInColor(getColor(this.mTmcBarItems.get(0).getStatus())));
            }
            float f8 = height;
            float f9 = this.mCursorPos;
            if (f8 > f9) {
                canvas.drawRect(0.0f, f9 + (this.mCarHeight >> 1), width, f8, getPaintInColor(getColor(-1)));
            }
            TmcBarListener tmcBarListener = this.mTmcBarListener;
            if (tmcBarListener != null) {
                tmcBarListener.dismissBottomTag();
            }
            canvas.restore();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setCarView(ImageView imageView) {
        this.mDefaultTmcBarCarView = imageView;
        if (imageView != null) {
            this.mCarHeight = hx.a(getContext(), 20);
        }
    }

    public void setCursorPos(int i) {
        this.mCursorRatio = (i * 1.0f) / (this.mRouteTotalLength * 1.0f);
    }

    public void setData(List<AMapTrafficStatus> list, int i) {
        this.mTmcBarItems = list;
        this.mRouteTotalLength = i;
    }

    public void setJamTrafficColor(int i) {
        this.jamTrafficColor = i;
    }

    public void setSlowTrafficColor(int i) {
        this.slowTrafficColor = i;
    }

    public void setSmoothTrafficColor(int i) {
        this.smoothTrafficColor = i;
    }

    public void setTacBarListener(TmcBarListener tmcBarListener) {
        this.mTmcBarListener = tmcBarListener;
    }

    public void setUnknownTrafficColor(int i) {
        this.unknownTrafficColor = i;
    }

    public void setVeryJamTrafficColor(int i) {
        this.veryJamTrafficColor = i;
    }

    public TmcBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTagCache = new TmcTag();
        this.mPath = new Path();
        this.radiusArray = new float[8];
        this.mDefaultTmcBarCarView = null;
        this.mCarHeight = 0;
        this.mCursorRatio = 1.0f;
        init();
    }

    public TmcBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTagCache = new TmcTag();
        this.mPath = new Path();
        this.radiusArray = new float[8];
        this.mDefaultTmcBarCarView = null;
        this.mCarHeight = 0;
        this.mCursorRatio = 1.0f;
        init();
    }
}
