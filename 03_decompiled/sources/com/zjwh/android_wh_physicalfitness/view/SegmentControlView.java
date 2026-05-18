package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.viewpager.widget.ViewPager;
import com.zjwh.android_wh_physicalfitness.R;
import java.lang.reflect.Field;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SegmentControlView extends View {
    private static final int COLOR_PRIMARY_NORMAL = -1;
    private static final int COLOR_PRIMARY_SELECTED = -13850209;
    private static final int DEFAULT_COLOR_BACKGROUND_NORMAL = -1;
    private static final int DEFAULT_COLOR_BACKGROUND_SELECTED = -13850209;
    private static final int DEFAULT_COLOR_FRAME = -13850209;
    private static final int DEFAULT_COLOR_TEXT_NORMAL = -13850209;
    private static final int DEFAULT_COLOR_TEXT_SELECTED = -1;
    private static final int DEFAULT_FRAME_CORNER_RADIUS_PX = 0;
    private static final int DEFAULT_FRAME_WIDTH_PX = 2;
    private static final boolean DEFAULT_IS_GRADIENT = false;
    private static final int DEFAULT_SEGMENT_PADDING_HORIZONTAL = 16;
    private static final int DEFAULT_SEGMENT_PADDING_VERTICAL = 12;
    private static final int DEFAULT_SELECTED_INDEX = 0;
    private static final int DEFAULT_TEXT_SIZE_SP = 16;
    private static final float TOUCHED_BACKGROUND_DARK_COEFFICIENT = 0.95f;
    private int curTouchedIndex;
    private int mColorBackgroundNormal;
    private int mColorBackgroundSelected;
    private int mColorFrame;
    private int mColorTextNormal;
    private int mColorTextSelected;
    private int[] mColorTextSelecteds;
    private int mFrameCornerRadius;
    private int mFrameWidth;
    private boolean mIsGradient;
    private OnSegmentChangedListener mOnSegmentChangedListener;
    private int mSegmentPaddingHorizontal;
    private int mSegmentPaddingVertical;
    private int mSelectedIndex;
    private int mTextSize;
    private String[] mTexts;
    private Paint paintBackground;
    private Paint paintFrame;
    private Paint paintText;
    private Path pathFrame;
    private int preTouchedIndex;
    private RectF rectF;
    private RectF rectFArc;
    private float textCenterYOffset;
    private float unitWidth;
    private ViewPager viewPager;
    private int viewPagerPosition;
    private float viewPagerPositionOffset;

    public class InternalViewPagerListener implements ViewPager.OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            if (SegmentControlView.this.mIsGradient) {
                SegmentControlView.this.mSelectedIndex = position;
                SegmentControlView.this.viewPagerPosition = position;
                SegmentControlView.this.viewPagerPositionOffset = positionOffset;
                SegmentControlView.this.invalidate();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            if (SegmentControlView.this.mIsGradient) {
                return;
            }
            SegmentControlView.this.setSelectedIndex(position);
        }

        private InternalViewPagerListener() {
        }
    }

    public interface OnSegmentChangedListener {
        void onSegmentChanged(int newSelectedIndex);
    }

    public SegmentControlView(Context context) {
        super(context);
        this.mTexts = null;
        this.mColorBackgroundSelected = -13850209;
        this.mColorBackgroundNormal = -1;
        this.mColorTextSelected = -1;
        this.mColorTextNormal = -13850209;
        this.mColorFrame = -13850209;
        this.mFrameWidth = 2;
        this.mFrameCornerRadius = 0;
        this.mTextSize = 0;
        this.mSelectedIndex = 0;
        this.mSegmentPaddingHorizontal = 16;
        this.mSegmentPaddingVertical = 12;
        this.mIsGradient = false;
        this.unitWidth = 0.0f;
        this.preTouchedIndex = -1;
        this.curTouchedIndex = -1;
        this.viewPagerPosition = -1;
        this.viewPagerPositionOffset = 0.0f;
        init();
    }

    private void assertTextsValid(String[] texts) {
        if (texts == null || texts.length < 2) {
            throw new IllegalArgumentException("SegmentControlView's content text array'length should larger than 1");
        }
    }

    private boolean checkIfEqual(String[] a2, String[] b) {
        if (a2 == null && b == null) {
            return true;
        }
        if (a2 == null || b == null || a2.length != b.length) {
            return false;
        }
        for (int i = 0; i < a2.length; i++) {
            String str = a2[i];
            if (!(str == null && b[i] == null) && (str == null || !str.equals(b[i]))) {
                return false;
            }
        }
        return true;
    }

    private boolean checkViewPagerOnPageChangeListener(ViewPager viewPager) {
        Field declaredField;
        if (viewPager == null) {
            return false;
        }
        try {
            declaredField = ViewPager.class.getDeclaredField("mOnPageChangeListener");
        } catch (Exception unused) {
        }
        if (declaredField == null) {
            return false;
        }
        declaredField.setAccessible(true);
        Object obj = declaredField.get(viewPager);
        if (obj != null) {
            if (obj instanceof InternalViewPagerListener) {
                return true;
            }
        }
        return false;
    }

    private String[] convertCharSequenceToString(CharSequence[] csArray) {
        if (csArray == null) {
            return null;
        }
        String[] strArr = new String[csArray.length];
        for (int i = 0; i < csArray.length; i++) {
            strArr[i] = csArray[i].toString();
        }
        return strArr;
    }

    private void drawBackgroundAndFrameAndText(Canvas canvas) {
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.mTexts.length; i3++) {
            float f = i3;
            float f2 = this.rectF.left + (this.unitWidth * f);
            this.pathFrame.reset();
            if (i3 == 0) {
                Path path = this.pathFrame;
                RectF rectF = this.rectF;
                path.moveTo(rectF.left, rectF.top + this.mFrameCornerRadius);
                RectF rectF2 = this.rectFArc;
                RectF rectF3 = this.rectF;
                rectF2.offsetTo(rectF3.left, rectF3.top);
                this.pathFrame.arcTo(this.rectFArc, 180.0f, 90.0f);
                Path path2 = this.pathFrame;
                RectF rectF4 = this.rectF;
                path2.lineTo(rectF4.left + this.unitWidth, rectF4.top);
                Path path3 = this.pathFrame;
                RectF rectF5 = this.rectF;
                path3.lineTo(rectF5.left + this.unitWidth, rectF5.bottom);
                Path path4 = this.pathFrame;
                RectF rectF6 = this.rectF;
                path4.lineTo(rectF6.left + this.mFrameCornerRadius, rectF6.bottom);
                RectF rectF7 = this.rectFArc;
                RectF rectF8 = this.rectF;
                rectF7.offsetTo(rectF8.left, rectF8.bottom - (this.mFrameCornerRadius * 2));
                this.pathFrame.arcTo(this.rectFArc, 90.0f, 90.0f);
            } else if (i3 == this.mTexts.length - 1) {
                Path path5 = this.pathFrame;
                RectF rectF9 = this.rectF;
                path5.moveTo(rectF9.left + (this.unitWidth * f), rectF9.top);
                Path path6 = this.pathFrame;
                RectF rectF10 = this.rectF;
                path6.lineTo(rectF10.right - this.mFrameCornerRadius, rectF10.top);
                RectF rectF11 = this.rectFArc;
                RectF rectF12 = this.rectF;
                rectF11.offsetTo(rectF12.right - (this.mFrameCornerRadius * 2), rectF12.top);
                this.pathFrame.arcTo(this.rectFArc, 270.0f, 90.0f);
                Path path7 = this.pathFrame;
                RectF rectF13 = this.rectF;
                path7.lineTo(rectF13.right, rectF13.bottom - this.mFrameCornerRadius);
                RectF rectF14 = this.rectFArc;
                RectF rectF15 = this.rectF;
                float f3 = rectF15.right;
                int i4 = this.mFrameCornerRadius;
                rectF14.offsetTo(f3 - (i4 * 2), rectF15.bottom - (i4 * 2));
                this.pathFrame.arcTo(this.rectFArc, 0.0f, 90.0f);
                Path path8 = this.pathFrame;
                RectF rectF16 = this.rectF;
                path8.lineTo(rectF16.left + (f * this.unitWidth), rectF16.bottom);
            } else {
                this.pathFrame.moveTo(f2, this.rectF.top);
                this.pathFrame.lineTo(this.unitWidth + f2, this.rectF.top);
                this.pathFrame.lineTo(this.unitWidth + f2, this.rectF.bottom);
                this.pathFrame.lineTo(f2, this.rectF.bottom);
            }
            this.pathFrame.close();
            boolean z = this.mIsGradient;
            if (!z) {
                if (i3 == this.mSelectedIndex) {
                    i = this.mColorBackgroundSelected;
                    i2 = this.mColorTextSelected;
                } else {
                    i = this.mColorBackgroundNormal;
                    i2 = this.mColorTextNormal;
                }
            }
            if (z) {
                float f4 = this.viewPagerPositionOffset;
                if (f4 != 0.0f) {
                    int i5 = this.viewPagerPosition;
                    if (i3 == i5) {
                        i = getEvaluateColor(f4, this.mColorBackgroundSelected, this.mColorBackgroundNormal);
                        i2 = getEvaluateColor(this.viewPagerPositionOffset, this.mColorTextSelected, this.mColorTextNormal);
                    } else if (i3 == i5 + 1) {
                        i = getEvaluateColor(f4, this.mColorBackgroundNormal, this.mColorBackgroundSelected);
                        i2 = getEvaluateColor(this.viewPagerPositionOffset, this.mColorTextNormal, this.mColorTextSelected);
                    } else {
                        i = this.mColorBackgroundNormal;
                        i2 = this.mColorTextNormal;
                    }
                } else if (i3 == this.mSelectedIndex) {
                    i = this.mColorBackgroundSelected;
                    i2 = this.mColorTextSelected;
                    int[] iArr = this.mColorTextSelecteds;
                    if (iArr != null) {
                        i2 = iArr[i3];
                    }
                } else {
                    i = this.mColorBackgroundNormal;
                    i2 = this.mColorTextNormal;
                }
            }
            this.paintBackground.setColor(i);
            if (this.curTouchedIndex == i3) {
                this.paintBackground.setColor(getDarkColor(i, 0.95f));
            }
            canvas.drawPath(this.pathFrame, this.paintBackground);
            canvas.drawPath(this.pathFrame, this.paintFrame);
            this.paintText.setColor(i2);
            canvas.drawText(this.mTexts[i3], f2 + (this.unitWidth / 2.0f), this.rectF.centerY() + this.textCenterYOffset, this.paintText);
        }
    }

    private int getDarkColor(int color, float darkCoefficient) {
        return ((int) ((color & 255) * darkCoefficient)) | ((((-16777216) & color) >>> 24) << 24) | (((int) (((16711680 & color) >>> 16) * darkCoefficient)) << 16) | (((int) (((65280 & color) >>> 8) * darkCoefficient)) << 8);
    }

    private int getEvaluateColor(float fraction, int startColor, int endColor) {
        int i = (startColor & (-16777216)) >>> 24;
        int i2 = (startColor & 16711680) >>> 16;
        int i3 = (startColor & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >>> 8;
        return ((int) ((startColor & 255) + (((endColor & 255) - r9) * fraction))) | (((int) (i + (((((-16777216) & endColor) >>> 24) - i) * fraction))) << 24) | (((int) (i2 + ((((16711680 & endColor) >>> 16) - i2) * fraction))) << 16) | (((int) (i3 + ((((65280 & endColor) >>> 8) - i3) * fraction))) << 8);
    }

    private int getMaxHeightOfTextArray(String[] array, Paint paint) {
        if (array == null) {
            return 0;
        }
        int i = 0;
        for (String str : array) {
            if (str != null) {
                i = Math.max(getTextHeight(str, paint), i);
            }
        }
        return i;
    }

    private int getMaxWidthOfTextArray(String[] array, Paint paint) {
        if (array == null) {
            return 0;
        }
        int i = 0;
        for (String str : array) {
            if (str != null) {
                i = Math.max(getTextWidth(str, paint), i);
            }
        }
        return i;
    }

    private float getTextCenterYOffset(Paint.FontMetrics fontMetrics) {
        if (fontMetrics == null) {
            return 0.0f;
        }
        return Math.abs(fontMetrics.top + fontMetrics.bottom) / 2.0f;
    }

    private int getTextHeight(String text, Paint paint) {
        if (TextUtils.isEmpty(text)) {
            return -1;
        }
        Rect rect = new Rect();
        paint.getTextBounds(text, 0, text.length(), rect);
        return rect.height();
    }

    private int getTextWidth(String text, Paint paint) {
        if (TextUtils.isEmpty(text)) {
            return -1;
        }
        return (int) (paint.measureText(text) + 0.5f);
    }

    private int getTouchedIndex(float x, float y) {
        if (!this.rectF.contains(x, y)) {
            return -1;
        }
        for (int i = 0; i < this.mTexts.length; i++) {
            float f = this.rectF.left;
            float f2 = this.unitWidth;
            if ((i * f2) + f <= x && x < f + ((i + 1) * f2)) {
                return i;
            }
        }
        return -1;
    }

    private void init() {
        this.rectF = new RectF();
        this.rectFArc = new RectF();
        this.pathFrame = new Path();
        if (this.mTextSize == 0) {
            this.mTextSize = sp2px(getContext(), 16.0f);
        }
        Paint paint = new Paint();
        this.paintText = paint;
        paint.setAntiAlias(true);
        this.paintText.setTextAlign(Paint.Align.CENTER);
        this.paintText.setTextSize(this.mTextSize);
        Paint paint2 = new Paint();
        this.paintBackground = paint2;
        paint2.setAntiAlias(true);
        this.paintBackground.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.paintFrame = paint3;
        paint3.setAntiAlias(true);
        this.paintFrame.setStyle(Paint.Style.STROKE);
        this.paintFrame.setStrokeWidth(this.mFrameWidth);
        this.paintFrame.setColor(this.mColorFrame);
        this.textCenterYOffset = getTextCenterYOffset(this.paintText.getFontMetrics());
        setClickable(true);
    }

    private void initAttr(Context context, AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.SegmentControlView);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == R.styleable.SegmentControlView_scv_BackgroundSelectedColor) {
                this.mColorBackgroundSelected = obtainStyledAttributes.getColor(index, -13850209);
            } else if (index == R.styleable.SegmentControlView_scv_BackgroundNormalColor) {
                this.mColorBackgroundNormal = obtainStyledAttributes.getColor(index, -1);
            } else if (index == R.styleable.SegmentControlView_scv_TextSelectedColor) {
                this.mColorTextSelected = obtainStyledAttributes.getColor(index, -1);
            } else if (index == R.styleable.SegmentControlView_scv_TextNormalColor) {
                this.mColorTextNormal = obtainStyledAttributes.getColor(index, -13850209);
            } else if (index == R.styleable.SegmentControlView_scv_FrameColor) {
                this.mColorFrame = obtainStyledAttributes.getColor(index, -13850209);
            } else if (index == R.styleable.SegmentControlView_scv_TextSize) {
                this.mTextSize = obtainStyledAttributes.getDimensionPixelSize(index, sp2px(getContext(), 16.0f));
            } else if (index == R.styleable.SegmentControlView_scv_TextArray) {
                this.mTexts = convertCharSequenceToString(obtainStyledAttributes.getTextArray(index));
            } else if (index == R.styleable.SegmentControlView_scv_FrameWidth) {
                this.mFrameWidth = obtainStyledAttributes.getDimensionPixelSize(index, 2);
            } else if (index == R.styleable.SegmentControlView_scv_FrameCornerRadius) {
                this.mFrameCornerRadius = obtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == R.styleable.SegmentControlView_scv_SelectedIndex) {
                this.mSelectedIndex = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == R.styleable.SegmentControlView_scv_SegmentPaddingHorizontal) {
                this.mSegmentPaddingHorizontal = obtainStyledAttributes.getDimensionPixelSize(index, 16);
            } else if (index == R.styleable.SegmentControlView_scv_SegmentPaddingVertical) {
                this.mSegmentPaddingVertical = obtainStyledAttributes.getDimensionPixelSize(index, 12);
            } else if (index == R.styleable.SegmentControlView_scv_Gradient) {
                this.mIsGradient = obtainStyledAttributes.getBoolean(index, false);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private boolean isStringArrayEmpty(String[] array) {
        return array == null || array.length == 0;
    }

    private int measureHeight(int measureSpec, Paint paint) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == 1073741824) {
            return size;
        }
        int maxHeightOfTextArray = getMaxHeightOfTextArray(this.mTexts, paint) + (this.mSegmentPaddingVertical * 2) + (this.mFrameWidth * 2);
        int i = this.mFrameCornerRadius;
        if (maxHeightOfTextArray < i * 2) {
            maxHeightOfTextArray = i * 2;
        }
        int paddingTop = getPaddingTop() + getPaddingBottom() + maxHeightOfTextArray;
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    private int measureWidth(int measureSpec, Paint paint) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == 1073741824) {
            return size;
        }
        int maxWidthOfTextArray = (getMaxWidthOfTextArray(this.mTexts, paint) + (this.mSegmentPaddingHorizontal * 2) + (this.mFrameWidth * 2)) * this.mTexts.length;
        int i = this.mFrameCornerRadius;
        if (maxWidthOfTextArray < i * 2) {
            maxWidthOfTextArray = i * 2;
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight() + maxWidthOfTextArray;
        return mode == Integer.MIN_VALUE ? Math.min(paddingLeft, size) : paddingLeft;
    }

    private static int sp2px(Context context, float spValue) {
        return (int) ((spValue * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public int getCount() {
        String[] strArr = this.mTexts;
        if (strArr == null) {
            return 0;
        }
        return strArr.length;
    }

    public boolean getGradient() {
        return this.mIsGradient;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isStringArrayEmpty(this.mTexts)) {
            return;
        }
        drawBackgroundAndFrameAndText(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(measureWidth(widthMeasureSpec, this.paintText), measureHeight(heightMeasureSpec, this.paintText));
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.rectF.left = getPaddingLeft();
        this.rectF.top = getPaddingTop();
        this.rectF.right = w - getPaddingRight();
        this.rectF.bottom = h - getPaddingBottom();
        float ceil = (float) Math.ceil(this.mFrameWidth / 2);
        this.rectF.inset(ceil, ceil);
        String[] strArr = this.mTexts;
        if (strArr != null && strArr.length > 0) {
            this.unitWidth = this.rectF.width() / this.mTexts.length;
        }
        RectF rectF = this.rectFArc;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        int i = this.mFrameCornerRadius;
        rectF.right = i * 2;
        rectF.bottom = i * 2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.preTouchedIndex = this.curTouchedIndex;
        int action = event.getAction();
        if (action == 0) {
            int touchedIndex = getTouchedIndex(event.getX(), event.getY());
            this.curTouchedIndex = touchedIndex;
            if (this.preTouchedIndex != touchedIndex) {
                invalidate();
            }
        } else if (action == 1) {
            int touchedIndex2 = getTouchedIndex(event.getX(), event.getY());
            this.curTouchedIndex = touchedIndex2;
            if (touchedIndex2 != -1) {
                OnSegmentChangedListener onSegmentChangedListener = this.mOnSegmentChangedListener;
                if (onSegmentChangedListener != null && this.mSelectedIndex != touchedIndex2) {
                    onSegmentChangedListener.onSegmentChanged(touchedIndex2);
                }
                this.mSelectedIndex = this.curTouchedIndex;
            }
            this.curTouchedIndex = -1;
            if (!this.mIsGradient || !checkViewPagerOnPageChangeListener(this.viewPager)) {
                invalidate();
            }
        } else if (action == 2) {
            int touchedIndex3 = getTouchedIndex(event.getX(), event.getY());
            this.curTouchedIndex = touchedIndex3;
            if (this.preTouchedIndex != touchedIndex3) {
                invalidate();
            }
        } else if (action == 3) {
            this.curTouchedIndex = -1;
            invalidate();
        }
        return super.onTouchEvent(event);
    }

    public void setBackgroundColor(int backgroundColorNormal, int backgroundColorSelected) {
        this.mColorBackgroundNormal = backgroundColorNormal;
        this.mColorBackgroundSelected = backgroundColorSelected;
        invalidate();
    }

    public void setFrameColor(int frameColor) {
        this.mColorFrame = frameColor;
        invalidate();
    }

    public void setFrameWidth(int frameWidth) {
        this.mFrameWidth = frameWidth;
        requestLayout();
        invalidate();
    }

    public void setGradient(boolean gradient) {
        if (this.mIsGradient != gradient) {
            this.mIsGradient = gradient;
        }
    }

    public void setOnSegmentChangedListener(OnSegmentChangedListener listener) {
        this.mOnSegmentChangedListener = listener;
    }

    public void setSelectedIndex(int selectedIndex) {
        if (this.mSelectedIndex != selectedIndex) {
            this.mSelectedIndex = selectedIndex;
            OnSegmentChangedListener onSegmentChangedListener = this.mOnSegmentChangedListener;
            if (onSegmentChangedListener != null) {
                onSegmentChangedListener.onSegmentChanged(selectedIndex);
            }
            if (this.mIsGradient && checkViewPagerOnPageChangeListener(this.viewPager)) {
                return;
            }
            invalidate();
        }
    }

    public void setTextColor(int textColorNormal, int textColorSelected) {
        this.mColorTextNormal = textColorNormal;
        this.mColorTextSelected = textColorSelected;
        invalidate();
    }

    public void setTextColors(int[] textColorSelecteds) {
        this.mColorTextSelecteds = textColorSelecteds;
        invalidate();
    }

    public void setTextSize(int textSize) {
        if (this.mTextSize != textSize) {
            this.mTextSize = textSize;
            this.paintText.setTextSize(textSize);
            this.textCenterYOffset = getTextCenterYOffset(this.paintText.getFontMetrics());
            requestLayout();
            invalidate();
        }
    }

    public void setTexts(String[] texts) {
        assertTextsValid(texts);
        if (texts == null || texts.length < 2) {
            throw new IllegalArgumentException("SegmentControlView's content text array'length should larger than 1");
        }
        if (checkIfEqual(this.mTexts, texts)) {
            return;
        }
        this.mTexts = texts;
        this.unitWidth = this.rectF.width() / texts.length;
        requestLayout();
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.viewPager = viewPager;
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(new InternalViewPagerListener());
        }
    }

    public void update() {
        invalidate();
    }

    public SegmentControlView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTexts = null;
        this.mColorBackgroundSelected = -13850209;
        this.mColorBackgroundNormal = -1;
        this.mColorTextSelected = -1;
        this.mColorTextNormal = -13850209;
        this.mColorFrame = -13850209;
        this.mFrameWidth = 2;
        this.mFrameCornerRadius = 0;
        this.mTextSize = 0;
        this.mSelectedIndex = 0;
        this.mSegmentPaddingHorizontal = 16;
        this.mSegmentPaddingVertical = 12;
        this.mIsGradient = false;
        this.unitWidth = 0.0f;
        this.preTouchedIndex = -1;
        this.curTouchedIndex = -1;
        this.viewPagerPosition = -1;
        this.viewPagerPositionOffset = 0.0f;
        initAttr(context, attrs);
        init();
    }

    public SegmentControlView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mTexts = null;
        this.mColorBackgroundSelected = -13850209;
        this.mColorBackgroundNormal = -1;
        this.mColorTextSelected = -1;
        this.mColorTextNormal = -13850209;
        this.mColorFrame = -13850209;
        this.mFrameWidth = 2;
        this.mFrameCornerRadius = 0;
        this.mTextSize = 0;
        this.mSelectedIndex = 0;
        this.mSegmentPaddingHorizontal = 16;
        this.mSegmentPaddingVertical = 12;
        this.mIsGradient = false;
        this.unitWidth = 0.0f;
        this.preTouchedIndex = -1;
        this.curTouchedIndex = -1;
        this.viewPagerPosition = -1;
        this.viewPagerPositionOffset = 0.0f;
        initAttr(context, attrs);
        init();
    }
}
