package id.vanderleinz.ulya;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import android.view.View;

final class PetView extends View {
    private static final float CENTER = 60f;
    private static final int ORIGINAL_PEACH = 0xffffe2bf;

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path line = new Path();
    private final long born = SystemClock.uptimeMillis();

    private PetStyle style;
    private long lastTouch = born;
    private long reactionUntil;
    private boolean dragging;
    private boolean peekingFromRight;
    private boolean floating;
    private boolean staticPreview;

    PetView(Context context) {
        super(context);
        setContentDescription("Ulya");
        setCharacter(PetStyle.CLASSIC);
    }

    void setCharacter(PetStyle style) {
        if (this.style == style) return;
        this.style = style;
        invalidate();
    }

    void setPeekingFromRight(boolean fromRight) {
        if (peekingFromRight == fromRight) return;
        peekingFromRight = fromRight;
        invalidate();
    }

    void setFloating() {
        floating = true;
        invalidate();
    }

    void setStaticPreview() {
        staticPreview = true;
        invalidate();
    }

    void react() {
        lastTouch = SystemClock.uptimeMillis();
        reactionUntil = lastTouch + 1250;
        invalidate();
    }

    void setDragging(boolean active) {
        dragging = active;
        lastTouch = SystemClock.uptimeMillis();
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        long now = SystemClock.uptimeMillis();
        long elapsed = now - born;
        boolean reacting = !staticPreview && now < reactionUntil;
        boolean asleep = !staticPreview && now - lastTouch > 24_000;
        boolean blinking = !staticPreview && elapsed % 4200 > 4050;
        float side = Math.min(getWidth(), getHeight());
        float scale = side / 120f;

        canvas.save();
        canvas.translate((getWidth() - side) / 2f, (getHeight() - side) / 2f);
        canvas.scale(scale, scale);
        if (floating) {
            canvas.scale(.79f, .79f, CENTER, CENTER);
        } else if (!staticPreview) {
            fill(0x380a1027);
            canvas.drawOval(36, 102, 84, 107, paint);
        }
        if (!staticPreview) {
            float bob = dragging ? -3f : (float) Math.sin(elapsed / 480.0) * (asleep ? 1.4f : 3f);
            // The larger badge needs extra clearance in the unscaled dashboard preview.
            if (!floating && style == PetStyle.POCKET_BADGE) bob *= .16f;
            canvas.translate(0, bob);
            if (reacting && !dragging) {
                float bounce = Math.max(0, 1f - (now - lastTouch) / 380f);
                float pivotY = style == PetStyle.POCKET_BADGE ? CENTER : 58;
                canvas.rotate((float) Math.sin((now - lastTouch) / 48.0) * bounce * 8, CENTER, pivotY);
            }
        }

        drawBody(canvas);
        if (style == PetStyle.PEEK) {
            canvas.translate(peekDirection() * 3f, 1f);
            canvas.scale(.78f, .78f, CENTER, CENTER);
        }
        drawUlya(canvas, elapsed, reacting, asleep || blinking);
        canvas.restore();

        if (!staticPreview && isShown() && getWindowVisibility() == VISIBLE) {
            postInvalidateDelayed(asleep ? 100 : 40);
        }
    }

    private void drawBody(Canvas canvas) {
        if (style == PetStyle.CLASSIC) return;
        if (style == PetStyle.PEEK) {
            drawPeekBody(canvas);
            return;
        }

        line.reset();
        switch (style) {
            case SOFT_BEAN:
                line.moveTo(7, 60);
                line.cubicTo(8, 32, 26, 23, 46, 27);
                line.cubicTo(59, 31, 64, 29, 75, 26);
                line.cubicTo(97, 22, 112, 37, 113, 61);
                line.cubicTo(116, 82, 101, 94, 82, 91);
                line.cubicTo(72, 89, 68, 85, 60, 85);
                line.cubicTo(51, 85, 47, 89, 36, 91);
                line.cubicTo(18, 94, 4, 81, 7, 60);
                break;
            case POCKET_BADGE:
                line.addCircle(CENTER, CENTER, 58, Path.Direction.CW);
                break;
        }
        line.close();
        fill(style == PetStyle.POCKET_BADGE ? ORIGINAL_PEACH : 0xffffedd3);
        canvas.drawPath(line, paint);
        stroke(0xff402b32, 2.6f);
        canvas.drawPath(line, paint);
        if (style == PetStyle.SOFT_BEAN) {
            fill(0xfff49981);
            canvas.drawCircle(24, 81, 3.5f, paint);
            canvas.drawCircle(96, 81, 3.5f, paint);
        }
    }

    private float peekDirection() {
        return peekingFromRight ? -1f : 1f;
    }

    private void drawPeekBody(Canvas canvas) {
        canvas.save();
        canvas.scale(peekDirection(), 1f, CENTER, CENTER);
        line.reset();
        line.moveTo(15, 64);
        line.cubicTo(15, 40, 34, 23, 61, 23);
        line.cubicTo(89, 23, 108, 41, 108, 63);
        line.cubicTo(108, 84, 90, 97, 66, 97);
        line.cubicTo(48, 97, 40, 89, 29, 92);
        line.cubicTo(22, 94, 15, 99, 9, 94);
        line.cubicTo(7, 92, 10, 91, 13, 89);
        line.cubicTo(21, 84, 15, 74, 15, 64);
        line.close();
        fill(0xffffedd3);
        canvas.drawPath(line, paint);
        stroke(0xff402b32, 2.6f);
        canvas.drawPath(line, paint);
        canvas.restore();
    }

    private void drawUlya(Canvas canvas, long elapsed, boolean reacting, boolean closed) {
        stroke(0xfff3b948, 2.3f);
        curve(canvas, 26, 35, 31, 30, 36, 31);
        curve(canvas, 84, 31, 89, 30, 94, 35);

        float gaze = staticPreview ? 0f : (float) Math.sin(elapsed / 1600.0) * 2f;
        if (dragging) gaze = 3f;
        if (style == PetStyle.PEEK) gaze += peekDirection() * 2.5f;
        drawUlyaLens(canvas, 34, 39, 6, gaze, closed, 0xfff45d47);
        drawUlyaLens(canvas, 86, 81, -6, gaze, closed, 0xff71aa99);
        stroke(0xff71aa99, 4f);
        curve(canvas, 57, 62, 60, 59, 63, 62);

        stroke(0xfff3896c, 2.8f);
        curve(canvas, 56, 75, 60, reacting ? 85 : 81, 64, 75);
    }

    private void drawUlyaLens(Canvas canvas, float frameX, float eyeX, float pupilOffset,
                              float gaze, boolean closed, int frameColor) {
        fill(ORIGINAL_PEACH);
        canvas.drawCircle(frameX, 62, 21, paint);
        fill(0xfffff0d3);
        canvas.drawOval(eyeX - 14, 48, eyeX + 14, 76, paint);
        float pupilX = eyeX + pupilOffset * .25f + gaze;
        if (closed) {
            stroke(0xff24201c, 2.1f);
            curve(canvas, pupilX - 7, 62, pupilX, 66, pupilX + 7, 62);
        } else {
            fill(0xff24201c);
            canvas.drawOval(pupilX - 9, 51, pupilX + 9, 73, paint);
        }
        stroke(0xff402b32, 6f);
        canvas.drawCircle(frameX, 62, 21, paint);
        stroke(frameColor, 4.4f);
        canvas.drawCircle(frameX, 62, 21, paint);
    }

    private void curve(Canvas canvas, float x, float y, float controlX, float controlY,
                       float endX, float endY) {
        line.reset();
        line.moveTo(x, y);
        line.quadTo(controlX, controlY, endX, endY);
        canvas.drawPath(line, paint);
    }

    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == VISIBLE) invalidate();
    }

    private void fill(int color) {
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
    }

    private void stroke(int color, float width) {
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(width);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(color);
    }
}
