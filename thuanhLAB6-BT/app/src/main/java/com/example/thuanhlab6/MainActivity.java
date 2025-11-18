package com.example.thuanhlab6;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtValue;
    Spinner spnFrom;
    ListView lvResult;

    ArrayList<LengthItem> list;
    LengthAdapter adapter;

    String[] units;


    double[][] lengthMatrix = {
            {1,        1.15077945, 1.8520000, 20.2537183, 1852.0000, 2025.37183, 6076.11549, 72913.38583},
            {0.86897624, 1,       1.6093440, 17.6000000, 1609.3440, 1760.0000, 5280.00000, 63360.00000},
            {0.53995680, 0.62137119, 1,       10.93613300, 1000.0000, 1093.61330, 3280.83990, 39370.07874},
            {0.04937365, 0.05681818, 0.0914400, 1,       91.44000, 100.000000, 300.000000, 3600.00000},
            {0.00053996, 0.00062137, 0.0010000, 0.01093613, 1,       1.09361330, 3.28084,   39.37008},
            {0.00049374, 0.00056818, 0.0009144, 0.01000000, 0.9144000, 1,       3.00000,   36.00000},
            {0.00016458, 0.00018939, 0.0003048, 0.00333333, 0.3048000, 0.33333333, 1,       12.00000},
            {0.00001371, 0.00001578, 0.0000254, 0.00027778, 0.0254000, 0.02777778, 0.0833333, 1}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtValue = findViewById(R.id.edtValue);
        spnFrom = findViewById(R.id.spnFrom);
        lvResult = findViewById(R.id.lvResult);

        units = getResources().getStringArray(R.array.length_units);

        ArrayAdapter<String> spinAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, units
        );
        spinAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnFrom.setAdapter(spinAdapter);

        list = new ArrayList<>();
        adapter = new LengthAdapter(this, list);
        lvResult.setAdapter(adapter);

        edtValue.addTextChangedListener(textWatcher);
        spnFrom.setOnItemSelectedListener(onSelect);

        updateResult();
    }

    TextWatcher textWatcher = new TextWatcher() {
        @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
        @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
        @Override public void afterTextChanged(Editable s) { updateResult(); }
    };

    AdapterView.OnItemSelectedListener onSelect = new AdapterView.OnItemSelectedListener() {
        @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            updateResult();
        }
        @Override public void onNothingSelected(AdapterView<?> parent) {}
    };

    private void updateResult() {
        String input = edtValue.getText().toString().trim();
        if (input.isEmpty()) input = "0";

        double value = Double.parseDouble(input);
        int from = spnFrom.getSelectedItemPosition();

        list.clear();

        for (int i = 0; i < units.length; i++) {
            double result = value * lengthMatrix[from][i];
            list.add(new LengthItem(units[i], result));
        }

        adapter.notifyDataSetChanged();
    }
}