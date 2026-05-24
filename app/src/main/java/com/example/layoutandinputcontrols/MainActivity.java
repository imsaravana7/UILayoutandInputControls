package com.example.layoutandinputcontrols;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    RadioGroup rgGender;
    Spinner spDept;
    Button btnPickDate, btnPickTime, btnSubmit, btnConstraint, btnTable;
    TextView tvResult;
    ListView lvItems;
    GridView gvItems;

    String selectedDate = "Not selected";
    String selectedTime = "Not selected";
    String selectedDept = "CSE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        rgGender = findViewById(R.id.rgGender);
        spDept = findViewById(R.id.spDept);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnPickTime = findViewById(R.id.btnPickTime);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnConstraint = findViewById(R.id.btnConstraint);
        btnTable = findViewById(R.id.btnTable);
        tvResult = findViewById(R.id.tvResult);
        lvItems = findViewById(R.id.lvItems);
        gvItems = findViewById(R.id.gvItems);

        // Spinner
        String[] departments = {"CSE", "IT", "AI & DS", "ECE", "EEE"};
        ArrayAdapter<String> deptAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, departments);
        spDept.setAdapter(deptAdapter);
        spDept.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedDept = departments[position];
            }
            @Override public void onNothingSelected(AdapterView<?> parent) { }
        });

        // ListView
        String[] listData = {"LinearLayout", "RelativeLayout", "ListView", "GridView", "Widgets"};
        lvItems.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listData));
        lvItems.setOnItemClickListener((p, v, pos, id) ->
                Toast.makeText(this, "Clicked: " + listData[pos], Toast.LENGTH_SHORT).show());

        // GridView
        String[] gridData = {"EditText", "Button", "RadioButton", "Spinner", "DatePicker", "TimePicker"};
        gvItems.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, gridData));
        gvItems.setOnItemClickListener((p, v, pos, id) ->
                Toast.makeText(this, "Grid: " + gridData[pos], Toast.LENGTH_SHORT).show());

        // Date Picker
        btnPickDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) -> {
                selectedDate = d + "/" + (m + 1) + "/" + y;
                Toast.makeText(this, "Date: " + selectedDate, Toast.LENGTH_SHORT).show();
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        // Time Picker
        btnPickTime.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(this, (view, h, m) -> {
                selectedTime = h + ":" + (m < 10 ? "0" + m : m);
                Toast.makeText(this, "Time: " + selectedTime, Toast.LENGTH_SHORT).show();
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        // Submit
        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) { etName.setError("Name required"); return; }

            int selectedId = rgGender.getCheckedRadioButtonId();
            String gender = "Not selected";
            if (selectedId != -1) {
                RadioButton rb = findViewById(selectedId);
                gender = rb.getText().toString();
            }

            tvResult.setText(
                    "Name: " + name +
                            "\nGender: " + gender +
                            "\nDepartment: " + selectedDept +
                            "\nDate: " + selectedDate +
                            "\nTime: " + selectedTime
            );
        });

        // Navigation Buttons
        btnConstraint.setOnClickListener(v ->
                startActivity(new Intent(this, ConstraintActivity.class)));
        btnTable.setOnClickListener(v ->
                startActivity(new Intent(this, TableActivity.class)));
    }
}
