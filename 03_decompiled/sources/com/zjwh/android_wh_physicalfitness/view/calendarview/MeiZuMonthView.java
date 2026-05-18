package com.zjwh.android_wh_physicalfitness.view.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.MonthView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class MeiZuMonthView extends MonthView {
    private int mPadding;
    private float mRadio;
    private float mSchemeBaseLine;
    private Paint mSchemeBasicPaint;
    private Paint mTextPaint;

    public MeiZuMonthView(Context context) {
        super(context);
        this.mTextPaint = new Paint();
        this.mSchemeBasicPaint = new Paint();
        this.mTextPaint.setTextSize(dipToPx(context, 8.0f));
        this.mTextPaint.setColor(-1);
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setFakeBoldText(true);
        this.mSchemeBasicPaint.setAntiAlias(true);
        this.mSchemeBasicPaint.setStyle(Paint.Style.FILL);
        this.mSchemeBasicPaint.setTextAlign(Paint.Align.CENTER);
        this.mSchemeBasicPaint.setFakeBoldText(true);
        this.mRadio = dipToPx(getContext(), 7.0f);
        this.mPadding = dipToPx(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.mSchemeBasicPaint.getFontMetrics();
        this.mSchemeBaseLine = (this.mRadio - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + dipToPx(getContext(), 1.0f);
    }

    private static int dipToPx(Context context, float dpValue) {
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private float getTextWidth(String text) {
        return this.mTextPaint.measureText(text);
    }

    @Override // com.haibin.calendarview.MonthView
    public void onDrawScheme(Canvas canvas, Calendar calendar, int x, int y) {
        this.mSchemeBasicPaint.setColor(calendar.getSchemeColor());
        int i = this.mItemWidth + x;
        int i2 = this.mPadding;
        float f = this.mRadio;
        canvas.drawCircle((i - i2) - (f / 2.0f), i2 + y + f, f, this.mSchemeBasicPaint);
        canvas.drawText(calendar.getScheme(), (((x + this.mItemWidth) - this.mPadding) - (this.mRadio / 2.0f)) - (getTextWidth(calendar.getScheme()) / 2.0f), y + this.mPadding + this.mSchemeBaseLine, this.mTextPaint);
    }

    @Override // com.haibin.calendarview.MonthView
    public boolean onDrawSelected(Canvas canvas, Calendar calendar, int x, int y, boolean hasScheme) {
        this.mSelectedPaint.setStyle(Paint.Style.FILL);
        int i = this.mPadding;
        canvas.drawRect(x + i, y + i, (x + this.mItemWidth) - i, (y + this.mItemHeight) - i, this.mSelectedPaint);
        return true;
    }

    @Override // com.haibin.calendarview.MonthView
    public void onDrawText(Canvas canvas, Calendar calendar, int x, int y, boolean hasScheme, boolean isSelected) {
        int i = x + (this.mItemWidth / 2);
        int i2 = y - (this.mItemHeight / 6);
        boolean isInRange = isInRange(calendar);
        if (isSelected) {
            float f = i;
            canvas.drawText(String.valueOf(calendar.getDay()), f, this.mTextBaseLine + i2, this.mSelectTextPaint);
            canvas.drawText(calendar.getLunar(), f, this.mTextBaseLine + y + (this.mItemHeight / 10), this.mSelectedLunarTextPaint);
        } else if (hasScheme) {
            float f2 = i;
            canvas.drawText(String.valueOf(calendar.getDay()), f2, this.mTextBaseLine + i2, (calendar.isCurrentMonth() && isInRange) ? this.mSchemeTextPaint : this.mOtherMonthTextPaint);
            canvas.drawText(calendar.getLunar(), f2, this.mTextBaseLine + y + (this.mItemHeight / 10), this.mCurMonthLunarTextPaint);
        } else {
            float f3 = i;
            canvas.drawText(String.valueOf(calendar.getDay()), f3, this.mTextBaseLine + i2, calendar.isCurrentDay() ? this.mCurDayTextPaint : (calendar.isCurrentMonth() && isInRange) ? this.mCurMonthTextPaint : this.mOtherMonthTextPaint);
            canvas.drawText(calendar.getLunar(), f3, this.mTextBaseLine + y + (this.mItemHeight / 10), (calendar.isCurrentDay() && isInRange) ? this.mCurDayLunarTextPaint : calendar.isCurrentMonth() ? this.mCurMonthLunarTextPaint : this.mOtherMonthLunarTextPaint);
        }
    }
}
