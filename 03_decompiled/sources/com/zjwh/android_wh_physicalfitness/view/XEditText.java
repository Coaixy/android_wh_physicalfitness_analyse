package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.ContextCompat;
import com.joanzapata.iconify.IconDrawable;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.iconfont.SWIcon;
import org.xutils.common.util.DensityUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class XEditText extends AppCompatEditText implements View.OnTouchListener, View.OnFocusChangeListener, TextWatcher {
    private static final String LOG_TAG = "XEditText";
    private Rect mBgPadding;
    private Drawable mClearTextIcon;
    private View.OnFocusChangeListener mOnFocusChangeListener;
    private View.OnTouchListener mOnTouchListener;
    private boolean mPerformClickOnTap;
    private Rect mRectF;
    private Drawable mRightDrawable;
    private OnEditClickListener onEditClickListener;

    public interface OnEditClickListener {
        void onEditClick(View v);
    }

    public XEditText(Context context) {
        super(context);
        this.mRectF = new Rect();
        this.mBgPadding = new Rect();
    }

    private void setClearIconVisible(final boolean visible) {
        this.mClearTextIcon.setVisible(visible, false);
        Drawable[] compoundDrawables = getCompoundDrawables();
        setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], visible ? this.mClearTextIcon : null, compoundDrawables[3]);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    public void init(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.XEditText, defStyleAttr, 0);
        int resourceId = obtainStyledAttributes.getResourceId(R.styleable.XEditText_right_drawable, 0);
        obtainStyledAttributes.recycle();
        if (resourceId != 0) {
            setRightDrawableResource(resourceId);
        }
        super.setOnTouchListener(this);
        super.setOnFocusChangeListener(this);
        super.addTextChangedListener(this);
        if (isInEditMode()) {
            return;
        }
        IconDrawable sizeDp = new IconDrawable(context, SWIcon.edit_clear).color(-5066062).sizeDp(16);
        this.mClearTextIcon = sizeDp;
        sizeDp.setBounds(0, 0, sizeDp.getIntrinsicHeight(), this.mClearTextIcon.getIntrinsicHeight());
        setClearIconVisible(false);
        setCompoundDrawablePadding(DensityUtil.dip2px(6.0f));
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mRightDrawable != null) {
            getBackground().getPadding(this.mBgPadding);
            Rect rect = this.mBgPadding;
            int i = (int) (rect.bottom * 0.75d);
            this.mRightDrawable.setBounds((getWidth() - this.mRightDrawable.getIntrinsicWidth()) - rect.right, (getHeight() - this.mRightDrawable.getIntrinsicHeight()) - i, getWidth() - rect.right, getHeight() - i);
            if ((getScrollX() | getScrollY()) == 0) {
                this.mRightDrawable.draw(canvas);
                return;
            }
            canvas.translate(getScrollX(), getScrollY());
            this.mRightDrawable.draw(canvas);
            canvas.translate(-getScrollX(), -getScrollY());
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(final View view, final boolean hasFocus) {
        if (hasFocus) {
            setClearIconVisible(getText().length() > 0);
        } else {
            setClearIconVisible(false);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.mOnFocusChangeListener;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, hasFocus);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        if (changed) {
            this.mRectF.set(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public final void onTextChanged(final CharSequence s, final int start, final int before, final int count) {
        if (isFocused()) {
            setClearIconVisible(s.length() > 0);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View view, final MotionEvent motionEvent) {
        OnEditClickListener onEditClickListener;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (this.mClearTextIcon.isVisible() && x > (getWidth() - getPaddingRight()) - this.mClearTextIcon.getIntrinsicWidth()) {
            if (motionEvent.getAction() == 1) {
                setError(null);
                setText("");
            }
            return true;
        }
        if (this.mRectF != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.mPerformClickOnTap = this.mRectF.contains(x, y);
            } else if (actionMasked == 1 && this.mPerformClickOnTap && this.mRectF.contains(x, y) && (onEditClickListener = this.onEditClickListener) != null) {
                onEditClickListener.onEditClick(view);
            }
        }
        View.OnTouchListener onTouchListener = this.mOnTouchListener;
        return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
    }

    public void setOnEditClickListener(OnEditClickListener onEditClickListener) {
        this.onEditClickListener = onEditClickListener;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(final View.OnFocusChangeListener onFocusChangeListener) {
        this.mOnFocusChangeListener = onFocusChangeListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(final View.OnTouchListener onTouchListener) {
        this.mOnTouchListener = onTouchListener;
    }

    public void setRightDrawable(Drawable rightDrawable) {
        Drawable drawable = this.mRightDrawable;
        this.mRightDrawable = rightDrawable;
        if (rightDrawable == null) {
            setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight() - drawable.getIntrinsicWidth(), getPaddingBottom());
        } else {
            rightDrawable.setBounds(0, 0, rightDrawable.getIntrinsicWidth(), this.mRightDrawable.getIntrinsicHeight());
            setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight() + this.mRightDrawable.getIntrinsicWidth(), getPaddingBottom());
        }
    }

    public void setRightDrawableResource(@DrawableRes int rightDrawableResId) {
        setRightDrawable(ContextCompat.getDrawable(getContext(), rightDrawableResId));
    }

    public XEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mRectF = new Rect();
        this.mBgPadding = new Rect();
        init(context, attrs, 0);
    }

    public XEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mRectF = new Rect();
        this.mBgPadding = new Rect();
        init(context, attrs, defStyleAttr);
    }
}
