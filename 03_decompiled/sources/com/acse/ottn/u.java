package com.acse.ottn;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class u<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> implements t1<T, VH> {
    public b3 b;
    public VH c;

    /* renamed from: a, reason: collision with root package name */
    public List<T> f2238a = new ArrayList();
    public int d = 2;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f2239a;

        public a(int i) {
            this.f2239a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            u.this.b.a(u.this.f2238a.get(this.f2239a), this.f2239a);
        }
    }

    public u(List<T> list) {
        a(list);
    }

    public int b(int i) {
        return z.a(this.d == 2, i, a());
    }

    public void c(int i) {
        this.d = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return a() > 1 ? a() + this.d : a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull VH vh, int i) {
        this.c = vh;
        int b = b(i);
        a(vh, this.f2238a.get(b), b, a());
        if (this.b != null) {
            vh.itemView.setOnClickListener(new a(b));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return (VH) a(viewGroup, i);
    }

    public void a(List<T> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f2238a = list;
    }

    public VH b() {
        return this.c;
    }

    public T a(int i) {
        return this.f2238a.get(i);
    }

    public int a() {
        List<T> list = this.f2238a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void a(b3 b3Var) {
        this.b = b3Var;
    }
}
