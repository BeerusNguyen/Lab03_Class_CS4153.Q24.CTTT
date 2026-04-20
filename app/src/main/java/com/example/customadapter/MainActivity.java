package com.example.customadapter;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Construct the data source
        ArrayList<User> arrayOfUsers = new ArrayList<User>();

        // Add item to adapter
        arrayOfUsers.add(new User("Harry", "San Diego"));
        arrayOfUsers.add(new User("Marla", "San Francisco"));
        arrayOfUsers.add(new User("Sarah", "San Marco"));

        // Create the adapter to convert the array to views
        UsersAdapter adapter = new UsersAdapter(this, arrayOfUsers);

        // Attach the adapter to a ListView
        ListView listView = (ListView) findViewById(R.id.lvItems);
        listView.setAdapter(adapter);
    }
}