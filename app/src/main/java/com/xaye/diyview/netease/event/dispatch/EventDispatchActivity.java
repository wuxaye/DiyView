package com.xaye.diyview.netease.event.dispatch;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.xaye.diyview.R;
import com.xaye.diyview.netease.event.simulate.Activity;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

/**
 * 触摸事件分发示例：嵌套容器观察事件在 ViewGroup 与 View 之间的分发顺序，并在页面内运行手写分发模拟。
 */
public class EventDispatchActivity extends AppCompatActivity {
    LinearLayout container;
    TextView text;
    public static String TAG = "touch";
    View view;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_dispatch);

        ((TextView) findViewById(R.id.tv_title_bar)).setText(getTitle());
        findViewById(R.id.iv_title_bar_back).setOnClickListener(v -> finish());
        findViewById(R.id.btn_run_simulate).setOnClickListener(v -> runSimulation());

        container = findViewById(R.id.container);

        MyViewGroup myViewGroup = new MyViewGroup(this);
        MyView myView = new MyView(this);
        Handler handler = new Handler();
        handler.handleMessage(new Message());
//        handler.sendEmptyMessage(message);
//        Message message= Message.obtain();
//  设置了一个点击事件  代表消费了
        myView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i(TAG, "OnClickListener: ");
            }
        });

        myViewGroup.addView(new MyView(this));







        text = findViewById(R.id.text);

        container.setOnTouchListener((v, event) -> {
            Log.i(TAG, "onTouch: container 打印========> ");
            return false;
        });
        text.setOnTouchListener((v, event) -> {
            Log.i(TAG, "onTouch: text 打印========> ");
            return false;
        });
    }

    private void runSimulation() {
        TextView output = findViewById(R.id.tv_simulate_output);
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8.name()));
            Activity.main(new String[0]);
            output.setText(buffer.toString(StandardCharsets.UTF_8.name()));
        } catch (UnsupportedEncodingException e) {
            Log.e(TAG, "runSimulation: ", e);
        } finally {
            System.out.flush();
            System.setOut(original);
        }
    }
}
