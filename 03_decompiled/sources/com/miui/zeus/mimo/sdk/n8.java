package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import java.io.File;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class n8 extends RecyclerView.Adapter<a> {

    /* renamed from: a, reason: collision with root package name */
    public Context f6814a;
    public List<String> b;

    public final class a extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        public ImageView f6815a;
        public View b;
        public View c;

        public a(n8 n8Var, View view) {
            super(view);
            this.f6815a = (ImageView) view.findViewById(a0.J3);
            this.c = view.findViewById(a0.A);
            this.b = view.findViewById(a0.R2);
        }
    }

    public n8(Context context, List<String> list) {
        this.f6814a = context;
        if (context == null) {
            return;
        }
        this.b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.b;
        return (list == null || list.isEmpty()) ? 0 : Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull a aVar, int i) {
        a aVar2 = aVar;
        aVar2.getAdapterPosition();
        if (i == 0) {
            aVar2.b.setVisibility(0);
            aVar2.c.setVisibility(8);
        }
        if (b.b(this.f6814a)) {
            return;
        }
        RequestManager with = Glide.with(this.f6814a);
        List<String> list = this.b;
        with.load(new File(list.get(i % list.size()))).transform(new CenterCrop(), new RoundedCorners(w8.a(this.f6814a, 14.9f))).into(aVar2.f6815a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(this, LayoutInflater.from(this.f6814a).inflate(a0.O4, viewGroup, false));
    }
}
