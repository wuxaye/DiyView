package com.xaye.diyview.netease.event.simulate.litener;


import com.xaye.diyview.netease.event.simulate.MotionEvent;
import com.xaye.diyview.netease.event.simulate.View;

public interface OnTouchListener {
    boolean onTouch(View v, MotionEvent event);
}
