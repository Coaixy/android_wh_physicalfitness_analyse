package com.miui.zeus.mimo.sdk.view.card;

import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.zeus.mimo.sdk.q7;
import com.miui.zeus.mimo.sdk.s7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CardLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: a, reason: collision with root package name */
    public RecyclerView f6946a;
    public ItemTouchHelper b;
    public q7 c;
    public final View.OnTouchListener d = new a();

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            RecyclerView.ViewHolder childViewHolder = CardLayoutManager.this.f6946a.getChildViewHolder(view);
            if (motionEvent.getActionMasked() == 0) {
                int toolType = motionEvent.getToolType(0);
                if (toolType > 0) {
                    s7.a.f6871a.f6870a = true;
                }
                s7.a.f6871a.b = toolType;
                CardLayoutManager.this.b.startSwipe(childViewHolder);
            }
            return false;
        }
    }

    public CardLayoutManager(@NonNull RecyclerView recyclerView, @NonNull ItemTouchHelper itemTouchHelper, @NonNull q7 q7Var) {
        this.f6946a = recyclerView;
        this.b = itemTouchHelper;
        this.c = q7Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int width;
        int height;
        int i;
        int i2;
        int i3;
        detachAndScrapAttachedViews(recycler);
        int itemCount = getItemCount();
        q7 q7Var = this.c;
        int i4 = q7Var.c;
        int i5 = q7Var.f6847a;
        if (itemCount <= i5) {
            for (int i6 = itemCount - 1; i6 >= 0; i6--) {
                View viewForPosition = recycler.getViewForPosition(i6);
                addView(viewForPosition);
                measureChildWithMargins(viewForPosition, 0, 0);
                int width2 = (getWidth() - getDecoratedMeasuredWidth(viewForPosition)) / 2;
                int height2 = (getHeight() - getDecoratedMeasuredHeight(viewForPosition)) / 2;
                layoutDecoratedWithMargins(viewForPosition, width2, height2, width2 + getDecoratedMeasuredWidth(viewForPosition), height2 + getDecoratedMeasuredHeight(viewForPosition));
                if (i4 == 1) {
                    if (i6 > 0) {
                        float f = i6;
                        this.c.getClass();
                        float f2 = 1.0f - (f * 0.13f);
                        viewForPosition.setScaleX(f2);
                        this.c.getClass();
                        viewForPosition.setScaleY(f2);
                        this.c.getClass();
                        viewForPosition.setTranslationX(((f * 1.0f) * viewForPosition.getMeasuredWidth()) / 7);
                    }
                    viewForPosition.setOnTouchListener(this.d);
                } else {
                    if (i6 > 0) {
                        float f3 = i6;
                        this.c.getClass();
                        float f4 = 1.0f - (f3 * 0.13f);
                        viewForPosition.setScaleX(f4);
                        this.c.getClass();
                        viewForPosition.setScaleY(f4);
                        this.c.getClass();
                        viewForPosition.setTranslationY(((f3 * 1.0f) * viewForPosition.getMeasuredHeight()) / 7);
                    }
                    viewForPosition.setOnTouchListener(this.d);
                }
            }
            return;
        }
        while (i5 >= 0) {
            View viewForPosition2 = recycler.getViewForPosition(i5);
            addView(viewForPosition2);
            measureChildWithMargins(viewForPosition2, 0, 0);
            if (i4 == 1) {
                width = (getWidth() - getDecoratedMeasuredWidth(viewForPosition2)) - this.c.b;
                height = getHeight();
                i = getDecoratedMeasuredHeight(viewForPosition2);
            } else {
                width = getWidth() - getDecoratedMeasuredWidth(viewForPosition2);
                height = getHeight() - getDecoratedMeasuredHeight(viewForPosition2);
                i = this.c.d;
            }
            int i7 = height - i;
            if (i4 == 1) {
                int i8 = width / 2;
                int i9 = i7 / 2;
                layoutDecoratedWithMargins(viewForPosition2, i8, i9, i8 + getDecoratedMeasuredWidth(viewForPosition2), i9 + getDecoratedMeasuredHeight(viewForPosition2));
                if (i5 == this.c.f6847a) {
                    i3 = i5 - 1;
                } else {
                    if (i5 > 0) {
                        i3 = i5;
                    }
                    viewForPosition2.setOnTouchListener(this.d);
                }
                float f5 = i3;
                float f6 = 1.0f - (f5 * 0.13f);
                viewForPosition2.setScaleX(f6);
                this.c.getClass();
                viewForPosition2.setScaleY(f6);
                this.c.getClass();
                viewForPosition2.setTranslationX(((f5 * 1.0f) * viewForPosition2.getMeasuredHeight()) / 7);
            } else {
                int i10 = width / 2;
                int i11 = i7 / 2;
                layoutDecoratedWithMargins(viewForPosition2, i10, i11, i10 + getDecoratedMeasuredWidth(viewForPosition2), i11 + getDecoratedMeasuredHeight(viewForPosition2));
                if (i5 == this.c.f6847a) {
                    i2 = i5 - 1;
                } else {
                    if (i5 > 0) {
                        i2 = i5;
                    }
                    viewForPosition2.setOnTouchListener(this.d);
                }
                float f7 = i2;
                float f8 = 1.0f - (f7 * 0.13f);
                viewForPosition2.setScaleX(f8);
                this.c.getClass();
                viewForPosition2.setScaleY(f8);
                this.c.getClass();
                viewForPosition2.setTranslationY(((f7 * 1.0f) * viewForPosition2.getMeasuredHeight()) / 7);
            }
            i5--;
        }
    }
}
