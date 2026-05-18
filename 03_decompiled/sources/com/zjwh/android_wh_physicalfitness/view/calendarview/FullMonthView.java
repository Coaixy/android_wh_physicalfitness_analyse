package com.zjwh.android_wh_physicalfitness.view.calendarview;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.MonthView;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class FullMonthView extends MonthView {
    private Paint mRectPaint;
    private Paint mSchemeBasicPaint;

    public FullMonthView(Context context) {
        super(context);
        this.mRectPaint = new Paint(1);
        this.mSchemeBasicPaint = new Paint();
        this.mRectPaint.setStyle(Paint.Style.STROKE);
        this.mRectPaint.setStrokeWidth(dipToPx(context, 0.5f));
        this.mRectPaint.setColor(-1997541393);
        this.mSchemeBasicPaint.setAntiAlias(true);
        this.mSchemeBasicPaint.setStyle(Paint.Style.FILL);
        this.mSchemeBasicPaint.setTextAlign(Paint.Align.CENTER);
        this.mSchemeBasicPaint.setFakeBoldText(true);
        setLayerType(1, this.mSchemeBasicPaint);
        this.mSelectedPaint.setMaskFilter(new BlurMaskFilter(50.0f, BlurMaskFilter.Blur.SOLID));
    }

    private static int dipToPx(Context context, float dpValue) {
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // com.haibin.calendarview.MonthView
    public void onDrawScheme(Canvas canvas, Calendar calendar, int x, int y) {
        this.mSchemeBasicPaint.setColor(calendar.getSchemeColor());
        List<Calendar.Scheme> schemes = calendar.getSchemes();
        AppExtendKt.log("自定义选中时间" + schemes);
        if (schemes == null || schemes.size() == 0) {
            return;
        }
        int dipToPx = dipToPx(getContext(), 2.0f);
        int i = (y + this.mItemHeight) - (dipToPx * 2);
        int dipToPx2 = dipToPx(getContext(), this.mItemWidth / 10);
        int dipToPx3 = dipToPx(getContext(), 4.0f);
        Iterator<Calendar.Scheme> it = schemes.iterator();
        while (it.hasNext()) {
            this.mSchemePaint.setColor(it.next().getShcemeColor());
            int i2 = this.mItemWidth;
            canvas.drawRect(((x + i2) - dipToPx2) - r4, i - dipToPx3, (x + i2) - r4, i, this.mSchemePaint);
            i = (i - dipToPx) - dipToPx3;
        }
    }

    @Override // com.haibin.calendarview.MonthView
    public boolean onDrawSelected(Canvas canvas, Calendar calendar, int x, int y, boolean hasScheme) {
        canvas.drawRect(x, y, x + this.mItemWidth, y + this.mItemHeight, this.mSelectedPaint);
        return true;
    }

    @Override // com.haibin.calendarview.MonthView
    public void onDrawText(Canvas canvas, Calendar calendar, int x, int y, boolean hasScheme, boolean isSelected) {
        float f = y;
        canvas.drawRect(x, f, this.mItemWidth + x, this.mItemHeight + y, this.mRectPaint);
        int i = x + (this.mItemWidth / 2);
        int i2 = y - (this.mItemHeight / 6);
        boolean isInRange = isInRange(calendar);
        if (isSelected) {
            float f2 = i;
            canvas.drawText(String.valueOf(calendar.getDay()), f2, this.mTextBaseLine + i2, this.mSelectTextPaint);
            canvas.drawText(calendar.getLunar(), f2, this.mTextBaseLine + f + (this.mItemHeight / 10), this.mSelectedLunarTextPaint);
        } else if (hasScheme) {
            float f3 = i;
            canvas.drawText(String.valueOf(calendar.getDay()), f3, this.mTextBaseLine + i2, (calendar.isCurrentMonth() && isInRange) ? this.mSchemeTextPaint : this.mOtherMonthTextPaint);
            canvas.drawText(calendar.getLunar(), f3, this.mTextBaseLine + f + (this.mItemHeight / 10), this.mCurMonthLunarTextPaint);
        } else {
            float f4 = i;
            canvas.drawText(String.valueOf(calendar.getDay()), f4, this.mTextBaseLine + i2, calendar.isCurrentDay() ? this.mCurDayTextPaint : (calendar.isCurrentMonth() && isInRange) ? this.mCurMonthTextPaint : this.mOtherMonthTextPaint);
            canvas.drawText(calendar.getLunar(), f4, this.mTextBaseLine + f + (this.mItemHeight / 10), (calendar.isCurrentDay() && isInRange) ? this.mCurDayLunarTextPaint : calendar.isCurrentMonth() ? this.mCurMonthLunarTextPaint : this.mOtherMonthLunarTextPaint);
        }
    }
}
