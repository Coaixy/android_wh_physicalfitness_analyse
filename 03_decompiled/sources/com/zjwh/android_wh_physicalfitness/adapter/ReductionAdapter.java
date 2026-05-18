package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.UploadStatus;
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

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BK\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\u0016\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0017R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ImageUploadItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "isPreviewMode", "", "deleteNotifyListener", "Lkotlin/Function0;", "", "addActionListener", "Lkotlin/Function1;", "(Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "convert", "holder", "item", "realData", "", "updateUploadStatus", "position", "", "status", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/UploadStatus;", "updateUploadStatusByPath", "imagePath", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReductionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n766#2:127\n857#2,2:128\n350#2,7:130\n766#2:137\n857#2,2:138\n2624#2,3:140\n*S KotlinDebug\n*F\n+ 1 ReductionAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter\n*L\n104#1:127\n104#1:128,2\n121#1:130,7\n49#1:137\n49#1:138,2\n50#1:140,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ReductionAdapter extends BaseQuickAdapter<ImageUploadItem, BaseViewHolder> {

    @Nullable
    private final Function1<ReductionAdapter, Unit> addActionListener;

    @Nullable
    private final Function0<Unit> deleteNotifyListener;
    private final boolean isPreviewMode;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UploadStatus.values().length];
            try {
                iArr[UploadStatus.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UploadStatus.UPLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UploadStatus.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UploadStatus.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ReductionAdapter() {
        this(null, false, null, null, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$2$lambda$1(ReductionAdapter this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<ReductionAdapter, Unit> function1 = this$0.addActionListener;
        if (function1 != null) {
            function1.invoke(this$0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$7$lambda$6(ReductionAdapter this$0, ImageUploadItem item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<ImageUploadItem> data = this$0.getData();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : data) {
            if (!Intrinsics.areEqual((ImageUploadItem) obj, item)) {
                arrayList3.add(obj);
            }
        }
        arrayList2.addAll(arrayList3);
        if (arrayList2.size() < 6) {
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (((ImageUploadItem) it.next()).getImagePath().length() == 0) {
                        break;
                    }
                }
            }
            arrayList2.add(new ImageUploadItem(null, null, 3, null));
        }
        arrayList.addAll(arrayList2);
        this$0.setNewInstance(arrayList);
        Function0<Unit> function0 = this$0.deleteNotifyListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void updateUploadStatus(BaseViewHolder holder, ImageUploadItem item) {
        View view = holder.getView(R.id.vUploadMask);
        ProgressBar progressBar = (ProgressBar) holder.getView(R.id.pbUploadProgress);
        ImageView imageView = (ImageView) holder.getView(R.id.ivUploadStatus);
        TextView textView = (TextView) holder.getView(R.id.tvUploadStatus);
        int i = WhenMappings.$EnumSwitchMapping$0[item.getUploadStatus().ordinal()];
        if (i == 1) {
            view.setVisibility(8);
            progressBar.setVisibility(8);
            imageView.setVisibility(8);
            textView.setVisibility(8);
            return;
        }
        if (i == 2) {
            view.setVisibility(0);
            progressBar.setVisibility(0);
            imageView.setVisibility(8);
            textView.setVisibility(0);
            textView.setText("上传中...");
            return;
        }
        if (i == 3) {
            view.setVisibility(0);
            progressBar.setVisibility(8);
            imageView.setVisibility(0);
            textView.setVisibility(0);
            imageView.setImageResource(android.R.drawable.ic_menu_upload_you_tube);
            imageView.setColorFilter(ContextCompat.getColor(getContext(), android.R.color.holo_green_light));
            textView.setText("上传成功");
            return;
        }
        if (i != 4) {
            return;
        }
        view.setVisibility(0);
        progressBar.setVisibility(8);
        imageView.setVisibility(0);
        textView.setVisibility(0);
        imageView.setImageResource(android.R.drawable.ic_menu_close_clear_cancel);
        imageView.setColorFilter(ContextCompat.getColor(getContext(), android.R.color.holo_red_light));
        textView.setText("上传失败");
    }

    @NotNull
    public final List<ImageUploadItem> realData() {
        List<ImageUploadItem> data = getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((ImageUploadItem) obj).getImagePath().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void updateUploadStatusByPath(@NotNull String imagePath, @NotNull UploadStatus status) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(status, "status");
        Iterator<ImageUploadItem> it = getData().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getImagePath(), imagePath)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            updateUploadStatus(i, status);
        }
    }

    public /* synthetic */ ReductionAdapter(List list, boolean z, Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : function0, (i & 8) != 0 ? null : function1);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final ImageUploadItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z = false;
        boolean z2 = item.getImagePath().length() == 0;
        BaseViewHolder visible = holder.setVisible(R.id.ivCover, !z2);
        int i = R.id.vDelete;
        if (!z2 && !this.isPreviewMode) {
            z = true;
        }
        BaseViewHolder visible2 = visible.setVisible(i, z).setVisible(R.id.addPhotoView, z2);
        if (!z2) {
            Glide.with(getContext()).load(item.getImagePath()).into((ImageView) visible2.getView(R.id.ivCover));
        }
        visible2.getView(R.id.addPhotoView).setOnClickListener(new View.OnClickListener() { // from class: qn0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReductionAdapter.convert$lambda$2$lambda$1(ReductionAdapter.this, view);
            }
        });
        visible2.getView(R.id.vDelete).setOnClickListener(new View.OnClickListener() { // from class: rn0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReductionAdapter.convert$lambda$7$lambda$6(ReductionAdapter.this, item, view);
            }
        });
        updateUploadStatus(holder, item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReductionAdapter(@Nullable List<ImageUploadItem> list, boolean z, @Nullable Function0<Unit> function0, @Nullable Function1<? super ReductionAdapter, Unit> function1) {
        super(R.layout.item_upload_credential, list);
        this.isPreviewMode = z;
        this.deleteNotifyListener = function0;
        this.addActionListener = function1;
    }

    public final void updateUploadStatus(int position, @NotNull UploadStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (position < 0 || position >= getData().size()) {
            return;
        }
        getData().set(position, ImageUploadItem.copy$default(getData().get(position), null, status, 1, null));
        notifyItemChanged(position);
    }
}
