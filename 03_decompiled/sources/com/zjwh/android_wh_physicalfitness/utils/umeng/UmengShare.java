package com.zjwh.android_wh_physicalfitness.utils.umeng;

import com.huawei.openalliance.ad.constant.br;
import com.tencent.connect.common.Constants;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/umeng/UmengShare;", "", "()V", "OnShareListener", "ShareListenerWrapper", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UmengShare {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/umeng/UmengShare$OnShareListener;", "", "onCancel", "", Constants.PARAM_PLATFORM, "Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;", "onError", "t", "", "onStart", "onSucceed", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnShareListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onCancel(@NotNull OnShareListener onShareListener, @Nullable Platform platform) {
            }

            public static void onError(@NotNull OnShareListener onShareListener, @Nullable Platform platform, @NotNull Throwable t) {
                Intrinsics.checkNotNullParameter(t, "t");
            }

            public static void onStart(@NotNull OnShareListener onShareListener, @Nullable Platform platform) {
            }
        }

        void onCancel(@Nullable Platform platform);

        void onError(@Nullable Platform platform, @NotNull Throwable t);

        void onStart(@Nullable Platform platform);

        void onSucceed(@Nullable Platform platform);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/umeng/UmengShare$ShareListenerWrapper;", "Lcom/umeng/socialize/UMShareListener;", Constants.PARAM_PLATFORM, "Lcom/umeng/socialize/bean/SHARE_MEDIA;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/utils/umeng/UmengShare$OnShareListener;", "(Lcom/umeng/socialize/bean/SHARE_MEDIA;Lcom/zjwh/android_wh_physicalfitness/utils/umeng/UmengShare$OnShareListener;)V", "Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;", "onCancel", "", "onError", "t", "", "onResult", "onStart", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ShareListenerWrapper implements UMShareListener {

        @Nullable
        private OnShareListener listener;

        @NotNull
        private Platform platform;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SHARE_MEDIA.values().length];
                try {
                    iArr[SHARE_MEDIA.QQ.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SHARE_MEDIA.QZONE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SHARE_MEDIA.WEIXIN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SHARE_MEDIA.WEIXIN_CIRCLE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SHARE_MEDIA.SINA.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public ShareListenerWrapper(@NotNull SHARE_MEDIA platform, @Nullable OnShareListener onShareListener) {
            Platform platform2;
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.listener = onShareListener;
            int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i == 1) {
                platform2 = Platform.QQ;
            } else if (i == 2) {
                platform2 = Platform.QZONE;
            } else if (i == 3) {
                platform2 = Platform.WECHAT;
            } else if (i == 4) {
                platform2 = Platform.CIRCLE;
            } else {
                if (i != 5) {
                    throw new IllegalStateException("are you ok?");
                }
                platform2 = Platform.SINA;
            }
            this.platform = platform2;
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onCancel(@NotNull SHARE_MEDIA platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            OnShareListener onShareListener = this.listener;
            if (onShareListener != null) {
                onShareListener.onCancel(this.platform);
            }
            this.listener = null;
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onError(@NotNull SHARE_MEDIA platform, @NotNull Throwable t) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(t, "t");
            t.printStackTrace();
            OnShareListener onShareListener = this.listener;
            if (onShareListener != null) {
                onShareListener.onError(this.platform, t);
            }
            this.listener = null;
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onResult(@NotNull SHARE_MEDIA platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            OnShareListener onShareListener = this.listener;
            if (onShareListener != null) {
                onShareListener.onSucceed(this.platform);
            }
            this.listener = null;
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onStart(@NotNull SHARE_MEDIA platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            OnShareListener onShareListener = this.listener;
            if (onShareListener != null) {
                onShareListener.onStart(this.platform);
            }
        }
    }
}
