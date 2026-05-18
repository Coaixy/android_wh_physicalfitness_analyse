package com.acse.ottn;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.acse.ottn.widget.RoundRectImageView;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class e0<T> extends PagerAdapter implements ViewPager.OnPageChangeListener {
    public static final String e = "BaseViewPagerAdapter";

    /* renamed from: a, reason: collision with root package name */
    public List<T> f1942a;
    public Context b;
    public t c;
    public b d;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f1943a;

        public a(int i) {
            this.f1943a = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.this.c.f();
            if (e0.this.d != null) {
                e0.this.d.a(this.f1943a % e0.this.a(), e0.this.f1942a.get(this.f1943a % e0.this.a()));
            }
            e0.this.c.e();
        }
    }

    public interface b<T> {
        void a(int i, T t);
    }

    public e0(List<T> list) {
        new ArrayList();
        this.f1942a = list;
    }

    public abstract void a(TextView textView, int i, T t);

    public abstract void a(RoundRectImageView roundRectImageView, int i, T t);

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((ImageView) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<T> list = this.f1942a;
        return (list == null || list.size() == 0) ? 0 : Integer.MAX_VALUE;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        RoundRectImageView roundRectImageView = (RoundRectImageView) LayoutInflater.from(this.b).inflate(R.layout.imageview, viewGroup, false);
        a(roundRectImageView, i, (int) this.f1942a.get(i % a()));
        viewGroup.addView(roundRectImageView);
        if (this.c.getSubTitle() != null) {
            if (i == 0) {
                a(this.c.getSubTitle(), i, (int) this.f1942a.get(a() - 1));
            } else {
                a(this.c.getSubTitle(), i, (int) this.f1942a.get((i - 1) % a()));
            }
        }
        roundRectImageView.setOnClickListener(new a(i));
        return roundRectImageView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        this.c.a(i % a());
    }

    public void a(t tVar, e0 e0Var) {
        this.c = tVar;
        tVar.setAdapter(this);
        this.c.addOnPageChangeListener(this);
        List<T> list = this.f1942a;
        if (list == null || list.size() == 0) {
            return;
        }
        this.c.setCurrentItem(LockFreeTaskQueueCore.MAX_CAPACITY_MASK - (LockFreeTaskQueueCore.MAX_CAPACITY_MASK % a()));
        if (this.c.c()) {
            return;
        }
        this.c.g();
        this.c.b(a());
    }

    public void b(List<T> list) {
        if (this.f1942a == null) {
            this.f1942a = new ArrayList();
        }
        this.f1942a.clear();
        this.f1942a.addAll(list);
        notifyDataSetChanged();
        if (this.c.c()) {
            return;
        }
        this.c.g();
        this.c.b(a());
    }

    public e0(Context context) {
        this.f1942a = new ArrayList();
        this.b = context;
    }

    public e0(Context context, b bVar) {
        this.f1942a = new ArrayList();
        this.b = context;
        this.d = bVar;
    }

    public e0(Context context, List<T> list) {
        new ArrayList();
        this.b = context;
        this.f1942a = list;
    }

    public void a(b bVar) {
        this.d = bVar;
    }

    public void a(T t) {
        if (this.c.getAdapter() != null) {
            if (this.f1942a == null) {
                this.f1942a = new ArrayList();
            }
            int currentItem = this.c.getCurrentItem() % a();
            this.f1942a.add(t);
            this.c.f();
            h2.a(e, "当前显示第" + currentItem + "/" + this.c.getCurrentItem());
            this.c.a(a(), currentItem);
            this.c.e();
            return;
        }
        throw new RuntimeException("必须先设置Adapter");
    }

    public e0(Context context, List<T> list, b bVar) {
        new ArrayList();
        this.b = context;
        this.f1942a = list;
        this.d = bVar;
    }

    public void a(List<T> list) {
        if (this.f1942a == null) {
            this.f1942a = new ArrayList();
        }
        this.f1942a.addAll(list);
        notifyDataSetChanged();
        this.c.g();
        this.c.b(a());
    }

    public int a() {
        List<T> list = this.f1942a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
