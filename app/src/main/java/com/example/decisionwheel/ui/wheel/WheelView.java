package com.example.decisionwheel.ui.wheel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import androidx.annotation.Nullable;

import com.example.decisionwheel.R;

import java.util.ArrayList;
import java.util.List;

public class WheelView extends View {

    private final Paint sectorPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint pointerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint centerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF oval = new RectF();

    private final List<String> options = new ArrayList<>();

    private final int[] colors = new int[]{
            0xFFFFC107,
            0xFFFF9800,
            0xFF4CAF50,
            0xFF03A9F4,
            0xFFE91E63,
            0xFF9C27B0
    };

    private float rotationAngle = 0f;

    // ========= 新增：旋转动画 & 回调 =========
    private ValueAnimator spinAnimator;
    private OnSpinCompleteListener listener;

    public interface OnSpinCompleteListener {
        void onSpinComplete(int index, String label);
    }

    public void setOnSpinCompleteListener(OnSpinCompleteListener l) {
        this.listener = l;
    }

    public WheelView(Context context) {
        super(context);
        init();
    }

    public WheelView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public WheelView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        sectorPaint.setStyle(Paint.Style.FILL);
        textPaint.setColor(0xFFFFFFFF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(40f);
        pointerPaint.setColor(0xFF000000);
        pointerPaint.setStyle(Paint.Style.FILL);
        centerPaint.setColor(0xFFFFFFFF);
        centerPaint.setStyle(Paint.Style.FILL);
    }

    public void setOptions(List<String> list) {
        options.clear();
        if (list != null) {
            options.addAll(list);
        }
        invalidate();
    }

    public float getRotationAngle() {
        return rotationAngle;
    }

    public void setRotationAngle(float rotationAngle) {
        this.rotationAngle = rotationAngle;
        invalidate();
    }

    // ========= 新增：开始旋转 =========
    public void startSpin() {
        if (options.isEmpty()) return;

        if (spinAnimator != null && spinAnimator.isRunning()) {
            spinAnimator.cancel();
        }

        float start = rotationAngle;
        // 至少转 4 圈，再加 0~360 度随机
        float randomRotation = 360f * 4f + (float) (Math.random() * 360f);
        float end = start + randomRotation;

        spinAnimator = ValueAnimator.ofFloat(start, end);
        spinAnimator.setDuration(3000);
        spinAnimator.setInterpolator(new DecelerateInterpolator());
        spinAnimator.addUpdateListener(animation -> {
            float value = (float) animation.getAnimatedValue();
            setRotationAngle(value);
        });
        spinAnimator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                int index = getSelectedIndex();
                if (listener != null && index >= 0 && index < options.size()) {
                    listener.onSpinComplete(index, options.get(index));
                }
            }
        });
        spinAnimator.start();
    }

    /**
     * 根据当前 rotationAngle 计算箭头指向的选项 index
     * 箭头在轮盘上方，指向圆的“正上方”，对应扇形的起始角 -90°。
     */
    private int getSelectedIndex() {
        if (options.isEmpty()) return -1;

        float sweep = 360f / options.size();

        // 归一化当前转角到 [0, 360)
        float norm = rotationAngle % 360f;
        if (norm < 0) norm += 360f;

        // 扇形起始是 -90°（顶部），指针也是指顶部，所以看相对偏移
        // 经过推导，可用这种方式：相对偏移 = (360 - norm)
        float rel = (360f - norm) % 360f;

        int index = (int) (rel / sweep);
        if (index < 0) index = 0;
        if (index >= options.size()) index = options.size() - 1;
        return index;
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        int size = Math.min(w, h) - 80;
        int left = (w - size) / 2;
        int top = (h - size) / 2 + 20;
        oval.set(left, top, left + size, top + size);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float cx = getWidth() / 2f;
        float pointerTop = oval.top - 40;

        // 指针（三角形）在圆上方，指向圆心
        Path path = new Path();
        path.moveTo(cx - 30, pointerTop);
        path.lineTo(cx + 30, pointerTop);
        path.lineTo(cx, pointerTop + 40);
        path.close();
        canvas.drawPath(path, pointerPaint);

        canvas.save();
        // 围绕圆心旋转扇形
        canvas.rotate(rotationAngle, getWidth() / 2f, oval.centerY());

        if (options.isEmpty()) {
            sectorPaint.setColor(0xFFBDBDBD);
            canvas.drawOval(oval, sectorPaint);
            canvas.drawText(
                    getContext().getString(R.string.no_options),
                    getWidth() / 2f,
                    oval.centerY(),
                    textPaint
            );
        } else {
            float sweep = 360f / options.size();
            float start = -90f; // 从顶部开始
            for (int i = 0; i < options.size(); i++) {
                int color = colors[i % colors.length];
                sectorPaint.setColor(color);
                canvas.drawArc(oval, start, sweep, true, sectorPaint);

                float angle = start + sweep / 2f;
                double rad = Math.toRadians(angle);
                float r = oval.width() / 2f * 0.6f;
                float tx = getWidth() / 2f + (float) (r * Math.cos(rad));
                float ty = oval.centerY() + (float) (r * Math.sin(rad));
                canvas.drawText(options.get(i), tx, ty, textPaint);

                start += sweep;
            }
        }

        float centerRadius = oval.width() / 2f * 0.12f;
        canvas.drawCircle(getWidth() / 2f, oval.centerY(), centerRadius, centerPaint);

        canvas.restore();
    }
}
