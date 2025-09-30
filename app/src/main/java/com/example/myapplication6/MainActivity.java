package com.example.myapplication6;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ImageView imageView;
    private Button button;

    private ArrayList<String> nameList;
    private ArrayList<Integer> imageList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.lvSimple);
        imageView = findViewById(R.id.imageView);
        button = findViewById(R.id.button);

        nameList = new ArrayList<>();
        imageList = new ArrayList<>();

        nameList.add("cat");
        imageList.add(R.drawable.cat);

        nameList.add("dog");
        imageList.add(R.drawable.dog);

        nameList.add("rabbit");
        imageList.add(R.drawable.rabit);

        nameList.add("butterfly");
        imageList.add(R.drawable.butterfly);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nameList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                imageView.setImageResource(imageList.get(position));
            }
        });

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Delete Item");
                builder.setMessage("Do you want to delete \"" + nameList.get(position) + "\"?");
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        nameList.remove(position);
                        imageList.remove(position);
                        adapter.notifyDataSetChanged();
                        imageView.setImageDrawable(null);
                    }
                });
                builder.setNegativeButton("No", null);
                builder.show();
                return true;
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LayoutInflater inflater = getLayoutInflater();
                View dialogView = inflater.inflate(R.layout.dialog_add_item, null);

                EditText etName = dialogView.findViewById(R.id.etName);

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Add New Item");
                builder.setView(dialogView);

                builder.setPositiveButton("Add", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String name = etName.getText().toString().trim();

                        if (name.isEmpty()) {
                            Toast.makeText(MainActivity.this, "Name cannot be empty", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        if (nameList.contains(name)) {
                            Toast.makeText(MainActivity.this, "Item already exists", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        int unicornImageRes = getResources().getIdentifier("unicorn", "drawable", getPackageName());

                        if (unicornImageRes == 0) {
                            Toast.makeText(MainActivity.this, "Unicorn image not found in drawable", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        nameList.add(name);
                        imageList.add(unicornImageRes);
                        adapter.notifyDataSetChanged();
                    }
                });


                builder.setNegativeButton("Cancel", null);
                builder.create().show();
            }
        });
    }


}
