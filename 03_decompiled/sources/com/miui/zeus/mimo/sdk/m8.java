package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.n8;
import com.miui.zeus.mimo.sdk.view.MimoPagerIndicatorView;
import com.miui.zeus.mimo.sdk.view.recycler.MimoCardStyleLayoutManager;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class m8 extends RelativeLayout implements y7 {
    public static final int i = w8.a(p8.f6839a, 3.5f);
    public static int j = 1;

    /* renamed from: a, reason: collision with root package name */
    public int f6804a;
    public RecyclerView b;
    public List<String> c;
    public n8 d;
    public MimoPagerIndicatorView e;
    public boolean f;
    public final Runnable g;
    public RecyclerView.OnScrollListener h;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = m8.this.b;
            if (recyclerView == null) {
                return;
            }
            int findFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition() + 1;
            if (findFirstVisibleItemPosition > 2147483646) {
                m8.this.b.scrollToPosition(0);
                findFirstVisibleItemPosition = 0;
            }
            m8.this.b.smoothScrollToPosition(findFirstVisibleItemPosition);
            m8.this.b.postDelayed(this, 3000L);
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                int firstVisibleItemPosition = m8.this.getFirstVisibleItemPosition();
                m8 m8Var = m8.this;
                m8Var.setIndicatorPosition(firstVisibleItemPosition % m8Var.c.size());
                m8.this.setDraggingStatus(false);
                for (int i2 = firstVisibleItemPosition; i2 <= m8.this.getLastVisibleItemPosition(); i2++) {
                    n8.a b = m8.b(m8.this, i2);
                    if (b != null) {
                        if (i2 == firstVisibleItemPosition) {
                            b.b.setVisibility(0);
                            b.c.setVisibility(8);
                        } else {
                            b.c.setVisibility(0);
                        }
                    }
                }
                return;
            }
            if (1 == i || 2 == i) {
                m8 m8Var2 = m8.this;
                if (m8Var2.f) {
                    return;
                }
                m8Var2.setDraggingStatus(true);
                int firstVisibleItemPosition2 = m8.this.getFirstVisibleItemPosition();
                n8.a b2 = m8.b(m8.this, firstVisibleItemPosition2);
                if (b2 != null) {
                    b2.b.setVisibility(8);
                    b2.c.setVisibility(0);
                }
                n8.a b3 = m8.b(m8.this, firstVisibleItemPosition2 + 1);
                if (b3 != null) {
                    b3.b.setVisibility(0);
                    b3.c.setVisibility(8);
                }
            }
        }
    }

    public m8(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f = false;
        this.g = new a();
        this.h = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getFirstVisibleItemPosition() {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return -1;
        }
        return ((LinearLayoutManager) this.b.getLayoutManager()).findFirstVisibleItemPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLastVisibleItemPosition() {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return -1;
        }
        return ((LinearLayoutManager) this.b.getLayoutManager()).findLastVisibleItemPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDraggingStatus(boolean z) {
        this.f = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndicatorPosition(int i2) {
        MimoPagerIndicatorView mimoPagerIndicatorView = this.e;
        if (mimoPagerIndicatorView == null) {
            return;
        }
        mimoPagerIndicatorView.setCurrentPosition(i2);
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_PICTURE;
    }

    public void setOrientation(int i2) {
        this.f6804a = i2;
    }

    public void b() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.removeCallbacks(this.g);
        }
    }

    public static n8.a b(m8 m8Var, int i2) {
        RecyclerView recyclerView = m8Var.b;
        if (recyclerView == null) {
            return null;
        }
        return (n8.a) recyclerView.findViewHolderForAdapterPosition(i2);
    }

    public final void a() {
        MimoPagerIndicatorView mimoPagerIndicatorView = new MimoPagerIndicatorView(getContext());
        this.e = mimoPagerIndicatorView;
        mimoPagerIndicatorView.setVisibility(0);
        this.e.a(this.c.size(), 0);
        this.e.a(15.2f, 6.5f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(3, this.b.getId());
        layoutParams.topMargin = w8.a(p8.f6839a, 17.0f);
        addView(this.e, layoutParams);
    }

    public void a(List<String> list, int i2) {
        RelativeLayout.LayoutParams layoutParams;
        RecyclerView recyclerView;
        MimoCardStyleLayoutManager mimoCardStyleLayoutManager;
        RelativeLayout.LayoutParams layoutParams2;
        if (list.isEmpty()) {
            b();
            return;
        }
        this.c = list;
        this.b = new RecyclerView(getContext());
        this.d = new n8(getContext(), this.c);
        this.b.setId(View.generateViewId());
        if (this.f6804a == j) {
            int d = w8.d(getContext());
            int c = w8.c(getContext());
            if (d < c) {
                c = d;
                d = c;
            }
            if (i2 == 1) {
                float f = d;
                int i3 = (int) (0.045299146f * f);
                int i4 = (int) ((c - (((((f * 0.59f) - (i3 * 2)) - (i * 2)) / 1066.0f) * 600.0f)) / 2.0f);
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(i3, 0, i3, 0);
                this.b.setPadding(0, i4, 0, i4);
                this.b.setClipToPadding(false);
                recyclerView = this.b;
                mimoCardStyleLayoutManager = new MimoCardStyleLayoutManager(recyclerView, 1);
            } else {
                float f2 = c;
                int i5 = (int) (0.10462963f * f2);
                float f3 = d;
                int i6 = (int) (0.0982906f * f3);
                int i7 = (int) (0.054700855f * f3);
                int i8 = ((int) (((((f3 * 0.59f) - i6) - i7) - (((f2 - (i5 * 2.0f)) / 853.0f) * 480.0f)) - (i * 2))) / 2;
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(14);
                layoutParams.setMargins(i6, i5, i7, i5);
                this.b.setClipToPadding(false);
                this.b.setPadding(i8, 0, i8, 0);
                recyclerView = this.b;
                mimoCardStyleLayoutManager = new MimoCardStyleLayoutManager(recyclerView, 0);
            }
            recyclerView.setLayoutManager(mimoCardStyleLayoutManager);
            addView(this.b, layoutParams);
            MimoPagerIndicatorView mimoPagerIndicatorView = new MimoPagerIndicatorView(getContext());
            this.e = mimoPagerIndicatorView;
            mimoPagerIndicatorView.setVisibility(0);
            this.e.a(this.c.size(), 0);
            this.e.a(15.2f, 6.5f);
            if (i2 == 1) {
                this.e.setOrientation(false);
                layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(15);
                layoutParams2.addRule(21);
                layoutParams2.leftMargin = w8.a(p8.f6839a, 21.8f);
                layoutParams2.rightMargin = w8.a(p8.f6839a, 10.1f);
            } else {
                layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(14);
                layoutParams2.addRule(12);
                layoutParams2.bottomMargin = w8.a(p8.f6839a, 17.0f);
            }
            addView(this.e, layoutParams2);
        } else {
            int d2 = w8.d(getContext());
            int c2 = w8.c(getContext());
            if (d2 < c2) {
                c2 = d2;
                d2 = c2;
            }
            int a2 = w8.a(p8.f6839a, 55.0f);
            float f4 = d2;
            if (f4 / c2 < 1.9f) {
                a2 = w8.a(p8.f6839a, 75.0f);
            }
            int i9 = i;
            int i10 = (int) ((((c2 - (a2 * 2)) - (i9 * 2)) / 736.0f) * 1308.0f);
            int i11 = (int) (0.16239317f * f4);
            if (i2 == 1) {
                a2 = w8.a(p8.f6839a, 41.0f);
                i10 = (int) ((((c2 - (a2 * 2)) - (i9 * 2.0f)) / 853.0f) * 480.0f);
                i11 = (int) (f4 * 0.274359f);
            }
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(c2, i10);
            layoutParams3.addRule(14);
            layoutParams3.setMargins(0, i11, 0, 0);
            this.b.setPadding(a2, 0, a2, 0);
            addView(this.b, layoutParams3);
            this.b.setClipToPadding(false);
            RecyclerView recyclerView2 = this.b;
            recyclerView2.setLayoutManager(new MimoCardStyleLayoutManager(recyclerView2, 0));
            a();
        }
        this.b.addOnScrollListener(this.h);
        this.b.setAdapter(this.d);
        new PagerSnapHelper().attachToRecyclerView(this.b);
        this.b.postDelayed(this.g, 3000L);
    }
}
