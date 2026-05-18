package com.zhpan.bannerview;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class BaseViewHolder<T> extends RecyclerView.ViewHolder {
    private final SparseArray<View> mViews;

    public BaseViewHolder(@NonNull View itemView) {
        super(itemView);
        this.mViews = new SparseArray<>();
    }

    @Deprecated
    public void bindData(T data, int position, int pageSize) {
    }

    public <V extends View> V findViewById(int i) {
        V v = (V) this.mViews.get(i);
        if (v != null) {
            return v;
        }
        V v2 = (V) this.itemView.findViewById(i);
        this.mViews.put(i, v2);
        return v2;
    }

    public void setBackgroundColor(int viewId, @ColorInt int colorId) {
        findViewById(viewId).setBackgroundColor(colorId);
    }

    public void setBackgroundResource(int viewId, @DrawableRes int resId) {
        findViewById(viewId).setBackgroundResource(resId);
    }

    public void setImageBitmap(@IdRes int viewId, Bitmap bitmap) {
        ((ImageView) findViewById(viewId)).setImageBitmap(bitmap);
    }

    public void setImageDrawable(@IdRes int viewId, Drawable drawable) {
        View findViewById = findViewById(viewId);
        if (findViewById instanceof ImageView) {
            ((ImageView) findViewById).setImageDrawable(drawable);
        }
    }

    public void setImageResource(@IdRes int viewId, @DrawableRes int resId) {
        View findViewById = findViewById(viewId);
        if (findViewById instanceof ImageView) {
            ((ImageView) findViewById).setImageResource(resId);
        }
    }

    public void setOnClickListener(int viewId, View.OnClickListener clickListener) {
        findViewById(viewId).setOnClickListener(clickListener);
    }

    public void setText(int viewId, CharSequence text) {
        View findViewById = findViewById(viewId);
        if (findViewById instanceof TextView) {
            ((TextView) findViewById).setText(text);
        }
    }

    public void setTextColor(int viewId, @ColorInt int colorId) {
        View findViewById = findViewById(viewId);
        if (findViewById instanceof TextView) {
            ((TextView) findViewById).setTextColor(colorId);
        }
    }

    public void setTextColorRes(@IdRes int viewId, @ColorRes int colorRes) {
        View findViewById = findViewById(viewId);
        if (findViewById instanceof TextView) {
            ((TextView) findViewById).setTextColor(ContextCompat.getColor(this.itemView.getContext(), colorRes));
        }
    }

    public void setVisibility(@IdRes int resId, int visibility) {
        findViewById(resId).setVisibility(visibility);
    }

    public void setText(int viewId, @StringRes int textId) {
        View findViewById = findViewById(viewId);
        if (findViewById instanceof TextView) {
            ((TextView) findViewById).setText(textId);
        }
    }
}
