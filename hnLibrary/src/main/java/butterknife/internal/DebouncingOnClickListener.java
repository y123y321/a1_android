package butterknife.internal;

import android.view.View;

/**
 * A {@linkplain View.OnClickListener click listener} that debounces multiple clicks posted in the
 * same frame. A click on one button disables all buttons for that frame.
 */
public abstract class DebouncingOnClickListener implements View.OnClickListener {
//  static boolean enabled = true;

//  private static final Runnable ENABLE_AGAIN = () -> enabled = true;
  protected long mClickTime = 0;
  protected boolean showCanClickTouch() {
    if ((System.currentTimeMillis() - mClickTime) <200) return false;
    mClickTime = System.currentTimeMillis();
    return true;
  }
  @Override public final void onClick(View v) {
    if(showCanClickTouch()){
      doClick(v);
    }
  /*  if (enabled) {
      enabled = false;
      v.post(ENABLE_AGAIN);
      doClick(v);
    }*/
  }

  public abstract void doClick(View v);
}
