package com.eranbe.quickcontact;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etPhone;
    private EditText etAddress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        this.etName = findViewById(R.id.etName);
        this.etPhone = findViewById(R.id.etPhone);
        this.etAddress = findViewById(R.id.etAddress);
        final Button btnOpenDetails = findViewById(R.id.btnOpenDetails);

        btnOpenDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openDetailsScreen();
            }
        });
    }

    private void openDetailsScreen() {
        final String name = this.etName.getText().toString().trim();
        final String phone = this.etPhone.getText().toString().trim();
        final String address = this.etAddress.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            Toast.makeText(
                    MainActivity.this,
                    "נא למלא שם ומספר טלפון וכתובת",
                    Toast.LENGTH_SHORT
            ).show();
        } else {
            final Intent intent = new Intent(
                    MainActivity.this,
                    DetailsActivity.class
            );
            intent.putExtra(DetailsActivity.EXTRA_NAME, name);
            intent.putExtra(DetailsActivity.EXTRA_PHONE, phone);
            intent.putExtra(DetailsActivity.EXTRA_ADDRESS, address);
            startActivity(intent);
        }
    }
}