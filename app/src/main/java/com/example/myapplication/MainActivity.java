package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main); //this connects xml and java file.

        Button btnSubmit;
        EditText edtWt,edtHtFt,edtHtIn;
        TextView txtResult;

        btnSubmit=findViewById(R.id.btnSubmit);
        edtWt=findViewById(R.id.edtWt);
        edtHtIn=findViewById(R.id.edtHtIn);
        edtHtFt=findViewById(R.id.edtHtft);
        txtResult=findViewById(R.id.txtResult);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    //getting value
               int wt=Integer.parseInt(edtWt.getText().toString());
               int htf=Integer.parseInt(edtHtFt.getText().toString());
               int htI=Integer.parseInt(edtHtIn.getText().toString());


               int totalIn=htf*12+htI;
               double totalCm=totalIn*2.53;
               double totalM=totalCm/100;
               double bmi=wt/(totalM*totalM);

               if(bmi>25){
                   txtResult.setText("You are OverWeight");

               }
               else if(bmi<18){
                   txtResult.setText("You are UnderWeight");
               }
               else{
                   txtResult.setText("Healthy !!");
               }
            }
        });




    }
}