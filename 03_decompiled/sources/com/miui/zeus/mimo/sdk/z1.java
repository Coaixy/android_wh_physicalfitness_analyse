package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.miui.zeus.mimo.sdk.ad.reward.recycler.RewardRecyclerItemView;
import java.io.File;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class z1 extends RecyclerView.Adapter<a> {

    /* renamed from: a, reason: collision with root package name */
    public Context f6996a;
    public List<String> b;
    public int c;

    public static final class a extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        public final RewardRecyclerItemView f6997a;

        public a(RewardRecyclerItemView rewardRecyclerItemView) {
            super(rewardRecyclerItemView);
            this.f6997a = rewardRecyclerItemView;
        }
    }

    public z1(Context context, List<String> list, int i) {
        this.f6996a = context;
        this.b = list;
        this.c = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.b;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.b.size() == 1 ? 1 : Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull a aVar, int i) {
        a aVar2 = aVar;
        aVar2.f6997a.getAvatarBgView().setVisibility(i == 0 ? 8 : 0);
        List<String> list = this.b;
        String str = list.get(i % list.size());
        if (b.h(str)) {
            Glide.with(p8.f6839a).load(new File(str)).transform(new CenterCrop(), new RoundedCorners(w8.a(this.f6996a, 10.9f))).into(aVar2.f6997a.getAvatarImageView());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        LayoutInflater from;
        int i2;
        int i3 = this.c;
        if (i3 == 1) {
            from = LayoutInflater.from(this.f6996a);
            i2 = a0.E0;
        } else if (i3 == 0) {
            from = LayoutInflater.from(this.f6996a);
            i2 = a0.f;
        } else {
            from = LayoutInflater.from(this.f6996a);
            i2 = a0.G;
        }
        return new a((RewardRecyclerItemView) from.inflate(i2, viewGroup, false));
    }
}
