package com.zjwh.android_wh_physicalfitness.common.action;

import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J&\u0010\u000b\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J&\u0010\u000e\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J&\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\b\u0003\u0010\u0013\u001a\u00020\u0010H\u0016¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "showComplete", "", "showEmptyLayout", "drawable", "Landroid/graphics/drawable/Drawable;", "hint", "", "showError", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout$OnRetryListener;", "showLayout", "drawableId", "", "stringId", "showLoading", "id", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface StatusAction {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void showComplete(@NotNull StatusAction statusAction) {
            StatusLayout statusLayout = statusAction.getStatusLayout();
            if (statusLayout == null || !statusLayout.isShow()) {
                return;
            }
            statusLayout.hide();
        }

        public static void showEmptyLayout(@NotNull StatusAction statusAction) {
            statusAction.showLayout(R.drawable.status_empty_ic, R.string.txt_no_data, (StatusLayout.OnRetryListener) null);
        }

        public static void showError(@NotNull StatusAction statusAction, @Nullable StatusLayout.OnRetryListener onRetryListener) {
            NetworkInfo activeNetworkInfo;
            StatusLayout statusLayout = statusAction.getStatusLayout();
            if (statusLayout != null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(statusLayout.getContext(), ConnectivityManager.class);
                if (connectivityManager == null || ((activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected())) {
                    statusAction.showLayout(R.drawable.status_network_ic, R.string.txt_check_network, onRetryListener);
                } else {
                    statusAction.showLayout(R.drawable.status_network_ic, R.string.txt_check_network, onRetryListener);
                }
            }
        }

        public static void showLayout(@NotNull StatusAction statusAction, @DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener) {
            StatusLayout statusLayout = statusAction.getStatusLayout();
            if (statusLayout != null) {
                statusAction.showLayout(ContextCompat.getDrawable(statusLayout.getContext(), i), statusLayout.getContext().getString(i2), onRetryListener);
            }
        }

        public static void showLoading(@NotNull StatusAction statusAction, @RawRes int i) {
            StatusLayout statusLayout = statusAction.getStatusLayout();
            if (statusLayout != null) {
                statusLayout.show();
                statusLayout.setAnimResource(i);
                statusLayout.setHint("");
                statusLayout.setOnRetryListener(null);
            }
        }

        public static /* synthetic */ void showLoading$default(StatusAction statusAction, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
            }
            if ((i2 & 1) != 0) {
                i = R.raw.progress;
            }
            statusAction.showLoading(i);
        }

        public static void showEmptyLayout(@NotNull StatusAction statusAction, @Nullable Drawable drawable, @Nullable CharSequence charSequence) {
            StatusLayout statusLayout = statusAction.getStatusLayout();
            if (statusLayout != null) {
                if (drawable == null) {
                    drawable = ContextCompat.getDrawable(statusLayout.getContext(), R.drawable.status_empty_ic);
                }
                if (charSequence == null) {
                    charSequence = statusLayout.getContext().getString(R.string.txt_no_data);
                    Intrinsics.checkNotNullExpressionValue(charSequence, "getString(...)");
                }
                statusAction.showLayout(drawable, charSequence, (StatusLayout.OnRetryListener) null);
            }
        }

        public static void showLayout(@NotNull StatusAction statusAction, @Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
            StatusLayout statusLayout = statusAction.getStatusLayout();
            if (statusLayout != null) {
                statusLayout.show();
                statusLayout.setIcon(drawable);
                statusLayout.setHint(charSequence);
                statusLayout.setOnRetryListener(onRetryListener);
            }
        }

        public static void showError(@NotNull StatusAction statusAction, @Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
            NetworkInfo activeNetworkInfo;
            StatusLayout statusLayout = statusAction.getStatusLayout();
            if (statusLayout != null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(statusLayout.getContext(), ConnectivityManager.class);
                if (connectivityManager != null && ((activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected())) {
                    statusAction.showLayout(R.drawable.status_network_ic, R.string.txt_check_network, onRetryListener);
                    return;
                }
                if (drawable == null) {
                    drawable = ContextCompat.getDrawable(statusLayout.getContext(), R.drawable.status_network_ic);
                }
                statusAction.showLayout(drawable, charSequence, onRetryListener);
            }
        }
    }

    @Nullable
    StatusLayout getStatusLayout();

    void showComplete();

    void showEmptyLayout();

    void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence hint);

    void showError(@Nullable Drawable drawable, @Nullable CharSequence hint, @Nullable StatusLayout.OnRetryListener listener);

    void showError(@Nullable StatusLayout.OnRetryListener listener);

    void showLayout(@DrawableRes int drawableId, @StringRes int stringId, @Nullable StatusLayout.OnRetryListener listener);

    void showLayout(@Nullable Drawable drawable, @Nullable CharSequence hint, @Nullable StatusLayout.OnRetryListener listener);

    void showLoading(@RawRes int id);
}
