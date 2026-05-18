package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.AppealImageAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BK\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/AppealImageAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "isPreviewMode", "", "deleteNotifyListener", "Lkotlin/Function0;", "", "addActionListener", "Lkotlin/Function1;", "(Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "convert", "holder", "item", "realData", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppealImageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppealImageAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/AppealImageAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n766#2:66\n857#2,2:67\n766#2:69\n857#2,2:70\n2624#2,3:72\n*S KotlinDebug\n*F\n+ 1 AppealImageAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/AppealImageAdapter\n*L\n63#1:66\n63#1:67,2\n50#1:69\n50#1:70,2\n51#1:72,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AppealImageAdapter extends BaseQuickAdapter<String, BaseViewHolder> {

    @Nullable
    private final Function1<AppealImageAdapter, Unit> addActionListener;

    @Nullable
    private final Function0<Unit> deleteNotifyListener;
    private final boolean isPreviewMode;

    public AppealImageAdapter() {
        this(null, false, null, null, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$2$lambda$1(AppealImageAdapter this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<AppealImageAdapter, Unit> function1 = this$0.addActionListener;
        if (function1 != null) {
            function1.invoke(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$7$lambda$6(AppealImageAdapter this$0, String item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> data = this$0.getData();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : data) {
            if (!Intrinsics.areEqual((String) obj, item)) {
                arrayList3.add(obj);
            }
        }
        arrayList2.addAll(arrayList3);
        if (arrayList2.size() < 6) {
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).length() == 0) {
                        break;
                    }
                }
            }
            arrayList2.add("");
        }
        arrayList.addAll(arrayList2);
        this$0.setNewInstance(arrayList);
        Function0<Unit> function0 = this$0.deleteNotifyListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @NotNull
    public final List<String> realData() {
        List<String> data = getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public /* synthetic */ AppealImageAdapter(List list, boolean z, Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : function0, (i & 8) != 0 ? null : function1);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final String item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        BaseViewHolder visible = holder.setVisible(R.id.ivCover, item.length() > 0).setVisible(R.id.ivDelete, item.length() > 0 && !this.isPreviewMode).setVisible(R.id.addPhotoView, item.length() == 0);
        Glide.with(getContext()).load(item).into((ImageView) visible.getView(R.id.ivCover));
        visible.getView(R.id.addPhotoView).setOnClickListener(new View.OnClickListener() { // from class: oO0oO000
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppealImageAdapter.convert$lambda$2$lambda$1(AppealImageAdapter.this, view);
            }
        });
        visible.getView(R.id.ivDelete).setOnClickListener(new View.OnClickListener() { // from class: oOo00o00
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppealImageAdapter.convert$lambda$7$lambda$6(AppealImageAdapter.this, item, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppealImageAdapter(@Nullable List<String> list, boolean z, @Nullable Function0<Unit> function0, @Nullable Function1<? super AppealImageAdapter, Unit> function1) {
        super(R.layout.item_appeal_image, list);
        this.isPreviewMode = z;
        this.deleteNotifyListener = function0;
        this.addActionListener = function1;
    }
}
