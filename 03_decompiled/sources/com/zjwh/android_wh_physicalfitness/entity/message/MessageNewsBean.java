package com.zjwh.android_wh_physicalfitness.entity.message;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/message/MessageNewsBean;", "", "articleIds", "", "topicIds", "newList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/message/MessageNewBean;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getArticleIds", "()Ljava/lang/String;", "setArticleIds", "(Ljava/lang/String;)V", "getNewList", "()Ljava/util/List;", "setNewList", "(Ljava/util/List;)V", "getTopicIds", "setTopicIds", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class MessageNewsBean {

    @Nullable
    private String articleIds;

    @Nullable
    private List<? extends MessageNewBean> newList;

    @Nullable
    private String topicIds;

    public MessageNewsBean() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MessageNewsBean copy$default(MessageNewsBean messageNewsBean, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = messageNewsBean.articleIds;
        }
        if ((i & 2) != 0) {
            str2 = messageNewsBean.topicIds;
        }
        if ((i & 4) != 0) {
            list = messageNewsBean.newList;
        }
        return messageNewsBean.copy(str, str2, list);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getArticleIds() {
        return this.articleIds;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getTopicIds() {
        return this.topicIds;
    }

    @Nullable
    public final List<MessageNewBean> component3() {
        return this.newList;
    }

    @NotNull
    public final MessageNewsBean copy(@Nullable String articleIds, @Nullable String topicIds, @Nullable List<? extends MessageNewBean> newList) {
        return new MessageNewsBean(articleIds, topicIds, newList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageNewsBean)) {
            return false;
        }
        MessageNewsBean messageNewsBean = (MessageNewsBean) other;
        return Intrinsics.areEqual(this.articleIds, messageNewsBean.articleIds) && Intrinsics.areEqual(this.topicIds, messageNewsBean.topicIds) && Intrinsics.areEqual(this.newList, messageNewsBean.newList);
    }

    @Nullable
    public final String getArticleIds() {
        return this.articleIds;
    }

    @Nullable
    public final List<MessageNewBean> getNewList() {
        return this.newList;
    }

    @Nullable
    public final String getTopicIds() {
        return this.topicIds;
    }

    public int hashCode() {
        String str = this.articleIds;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.topicIds;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<? extends MessageNewBean> list = this.newList;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setArticleIds(@Nullable String str) {
        this.articleIds = str;
    }

    public final void setNewList(@Nullable List<? extends MessageNewBean> list) {
        this.newList = list;
    }

    public final void setTopicIds(@Nullable String str) {
        this.topicIds = str;
    }

    @NotNull
    public String toString() {
        return "MessageNewsBean(articleIds=" + this.articleIds + ", topicIds=" + this.topicIds + ", newList=" + this.newList + ")";
    }

    public MessageNewsBean(@Nullable String str, @Nullable String str2, @Nullable List<? extends MessageNewBean> list) {
        this.articleIds = str;
        this.topicIds = str2;
        this.newList = list;
    }

    public /* synthetic */ MessageNewsBean(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : list);
    }
}
