package com.example.assignmenttwo;

import android.widget.ImageView;

/**
 * Represents a mole hole and manages its visibility.
 */
public class Mole {

    private int index;
    private ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Updates the mole state and corresponding image.
     */
    public void setVisible(boolean visible) {
        this.isVisible = visible;

        imageView.setImageResource(
                visible ? R.drawable.img_with_mole
                        : R.drawable.img_without_mole
        );
    }
}