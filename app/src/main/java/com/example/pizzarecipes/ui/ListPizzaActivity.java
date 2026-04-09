package com.example.pizzarecipes.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.adapter.PizzaAdapter;
import com.example.pizzarecipes.classes.Produit;
import com.example.pizzarecipes.service.ProduitService;
import java.util.List;

public class ListPizzaActivity extends AppCompatActivity {

    private ListView pizzaListView;
    private PizzaAdapter pizzaAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_pizza);

        pizzaListView = findViewById(R.id.pizzaListView);

        List<Produit> recipeCollection = ProduitService.getInstance().dumpVault();

        pizzaAdapter = new PizzaAdapter(this, recipeCollection);
        pizzaListView.setAdapter(pizzaAdapter);

        pizzaListView.setAnimation(
                AnimationUtils.loadAnimation(this, R.anim.fade_slide_up)
        );

        pizzaListView.setOnItemClickListener((parent, rowView, position, rowId) -> {
            Produit selectedPizza = (Produit) pizzaAdapter.getItem(position);

            Toast.makeText(this,
                    "Opening " + selectedPizza.getName() + "...",
                    Toast.LENGTH_SHORT).show();

            Intent detailIntent = new Intent(this, PizzaDetailActivity.class);
            detailIntent.putExtra("selected_pizza_id", selectedPizza.getId());
            startActivity(detailIntent);
        });
    }
}