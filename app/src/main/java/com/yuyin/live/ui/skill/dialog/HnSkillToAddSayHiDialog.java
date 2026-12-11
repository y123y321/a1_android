package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.utils.HnDimenUtil;
import com.yuyin.live.R;


public class HnSkillToAddSayHiDialog extends Dialog implements DialogInterface.OnKeyListener {

    private boolean onKeySure = true;

    @Override
    public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK && !onKeySure) {
            return true;
        }
        return false;
    }


    public HnSkillToAddSayHiDialog(Context context,String content,OnAddListener listener) {
        super(context, R.style.PXDialog);
        init(context,content,listener);
    }

    private void init(Context context, String content, OnAddListener listener) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.dialog_skill_to_add_say_hi, null);
        setContentView(view);
        ((TextView)view.findViewById(R.id.mTvHintContent)).setText(content);
        view.findViewById(R.id.mTvLeft).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (HnSkillToAddSayHiDialog.this.isShowing())
                    HnSkillToAddSayHiDialog.this.dismiss();
            }
        });
        view.findViewById(R.id.mTvRight).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (HnSkillToAddSayHiDialog.this.isShowing()){
                    HnSkillToAddSayHiDialog.this.dismiss();
                }
                if (listener != null){
                    listener.add();
                }
            }
        });

        Window dialogWindow = this.getWindow();
        WindowManager.LayoutParams lp = dialogWindow.getAttributes();
        lp.width = HnDimenUtil.dp2px(context, 295); // 宽度
//        lp.height = HnDimenUtil.dp2px(context,  170); // 高度
        dialogWindow.setAttributes(lp);
        setOnKeyListener(this);
    }

    public interface OnAddListener{
        void add();
    }

}
