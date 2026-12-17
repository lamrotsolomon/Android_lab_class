package com.example.android_lab_class;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Button btnSave;
    private Button btnView;
    private Button btnUpdate;
    private Button btnDelete;
    private EditText etName;
    private EditText etPhone;
    private EditText etContactId;
    private TextView tvStatus;
    private ListView lvContacts;

    private DatabaseHandler dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        dbHelper = new DatabaseHandler(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        btnSave = findViewById(R.id.btn_action_save);
        btnView = findViewById(R.id.btn_action_view);
        btnUpdate = findViewById(R.id.btn_action_update);
        btnDelete = findViewById(R.id.btn_action_delete);

        etName = findViewById(R.id.input_name);
        etPhone = findViewById(R.id.input_phone);
        etContactId = findViewById(R.id.input_id);

        tvStatus = findViewById(R.id.tv_display_info);
        lvContacts = findViewById(R.id.lv_contacts_view);

        etName.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
    }

    private void setupListeners() {
        btnSave.setOnClickListener(v -> handleSaveContact());
        btnView.setOnClickListener(v -> handleViewContacts());
        btnUpdate.setOnClickListener(v -> handleUpdateContact());
        btnDelete.setOnClickListener(v -> handleDeleteContact());
    }

    private void handleSaveContact() {
        String nameStr = etName.getText().toString();
        String phoneStr = etPhone.getText().toString();

        if (!nameStr.isEmpty() && !phoneStr.isEmpty()) {
            dbHelper.addContact(new Contact(nameStr, phoneStr));
            showStatus("Insert successful");
        } else {
            showStatus("Please fill empty fields!");
        }
    }

    private void handleViewContacts() {
        List<Contact> contactList = dbHelper.getAllContacts();
        List<String> displayList = new ArrayList<>();

        for (Contact contact : contactList) {
            displayList.add("Id: " + contact.getID() + " ,Name: " + contact.getName() + " ,Phone: " + contact.getPhoneNumber());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                getApplicationContext(),
                android.R.layout.simple_list_item_1,
                displayList
        );
        lvContacts.setAdapter(adapter);
    }

    private void handleUpdateContact() {
        if (isInputValid(etName) || isInputValid(etPhone) || isInputValid(etContactId)) {
            String nameStr = etName.getText().toString();
            String phoneStr = etPhone.getText().toString();
            String idStr = etContactId.getText().toString();

            dbHelper.addContact(new Contact(nameStr, phoneStr));
            dbHelper.updatedata(idStr, nameStr, phoneStr);
            showStatus("Update successful");
        } else {
            showStatus("Please fill empty fields!");
        }
    }

    private void handleDeleteContact() {
        String idStr = etContactId.getText().toString().trim();
        if (!idStr.isEmpty()) {
            dbHelper.deletedata(idStr);
            showStatus("Delete successful");
        } else {
            showStatus("Please fill ID field!");
        }
    }

    private void showStatus(String message) {
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();
        if (tvStatus != null) {
            tvStatus.setText(message);
        }
    }

    private boolean isInputValid(EditText field) {
        return !field.getText().toString().trim().isEmpty();
    }

    boolean validate(EditText text) {
        return isInputValid(text);
    }
}
