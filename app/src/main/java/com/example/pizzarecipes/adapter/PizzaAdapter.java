package com.example.pizzarecipes.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;
import java.util.List;

public class PizzaAdapter extends BaseAdapter {

    private final Context kitchenContext;
    private final List<Produit> recipeCollection;
    private int lastAnimatedPosition = -1;

    public PizzaAdapter(Context kitchenContext, List<Produit> recipeCollection) {
        this.kitchenContext = kitchenContext;
        this.recipeCollection = recipeCollection;
    }

    @Override
    public int getCount() {
        return recipeCollection.size();
    }

    @Override
    public Object getItem(int position) {
        return recipeCollection.get(position);
    }

    @Override
    public long getItemId(int position) {
        return recipeCollection.get(position).getId();
    }

    @Override
    public View getView(int position, View recycledRow, ViewGroup parent) {

        RowHolder holder;

        if (recycledRow == null) {
            recycledRow = LayoutInflater.from(kitchenContext)
                    .inflate(R.layout.row_pizza, parent, false);
            holder = new RowHolder();
            holder.thumbnail = recycledRow.findViewById(R.id.pizzaThumbnail);
            holder.titleLabel = recycledRow.findViewById(R.id.pizzaRowTitle);
            holder.metaLabel  = recycledRow.findViewById(R.id.pizzaRowMeta);
            holder.priceLabel = recycledRow.findViewById(R.id.pizzaRowPrice);
            recycledRow.setTag(holder);
        } else {
            holder = (RowHolder) recycledRow.getTag();
        }

        Produit currentPizza = recipeCollection.get(position);

        holder.thumbnail.setImageResource(currentPizza.getImageRes());
        holder.titleLabel.setText(currentPizza.getName());
        holder.metaLabel.setText("⏱ " + currentPizza.getPrepTime());
        holder.priceLabel.setText(currentPizza.getPrice() + " €");

        if (position > lastAnimatedPosition) {
            recycledRow.startAnimation(
                    AnimationUtils.loadAnimation(kitchenContext, R.anim.fade_slide_up)
            );
            lastAnimatedPosition = position;
        }

        return recycledRow;
    }

    private static class RowHolder {
        ImageView thumbnail;
        TextView titleLabel;
        TextView metaLabel;
        TextView priceLabel;
    }
}