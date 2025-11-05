package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class MainActivity3 extends AppCompatActivity {
    Button add;
    EditText aget, namet, addresst, phonet;
    FirebaseFirestore db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);
        db = FirebaseFirestore.getInstance();
        aget =findViewById(R.id.age);
        namet =findViewById(R.id.name);
        addresst =findViewById(R.id.address);
        phonet =findViewById(R.id.phone);
        add=findViewById(R.id.add);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String age=aget.getText().toString();
                String name=namet.getText().toString();
                String address=addresst.getText().toString();
                String phone=phonet.getText().toString();

                Map<String, Object> client = new HashMap<>();
                client.put("Name", name);
                client.put("Age", age);
                client.put("Address", address);
                client.put("Phone", phone);

                db.collection("Clients")
                        .add(client)
                        .addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
                            @Override
                            public void onSuccess(DocumentReference documentReference) {
                                Toast.makeText(MainActivity3.this, "success", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(MainActivity3.this, "not success", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });
    }
}