package com.zjwh.android_wh_physicalfitness.entity.authorize;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizeContentBean;", "", "showPhone", "", "text", "", "file", "", "Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizeFileBean;", "(ILjava/lang/String;Ljava/util/List;)V", "getFile", "()Ljava/util/List;", "setFile", "(Ljava/util/List;)V", "getShowPhone", "()I", "setShowPhone", "(I)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AuthorizeContentBean {

    @NotNull
    private List<AuthorizeFileBean> file;
    private int showPhone;

    @NotNull
    private String text;

    public AuthorizeContentBean(int i, @NotNull String text, @NotNull List<AuthorizeFileBean> file) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(file, "file");
        this.showPhone = i;
        this.text = text;
        this.file = file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthorizeContentBean copy$default(AuthorizeContentBean authorizeContentBean, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = authorizeContentBean.showPhone;
        }
        if ((i2 & 2) != 0) {
            str = authorizeContentBean.text;
        }
        if ((i2 & 4) != 0) {
            list = authorizeContentBean.file;
        }
        return authorizeContentBean.copy(i, str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getShowPhone() {
        return this.showPhone;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final List<AuthorizeFileBean> component3() {
        return this.file;
    }

    @NotNull
    public final AuthorizeContentBean copy(int showPhone, @NotNull String text, @NotNull List<AuthorizeFileBean> file) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(file, "file");
        return new AuthorizeContentBean(showPhone, text, file);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthorizeContentBean)) {
            return false;
        }
        AuthorizeContentBean authorizeContentBean = (AuthorizeContentBean) other;
        return this.showPhone == authorizeContentBean.showPhone && Intrinsics.areEqual(this.text, authorizeContentBean.text) && Intrinsics.areEqual(this.file, authorizeContentBean.file);
    }

    @NotNull
    public final List<AuthorizeFileBean> getFile() {
        return this.file;
    }

    public final int getShowPhone() {
        return this.showPhone;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.showPhone) * 31) + this.text.hashCode()) * 31) + this.file.hashCode();
    }

    public final void setFile(@NotNull List<AuthorizeFileBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.file = list;
    }

    public final void setShowPhone(int i) {
        this.showPhone = i;
    }

    public final void setText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    @NotNull
    public String toString() {
        return "AuthorizeContentBean(showPhone=" + this.showPhone + ", text=" + this.text + ", file=" + this.file + ")";
    }
}
