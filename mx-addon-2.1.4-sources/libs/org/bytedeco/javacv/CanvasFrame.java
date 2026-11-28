package org.bytedeco.javacv;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.DisplayMode;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.awt.color.ICC_ColorSpace;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import javax.swing.JFrame;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/CanvasFrame.class */
public class CanvasFrame extends JFrame {
    public static CanvasFrame global = null;
    public static final long DEFAULT_LATENCY = 200;
    private long latency;
    private KeyEvent keyEvent;
    private KeyEventDispatcher keyEventDispatch;
    protected Canvas canvas;
    protected boolean needInitialResize;
    protected double initialScale;
    protected double inverseGamma;
    private Color color;
    private Image image;
    private BufferedImage buffer;
    private Java2DFrameConverter converter;

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/CanvasFrame$Exception.class */
    public static class Exception extends java.lang.Exception {
        public Exception(String message) {
            super(message);
        }

        public Exception(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static String[] getScreenDescriptions() {
        GraphicsDevice[] screens = getScreenDevices();
        String[] descriptions = new String[screens.length];
        for (int i = 0; i < screens.length; i++) {
            descriptions[i] = screens[i].getIDstring();
        }
        return descriptions;
    }

    public static DisplayMode getDisplayMode(int screenNumber) {
        GraphicsDevice[] screens = getScreenDevices();
        if (screenNumber >= 0 && screenNumber < screens.length) {
            return screens[screenNumber].getDisplayMode();
        }
        return null;
    }

    public static double getGamma(int screenNumber) {
        GraphicsDevice[] screens = getScreenDevices();
        if (screenNumber >= 0 && screenNumber < screens.length) {
            return getGamma(screens[screenNumber]);
        }
        return 0.0d;
    }

    public static double getDefaultGamma() {
        return getGamma(getDefaultScreenDevice());
    }

    public static double getGamma(GraphicsDevice screen) {
        ICC_ColorSpace colorSpace = screen.getDefaultConfiguration().getColorModel().getColorSpace();
        if (colorSpace.isCS_sRGB()) {
            return 2.2d;
        }
        try {
            return colorSpace.getProfile().getGamma(0);
        } catch (RuntimeException e) {
            return 0.0d;
        }
    }

    public static GraphicsDevice getScreenDevice(int screenNumber) throws Exception {
        GraphicsDevice[] screens = getScreenDevices();
        if (screenNumber >= screens.length) {
            throw new Exception("CanvasFrame Error: Screen number " + screenNumber + " not found. There are only " + screens.length + " screens.");
        }
        return screens[screenNumber];
    }

    public static GraphicsDevice[] getScreenDevices() {
        return GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices();
    }

    public static GraphicsDevice getDefaultScreenDevice() {
        return GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
    }

    public CanvasFrame(String title) {
        this(title, 0.0d);
    }

    public CanvasFrame(String title, double gamma) {
        super(title);
        this.latency = 200L;
        this.keyEvent = null;
        this.keyEventDispatch = new KeyEventDispatcher() { // from class: org.bytedeco.javacv.CanvasFrame.3
            public boolean dispatchKeyEvent(KeyEvent e) {
                if (e.getID() == 401) {
                    synchronized (CanvasFrame.this) {
                        CanvasFrame.this.keyEvent = e;
                        CanvasFrame.this.notify();
                    }
                    return false;
                }
                return false;
            }
        };
        this.canvas = null;
        this.needInitialResize = false;
        this.initialScale = 1.0d;
        this.inverseGamma = 1.0d;
        this.color = null;
        this.image = null;
        this.buffer = null;
        this.converter = new Java2DFrameConverter();
        init(false, null, gamma);
    }

    public CanvasFrame(String title, GraphicsConfiguration gc) {
        this(title, gc, 0.0d);
    }

    public CanvasFrame(String title, GraphicsConfiguration gc, double gamma) {
        super(title, gc);
        this.latency = 200L;
        this.keyEvent = null;
        this.keyEventDispatch = new KeyEventDispatcher() { // from class: org.bytedeco.javacv.CanvasFrame.3
            public boolean dispatchKeyEvent(KeyEvent e) {
                if (e.getID() == 401) {
                    synchronized (CanvasFrame.this) {
                        CanvasFrame.this.keyEvent = e;
                        CanvasFrame.this.notify();
                    }
                    return false;
                }
                return false;
            }
        };
        this.canvas = null;
        this.needInitialResize = false;
        this.initialScale = 1.0d;
        this.inverseGamma = 1.0d;
        this.color = null;
        this.image = null;
        this.buffer = null;
        this.converter = new Java2DFrameConverter();
        init(false, null, gamma);
    }

    public CanvasFrame(String title, int screenNumber, DisplayMode displayMode) throws Exception {
        this(title, screenNumber, displayMode, 0.0d);
    }

    public CanvasFrame(String title, int screenNumber, DisplayMode displayMode, double gamma) throws Exception {
        super(title, getScreenDevice(screenNumber).getDefaultConfiguration());
        this.latency = 200L;
        this.keyEvent = null;
        this.keyEventDispatch = new KeyEventDispatcher() { // from class: org.bytedeco.javacv.CanvasFrame.3
            public boolean dispatchKeyEvent(KeyEvent e) {
                if (e.getID() == 401) {
                    synchronized (CanvasFrame.this) {
                        CanvasFrame.this.keyEvent = e;
                        CanvasFrame.this.notify();
                    }
                    return false;
                }
                return false;
            }
        };
        this.canvas = null;
        this.needInitialResize = false;
        this.initialScale = 1.0d;
        this.inverseGamma = 1.0d;
        this.color = null;
        this.image = null;
        this.buffer = null;
        this.converter = new Java2DFrameConverter();
        init(true, displayMode, gamma);
    }

    private void init(final boolean fullScreen, final DisplayMode displayMode, final double gamma) {
        Runnable r = new Runnable() { // from class: org.bytedeco.javacv.CanvasFrame.1
            @Override // java.lang.Runnable
            public void run() {
                KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(CanvasFrame.this.keyEventDispatch);
                GraphicsDevice gd = CanvasFrame.this.getGraphicsConfiguration().getDevice();
                DisplayMode d = gd.getDisplayMode();
                DisplayMode d2 = null;
                if (displayMode != null && d != null) {
                    int w = displayMode.getWidth();
                    int h = displayMode.getHeight();
                    int b = displayMode.getBitDepth();
                    int r2 = displayMode.getRefreshRate();
                    d2 = new DisplayMode(w > 0 ? w : d.getWidth(), h > 0 ? h : d.getHeight(), b > 0 ? b : d.getBitDepth(), r2 > 0 ? r2 : d.getRefreshRate());
                }
                if (fullScreen) {
                    CanvasFrame.this.setUndecorated(true);
                    CanvasFrame.this.getRootPane().setWindowDecorationStyle(0);
                    CanvasFrame.this.setResizable(false);
                    gd.setFullScreenWindow(CanvasFrame.this);
                } else {
                    CanvasFrame.this.setLocationByPlatform(true);
                }
                if (d2 != null && !d2.equals(d)) {
                    gd.setDisplayMode(d2);
                }
                double g = gamma == 0.0d ? CanvasFrame.getGamma(gd) : gamma;
                CanvasFrame.this.inverseGamma = g == 0.0d ? 1.0d : 1.0d / g;
                CanvasFrame.this.setVisible(true);
                CanvasFrame.this.initCanvas(fullScreen, displayMode, gamma);
            }
        };
        if (EventQueue.isDispatchThread()) {
            r.run();
        } else {
            try {
                EventQueue.invokeAndWait(r);
            } catch (java.lang.Exception e) {
            }
        }
    }

    protected void initCanvas(boolean fullScreen, DisplayMode displayMode, double gamma) {
        this.canvas = new Canvas() { // from class: org.bytedeco.javacv.CanvasFrame.2
            public void update(Graphics g) {
                paint(g);
            }

            public void paint(Graphics g) {
                try {
                    if (CanvasFrame.this.canvas.getWidth() <= 0 || CanvasFrame.this.canvas.getHeight() <= 0) {
                        return;
                    }
                    BufferStrategy strategy = CanvasFrame.this.canvas.getBufferStrategy();
                    while (true) {
                        Graphics g2 = strategy.getDrawGraphics();
                        if (CanvasFrame.this.color != null) {
                            g2.setColor(CanvasFrame.this.color);
                            g2.fillRect(0, 0, getWidth(), getHeight());
                        }
                        if (CanvasFrame.this.image != null) {
                            g2.drawImage(CanvasFrame.this.image, 0, 0, getWidth(), getHeight(), (ImageObserver) null);
                        }
                        if (CanvasFrame.this.buffer != null) {
                            g2.drawImage(CanvasFrame.this.buffer, 0, 0, getWidth(), getHeight(), (ImageObserver) null);
                        }
                        g2.dispose();
                        if (!strategy.contentsRestored()) {
                            strategy.show();
                            if (!strategy.contentsLost()) {
                                return;
                            }
                        }
                    }
                } catch (IllegalStateException e) {
                } catch (NullPointerException e2) {
                }
            }
        };
        if (fullScreen) {
            this.canvas.setSize(getSize());
            this.needInitialResize = false;
        } else {
            this.canvas.setSize(10, 10);
            this.needInitialResize = true;
        }
        getContentPane().add(this.canvas);
        this.canvas.setVisible(true);
        this.canvas.createBufferStrategy(2);
    }

    public long getLatency() {
        return this.latency;
    }

    public void setLatency(long latency) {
        this.latency = latency;
    }

    public void waitLatency() throws InterruptedException {
        Thread.sleep(getLatency());
    }

    public KeyEvent waitKey() throws InterruptedException {
        return waitKey(0);
    }

    public synchronized KeyEvent waitKey(int delay) throws InterruptedException {
        if (delay >= 0) {
            this.keyEvent = null;
            wait(delay);
        }
        KeyEvent e = this.keyEvent;
        this.keyEvent = null;
        return e;
    }

    public Canvas getCanvas() {
        return this.canvas;
    }

    public Dimension getCanvasSize() {
        return this.canvas.getSize();
    }

    public void setCanvasSize(final int width, final int height) {
        Dimension d = getCanvasSize();
        if (d.width == width && d.height == height) {
            return;
        }
        Runnable r = new Runnable() { // from class: org.bytedeco.javacv.CanvasFrame.4
            @Override // java.lang.Runnable
            public void run() {
                CanvasFrame.this.setExtendedState(0);
                CanvasFrame.this.canvas.setSize(width, height);
                CanvasFrame.this.pack();
                CanvasFrame.this.canvas.setSize(width + 1, height + 1);
                CanvasFrame.this.canvas.setSize(width, height);
                CanvasFrame.this.needInitialResize = false;
            }
        };
        if (EventQueue.isDispatchThread()) {
            r.run();
        } else {
            try {
                EventQueue.invokeAndWait(r);
            } catch (java.lang.Exception e) {
            }
        }
    }

    public double getCanvasScale() {
        return this.initialScale;
    }

    public void setCanvasScale(double initialScale) {
        this.initialScale = initialScale;
        this.needInitialResize = true;
    }

    public Graphics2D createGraphics() {
        if (this.buffer == null || this.buffer.getWidth() != this.canvas.getWidth() || this.buffer.getHeight() != this.canvas.getHeight()) {
            BufferedImage newbuffer = this.canvas.getGraphicsConfiguration().createCompatibleImage(this.canvas.getWidth(), this.canvas.getHeight(), 3);
            if (this.buffer != null) {
                Graphics g = newbuffer.getGraphics();
                g.drawImage(this.buffer, 0, 0, (ImageObserver) null);
                g.dispose();
            }
            this.buffer = newbuffer;
        }
        return this.buffer.createGraphics();
    }

    public void releaseGraphics(Graphics2D g) {
        g.dispose();
        this.canvas.paint((Graphics) null);
    }

    public void showColor(Color color) {
        this.color = color;
        this.image = null;
        this.canvas.paint((Graphics) null);
    }

    public void showImage(Frame image) {
        showImage(image, false);
    }

    public void showImage(Frame image, boolean flipChannels) {
        Java2DFrameConverter java2DFrameConverter = this.converter;
        Java2DFrameConverter java2DFrameConverter2 = this.converter;
        showImage((Image) java2DFrameConverter.getBufferedImage(image, Java2DFrameConverter.getBufferedImageType(image) == 0 ? 1.0d : this.inverseGamma, flipChannels, null));
    }

    public void showImage(Image image) {
        if (image == null) {
            return;
        }
        if (isResizable() && this.needInitialResize) {
            int w = (int) Math.round(((double) image.getWidth((ImageObserver) null)) * this.initialScale);
            int h = (int) Math.round(((double) image.getHeight((ImageObserver) null)) * this.initialScale);
            setCanvasSize(w, h);
        }
        this.color = null;
        this.image = image;
        this.canvas.paint((Graphics) null);
    }

    /* JADX INFO: renamed from: org.bytedeco.javacv.CanvasFrame$1MovedListener, reason: invalid class name */
    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/CanvasFrame$1MovedListener.class */
    class C1MovedListener extends ComponentAdapter {
        boolean moved = false;

        C1MovedListener() {
        }

        public void componentMoved(ComponentEvent e) {
            this.moved = true;
            Component c = e.getComponent();
            synchronized (c) {
                c.notify();
            }
        }
    }

    public static void tile(final CanvasFrame[] frames) {
        final C1MovedListener movedListener = new C1MovedListener();
        int canvasCols = (int) Math.round(Math.sqrt(frames.length));
        if (canvasCols * canvasCols < frames.length) {
            canvasCols++;
        }
        int canvasX = 0;
        int canvasY = 0;
        int canvasMaxY = 0;
        for (int i = 0; i < frames.length; i++) {
            final int n = i;
            final int x = canvasX;
            final int y = canvasY;
            try {
                movedListener.moved = false;
                EventQueue.invokeLater(new Runnable() { // from class: org.bytedeco.javacv.CanvasFrame.5
                    @Override // java.lang.Runnable
                    public void run() {
                        frames[n].addComponentListener(movedListener);
                        frames[n].setLocation(x, y);
                    }
                });
                for (int count = 0; !movedListener.moved && count < 5; count++) {
                    synchronized (frames[n]) {
                        try {
                            frames[n].wait(100L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                EventQueue.invokeLater(new Runnable() { // from class: org.bytedeco.javacv.CanvasFrame.6
                    @Override // java.lang.Runnable
                    public void run() {
                        frames[n].removeComponentListener(movedListener);
                    }
                });
            } catch (java.lang.Exception e) {
            }
            canvasX = frames[i].getX() + frames[i].getWidth();
            canvasMaxY = Math.max(canvasMaxY, frames[i].getY() + frames[i].getHeight());
            if ((i + 1) % canvasCols == 0) {
                canvasX = 0;
                canvasY = canvasMaxY;
            }
        }
    }
}
