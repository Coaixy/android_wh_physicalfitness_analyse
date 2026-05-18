package com.sw.emoji;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sw.emoji.utils.EmoticonsItemDecoration;
import com.sw.emoji.utils.EmoticonsKeyboardUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class EmoticonPageView extends RelativeLayout {
    private RecyclerView mRecyclerView;

    public EmoticonPageView(Context context) {
        this(context, null);
    }

    public RecyclerView getRecyclerView() {
        return this.mRecyclerView;
    }

    public EmoticonPageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.item_emoticonpage, this).findViewById(R.id.gv_emotion);
        this.mRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(context, 8));
        this.mRecyclerView.addItemDecoration(new EmoticonsItemDecoration(8, EmoticonsKeyboardUtils.dip2px(context, 9.0f), false));
    }
}
