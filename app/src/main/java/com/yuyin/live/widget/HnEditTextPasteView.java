package com.yuyin.live.widget;

import android.content.ClipboardManager;
import android.content.Context;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatEditText;

import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;

/**
 * 监听系统粘贴
 */
public class HnEditTextPasteView extends AppCompatEditText {

    public HnEditTextPasteView(Context context) {
        super(context);
    }

    public HnEditTextPasteView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public HnEditTextPasteView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    public boolean onTextContextMenuItem(int id) {
        try {
            if (id == android.R.id.paste) {
                ClipboardManager clip = (ClipboardManager) HnUiUtils.getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                //改变剪贴板中Content
//                clip.setText("欢迎来到新的Content王国："+clip.getText());
                if (clip.getPrimaryClip() != null){
                    String string = clip.getPrimaryClip().getItemAt(0).getText().toString();
                    HnLogUtils.e("粘贴板：",string);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return super.onTextContextMenuItem(id);
    }

    @Override
    public boolean hasOverlappingRendering() {
        return false;
    }
}
