package lk.voiceup.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView text = new TextView(this);
        text.setText("VOICE UP 2.0 - TEST");
        text.setTextSize(24);
        text.setPadding(30, 100, 30, 30);

        setContentView(text);
    }
}
