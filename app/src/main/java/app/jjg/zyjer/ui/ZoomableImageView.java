package app.jjg.zyjer.ui;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

import androidx.appcompat.widget.AppCompatImageView;

/** Mantiene la foto ajustada inicialmente y limita el zoom y el arrastre al marco. */
public class ZoomableImageView extends AppCompatImageView {
    private final Matrix transform = new Matrix();
    private final ScaleGestureDetector scaleDetector;
    private final GestureDetector gestureDetector;
    private float baseScale = 1f;
    private float zoom = 1f;
    private float lastX;
    private float lastY;
    private boolean doubleTapPendingClick;

    public ZoomableImageView(Context context) {
        super(context);
        setScaleType(ScaleType.MATRIX);
        setClickable(true);
        scaleDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() {
            @Override public boolean onScale(ScaleGestureDetector detector) {
                zoom = Math.max(1f, Math.min(4f, zoom * detector.getScaleFactor()));
                updateTransform();
                return true;
            }
        });
        gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {
            @Override public boolean onDown(MotionEvent event) { return true; }
            @Override public boolean onDoubleTap(MotionEvent event) {
                doubleTapPendingClick = true;
                return true;
            }
        });
    }

    @Override public boolean performClick() {
        super.performClick();
        zoom = zoom > 1f ? 1f : 2f;
        updateTransform();
        return true;
    }

    @Override protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        updateTransform();
    }

    private void updateTransform() {
        Drawable drawable = getDrawable();
        if (drawable == null || getWidth() == 0 || getHeight() == 0) return;
        int imageWidth = drawable.getIntrinsicWidth();
        int imageHeight = drawable.getIntrinsicHeight();
        if (imageWidth <= 0 || imageHeight <= 0) return;
        baseScale = Math.min((float) getWidth() / imageWidth, (float) getHeight() / imageHeight);
        float scaledWidth = imageWidth * baseScale * zoom;
        float scaledHeight = imageHeight * baseScale * zoom;
        float dx = Math.max(Math.min(lastX, Math.max(0, (scaledWidth - getWidth()) / 2)),
                -Math.max(0, (scaledWidth - getWidth()) / 2));
        float dy = Math.max(Math.min(lastY, Math.max(0, (scaledHeight - getHeight()) / 2)),
                -Math.max(0, (scaledHeight - getHeight()) / 2));
        lastX = dx;
        lastY = dy;
        transform.reset();
        transform.postScale(baseScale * zoom, baseScale * zoom);
        transform.postTranslate((getWidth() - scaledWidth) / 2 + dx,
                (getHeight() - scaledHeight) / 2 + dy);
        setImageMatrix(transform);
    }

    @Override public boolean onTouchEvent(MotionEvent event) {
        scaleDetector.onTouchEvent(event);
        gestureDetector.onTouchEvent(event);
        if (event.getActionMasked() == MotionEvent.ACTION_UP && doubleTapPendingClick) {
            doubleTapPendingClick = false;
            performClick();
        } else if (event.getActionMasked() == MotionEvent.ACTION_CANCEL) {
            doubleTapPendingClick = false;
        }
        if (event.getActionMasked() == MotionEvent.ACTION_MOVE && event.getPointerCount() == 1
                && !scaleDetector.isInProgress() && zoom > 1f) {
            lastX += event.getX() - lastTouchX;
            lastY += event.getY() - lastTouchY;
            updateTransform();
        }
        lastTouchX = event.getX();
        lastTouchY = event.getY();
        return true;
    }

    private float lastTouchX;
    private float lastTouchY;
}
