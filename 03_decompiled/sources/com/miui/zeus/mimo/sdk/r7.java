package com.miui.zeus.mimo.sdk;

import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlayer;
import com.miui.zeus.mimo.sdk.ad.reward.recycler.RewardRecyclerItemView;
import com.miui.zeus.mimo.sdk.s7;
import com.miui.zeus.mimo.sdk.view.MimoPagerIndicatorView;
import com.miui.zeus.mimo.sdk.view.card.CardLayoutManager;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class r7<T> extends ItemTouchHelper.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final RecyclerView.Adapter f6857a;
    public final List<T> b;
    public t7 c;
    public q7 d;
    public int e;
    public int f = -1;
    public boolean g = true;
    public final a<T> h = new a<>(this);

    public static class a<T> extends Handler {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference<r7<T>> f6858a;

        public a(r7<T> r7Var) {
            super(Looper.getMainLooper());
            this.f6858a = new WeakReference<>(r7Var);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            r7<T> r7Var;
            WeakReference<r7<T>> weakReference = this.f6858a;
            if (weakReference == null || (r7Var = weakReference.get()) == null || message.what != 10007) {
                return;
            }
            s7.a.f6871a.f6870a = false;
            t7 t7Var = r7Var.c;
            if (t7Var != null) {
                r2 r2Var = ((n2) t7Var).f6808a;
                RecyclerView recyclerView = r2Var.s;
                t6 t6Var = new t6();
                r2Var.v = t6Var;
                t6Var.a(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new o2(r2Var, recyclerView));
            }
            r7Var.g = true;
        }
    }

    public r7(@NonNull RecyclerView.Adapter adapter, @NonNull List<T> list, @NonNull q7 q7Var) {
        this.e = -1;
        this.f6857a = adapter;
        this.b = list;
        this.e = list.size();
        this.d = q7Var;
    }

    public final float a(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        return (this.d.c == 0 ? recyclerView.getHeight() : recyclerView.getWidth()) * getSwipeThreshold(viewHolder);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        viewHolder.itemView.setRotation(0.0f);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        int i;
        if (recyclerView.getLayoutManager() instanceof CardLayoutManager) {
            i = 1;
            if (this.d.c == 1) {
                i = 4;
            }
        } else {
            i = 0;
        }
        return ItemTouchHelper.Callback.makeMovementFlags(0, i);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onChildDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        r2 r2Var;
        t6 t6Var;
        super.onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, z);
        View view = viewHolder.itemView;
        if (i == 1) {
            if (this.g && s7.a.f6871a.a()) {
                this.g = false;
                t7 t7Var = this.c;
                if (t7Var != null && (t6Var = (r2Var = ((n2) t7Var).f6808a).v) != null) {
                    t6Var.a();
                    r2Var.v = null;
                }
            }
            float a2 = this.d.c == 0 ? f2 / a(recyclerView, viewHolder) : f / a(recyclerView, viewHolder);
            if (a2 > 1.0f) {
                a2 = 1.0f;
            } else if (a2 < -1.0f) {
                a2 = -1.0f;
            }
            this.d.getClass();
            view.setRotation(0.0f * a2);
            int childCount = recyclerView.getChildCount();
            if (childCount > this.d.f6847a) {
                for (int i2 = 1; i2 < childCount - 1; i2++) {
                    View childAt = recyclerView.getChildAt(i2);
                    float f3 = (childCount - i2) - 1;
                    this.d.getClass();
                    float abs = Math.abs(a2);
                    this.d.getClass();
                    float f4 = (1.0f - (f3 * 0.13f)) + (abs * 0.13f);
                    childAt.setScaleX(f4);
                    childAt.setScaleY(f4);
                    if (this.d.c == 0) {
                        float abs2 = (f3 - Math.abs(a2)) * view.getMeasuredHeight();
                        this.d.getClass();
                        childAt.setTranslationY(abs2 / 7);
                    } else {
                        float abs3 = (f3 - Math.abs(a2)) * view.getMeasuredHeight();
                        this.d.getClass();
                        childAt.setTranslationX(abs3 / 7);
                    }
                    if (i2 == this.d.f6847a - 1 && (childAt instanceof RewardRecyclerItemView)) {
                        ((RewardRecyclerItemView) childAt).getAvatarBgView().setVisibility(8);
                    }
                }
            } else {
                for (int i3 = 0; i3 < childCount - 1; i3++) {
                    View childAt2 = recyclerView.getChildAt(i3);
                    float f5 = (childCount - i3) - 1;
                    this.d.getClass();
                    float abs4 = Math.abs(a2);
                    this.d.getClass();
                    float f6 = (1.0f - (f5 * 0.13f)) + (abs4 * 0.13f);
                    childAt2.setScaleX(f6);
                    childAt2.setScaleY(f6);
                    if (this.d.c == 1) {
                        float abs5 = (f5 - Math.abs(a2)) * view.getMeasuredHeight();
                        this.d.getClass();
                        childAt2.setTranslationX(abs5 / 7);
                    } else {
                        float abs6 = (f5 - Math.abs(a2)) * view.getMeasuredHeight();
                        this.d.getClass();
                        childAt2.setTranslationY(abs6 / 7);
                    }
                    if (i3 == this.d.f6847a - 1 && (childAt2 instanceof RewardRecyclerItemView)) {
                        ((RewardRecyclerItemView) childAt2).getAvatarBgView().setVisibility(8);
                    }
                }
            }
            t7 t7Var2 = this.c;
            if (t7Var2 != null) {
            }
            if (s7.a.f6871a.a()) {
                this.h.removeMessages(10007);
                this.h.sendEmptyMessageDelayed(10007, 0L);
            }
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (this.e < 0) {
            this.e = this.b.size();
        }
        if (this.f < 0) {
            this.f = 0;
        }
        this.f++;
        viewHolder.itemView.setOnTouchListener(null);
        T remove = this.b.remove(viewHolder.getLayoutPosition());
        this.f6857a.notifyDataSetChanged();
        t7 t7Var = this.c;
        if (t7Var != null) {
            int i2 = this.f % this.e;
            MimoPagerIndicatorView mimoPagerIndicatorView = ((n2) t7Var).f6808a.t;
            if (mimoPagerIndicatorView != null) {
                mimoPagerIndicatorView.setCurrentPosition(i2);
            }
        }
        this.b.add(remove);
    }
}
