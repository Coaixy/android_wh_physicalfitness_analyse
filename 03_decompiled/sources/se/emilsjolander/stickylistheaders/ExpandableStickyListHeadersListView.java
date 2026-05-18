package se.emilsjolander.stickylistheaders;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class ExpandableStickyListHeadersListView extends StickyListHeadersListView {
    public static final int ANIMATION_COLLAPSE = 1;
    public static final int ANIMATION_EXPAND = 0;
    IAnimationExecutor mDefaultAnimExecutor;
    ExpandableStickyListHeadersAdapter mExpandableStickyListHeadersAdapter;

    public interface IAnimationExecutor {
        void executeAnim(View target, int animType);
    }

    public ExpandableStickyListHeadersListView(Context context) {
        super(context);
        this.mDefaultAnimExecutor = new IAnimationExecutor() { // from class: se.emilsjolander.stickylistheaders.ExpandableStickyListHeadersListView.1
            @Override // se.emilsjolander.stickylistheaders.ExpandableStickyListHeadersListView.IAnimationExecutor
            public void executeAnim(View target, int animType) {
                if (animType == 0) {
                    target.setVisibility(0);
                } else if (animType == 1) {
                    target.setVisibility(8);
                }
            }
        };
    }

    private void animateView(final View target, final int type) {
        IAnimationExecutor iAnimationExecutor;
        if (type == 0 && target.getVisibility() == 0) {
            return;
        }
        if ((1 != type || target.getVisibility() == 0) && (iAnimationExecutor = this.mDefaultAnimExecutor) != null) {
            iAnimationExecutor.executeAnim(target, type);
        }
    }

    public void collapse(long headerId) {
        if (this.mExpandableStickyListHeadersAdapter.isHeaderCollapsed(headerId)) {
            return;
        }
        this.mExpandableStickyListHeadersAdapter.collapse(headerId);
        List<View> itemViewsByHeaderId = this.mExpandableStickyListHeadersAdapter.getItemViewsByHeaderId(headerId);
        if (itemViewsByHeaderId == null) {
            return;
        }
        Iterator<View> it = itemViewsByHeaderId.iterator();
        while (it.hasNext()) {
            animateView(it.next(), 1);
        }
    }

    public void expand(long headerId) {
        if (this.mExpandableStickyListHeadersAdapter.isHeaderCollapsed(headerId)) {
            this.mExpandableStickyListHeadersAdapter.expand(headerId);
            List<View> itemViewsByHeaderId = this.mExpandableStickyListHeadersAdapter.getItemViewsByHeaderId(headerId);
            if (itemViewsByHeaderId == null) {
                return;
            }
            Iterator<View> it = itemViewsByHeaderId.iterator();
            while (it.hasNext()) {
                animateView(it.next(), 0);
            }
        }
    }

    public long findItemIdByView(View view) {
        return this.mExpandableStickyListHeadersAdapter.findItemIdByView(view);
    }

    public View findViewByItemId(long itemId) {
        return this.mExpandableStickyListHeadersAdapter.findViewByItemId(itemId);
    }

    public boolean isHeaderCollapsed(long headerId) {
        return this.mExpandableStickyListHeadersAdapter.isHeaderCollapsed(headerId);
    }

    @Override // se.emilsjolander.stickylistheaders.StickyListHeadersListView
    public void setAdapter(StickyListHeadersAdapter adapter) {
        ExpandableStickyListHeadersAdapter expandableStickyListHeadersAdapter = new ExpandableStickyListHeadersAdapter(adapter);
        this.mExpandableStickyListHeadersAdapter = expandableStickyListHeadersAdapter;
        super.setAdapter(expandableStickyListHeadersAdapter);
    }

    public void setAnimExecutor(IAnimationExecutor animExecutor) {
        this.mDefaultAnimExecutor = animExecutor;
    }

    @Override // se.emilsjolander.stickylistheaders.StickyListHeadersListView
    public ExpandableStickyListHeadersAdapter getAdapter() {
        return this.mExpandableStickyListHeadersAdapter;
    }

    public ExpandableStickyListHeadersListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mDefaultAnimExecutor = new IAnimationExecutor() { // from class: se.emilsjolander.stickylistheaders.ExpandableStickyListHeadersListView.1
            @Override // se.emilsjolander.stickylistheaders.ExpandableStickyListHeadersListView.IAnimationExecutor
            public void executeAnim(View target, int animType) {
                if (animType == 0) {
                    target.setVisibility(0);
                } else if (animType == 1) {
                    target.setVisibility(8);
                }
            }
        };
    }

    public ExpandableStickyListHeadersListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mDefaultAnimExecutor = new IAnimationExecutor() { // from class: se.emilsjolander.stickylistheaders.ExpandableStickyListHeadersListView.1
            @Override // se.emilsjolander.stickylistheaders.ExpandableStickyListHeadersListView.IAnimationExecutor
            public void executeAnim(View target, int animType) {
                if (animType == 0) {
                    target.setVisibility(0);
                } else if (animType == 1) {
                    target.setVisibility(8);
                }
            }
        };
    }
}
