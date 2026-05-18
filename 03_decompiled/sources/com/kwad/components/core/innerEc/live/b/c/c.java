package com.kwad.components.core.innerEc.live.b.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.components.core.innerEc.live.base.QLiveMessage;
import com.kwad.components.core.innerEc.live.base.UserInfo;
import com.kwad.components.core.innerEc.live.comment.history.HistoryCommentsResponse;
import com.kwad.components.core.innerEc.live.comment.history.b;
import com.kwad.components.core.innerEc.live.comment.sendcomment.LiveSendCommentResponse;
import com.kwad.components.core.innerEc.live.comment.sendcomment.b;
import com.kwad.components.core.innerEc.live.widget.LiveCommentsView;
import com.kwad.components.core.innerEc.live.widget.OverScrollLayout;
import com.kwad.components.core.innerEc.live.widget.f;
import com.kwad.components.core.innerEc.live.widget.g;
import com.kwad.components.core.innerEc.live.widget.p;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbCommentFeed;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCFeedPush;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSystemNoticeFeed;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.core.innerEc.live.b.a.a {
    private OverScrollLayout UB;
    private LiveCommentsView UC;
    private com.kwad.components.core.innerEc.live.widget.h UD;
    private com.kwad.components.core.innerEc.live.widget.f UE;
    private com.kwad.components.core.innerEc.live.widget.j UL;
    private com.kwad.components.core.innerEc.live.comment.history.b UN;
    private com.kwad.components.core.innerEc.live.comment.sendcomment.b UP;
    private ViewGroup US;
    private EditText UT;
    private View UU;
    private View UV;
    private ViewGroup UW;
    private Handler iS = new Handler(Looper.getMainLooper());
    private int UF = 0;
    private int UG = 8;
    private boolean UH = false;
    private List<String> UI = new ArrayList();
    private boolean UJ = true;
    private boolean UK = false;
    private int UM = 0;
    private boolean UO = false;
    private List<com.kwad.components.core.innerEc.live.widget.c> UQ = new ArrayList();
    private final Object UR = new Object();
    private boolean UX = false;
    private com.kwad.components.core.innerEc.live.config.a Uz = new com.kwad.components.core.innerEc.live.config.a() { // from class: com.kwad.components.core.innerEc.live.b.c.c.5
        @Override // com.kwad.components.core.innerEc.live.config.a
        public final void a(@NonNull com.kwad.components.core.innerEc.live.config.net.g gVar) {
        }

        @Override // com.kwad.components.core.innerEc.live.config.a
        public final void b(@NonNull com.kwad.components.core.innerEc.live.config.net.g gVar) {
            c.this.UX = gVar.TT.TI.TQ;
        }
    };
    private SCMessageListener UY = new com.kwad.components.core.innerEc.live.g.c() { // from class: com.kwad.components.core.innerEc.live.b.c.c.6
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.components.core.innerEc.live.g.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void g(PbSCFeedPush pbSCFeedPush) {
            if (pbSCFeedPush == null) {
                com.kwad.sdk.core.d.c.w("LiveAdCommentsPresenter", "scFeedPush is null");
                return;
            }
            List<PbSystemNoticeFeed> systemNoticeFeeds = pbSCFeedPush.getSystemNoticeFeeds();
            if (!c.this.UH && systemNoticeFeeds != null && systemNoticeFeeds.size() > 0) {
                c.b(c.this, true);
                c cVar = c.this;
                cVar.a(new com.kwad.components.core.innerEc.live.widget.c(com.kwad.components.core.innerEc.live.comment.a.a(cVar.getContext(), c.a(c.this, systemNoticeFeeds.get(0).getContent(), "")), 1), false);
            }
            List<PbCommentFeed> commentFeeds = pbSCFeedPush.getCommentFeeds();
            if (commentFeeds == null || commentFeeds.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < commentFeeds.size(); i++) {
                PbCommentFeed pbCommentFeed = commentFeeds.get(i);
                if (!c.this.UI.contains(pbCommentFeed.getCommentId())) {
                    c.this.UI.add(pbCommentFeed.getCommentId());
                    arrayList.add(new com.kwad.components.core.innerEc.live.widget.c(com.kwad.components.core.innerEc.live.comment.a.a(c.this.getContext(), c.a(c.this, pbCommentFeed.getContent(), pbCommentFeed.getUser().getUserName()))));
                }
            }
            c.this.a((List<com.kwad.components.core.innerEc.live.widget.c>) arrayList, true);
        }
    };
    private b.a UZ = new b.a() { // from class: com.kwad.components.core.innerEc.live.b.c.c.7
        @Override // com.kwad.components.core.innerEc.live.comment.history.b.a
        @SuppressLint({"NotifyDataSetChanged"})
        public final void c(HistoryCommentsResponse historyCommentsResponse) {
            if (historyCommentsResponse != null && !historyCommentsResponse.historyFeedList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < historyCommentsResponse.historyFeedList.size(); i++) {
                    PbCommentFeed pbCommentFeed = historyCommentsResponse.historyFeedList.get(i);
                    if (!c.this.UI.contains(pbCommentFeed.getCommentId())) {
                        c.this.UI.add(pbCommentFeed.getCommentId());
                        arrayList.add(new com.kwad.components.core.innerEc.live.widget.c(com.kwad.components.core.innerEc.live.comment.a.a(c.this.getContext(), c.a(c.this, pbCommentFeed.getContent(), pbCommentFeed.getUser().getUserName()))));
                    }
                }
                c.this.UD.p(arrayList);
            }
            c.c(c.this, true);
            c.this.rQ();
            c.this.UD.notifyDataSetChanged();
        }

        @Override // com.kwad.components.core.innerEc.live.comment.history.b.a
        public final void rB() {
            c.c(c.this, true);
            c.this.rQ();
        }
    };
    private b.a Va = new b.a() { // from class: com.kwad.components.core.innerEc.live.b.c.c.8
        @Override // com.kwad.components.core.innerEc.live.comment.sendcomment.b.a
        public final void a(LiveSendCommentResponse liveSendCommentResponse, com.kwad.components.core.innerEc.live.base.b bVar) {
            if ((liveSendCommentResponse != null && liveSendCommentResponse.commentCode == 228205) || liveSendCommentResponse == null || TextUtils.isEmpty(liveSendCommentResponse.commentId)) {
                return;
            }
            ae.U(c.this.getContext(), "评论成功");
            if (c.this.UI.contains(liveSendCommentResponse.commentId)) {
                return;
            }
            c.this.UI.add(liveSendCommentResponse.commentId);
            c cVar = c.this;
            Context context = cVar.getContext();
            c cVar2 = c.this;
            cVar.a(new com.kwad.components.core.innerEc.live.widget.c(com.kwad.components.core.innerEc.live.comment.a.a(context, c.a(cVar2, bVar.content, cVar2.rP()))));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public String rP() {
        String qQ = com.kwad.components.core.innerEc.e.qR().qQ();
        if (TextUtils.isEmpty(qQ)) {
            return "广告联盟用户";
        }
        if (!this.UX) {
            return qQ;
        }
        return qQ.substring(0, 1) + "***";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rQ() {
        synchronized (this.UR) {
            try {
                if (!this.UQ.isEmpty()) {
                    this.UD.p(new ArrayList(this.UQ));
                    this.UQ.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rR() {
        if (this.UM != 0) {
            rS();
        } else if (rX()) {
            rU();
        } else {
            rV();
        }
    }

    private void rS() {
        by.s(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rT() {
        this.UJ = false;
    }

    private void rU() {
        this.UJ = true;
    }

    private void rV() {
        if (!this.UK || this.UJ) {
            by.a(new bi() { // from class: com.kwad.components.core.innerEc.live.b.c.c.9
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.this.rW();
                }
            }, this, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rW() {
        RecyclerView.Adapter adapter;
        int itemCount;
        if (sa() || this.UL.sY() || (adapter = this.UC.getAdapter()) == null || (itemCount = adapter.getItemCount()) <= 0) {
            return;
        }
        this.UC.smoothScrollToPosition(itemCount - 1);
    }

    private boolean rX() {
        if (this.UC.getChildCount() == 0 || this.UC.getAdapter() == null) {
            return true;
        }
        LiveCommentsView liveCommentsView = this.UC;
        View childAt = liveCommentsView.getChildAt(liveCommentsView.getChildCount() - 1);
        return childAt.getBottom() - this.UG <= this.UC.getHeight() - this.UC.getPaddingBottom() && this.UC.getChildAdapterPosition(childAt) == this.UC.getAdapter().getItemCount() - 1;
    }

    private void rY() {
        com.kwad.components.core.innerEc.live.widget.f fVar = new com.kwad.components.core.innerEc.live.widget.f(this.UC);
        this.UE = fVar;
        fVar.setOrientation(1);
        this.UE.setStackFromEnd(true);
        this.UE.a(new f.a(true, 250, 200));
        this.UE.aL(true);
        this.UC.setLayoutManager(this.UE);
    }

    private void rZ() {
        this.UC.setCustomFadingEdgeLength(com.kwad.sdk.c.a.a.a(getContext(), 24.0f));
        this.UC.setCustomFadingEdgeTop(0);
    }

    private boolean sa() {
        return this.UE.sR() instanceof g.e;
    }

    @Override // com.kwad.components.core.innerEc.live.b.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.TC.Uq.add(new com.kwad.sdk.g.b<Object, Object>() { // from class: com.kwad.components.core.innerEc.live.b.c.c.3
            @Override // com.kwad.sdk.g.b
            public final Object apply(Object obj) {
                c cVar = c.this;
                View c = cVar.c(cVar.UW, "commentContainer");
                com.kwad.sdk.core.d.c.d("LiveAdCommentsPresenter", "find commentContainer view: " + c);
                if (c == null || !(c instanceof ViewGroup)) {
                    return null;
                }
                p.b((ViewGroup) c, c.this.UV);
                return null;
            }
        });
        this.TC.Ur = new com.kwad.sdk.g.b<Object, Object>() { // from class: com.kwad.components.core.innerEc.live.b.c.c.4
            @Override // com.kwad.sdk.g.b
            @SuppressLint({"NotifyDataSetChanged"})
            public final Object apply(Object obj) {
                c.this.UD.notifyDataSetChanged();
                return null;
            }
        };
        com.kwad.components.core.innerEc.live.widget.i iVar = new com.kwad.components.core.innerEc.live.widget.i();
        iVar.YN = true;
        this.UL = new com.kwad.components.core.innerEc.live.widget.j(iVar, this.UC, getActivity());
        com.kwad.components.core.innerEc.live.b.a.b bVar = this.TC;
        bVar.Un = this.UD;
        com.kwad.components.core.innerEc.live.comment.history.b bVar2 = new com.kwad.components.core.innerEc.live.comment.history.b(bVar.mAdTemplate);
        this.UN = bVar2;
        bVar2.a(this.UZ);
        this.UN.rz();
        this.UP = new com.kwad.components.core.innerEc.live.comment.sendcomment.b(this.TC.mAdTemplate);
        this.TC.Uj.registerSCMessageListener(this.UY);
        this.TC.Uh.a(this.Uz);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.UW = (ViewGroup) findViewById(R.id.ksad_live_ad_container);
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.ksad_live_comments_layout, (ViewGroup) null);
        this.UV = inflate;
        OverScrollLayout overScrollLayout = (OverScrollLayout) inflate.findViewById(R.id.ksad_live_comments_container);
        this.UB = overScrollLayout;
        overScrollLayout.setOverScrollType(OverScrollLayout.OverScrollType.ONLY_DOWN_DRAG);
        LiveCommentsView liveCommentsView = (LiveCommentsView) this.UV.findViewById(R.id.ksad_live_comments_recyclerview);
        this.UC = liveCommentsView;
        liveCommentsView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.kwad.components.core.innerEc.live.b.c.c.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                c.this.UM = i;
                c.this.rR();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (i2 >= 0 || c.this.UM != 1) {
                    return;
                }
                c.this.rT();
                c.this.UE.aL(false);
            }
        });
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.comment_edit_root);
        this.US = viewGroup;
        viewGroup.setVisibility(8);
        this.UT = (EditText) findViewById(R.id.ksad_comment_edit);
        View findViewById = findViewById(R.id.ksad_comment_send);
        this.UU = findViewById;
        findViewById.setOnClickListener(new com.kwad.components.core.innerEc.live.i.b(new View.OnClickListener() { // from class: com.kwad.components.core.innerEc.live.b.c.c.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String obj = c.this.UT.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    ae.c(c.this.getContext(), "说点什么吧~", 0);
                    return;
                }
                c.this.UP.a(obj, c.this.Va);
                c.this.sb();
                c.this.UT.setText("");
                c.this.US.setVisibility(8);
            }
        }));
        rY();
        com.kwad.components.core.innerEc.live.widget.h hVar = new com.kwad.components.core.innerEc.live.widget.h();
        this.UD = hVar;
        this.UC.setAdapter(hVar);
        rZ();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.UN.b(this.UZ);
        sb();
        synchronized (this.UR) {
            this.UQ.clear();
        }
        this.TC.Uj.unregisterSCMessageListener(this.UY);
        this.UI.clear();
        this.TC.Uh.b(this.Uz);
    }

    public final void sb() {
        this.US.setVisibility(8);
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.US.getWindowToken(), 2);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    public static /* synthetic */ boolean b(c cVar, boolean z) {
        cVar.UH = true;
        return true;
    }

    public static /* synthetic */ boolean c(c cVar, boolean z) {
        cVar.UO = true;
        return true;
    }

    private static QLiveMessage m(String str, String str2) {
        QLiveMessage qLiveMessage = new QLiveMessage();
        qLiveMessage.content = str;
        UserInfo userInfo = new UserInfo();
        qLiveMessage.user = userInfo;
        userInfo.userName = str2;
        return qLiveMessage;
    }

    public static /* synthetic */ QLiveMessage a(c cVar, String str, String str2) {
        return m(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View c(View view, String str) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getContentDescription() != null && childAt.getContentDescription().toString().contains(str)) {
                return childAt;
            }
            View c = c(childAt, str);
            if (c != null) {
                return c;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.kwad.components.core.innerEc.live.widget.c cVar, boolean z) {
        if (z && !this.UO) {
            synchronized (this.UR) {
                this.UQ.add(cVar);
            }
        } else {
            this.UD.b(cVar);
            if (z) {
                a(g.c.YA);
                rW();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<com.kwad.components.core.innerEc.live.widget.c> list, boolean z) {
        if (z && !this.UO) {
            synchronized (this.UR) {
                this.UQ.addAll(list);
            }
        } else {
            this.UD.p(list);
            if (z) {
                a(g.c.YA);
                rW();
            }
        }
    }

    private void a(com.kwad.components.core.innerEc.live.widget.g gVar) {
        this.UE.b(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.kwad.components.core.innerEc.live.widget.c cVar) {
        a(cVar, true);
    }
}
