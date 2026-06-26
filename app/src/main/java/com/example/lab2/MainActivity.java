package com.example.lab2;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int numMessage ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        numMessage = 10 ;
        Log.i("number of message = ",""+numMessage);

        numMessage++;
        numMessage = numMessage + 1 ;
        Log.i("number of message = ",""+numMessage);



        Boolean isFriend = true ;
        Log.i("This is Friend = ",""+isFriend);

        String contact = "Thiraphat" ;
        String message = "Ya ya ya ya ya ya" ;

        Toast.makeText(this,"message from "+ contact,Toast.LENGTH_SHORT).show() ;
        Toast.makeText(this,"message is "+ message,Toast.LENGTH_SHORT).show() ;




        Log.i("message = ","In counUp method");
        int x = 0 ;
        while(true){
            x++;
            Log.i("x =","" + x );
            if(x == 3){
                break;
            }
        }



        String mess = joinThere("How ","are ","you?");
        Log.i("message = ",mess);
        float area = getAreaCicle(10f);
        Log.i("area = ",""+area);

    }//onCreate finish

    String joinThere (String a,String b ,String c){
        return a+b+c;
    }
    float getAreaCicle(float radius){
        return 3.14f * radius * radius ;
    }

}