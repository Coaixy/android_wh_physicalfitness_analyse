package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.camera.core.impl.utils.Exif;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.amap.api.services.core.AMapException;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.baiduFace.BaiDuHttpUtil;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.BodyDetect;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.Face;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.FaceEntity;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.Result;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JH\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132 \u0010\u0014\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0016\u0012\u0004\u0012\u00020\u000f0\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0019H\u0007J\u0006\u0010\u001a\u001a\u00020\u000fJ(\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J\u0016\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!J\u001c\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006#"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/FaceViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "baiDuToken", "", "getBaiDuToken", "()Ljava/lang/String;", "setBaiDuToken", "(Ljava/lang/String;)V", "faceState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getFaceState", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "getFace", "", "context", "Landroid/content/Context;", "picPath", "Landroid/net/Uri;", "onSuccess", "Lkotlin/Function1;", "Lkotlin/Pair;", "", "isLoading", "Lkotlin/Function0;", "getToken", "handleFacialInfo", "data", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/FaceEntity;", "imageBase64", "setPrivacySpannable", "textView", "Landroid/widget/TextView;", "uploadFaceImage", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceViewModel extends ViewModel {

    @Nullable
    private String baiDuToken;

    @NotNull
    private final MutableStateFlow<Integer> faceState = StateFlowKt.MutableStateFlow(0);

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Boolean, String> handleFacialInfo(FaceEntity data, String imageBase64) {
        if (data == null) {
            return new Pair<>(Boolean.FALSE, AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
        }
        if (data.getResult() == null) {
            return new Pair<>(Boolean.FALSE, "图片中的人脸数量不合格");
        }
        Result result = data.getResult();
        List<Face> face_list = result.getFace_list();
        if (face_list == null || face_list.isEmpty()) {
            return new Pair<>(Boolean.FALSE, "图片中的人脸数量不合格");
        }
        Face face = result.getFace_list().get(0);
        return result.getFace_num() <= 0 ? new Pair<>(Boolean.FALSE, "图片中未检测到人脸") : result.getFace_num() > 1 ? new Pair<>(Boolean.FALSE, "图片中检测到多个人") : face.getFace_probability() < 0.8d ? new Pair<>(Boolean.FALSE, "图片不合格") : (face.getQuality().getOcclusion().getLeft_eye() <= 0.3d || face.getQuality().getOcclusion().getRight_eye() <= 0.3d) ? face.getQuality().getOcclusion().getNose() > 0.3d ? new Pair<>(Boolean.FALSE, "鼻子被遮挡") : face.getQuality().getOcclusion().getMouth() > 0.3d ? new Pair<>(Boolean.FALSE, "嘴巴被遮挡") : (face.getQuality().getOcclusion().getLeft_cheek() <= 0.3d || face.getQuality().getOcclusion().getRight_cheek() <= 0.3d) ? face.getQuality().getOcclusion().getChin_contour() > 0.3d ? new Pair<>(Boolean.FALSE, "下巴被遮挡") : face.getQuality().getBlur() > 0.7d ? new Pair<>(Boolean.FALSE, "图片较模糊") : (face.getAngle().getPitch() <= 20.0d || face.getAngle().getPitch() >= -20.0d) ? (face.getAngle().getYaw() <= 20.0d || face.getAngle().getYaw() >= -20.0d) ? face.getQuality().getCompleteness() != 1 ? new Pair<>(Boolean.FALSE, "人脸未拍摄全") : (face.getMask().getType() == 0 || face.getMask().getProbability() >= 0.5d) ? (face.getEye_status().getLeft_eye() >= 0.3d || face.getEye_status().getRight_eye() >= 0.3d) ? new Pair<>(Boolean.TRUE, imageBase64) : new Pair<>(Boolean.FALSE, "眼睛未张开") : new Pair<>(Boolean.FALSE, "疑似戴口罩") : new Pair<>(Boolean.FALSE, "角度不合格，未正脸拍摄") : new Pair<>(Boolean.FALSE, "角度不合格，低头或抬头") : new Pair<>(Boolean.FALSE, "脸颊被遮挡") : new Pair<>(Boolean.FALSE, "眼睛被遮挡");
    }

    @Nullable
    public final String getBaiDuToken() {
        return this.baiDuToken;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"RestrictedApi"})
    public final void getFace(@NotNull Context context, @NotNull Uri picPath, @NotNull Function1<? super Pair<Boolean, String>, Unit> onSuccess, @NotNull Function0<Unit> isLoading) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(picPath, "picPath");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(isLoading, "isLoading");
        String str = this.baiDuToken;
        if (str == null || str.length() == 0) {
            AppExtendKt.toast("百度token获取失败");
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = "";
        objectRef.element = "";
        InputStream openInputStream = context.getContentResolver().openInputStream(picPath);
        if (openInputStream == null) {
            AppExtendKt.toast("照片读取失败");
            return;
        }
        isLoading.invoke();
        Exif createFromInputStream = Exif.createFromInputStream(openInputStream);
        Intrinsics.checkNotNullExpressionValue(createFromInputStream, "createFromInputStream(...)");
        BodyDetect createBody = BaiDuHttpUtil.INSTANCE.createBody(context, picPath, createFromInputStream.getRotation());
        if (createBody != null) {
            String image = createBody.getImage();
            T t = str2;
            if (image != null) {
                t = image;
            }
            objectRef.element = t;
        } else {
            createBody = null;
        }
        if (createBody != null) {
            FlowKt.launchIn(FlowKt.onEach(FlowKt.m2405catch(FlowKt.flow(new FaceViewModel$getFace$1(this, createBody, null)), new FaceViewModel$getFace$2(onSuccess, null)), new FaceViewModel$getFace$3(onSuccess, this, objectRef, null)), ViewModelKt.getViewModelScope(this));
        } else {
            onSuccess.invoke(new Pair(Boolean.FALSE, "图片解析错误"));
        }
    }

    @NotNull
    public final MutableStateFlow<Integer> getFaceState() {
        return this.faceState;
    }

    public final void getToken() {
        FlowKt.launchIn(FlowKt.onEach(FlowKt.flow(new FaceViewModel$getToken$1(null)), new FaceViewModel$getToken$2(this, null)), ViewModelKt.getViewModelScope(this));
    }

    public final void setBaiDuToken(@Nullable String str) {
        this.baiDuToken = str;
    }

    public final void setPrivacySpannable(@NotNull final Context context, @NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textView, "textView");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("我已同意并阅读《隐私协议》");
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel$setPrivacySpannable$privacyClick$1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Activity scanForActivity = Utils.scanForActivity(context);
                Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                companion.start(scanForActivity, context.getString(R.string.secret_url));
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NotNull TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(ContextCompat.getColor(context, R.color.color_primary));
                ds.setUnderlineText(false);
                ds.clearShadowLayer();
            }
        }, 7, 13, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, R.color.color_primary)), 7, 13, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringBuilder);
    }

    public final void uploadFaceImage(@NotNull String imageBase64, @NotNull Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(imageBase64, "imageBase64");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        FlowKt.launchIn(FlowKt.onEach(RequestManager.INSTANCE.sendRequest(new FaceViewModel$uploadFaceImage$1(imageBase64, null)), new FaceViewModel$uploadFaceImage$2(this, onSuccess, null)), ViewModelKt.getViewModelScope(this));
    }
}
