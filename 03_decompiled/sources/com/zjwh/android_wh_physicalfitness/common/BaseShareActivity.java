package com.zjwh.android_wh_physicalfitness.common;

import android.app.Dialog;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.gtups.sdk.core.ErrorCode;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseShareActivity;
import com.zjwh.android_wh_physicalfitness.entity.ShareInfoBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.TimeCommonUtils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 &*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001&B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0007H\u0014J\b\u0010\u001d\u001a\u00020\u001aH\u0014J\b\u0010\u001e\u001a\u00020\u001aH\u0014J\"\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\b\u0010$\u001a\u00020\u001aH\u0014J\b\u0010%\u001a\u00020\u001aH\u0004R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u001a\u0010\t\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseShareActivity;", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "()V", "mImgRes", "", "", "[Ljava/lang/Integer;", "mItemId", "getMItemId", "()I", "setMItemId", "(I)V", "mShareDialog", "Landroid/app/Dialog;", "mShareInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/ShareInfoBean;", "mShareStr", "", "mShareType", "getMShareType", "setMShareType", "umShareListener", "Lcom/umeng/socialize/UMShareListener;", "dismissShareDialog", "", "getScreenShot", "position", a.c, "initView", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onDestroy", "showShareDialog", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BaseShareActivity<VB extends ViewBinding> extends BaseActivity<VB> {
    public static final int SHARE_TYPE_ARTICLE = 10001;
    protected static final int SHARE_TYPE_TOPIC = 10002;

    @Nullable
    private Dialog mShareDialog;

    @JvmField
    @Nullable
    protected ShareInfoBean mShareInfo;
    private int mShareType = -1;
    private int mItemId = -1;

    @NotNull
    private final Integer[] mImgRes = {Integer.valueOf(R.drawable.dg_weixin), Integer.valueOf(R.drawable.dg_friendcirlce), Integer.valueOf(R.drawable.dg_share_qq), Integer.valueOf(R.drawable.dg_qqzone)};

    @NotNull
    private final int[] mShareStr = {R.string.umeng_socialize_text_weixin_key, R.string.umeng_socialize_text_weixin_circle_key, R.string.umeng_socialize_text_qq_key, R.string.umeng_socialize_text_qq_zone_key};

    @JvmField
    @Nullable
    protected UMShareListener umShareListener = new UMShareListener(this) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseShareActivity$umShareListener$1
        final /* synthetic */ BaseShareActivity<VB> this$0;

        {
            this.this$0 = this;
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onCancel(@NotNull SHARE_MEDIA platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.this$0.dismissLoadingDialog();
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onError(@NotNull SHARE_MEDIA platform, @Nullable Throwable t) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.this$0.showToast(R.string.share_failed);
            Log.e("throw", "throw:" + (t != null ? t.getMessage() : null));
            this.this$0.dismissLoadingDialog();
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onResult(@NotNull SHARE_MEDIA platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.this$0.dismissLoadingDialog();
            BaseActivity baseActivity = this.this$0;
            String string = baseActivity.getString(R.string.share_success);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            baseActivity.showToast(string);
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onStart(@NotNull SHARE_MEDIA share_media) {
            Intrinsics.checkNotNullParameter(share_media, "share_media");
            BaseActivity baseActivity = this.this$0;
            baseActivity.showDialog(baseActivity.getString(R.string.txt_loading));
        }
    };

    private final void dismissShareDialog() {
        Dialog dialog = this.mShareDialog;
        if (dialog != null) {
            Intrinsics.checkNotNull(dialog);
            if (dialog.isShowing()) {
                Dialog dialog2 = this.mShareDialog;
                Intrinsics.checkNotNull(dialog2);
                dialog2.cancel();
                this.mShareDialog = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showShareDialog$lambda$0(BaseShareActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        if (!TimeCommonUtils.isFastDoubleClick()) {
            this$0.dismissShareDialog();
        }
        this$0.getScreenShot(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showShareDialog$lambda$1(BaseShareActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Dialog dialog = this$0.mShareDialog;
        if (dialog != null) {
            Intrinsics.checkNotNull(dialog);
            dialog.dismiss();
            this$0.mShareDialog = null;
        }
    }

    public final int getMItemId() {
        return this.mItemId;
    }

    public final int getMShareType() {
        return this.mShareType;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getScreenShot(int r8) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.common.BaseShareActivity.getScreenShot(int):void");
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initView() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10104 && resultCode == 0 && data == null) {
            dismissLoadingDialog();
        }
        AppExtendKt.log("onActivityResult   " + requestCode + InternalFrame.ID + resultCode + " data " + data);
        UMShareAPI.get(this).onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        UMShareAPI.get(this).release();
        if (this.umShareListener != null) {
            this.umShareListener = null;
        }
    }

    public final void setMItemId(int i) {
        this.mItemId = i;
    }

    public final void setMShareType(int i) {
        this.mShareType = i;
    }

    public final void showShareDialog() {
        if (isFinishing()) {
            return;
        }
        View inflate = View.inflate(this, R.layout.layout_share_dialog, null);
        final int screenHeight = DensityUtil.getScreenHeight();
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.rv_share);
        recyclerView.setOverScrollMode(2);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        Integer[] numArr = this.mImgRes;
        List listOf = CollectionsKt.listOf(Arrays.copyOf(numArr, numArr.length));
        final int i = R.layout.layout_item_share_icon;
        final List mutableList = CollectionsKt.toMutableList((Collection) listOf);
        BaseQuickAdapter<Integer, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<Integer, BaseViewHolder>(this, i, mutableList) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseShareActivity$showShareDialog$adapter$1
            final /* synthetic */ BaseShareActivity<VB> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter
            public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, Integer num) {
                convert(baseViewHolder, num.intValue());
            }

            public void convert(@NotNull BaseViewHolder holder, int item) {
                int[] iArr;
                Integer[] numArr2;
                Intrinsics.checkNotNullParameter(holder, "holder");
                int i2 = R.id.tv_share_name;
                iArr = ((BaseShareActivity) this.this$0).mShareStr;
                holder.setText(i2, iArr[holder.getAdapterPosition()]);
                int i3 = R.id.iv_share_icon;
                numArr2 = ((BaseShareActivity) this.this$0).mImgRes;
                holder.setImageResource(i3, numArr2[holder.getAdapterPosition()].intValue());
                ImageView imageView = (ImageView) holder.getView(R.id.iv_share_icon);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int i4 = (int) (screenHeight * 0.09d);
                layoutParams.width = i4;
                layoutParams.height = i4;
                imageView.setLayoutParams(layoutParams);
            }
        };
        recyclerView.setAdapter(baseQuickAdapter);
        baseQuickAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: w2
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i2) {
                BaseShareActivity.showShareDialog$lambda$0(BaseShareActivity.this, baseQuickAdapter2, view, i2);
            }
        });
        View findViewById = inflate.findViewById(R.id.tv_cancel);
        Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type android.widget.ImageView");
        ((ImageView) findViewById).setOnClickListener(new View.OnClickListener() { // from class: x2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseShareActivity.showShareDialog$lambda$1(BaseShareActivity.this, view);
            }
        });
        Dialog dialog = new Dialog(this, R.style.ActionSheetDialogStyle2);
        this.mShareDialog = dialog;
        Intrinsics.checkNotNull(dialog);
        dialog.setContentView(inflate);
        Dialog dialog2 = this.mShareDialog;
        Intrinsics.checkNotNull(dialog2);
        Window window = dialog2.getWindow();
        if (window != null) {
            window.setGravity(8388691);
            Dialog dialog3 = this.mShareDialog;
            Intrinsics.checkNotNull(dialog3);
            dialog3.setCancelable(true);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = 0;
            attributes.height = (int) (screenHeight * 0.32d);
            attributes.width = DensityUtil.getScreenWidth();
            window.setAttributes(attributes);
            if (isFinishing()) {
                return;
            }
            Dialog dialog4 = this.mShareDialog;
            Intrinsics.checkNotNull(dialog4);
            dialog4.show();
        }
    }
}
