package app.jjg.zyjer.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.File;

/** Decodifica una copia ajustada a la vista sin modificar la foto guardada. */
public final class ExerciseImageLoader {
    private ExerciseImageLoader() { }

    public static Bitmap load(String path, int width, int height) {
        if (path == null || width <= 0 || height <= 0) return null;
        File file = new File(path);
        if (!file.isFile() || !file.canRead()) return null;

        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(path, options);
            if (options.outWidth <= 0 || options.outHeight <= 0) return null;

            int sample = 1;
            // Reduce tambien las fotos muy alargadas aunque una dimension sea pequena.
            while (options.outWidth / sample > width * 2L
                    || options.outHeight / sample > height * 2L) sample *= 2;
            options.inJustDecodeBounds = false;
            options.inSampleSize = sample;
            return BitmapFactory.decodeFile(path, options);
        } catch (RuntimeException | OutOfMemoryError error) {
            return null;
        }
    }
}
