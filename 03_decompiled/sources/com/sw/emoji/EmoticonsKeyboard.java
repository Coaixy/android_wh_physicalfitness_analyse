package com.sw.emoji;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.sw.emoji.adapter.EmotionsAdapter;
import com.sw.emoji.adapter.PageSetAdapter;
import com.sw.emoji.entity.EmotionBean;
import com.sw.emoji.interfaces.EmoticonClickListener;
import com.sw.emoji.utils.EmoticonsKeyboardUtils;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class EmoticonsKeyboard extends AutoHeightLayout implements ViewPager.OnPageChangeListener {
    protected EditText mEditLabel;
    protected View mEditLayout;
    protected EditText mEditText;
    protected ImageButton mEmojiBtn;
    protected View mEmojiLayout;
    protected TextView mEmojiPostBtn;
    protected EmotionIndicatorView mIndicator;
    protected LayoutInflater mInflater;
    private ImageView mIvCollection;
    private ImageView mIvLike;
    private int mKeyboardHeight;
    private KeyboardStyle mKeyboardStyle;
    protected TextView mLikeBtn;
    protected View mLikeLayout;
    private LinearLayout mLlCollection;
    private LinearLayout mLlComment;
    private LinearLayout mLlLike;
    private int mOldPosition;
    private OnSoftListener mOnSoftListener;
    protected ImageButton mPostBtn;
    protected View mPostLayout;
    private TextView mTvCollection;
    private TextView mTvComment;
    private TextView mTvLike;
    protected TextView mUnLikeBtn;
    protected ViewPager mViewPager;

    /* renamed from: com.sw.emoji.EmoticonsKeyboard$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$sw$emoji$EmoticonsKeyboard$BottomStyle;

        static {
            int[] iArr = new int[BottomStyle.values().length];
            $SwitchMap$com$sw$emoji$EmoticonsKeyboard$BottomStyle = iArr;
            try {
                iArr[BottomStyle.Like.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sw$emoji$EmoticonsKeyboard$BottomStyle[BottomStyle.Post.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum BottomStyle {
        Like,
        Post
    }

    public enum KeyboardStyle {
        DEF_KEY,
        EMOJI
    }

    public interface OnSoftListener {
        void onSoftClose();

        void onSoftHeightChange(int height);

        void onSoftPop(int height);
    }

    public EmoticonsKeyboard(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mOldPosition = 0;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        inflateKeyboardBar();
        initView();
        init();
    }

    private void initView() {
        this.mIndicator = (EmotionIndicatorView) findViewById(R.id.keyboard_emoji_indicator);
        this.mViewPager = (ViewPager) findViewById(R.id.keyboard_emoji_body);
        this.mEditText = (EditText) findViewById(R.id.keyboard_comment_edt);
        this.mEditLabel = (EditText) findViewById(R.id.keyboard_edtLabel);
        this.mEditLayout = findViewById(R.id.keyboard_edt_layout);
        this.mLikeLayout = findViewById(R.id.keyboard_like_layout);
        this.mPostLayout = findViewById(R.id.keyboard_post_layout);
        this.mEmojiLayout = findViewById(R.id.keyboard_emoji_layout);
        this.mLikeBtn = (TextView) findViewById(R.id.keyboard_like);
        this.mUnLikeBtn = (TextView) findViewById(R.id.keyboard_unlike);
        this.mEmojiBtn = (ImageButton) findViewById(R.id.keyboard_change);
        this.mPostBtn = (ImageButton) findViewById(R.id.keyboard_comment);
        this.mEmojiPostBtn = (TextView) findViewById(R.id.keyboard_post_btn);
        this.mTvLike = (TextView) findViewById(R.id.tvLikeNum);
        this.mTvCollection = (TextView) findViewById(R.id.tvCollectionNum);
        this.mTvComment = (TextView) findViewById(R.id.tvCommentNum);
        this.mIvLike = (ImageView) findViewById(R.id.ivLike);
        this.mIvCollection = (ImageView) findViewById(R.id.ivCollection);
        this.mLlLike = (LinearLayout) findViewById(R.id.llLike);
        this.mLlCollection = (LinearLayout) findViewById(R.id.llCollection);
        this.mLlComment = (LinearLayout) findViewById(R.id.llComment);
        this.mViewPager.addOnPageChangeListener(this);
        this.mEditText.addTextChangedListener(new TextWatcher() { // from class: com.sw.emoji.EmoticonsKeyboard.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                EmoticonsKeyboard.this.mPostBtn.setEnabled(!TextUtils.isEmpty(s));
                EmoticonsKeyboard.this.mEmojiPostBtn.setEnabled(!TextUtils.isEmpty(s));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        this.mPostBtn.setEnabled(false);
        this.mEmojiBtn.setOnClickListener(new View.OnClickListener() { // from class: com.sw.emoji.EmoticonsKeyboard.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                EmoticonsKeyboard.this.toggleEmojiView(KeyboardStyle.EMOJI);
            }
        });
    }

    private void setEmojiVisibility(boolean show) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mEmojiLayout.getLayoutParams();
        if (show) {
            this.mEmojiLayout.setVisibility(0);
            if (this.mKeyboardStyle == KeyboardStyle.DEF_KEY) {
                layoutParams.height = this.mKeyboardHeight;
            } else {
                layoutParams.height = EmoticonsKeyboardUtils.dip2px(getContext(), 215.0f);
            }
            OnSoftListener onSoftListener = this.mOnSoftListener;
            if (onSoftListener != null) {
                onSoftListener.onSoftHeightChange(layoutParams.height);
            }
        } else {
            this.mEmojiLayout.setVisibility(8);
            layoutParams.height = 0;
        }
        this.mEmojiLayout.setLayoutParams(layoutParams);
    }

    @Override // com.sw.emoji.AutoHeightLayout, com.sw.emoji.SoftKeyboardSizeWatchLayout.OnResizeListener
    public void OnSoftClose() {
        super.OnSoftClose();
        if (this.mKeyboardStyle == KeyboardStyle.DEF_KEY) {
            reset();
            OnSoftListener onSoftListener = this.mOnSoftListener;
            if (onSoftListener != null) {
                onSoftListener.onSoftClose();
            }
        }
    }

    @Override // com.sw.emoji.AutoHeightLayout, com.sw.emoji.SoftKeyboardSizeWatchLayout.OnResizeListener
    public void OnSoftPop(int height) {
        OnSoftListener onSoftListener;
        super.OnSoftPop(height);
        this.mEditText.requestFocus();
        this.mKeyboardHeight = height;
        this.mKeyboardStyle = KeyboardStyle.DEF_KEY;
        if (this.mEmojiLayout.getVisibility() == 8 && (onSoftListener = this.mOnSoftListener) != null) {
            onSoftListener.onSoftPop(height);
        }
        setEmojiVisibility(true);
        onEmojiChange(false);
    }

    public void changeBottomStyle(@NonNull BottomStyle style) {
        int i = AnonymousClass4.$SwitchMap$com$sw$emoji$EmoticonsKeyboard$BottomStyle[style.ordinal()];
        if (i == 1) {
            this.mLikeLayout.setVisibility(0);
            this.mPostLayout.setVisibility(8);
        } else {
            if (i != 2) {
                return;
            }
            this.mLikeLayout.setVisibility(8);
            this.mPostLayout.setVisibility(0);
        }
    }

    public void changeEditLayoutStyle(boolean isDark) {
        if (isDark) {
            this.mEditLayout.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.keyboard_emoji_black_bg));
            this.mEditLabel.setBackgroundResource(R.drawable.shape_edt_black_bg);
            this.mEditText.setBackgroundResource(R.drawable.shape_edt_black_bg);
            this.mEditText.setTextColor(ContextCompat.getColor(getContext(), R.color.text_style_black));
            return;
        }
        this.mEditLayout.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.keyboard_emoji_bg));
        this.mEditLabel.setBackgroundResource(R.drawable.shape_edt_bg);
        this.mEditText.setBackgroundResource(R.drawable.shape_edt_bg);
        this.mEditText.setTextColor(ContextCompat.getColor(getContext(), R.color.text_style_white));
    }

    public void changeEditLayoutVisibility(boolean show) {
        this.mEditLayout.setVisibility(show ? 0 : 8);
    }

    public void checkLike(boolean checked) {
        this.mLikeBtn.setTextColor(ContextCompat.getColor(getContext(), checked ? R.color.like_checked : R.color.like_unchecked));
    }

    public void checkUnLike(boolean checked) {
        this.mUnLikeBtn.setTextColor(ContextCompat.getColor(getContext(), checked ? R.color.unlike_checked : R.color.like_unchecked));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@NonNull KeyEvent event) {
        if (event.getKeyCode() == 4 && this.mEmojiLayout.isShown()) {
            reset();
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    public int getCommentCount() {
        return Integer.parseInt(this.mTvComment.getText().toString().trim());
    }

    public EditText getEditText() {
        return this.mEditText;
    }

    public void inflateKeyboardBar() {
        this.mInflater.inflate(R.layout.view_keyboard_emoji, this);
    }

    public void init() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String[][] strArr = EmotionBean.DATA;
            if (i >= strArr.length) {
                PageSetAdapter pageSetAdapter = new PageSetAdapter(arrayList);
                this.mViewPager.setAdapter(pageSetAdapter);
                this.mIndicator.updateIndicatorCount(pageSetAdapter.getCount());
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : strArr[i]) {
                EmotionBean emotionBean = new EmotionBean();
                emotionBean.setViewType(1);
                emotionBean.setEmoji(str);
                arrayList2.add(emotionBean);
            }
            EmotionBean emotionBean2 = new EmotionBean();
            emotionBean2.setResId(R.drawable.chat_delete_icon);
            emotionBean2.setViewType(2);
            arrayList2.add(emotionBean2);
            EmoticonPageView emoticonPageView = new EmoticonPageView(getContext());
            emoticonPageView.getRecyclerView().setAdapter(new EmotionsAdapter(arrayList2, new EmoticonClickListener<EmotionBean>() { // from class: com.sw.emoji.EmoticonsKeyboard.3
                @Override // com.sw.emoji.interfaces.EmoticonClickListener
                public void onEmoticonClick(EmotionBean emotionBean3) {
                    if (emotionBean3.getViewType() == 1) {
                        EmoticonsKeyboard.this.getEditText().getText().insert(EmoticonsKeyboard.this.getEditText().getSelectionStart(), emotionBean3.getEmoji());
                    } else {
                        EmoticonsKeyboard.this.getEditText().onKeyDown(67, new KeyEvent(0, 67));
                    }
                }
            }));
            arrayList.add(emoticonPageView);
            i++;
        }
    }

    public boolean isEditLayoutShow() {
        return this.mEditLayout.getVisibility() == 0;
    }

    public boolean isEmojiLayoutShow() {
        return this.mEmojiLayout.getVisibility() == 0;
    }

    public void onEmojiChange(boolean isEmoji) {
        this.mEmojiBtn.setImageResource(isEmoji ? R.drawable.chat_change_keyboard_icon : R.drawable.chat_change_emoji_icon);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        this.mIndicator.playTo(this.mOldPosition, position);
        this.mOldPosition = position;
    }

    @Override // com.sw.emoji.AutoHeightLayout
    public void onSoftKeyboardHeightChanged(int height) {
        this.mKeyboardHeight = height;
    }

    public void reset() {
        this.mKeyboardStyle = KeyboardStyle.DEF_KEY;
        EmoticonsKeyboardUtils.closeSoftKeyboard(this.mEditText);
        this.mEditText.clearFocus();
        setEmojiVisibility(false);
        onEmojiChange(false);
    }

    public void setCollectionData(int collectionNum, boolean isCollected) {
        this.mTvCollection.setText(collectionNum <= 0 ? "收藏" : String.valueOf(collectionNum));
        this.mIvCollection.setImageResource(isCollected ? R.drawable.collection_select_icon : R.drawable.collection_normal_icon);
    }

    public void setCollectionListener(View.OnClickListener collectionListener) {
        this.mLlCollection.setOnClickListener(collectionListener);
    }

    public void setCommentData(int commentNum) {
        this.mTvComment.setText(commentNum <= 0 ? "评论" : String.valueOf(commentNum));
    }

    public void setCommentListener(View.OnClickListener collectionListener) {
        this.mLlComment.setOnClickListener(collectionListener);
    }

    public void setLikeData(int likeNum, boolean isLiked) {
        this.mTvLike.setText(likeNum <= 0 ? "点赞" : String.valueOf(likeNum));
        this.mIvLike.setImageResource(isLiked ? R.drawable.keyboard_like_select_icon : R.drawable.keyboard_like_normal_icon);
    }

    public void setLikeListener(View.OnClickListener likeListener) {
        this.mLlLike.setOnClickListener(likeListener);
    }

    public void setOnSoftListener(OnSoftListener onSoftListener) {
        this.mOnSoftListener = onSoftListener;
    }

    public void setPostClickListener(View.OnClickListener onClickListener) {
        this.mEmojiPostBtn.setOnClickListener(onClickListener);
        this.mPostBtn.setOnClickListener(onClickListener);
    }

    public void toggleEmojiView(KeyboardStyle key) {
        if (key != this.mKeyboardStyle) {
            if (isSoftKeyboardPop()) {
                EmoticonsKeyboardUtils.closeSoftKeyboard(getContext());
            }
            onEmojiChange(true);
            this.mKeyboardStyle = KeyboardStyle.EMOJI;
            setEmojiVisibility(true);
            return;
        }
        if (isSoftKeyboardPop()) {
            EmoticonsKeyboardUtils.closeSoftKeyboard(getContext());
            onEmojiChange(true);
        } else {
            EmoticonsKeyboardUtils.openSoftKeyboard(this.mEditText);
            onEmojiChange(false);
        }
    }
}
