package com.smartangle.controllersystemapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TimePicker;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private TimePicker timePickerStart, timePickerEnd;
    private AppCompatButton btnCalcDuration;
    private CardView cardMeetCalcResult;
    private TextView textDurationResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        timePickerStart = findViewById(R.id.timePickerStart);
        timePickerEnd = findViewById(R.id.timePickerEnd);
        btnCalcDuration = findViewById(R.id.btnCalcDuration);
        cardMeetCalcResult = findViewById(R.id.cardMeetCalcResult);
        textDurationResult = findViewById(R.id.textDurationResult);

        // Optional: Use 24 hour view
        timePickerStart.setIs24HourView(true);
        timePickerEnd.setIs24HourView(true);

        btnCalcDuration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcMeetingDuration();
            }
        });
    }

    private void calcMeetingDuration() {
        int startHour = timePickerStart.getCurrentHour();
        int startMin = timePickerStart.getCurrentMinute();
        int endHour = timePickerEnd.getCurrentHour();
        int endMin = timePickerEnd.getCurrentMinute();

        int startTotal = startHour * 60 + startMin;
        int endTotal = endHour * 60 + endMin;
        int diff = endTotal - startTotal;

        String result;
        if (diff < 0) {
            // Meeting goes overnight
            diff = (24 * 60 - startTotal) + endTotal;
            result = "Duration: " + (diff / 60) + " hr " + (diff % 60) + " min (overnight)";
        } else if (diff == 0) {
            result = "Start and end are the same!";
        } else {
            result = "Duration: " + (diff / 60) + " hr " + (diff % 60) + " min";
        }

        textDurationResult.setText(result);
        cardMeetCalcResult.setVisibility(View.VISIBLE);
    }
}