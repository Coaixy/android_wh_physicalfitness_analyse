package com.zjwh.android_wh_physicalfitness.common.action;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import com.alipay.sdk.widget.d;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u001a\u001a\u00020\u000e2\b\b\u0001\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/action/TitleBarAction;", "Lcom/hjq/bar/OnTitleBarListener;", "getLeftIcon", "Landroid/graphics/drawable/Drawable;", "getLeftTitle", "", "getRightIcon", "getRightTitle", "getTitleBar", "Lcom/hjq/bar/TitleBar;", "obtainTitleBar", "group", "Landroid/view/ViewGroup;", "onLeftClick", "", "titleBar", "onRightClick", "onTitleClick", "setLeftIcon", "drawable", "id", "", "setLeftTitle", "text", "setRightIcon", "setRightTitle", d.f, "title", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface TitleBarAction extends OnTitleBarListener {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static Drawable getLeftIcon(@NotNull TitleBarAction titleBarAction) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar != null) {
                return titleBar.getLeftIcon();
            }
            return null;
        }

        @Nullable
        public static CharSequence getLeftTitle(@NotNull TitleBarAction titleBarAction) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar != null) {
                return titleBar.getLeftTitle();
            }
            return null;
        }

        @Nullable
        public static Drawable getRightIcon(@NotNull TitleBarAction titleBarAction) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar != null) {
                return titleBar.getRightIcon();
            }
            return null;
        }

        @Nullable
        public static CharSequence getRightTitle(@NotNull TitleBarAction titleBarAction) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar != null) {
                return titleBar.getRightTitle();
            }
            return null;
        }

        @Nullable
        public static TitleBar obtainTitleBar(@NotNull TitleBarAction titleBarAction, @Nullable ViewGroup viewGroup) {
            TitleBar obtainTitleBar;
            if (viewGroup == null) {
                return null;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof TitleBar) {
                    return (TitleBar) childAt;
                }
                if ((childAt instanceof ViewGroup) && (obtainTitleBar = titleBarAction.obtainTitleBar((ViewGroup) childAt)) != null) {
                    return obtainTitleBar;
                }
            }
            return null;
        }

        public static void onLeftClick(@NotNull TitleBarAction titleBarAction, @Nullable TitleBar titleBar) {
        }

        public static void onRightClick(@NotNull TitleBarAction titleBarAction, @Nullable TitleBar titleBar) {
        }

        public static void onTitleClick(@NotNull TitleBarAction titleBarAction, @Nullable TitleBar titleBar) {
        }

        public static void setLeftIcon(@NotNull TitleBarAction titleBarAction, int i) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar != null) {
                titleBar.setLeftIcon(i);
            }
        }

        public static void setLeftTitle(@NotNull TitleBarAction titleBarAction, int i) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar != null) {
                titleBar.setLeftTitle(i);
            }
        }

        public static void setRightIcon(@NotNull TitleBarAction titleBarAction, int i) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar != null) {
                titleBar.setRightIcon(i);
            }
        }

        public static void setRightTitle(@NotNull TitleBarAction titleBarAction, int i) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar != null) {
                titleBar.setRightTitle(i);
            }
        }

        public static void setTitle(@NotNull TitleBarAction titleBarAction, @StringRes int i) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar != null) {
                titleBar.setTitle(i);
            }
        }

        public static void setLeftIcon(@NotNull TitleBarAction titleBarAction, @Nullable Drawable drawable) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar == null) {
                return;
            }
            titleBar.setLeftIcon(drawable);
        }

        public static void setLeftTitle(@NotNull TitleBarAction titleBarAction, @Nullable CharSequence charSequence) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar == null) {
                return;
            }
            titleBar.setLeftTitle(charSequence);
        }

        public static void setRightIcon(@NotNull TitleBarAction titleBarAction, @Nullable Drawable drawable) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar == null) {
                return;
            }
            titleBar.setRightIcon(drawable);
        }

        public static void setRightTitle(@NotNull TitleBarAction titleBarAction, @Nullable CharSequence charSequence) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar == null) {
                return;
            }
            titleBar.setRightTitle(charSequence);
        }

        public static void setTitle(@NotNull TitleBarAction titleBarAction, @Nullable CharSequence charSequence) {
            TitleBar titleBar = titleBarAction.getTitleBar();
            if (titleBar == null) {
                return;
            }
            titleBar.setTitle(charSequence);
        }
    }

    @Nullable
    Drawable getLeftIcon();

    @Nullable
    CharSequence getLeftTitle();

    @Nullable
    Drawable getRightIcon();

    @Nullable
    CharSequence getRightTitle();

    @Nullable
    TitleBar getTitleBar();

    @Nullable
    TitleBar obtainTitleBar(@Nullable ViewGroup group);

    @Override // com.hjq.bar.OnTitleBarListener
    void onLeftClick(@Nullable TitleBar titleBar);

    @Override // com.hjq.bar.OnTitleBarListener
    void onRightClick(@Nullable TitleBar titleBar);

    @Override // com.hjq.bar.OnTitleBarListener
    void onTitleClick(@Nullable TitleBar titleBar);

    void setLeftIcon(int id);

    void setLeftIcon(@Nullable Drawable drawable);

    void setLeftTitle(int id);

    void setLeftTitle(@Nullable CharSequence text);

    void setRightIcon(int id);

    void setRightIcon(@Nullable Drawable drawable);

    void setRightTitle(int id);

    void setRightTitle(@Nullable CharSequence text);

    void setTitle(@StringRes int id);

    void setTitle(@Nullable CharSequence title);
}
