package se.emilsjolander.stickylistheaders;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class WrapperView extends ViewGroup {
    Drawable mDivider;
    int mDividerHeight;
    View mHeader;
    View mItem;
    int mItemTop;

    public WrapperView(Context c) {
        super(c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.mHeader != null || this.mDivider == null || this.mItem.getVisibility() == 8) {
            return;
        }
        this.mDivider.draw(canvas);
    }

    public View getHeader() {
        return this.mHeader;
    }

    public View getItem() {
        return this.mItem;
    }

    public boolean hasHeader() {
        return this.mHeader != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        int width = getWidth();
        int height = getHeight();
        View view = this.mHeader;
        if (view != null) {
            int measuredHeight = view.getMeasuredHeight();
            this.mHeader.layout(0, 0, width, measuredHeight);
            this.mItemTop = measuredHeight;
            this.mItem.layout(0, measuredHeight, width, height);
            return;
        }
        Drawable drawable = this.mDivider;
        if (drawable == null) {
            this.mItemTop = 0;
            this.mItem.layout(0, 0, width, height);
        } else {
            drawable.setBounds(0, 0, width, this.mDividerHeight);
            int i = this.mDividerHeight;
            this.mItemTop = i;
            this.mItem.layout(0, i, width, height);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        int measuredHeight;
        int i2;
        int i3;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        View view = this.mHeader;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || (i3 = layoutParams.height) <= 0) {
                this.mHeader.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0));
            } else {
                this.mHeader.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
            }
            i = this.mHeader.getMeasuredHeight();
        } else {
            i = (this.mDivider == null || this.mItem.getVisibility() == 8) ? 0 : this.mDividerHeight;
        }
        ViewGroup.LayoutParams layoutParams2 = this.mItem.getLayoutParams();
        if (this.mItem.getVisibility() == 8) {
            this.mItem.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        } else {
            if (layoutParams2 == null || (i2 = layoutParams2.height) < 0) {
                this.mItem.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0));
                measuredHeight = this.mItem.getMeasuredHeight();
            } else {
                this.mItem.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                measuredHeight = this.mItem.getMeasuredHeight();
            }
            i += measuredHeight;
        }
        setMeasuredDimension(size, i);
    }

    public void update(View item, View header, Drawable divider, int dividerHeight) {
        if (item == null) {
            throw new NullPointerException("List view item must not be null.");
        }
        View view = this.mItem;
        if (view != item) {
            removeView(view);
            this.mItem = item;
            ViewParent parent = item.getParent();
            if (parent != null && parent != this && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(item);
            }
            addView(item);
        }
        View view2 = this.mHeader;
        if (view2 != header) {
            if (view2 != null) {
                removeView(view2);
            }
            this.mHeader = header;
            if (header != null) {
                addView(header);
            }
        }
        if (this.mDivider != divider) {
            this.mDivider = divider;
            this.mDividerHeight = dividerHeight;
            invalidate();
        }
    }
}
