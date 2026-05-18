package com.zjwh.android_wh_physicalfitness.view.banner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.zjwh.android_wh_physicalfitness.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CircleIndicator extends View {
    private static final String TAG = "CircleIndicator";
    private int defaultHeight;
    private float indicatorMargin;
    private ShapeHolder movingItem;
    private int normalColor;
    private int selectedColor;
    private int size;
    private List<ShapeHolder> tabItems;

    public class ShapeHolder {
        private Drawable shape;
        private float x = 0.0f;
        private float y = 0.0f;

        public ShapeHolder(Drawable s) {
            this.shape = s;
        }

        public Drawable getShape() {
            return this.shape;
        }

        public float getX() {
            return this.x;
        }

        public float getY() {
            return this.y;
        }

        public void setX(float value) {
            this.x = value;
        }

        public void setY(float value) {
            this.y = value;
        }
    }

    public CircleIndicator(Context context) {
        super(context);
        this.defaultHeight = 0;
        this.size = 0;
        init();
    }

    private void createMovingItem() {
        OvalShape ovalShape = new OvalShape();
        int i = this.defaultHeight;
        ovalShape.resize(i, i);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        this.movingItem = new ShapeHolder(shapeDrawable);
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(ContextCompat.getColor(getContext(), this.selectedColor));
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
    }

    private void createTabItems() {
        for (int i = 0; i < this.size; i++) {
            OvalShape ovalShape = new OvalShape();
            int i2 = this.defaultHeight;
            ovalShape.resize(i2, i2);
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            ShapeHolder shapeHolder = new ShapeHolder(shapeDrawable);
            Paint paint = shapeDrawable.getPaint();
            paint.setColor(ContextCompat.getColor(getContext(), this.normalColor));
            paint.setAntiAlias(true);
            shapeHolder.setX((this.indicatorMargin + this.defaultHeight) * i);
            this.tabItems.add(shapeHolder);
        }
        requestLayout();
    }

    private int dip2px(float dpValue) {
        return (int) ((dpValue * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void drawItem(Canvas canvas, ShapeHolder shapeHolder) {
        canvas.save();
        canvas.translate(shapeHolder.getX(), shapeHolder.getY());
        shapeHolder.getShape().draw(canvas);
        canvas.restore();
    }

    private void init() {
        this.tabItems = new ArrayList();
        this.defaultHeight = dip2px(4.0f);
        this.indicatorMargin = dip2px(4.0f);
        this.normalColor = R.color.color_gray_back;
        this.selectedColor = R.color.sport_green_cyan;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void layoutMovingItem(final int position, final float positionOffset) {
        if (this.size <= 1 || this.movingItem == null || this.tabItems.size() == 0) {
            return;
        }
        int i = position % this.size;
        if (this.tabItems.size() - 1 != i || positionOffset == 0.0f) {
            this.movingItem.setX(this.tabItems.get(i).getX() + ((this.indicatorMargin + this.defaultHeight) * positionOffset));
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), this.defaultHeight, null, 31);
        Iterator<ShapeHolder> it = this.tabItems.iterator();
        while (it.hasNext()) {
            drawItem(canvas, it.next());
        }
        ShapeHolder shapeHolder = this.movingItem;
        if (shapeHolder != null) {
            drawItem(canvas, shapeHolder);
        }
        canvas.restoreToCount(saveLayer);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        float f = this.indicatorMargin;
        int i = this.defaultHeight;
        setMeasuredDimension((int) (((i + f) * this.size) - f), i);
    }

    public void setCircleRadius(int diameter) {
        this.defaultHeight = diameter;
    }

    public void setIndicatorMargin(float indicatorMargin) {
        this.indicatorMargin = indicatorMargin;
    }

    public void setNormalColor(int normalColor) {
        this.normalColor = normalColor;
    }

    public void setSelectedColor(int selectedColor) {
        this.selectedColor = selectedColor;
    }

    public void setViewPager(final ViewPager viewPager, final int size) {
        this.size = size;
        createTabItems();
        createMovingItem();
        viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.view.banner.CircleIndicator.1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                CircleIndicator.this.layoutMovingItem(position, positionOffset);
            }
        });
    }

    public CircleIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.defaultHeight = 0;
        this.size = 0;
        init();
    }

    public CircleIndicator(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.defaultHeight = 0;
        this.size = 0;
        init();
    }
}
