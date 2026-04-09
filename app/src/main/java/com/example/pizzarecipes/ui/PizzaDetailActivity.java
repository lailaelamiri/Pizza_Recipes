package com.example.pizzarecipes.ui;

import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;
import com.example.pizzarecipes.service.ProduitService;

public class PizzaDetailActivity extends AppCompatActivity {

    private ImageView detailHeroImage;
    private TextView detailPizzaTitle;
    private TextView detailPizzaMeta;
    private TextView detailIngredientsList;
    private TextView detailDescriptionText;
    private TextView detailCookingSteps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pizza_detail);

        detailHeroImage       = findViewById(R.id.detailHeroImage);
        detailPizzaTitle      = findViewById(R.id.detailPizzaTitle);
        detailPizzaMeta       = findViewById(R.id.detailPizzaMeta);
        detailIngredientsList = findViewById(R.id.detailIngredientsList);
        detailDescriptionText = findViewById(R.id.detailDescriptionText);
        detailCookingSteps    = findViewById(R.id.detailCookingSteps);

        long receivedId = getIntent().getLongExtra("selected_pizza_id", -1);
        Produit selectedPizza = ProduitService.getInstance().pullFromVault(receivedId);

        if (selectedPizza != null) {
            populateScreen(selectedPizza);
        } else {
            detailPizzaTitle.setText("Recipe not found!");
            Toast.makeText(this, "Could not load pizza details.", Toast.LENGTH_SHORT).show();
        }
    }

    private void populateScreen(Produit pizza) {
        detailHeroImage.setImageResource(pizza.getImageRes());
        detailPizzaTitle.setText(pizza.getName());
        detailPizzaMeta.setText("⏱ " + pizza.getPrepTime() + "   💰 " + pizza.getPrice() + " €");
        detailIngredientsList.setText(pizza.getIngredients());
        detailDescriptionText.setText(pizza.getDescription());
        detailCookingSteps.setText(pizza.getSteps());

        LinearLayout contentPanel = findViewById(R.id.detailContentPanel);
        contentPanel.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.fade_slide_up)
        );
    }
}