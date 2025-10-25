package com.example.pokemonneeee.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import java.security.MessageDigest;

/**
 * Custom transformation để phóng to vật thể Pokemon trong hình ảnh
 * Thay vì hiển thị toàn bộ hình ảnh, sẽ crop và zoom vào phần trung tâm
 */
public class PokemonZoomTransformation extends BitmapTransformation {
    
    private static final String ID = "com.example.pokemonneeee.utils.PokemonZoomTransformation";
    private static final byte[] ID_BYTES = ID.getBytes(CHARSET);
    
    private final float zoomFactor;
    
    public PokemonZoomTransformation(float zoomFactor) {
        this.zoomFactor = zoomFactor;
    }
    
    @Override
    protected Bitmap transform(@NonNull BitmapPool pool, @NonNull Bitmap toTransform, int outWidth, int outHeight) {
        int width = toTransform.getWidth();
        int height = toTransform.getHeight();
        
        // Tính toán kích thước crop dựa trên zoom factor
        int cropWidth = (int) (width / zoomFactor);
        int cropHeight = (int) (height / zoomFactor);
        
        // Tính toán vị trí crop (trung tâm)
        int left = (width - cropWidth) / 2;
        int top = (height - cropHeight) / 2;
        int right = left + cropWidth;
        int bottom = top + cropHeight;
        
        // Tạo bitmap mới với kích thước output
        Bitmap result = pool.get(outWidth, outHeight, Bitmap.Config.ARGB_8888);
        result.setHasAlpha(true);
        
        Canvas canvas = new Canvas(result);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
        
        // Vẽ phần crop lên canvas với kích thước output
        Rect srcRect = new Rect(left, top, right, bottom);
        RectF dstRect = new RectF(0, 0, outWidth, outHeight);
        
        canvas.drawBitmap(toTransform, srcRect, dstRect, paint);
        
        return result;
    }
    
    @Override
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
    }
    
    @Override
    public boolean equals(Object o) {
        return o instanceof PokemonZoomTransformation;
    }
    
    @Override
    public int hashCode() {
        return ID.hashCode();
    }
}
