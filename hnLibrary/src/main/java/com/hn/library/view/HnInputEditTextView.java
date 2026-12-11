package com.hn.library.view;

import android.content.Context;
import android.util.AttributeSet;

public class HnInputEditTextView extends androidx.appcompat.widget.AppCompatEditText {

    public HnInputEditTextView(Context context) {
        super(context);
    }

    public HnInputEditTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public HnInputEditTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {
        super.onTextChanged(text, start, lengthBefore, lengthAfter);
        if (onTextInputListener != null){
            onTextInputListener.onTextChanged(text);
        }
    }

    private OnTextInputListener onTextInputListener;
    public void setOnTextInputListener(OnTextInputListener onTextInputListener) {
        this.onTextInputListener = onTextInputListener;
    }
    public interface OnTextInputListener{
        void onTextChanged(CharSequence text);
    }

}
