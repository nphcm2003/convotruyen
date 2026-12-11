package javax.microedition.lcdui;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.AbsoluteLayout;
import com.lori.app.PipActivity;
import java.util.HashMap;
import java.util.Map;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Canvas extends Displayable implements View.OnKeyListener {
    public static final int DOWN = 6;
    public static final int FIRE = 8;
    public static final int GAME_A = 9;
    public static final int GAME_B = 10;
    public static final int GAME_C = 11;
    public static final int GAME_D = 12;
    public static final int KEY_NUM0 = 48;
    public static final int KEY_NUM1 = 49;
    public static final int KEY_NUM2 = 50;
    public static final int KEY_NUM3 = 51;
    public static final int KEY_NUM4 = 52;
    public static final int KEY_NUM5 = 53;
    public static final int KEY_NUM6 = 54;
    public static final int KEY_NUM7 = 55;
    public static final int KEY_NUM8 = 56;
    public static final int KEY_NUM9 = 57;
    public static final int KEY_POUND = 35;
    public static final int KEY_STAR = 42;
    public static final int LEFT = 2;
    public static final int RIGHT = 5;
    public static final int RightSoftKey = 249;
    public static final int UP = 1;
    private CanvasView canvasView;
    private Graphics graphics;
    private SurfaceHolder holder;
    private AbsoluteLayout view;
    private static Map codes = new HashMap();
    private static Map gameActionFromKeyCode = new HashMap();
    private static Map keyCodeFromGameAction = new HashMap();
    private static boolean isSurfaceDestroy = false;

    public boolean hasPointerEvents() {
        return true;
    }

    protected void hideNotify() {
    }

    protected void keyPressed(int i) {
    }

    protected void keyReleased(int i) {
    }

    protected void keyRepeated(int i) {
    }

    protected abstract void paint(Graphics graphics);

    protected void pointerDragged(int i, int i2) {
    }

    protected void pointerPressed(int i, int i2) {
    }

    protected void pointerReleased(int i, int i2) {
    }

    public void repaint(int i, int i2, int i3, int i4) {
    }

    public final void serviceRepaints() {
    }

    public void setFullScreenMode(boolean z) {
    }

    public void sizeChanged() {
    }

    class CanvasView extends SurfaceView implements SurfaceHolder.Callback {
        private boolean mousePressed;

        @Override // android.view.View
        protected void onDraw(android.graphics.Canvas canvas) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            return super.onKeyDown(i, keyEvent);
        }

        @Override // android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyUp(int i, KeyEvent keyEvent) {
            return super.onKeyUp(i, keyEvent);
        }

        @Override // android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            invalidate();
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!this.mousePressed) {
                    Canvas.this.pointerPressed(Math.round(motionEvent.getX()), Math.round(motionEvent.getY()));
                    this.mousePressed = true;
                }
                return true;
            }
            if (action == 1) {
                if (this.mousePressed) {
                    Canvas.this.pointerReleased(Math.round(motionEvent.getX()), Math.round(motionEvent.getY()));
                    this.mousePressed = false;
                }
                return true;
            }
            if (action == 2 && this.mousePressed) {
                Canvas.this.pointerDragged(Math.round(motionEvent.getX()), Math.round(motionEvent.getY()));
            }
            return true;
        }

        public CanvasView(Context context) {
            super(context);
            setFocusable(true);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Canvas.isSurfaceDestroy = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            synchronized (this) {
                Canvas.isSurfaceDestroy = true;
            }
        }
    }

    protected Canvas() {
    }

    private static void code(int i, int i2) {
        codes.put(new Integer(i), new Integer(i2));
    }

    private static void code(int i, int i2, int i3) {
        code(i, i2);
        keyCodeFromGameAction.put(new Integer(i2), new Integer(i3));
        gameActionFromKeyCode.put(new Integer(i3), new Integer(i2));
    }

    @Override // javax.microedition.lcdui.Displayable
    public void disposeDisplayable() {
        this.canvasView.setOnKeyListener(null);
        this.canvasView = null;
    }

    public SurfaceView getCanvasView() {
        return this.canvasView;
    }

    public int getGameAction(int i) {
        Object obj = keyCodeFromGameAction.get(new Integer(i));
        if (obj == null) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    public int getKeyCode(int i) {
        Object obj = gameActionFromKeyCode.get(new Integer(i));
        if (obj == null) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    public String getKeyName(int i) {
        return "" + ((char) i);
    }

    @Override // javax.microedition.lcdui.Displayable
    public AbsoluteLayout getView() {
        return this.view;
    }

    @Override // javax.microedition.lcdui.Displayable
    public void initDisplayable(MIDlet mIDlet) {
        System.out.println("Canvas.initDisplayable!!!!!!!!!!!!!!");
        if (this.canvasView == null) {
            CanvasView canvasView = new CanvasView(mIDlet.getActivity());
            this.canvasView = canvasView;
            canvasView.getHolder().setFixedSize(PipActivity.displayWidth, PipActivity.displayHeight);
            SurfaceHolder holder = this.canvasView.getHolder();
            this.holder = holder;
            holder.addCallback(this.canvasView);
            this.canvasView.setId(10000);
        }
        this.canvasView.setFocusable(true);
        this.canvasView.setFocusableInTouchMode(true);
        this.canvasView.requestFocus();
        this.canvasView.setOnKeyListener(this);
        if (this.view == null) {
            this.view = (AbsoluteLayout) MIDlet.DEFAULT_TOOLKIT.inflate(MIDlet.DEFAULT_TOOLKIT.getResourceId("layout.absolutelayout"));
            this.view.addView(this.canvasView, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        Object obj;
        if (view != this.canvasView || (obj = codes.get(new Integer(i))) == null) {
            return false;
        }
        Integer num = (Integer) obj;
        if (i == 4) {
            return false;
        }
        int iIntValue = num.intValue();
        if (keyEvent.getAction() == 0) {
            if (keyEvent.getRepeatCount() == 0) {
                keyPressed(iIntValue);
            } else {
                keyRepeated(iIntValue);
            }
            return true;
        }
        if (keyEvent.getAction() == 1) {
            keyReleased(iIntValue);
        }
        return true;
    }

    public void repaint() {
        synchronized (this) {
            if (PipActivity.isActive) {
                if (isSurfaceDestroy) {
                    return;
                }
                SurfaceHolder surfaceHolder = this.holder;
                if (surfaceHolder == null) {
                    return;
                }
                android.graphics.Canvas canvasLockCanvas = surfaceHolder.lockCanvas(null);
                if (canvasLockCanvas == null) {
                    return;
                }
                try {
                    try {
                        Graphics graphics = this.graphics;
                        if (graphics == null) {
                            this.graphics = new Graphics(canvasLockCanvas, null);
                        } else {
                            graphics.canvas = canvasLockCanvas;
                        }
                        paint(this.graphics);
                        if (canvasLockCanvas != null) {
                            try {
                                this.holder.unlockCanvasAndPost(canvasLockCanvas);
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                            }
                        }
                    } catch (Throwable th) {
                        if (canvasLockCanvas != null) {
                            try {
                                this.holder.unlockCanvasAndPost(canvasLockCanvas);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (canvasLockCanvas != null) {
                        try {
                            this.holder.unlockCanvasAndPost(canvasLockCanvas);
                        } catch (Exception e4) {
                            e = e4;
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    static {
        code(23, 8, 8);
        code(19, 1, 1);
        code(20, 6, 6);
        code(21, 2, 2);
        code(22, 5, 5);
        code(7, 48);
        code(8, 49, 9);
        code(9, 50);
        code(10, 51, 10);
        code(11, 52);
        code(12, 53);
        code(13, 54);
        code(14, 55, 11);
        code(15, 56);
        code(16, 57, 12);
        code(17, 42);
        code(18, 35);
        code(4, -1);
    }
}
