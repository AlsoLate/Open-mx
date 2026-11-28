package org.bytedeco.javacv;

import com.jogamp.opencl.CLMemory;
import com.jogamp.opencl.gl.CLGLImage2d;
import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLCapabilitiesImmutable;
import com.jogamp.opengl.GLContext;
import com.jogamp.opengl.GLEventListener;
import com.jogamp.opengl.awt.GLCanvas;
import com.jogamp.opengl.util.Gamma;
import java.awt.Color;
import java.awt.DisplayMode;
import java.awt.EventQueue;
import java.awt.GraphicsConfiguration;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferDouble;
import java.awt.image.DataBufferFloat;
import java.awt.image.DataBufferInt;
import java.awt.image.DataBufferShort;
import java.awt.image.DataBufferUShort;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import org.bytedeco.opencv.global.opencv_imgcodecs;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/GLCanvasFrame.class */
public class GLCanvasFrame extends CanvasFrame {
    private int[] params;
    private Color color;
    private int width;
    private int height;
    private int format;
    private int type;
    private Buffer buffer;
    private int frameBuffer;
    private int renderBuffer;
    private GLEventListener eventListener;
    private static GLCanvasFrame canvasFrame;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !GLCanvasFrame.class.desiredAssertionStatus();
    }

    public GLCanvasFrame(String title) {
        this(title, 0.0d);
    }

    public GLCanvasFrame(String title, double gamma) {
        super(title, gamma);
        this.params = new int[2];
        this.color = null;
        this.buffer = null;
        this.frameBuffer = 0;
        this.renderBuffer = 0;
        this.eventListener = new GLEventListener() { // from class: org.bytedeco.javacv.GLCanvasFrame.2
            static final /* synthetic */ boolean $assertionsDisabled;

            static {
                $assertionsDisabled = !GLCanvasFrame.class.desiredAssertionStatus();
            }

            public void init(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                gl.setSwapInterval(1);
                if (GLCanvasFrame.this.inverseGamma != 1.0d) {
                    Gamma.setDisplayGamma(drawable, (float) GLCanvasFrame.this.inverseGamma, 0.0f, 1.0f);
                }
                gl.glGenFramebuffers(1, GLCanvasFrame.this.params, 0);
                GLCanvasFrame.this.frameBuffer = GLCanvasFrame.this.params[0];
            }

            public void dispose(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                GLCanvasFrame.this.params[0] = GLCanvasFrame.this.frameBuffer;
                gl.glDeleteFramebuffers(1, GLCanvasFrame.this.params, 0);
                if (GLCanvasFrame.this.inverseGamma != 1.0d) {
                    Gamma.resetDisplayGamma(drawable);
                }
            }

            public void display(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                if (GLCanvasFrame.this.color == null) {
                    if (GLCanvasFrame.this.buffer == null) {
                        if (GLCanvasFrame.this.renderBuffer > 0) {
                            gl.glBindRenderbuffer(36161, GLCanvasFrame.this.renderBuffer);
                            gl.glGetRenderbufferParameteriv(36161, 36162, GLCanvasFrame.this.params, 0);
                            gl.glGetRenderbufferParameteriv(36161, 36163, GLCanvasFrame.this.params, 1);
                            if (GLCanvasFrame.this.isResizable() && GLCanvasFrame.this.needInitialResize) {
                                int w = (int) Math.round(((double) GLCanvasFrame.this.params[0]) * GLCanvasFrame.this.initialScale);
                                int h = (int) Math.round(((double) GLCanvasFrame.this.params[1]) * GLCanvasFrame.this.initialScale);
                                GLCanvasFrame.this.setCanvasSize(w, h);
                            }
                            gl.glBindFramebuffer(36008, GLCanvasFrame.this.frameBuffer);
                            gl.glFramebufferRenderbuffer(36008, 36064, 36161, GLCanvasFrame.this.renderBuffer);
                            if (!$assertionsDisabled && gl.glCheckFramebufferStatus(36008) != 36053) {
                                throw new AssertionError();
                            }
                            gl.glBlitFramebuffer(0, 0, GLCanvasFrame.this.params[0], GLCanvasFrame.this.params[1], 0, GLCanvasFrame.this.canvas.getHeight(), GLCanvasFrame.this.canvas.getWidth(), 0, 16384, 9729);
                            return;
                        }
                        return;
                    }
                    if (GLCanvasFrame.this.isResizable() && GLCanvasFrame.this.needInitialResize) {
                        int w2 = (int) Math.round(((double) GLCanvasFrame.this.width) * GLCanvasFrame.this.initialScale);
                        int h2 = (int) Math.round(((double) GLCanvasFrame.this.height) * GLCanvasFrame.this.initialScale);
                        GLCanvasFrame.this.setCanvasSize(w2, h2);
                    }
                    gl.glWindowPos2i(0, GLCanvasFrame.this.canvas.getHeight());
                    gl.glPixelZoom(GLCanvasFrame.this.canvas.getWidth() / GLCanvasFrame.this.width, (-GLCanvasFrame.this.canvas.getHeight()) / GLCanvasFrame.this.height);
                    gl.glDrawPixels(GLCanvasFrame.this.width, GLCanvasFrame.this.height, GLCanvasFrame.this.format, GLCanvasFrame.this.type, GLCanvasFrame.this.buffer);
                    return;
                }
                gl.glClearColor(GLCanvasFrame.this.color.getRed() / 255.0f, GLCanvasFrame.this.color.getGreen() / 255.0f, GLCanvasFrame.this.color.getBlue() / 255.0f, 1.0f);
                gl.glClear(16384);
            }

            public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {
            }
        };
        init(false, (GLCapabilitiesImmutable) null, (GLContext) null);
    }

    public GLCanvasFrame(String title, GraphicsConfiguration gc, GLCapabilitiesImmutable caps, GLContext shareWith) {
        this(title, gc, caps, shareWith, 0.0d);
    }

    public GLCanvasFrame(String title, GraphicsConfiguration gc, GLCapabilitiesImmutable caps, GLContext shareWith, double gamma) {
        super(title, gc, gamma);
        this.params = new int[2];
        this.color = null;
        this.buffer = null;
        this.frameBuffer = 0;
        this.renderBuffer = 0;
        this.eventListener = new GLEventListener() { // from class: org.bytedeco.javacv.GLCanvasFrame.2
            static final /* synthetic */ boolean $assertionsDisabled;

            static {
                $assertionsDisabled = !GLCanvasFrame.class.desiredAssertionStatus();
            }

            public void init(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                gl.setSwapInterval(1);
                if (GLCanvasFrame.this.inverseGamma != 1.0d) {
                    Gamma.setDisplayGamma(drawable, (float) GLCanvasFrame.this.inverseGamma, 0.0f, 1.0f);
                }
                gl.glGenFramebuffers(1, GLCanvasFrame.this.params, 0);
                GLCanvasFrame.this.frameBuffer = GLCanvasFrame.this.params[0];
            }

            public void dispose(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                GLCanvasFrame.this.params[0] = GLCanvasFrame.this.frameBuffer;
                gl.glDeleteFramebuffers(1, GLCanvasFrame.this.params, 0);
                if (GLCanvasFrame.this.inverseGamma != 1.0d) {
                    Gamma.resetDisplayGamma(drawable);
                }
            }

            public void display(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                if (GLCanvasFrame.this.color == null) {
                    if (GLCanvasFrame.this.buffer == null) {
                        if (GLCanvasFrame.this.renderBuffer > 0) {
                            gl.glBindRenderbuffer(36161, GLCanvasFrame.this.renderBuffer);
                            gl.glGetRenderbufferParameteriv(36161, 36162, GLCanvasFrame.this.params, 0);
                            gl.glGetRenderbufferParameteriv(36161, 36163, GLCanvasFrame.this.params, 1);
                            if (GLCanvasFrame.this.isResizable() && GLCanvasFrame.this.needInitialResize) {
                                int w = (int) Math.round(((double) GLCanvasFrame.this.params[0]) * GLCanvasFrame.this.initialScale);
                                int h = (int) Math.round(((double) GLCanvasFrame.this.params[1]) * GLCanvasFrame.this.initialScale);
                                GLCanvasFrame.this.setCanvasSize(w, h);
                            }
                            gl.glBindFramebuffer(36008, GLCanvasFrame.this.frameBuffer);
                            gl.glFramebufferRenderbuffer(36008, 36064, 36161, GLCanvasFrame.this.renderBuffer);
                            if (!$assertionsDisabled && gl.glCheckFramebufferStatus(36008) != 36053) {
                                throw new AssertionError();
                            }
                            gl.glBlitFramebuffer(0, 0, GLCanvasFrame.this.params[0], GLCanvasFrame.this.params[1], 0, GLCanvasFrame.this.canvas.getHeight(), GLCanvasFrame.this.canvas.getWidth(), 0, 16384, 9729);
                            return;
                        }
                        return;
                    }
                    if (GLCanvasFrame.this.isResizable() && GLCanvasFrame.this.needInitialResize) {
                        int w2 = (int) Math.round(((double) GLCanvasFrame.this.width) * GLCanvasFrame.this.initialScale);
                        int h2 = (int) Math.round(((double) GLCanvasFrame.this.height) * GLCanvasFrame.this.initialScale);
                        GLCanvasFrame.this.setCanvasSize(w2, h2);
                    }
                    gl.glWindowPos2i(0, GLCanvasFrame.this.canvas.getHeight());
                    gl.glPixelZoom(GLCanvasFrame.this.canvas.getWidth() / GLCanvasFrame.this.width, (-GLCanvasFrame.this.canvas.getHeight()) / GLCanvasFrame.this.height);
                    gl.glDrawPixels(GLCanvasFrame.this.width, GLCanvasFrame.this.height, GLCanvasFrame.this.format, GLCanvasFrame.this.type, GLCanvasFrame.this.buffer);
                    return;
                }
                gl.glClearColor(GLCanvasFrame.this.color.getRed() / 255.0f, GLCanvasFrame.this.color.getGreen() / 255.0f, GLCanvasFrame.this.color.getBlue() / 255.0f, 1.0f);
                gl.glClear(16384);
            }

            public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {
            }
        };
        init(false, caps, shareWith);
    }

    public GLCanvasFrame(String title, int screenNumber, DisplayMode displayMode) throws CanvasFrame.Exception {
        this(title, screenNumber, displayMode, 0.0d);
    }

    public GLCanvasFrame(String title, int screenNumber, DisplayMode displayMode, double gamma) throws CanvasFrame.Exception {
        super(title, screenNumber, displayMode, gamma);
        this.params = new int[2];
        this.color = null;
        this.buffer = null;
        this.frameBuffer = 0;
        this.renderBuffer = 0;
        this.eventListener = new GLEventListener() { // from class: org.bytedeco.javacv.GLCanvasFrame.2
            static final /* synthetic */ boolean $assertionsDisabled;

            static {
                $assertionsDisabled = !GLCanvasFrame.class.desiredAssertionStatus();
            }

            public void init(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                gl.setSwapInterval(1);
                if (GLCanvasFrame.this.inverseGamma != 1.0d) {
                    Gamma.setDisplayGamma(drawable, (float) GLCanvasFrame.this.inverseGamma, 0.0f, 1.0f);
                }
                gl.glGenFramebuffers(1, GLCanvasFrame.this.params, 0);
                GLCanvasFrame.this.frameBuffer = GLCanvasFrame.this.params[0];
            }

            public void dispose(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                GLCanvasFrame.this.params[0] = GLCanvasFrame.this.frameBuffer;
                gl.glDeleteFramebuffers(1, GLCanvasFrame.this.params, 0);
                if (GLCanvasFrame.this.inverseGamma != 1.0d) {
                    Gamma.resetDisplayGamma(drawable);
                }
            }

            public void display(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                if (GLCanvasFrame.this.color == null) {
                    if (GLCanvasFrame.this.buffer == null) {
                        if (GLCanvasFrame.this.renderBuffer > 0) {
                            gl.glBindRenderbuffer(36161, GLCanvasFrame.this.renderBuffer);
                            gl.glGetRenderbufferParameteriv(36161, 36162, GLCanvasFrame.this.params, 0);
                            gl.glGetRenderbufferParameteriv(36161, 36163, GLCanvasFrame.this.params, 1);
                            if (GLCanvasFrame.this.isResizable() && GLCanvasFrame.this.needInitialResize) {
                                int w = (int) Math.round(((double) GLCanvasFrame.this.params[0]) * GLCanvasFrame.this.initialScale);
                                int h = (int) Math.round(((double) GLCanvasFrame.this.params[1]) * GLCanvasFrame.this.initialScale);
                                GLCanvasFrame.this.setCanvasSize(w, h);
                            }
                            gl.glBindFramebuffer(36008, GLCanvasFrame.this.frameBuffer);
                            gl.glFramebufferRenderbuffer(36008, 36064, 36161, GLCanvasFrame.this.renderBuffer);
                            if (!$assertionsDisabled && gl.glCheckFramebufferStatus(36008) != 36053) {
                                throw new AssertionError();
                            }
                            gl.glBlitFramebuffer(0, 0, GLCanvasFrame.this.params[0], GLCanvasFrame.this.params[1], 0, GLCanvasFrame.this.canvas.getHeight(), GLCanvasFrame.this.canvas.getWidth(), 0, 16384, 9729);
                            return;
                        }
                        return;
                    }
                    if (GLCanvasFrame.this.isResizable() && GLCanvasFrame.this.needInitialResize) {
                        int w2 = (int) Math.round(((double) GLCanvasFrame.this.width) * GLCanvasFrame.this.initialScale);
                        int h2 = (int) Math.round(((double) GLCanvasFrame.this.height) * GLCanvasFrame.this.initialScale);
                        GLCanvasFrame.this.setCanvasSize(w2, h2);
                    }
                    gl.glWindowPos2i(0, GLCanvasFrame.this.canvas.getHeight());
                    gl.glPixelZoom(GLCanvasFrame.this.canvas.getWidth() / GLCanvasFrame.this.width, (-GLCanvasFrame.this.canvas.getHeight()) / GLCanvasFrame.this.height);
                    gl.glDrawPixels(GLCanvasFrame.this.width, GLCanvasFrame.this.height, GLCanvasFrame.this.format, GLCanvasFrame.this.type, GLCanvasFrame.this.buffer);
                    return;
                }
                gl.glClearColor(GLCanvasFrame.this.color.getRed() / 255.0f, GLCanvasFrame.this.color.getGreen() / 255.0f, GLCanvasFrame.this.color.getBlue() / 255.0f, 1.0f);
                gl.glClear(16384);
            }

            public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {
            }
        };
        init(true, (GLCapabilitiesImmutable) null, (GLContext) null);
    }

    public GLCanvasFrame(String title, int screenNumber, DisplayMode displayMode, GLCapabilitiesImmutable caps, GLContext shareWith) throws CanvasFrame.Exception {
        this(title, screenNumber, displayMode, caps, shareWith, 0.0d);
    }

    public GLCanvasFrame(String title, int screenNumber, DisplayMode displayMode, GLCapabilitiesImmutable caps, GLContext shareWith, double gamma) throws CanvasFrame.Exception {
        super(title, screenNumber, displayMode, gamma);
        this.params = new int[2];
        this.color = null;
        this.buffer = null;
        this.frameBuffer = 0;
        this.renderBuffer = 0;
        this.eventListener = new GLEventListener() { // from class: org.bytedeco.javacv.GLCanvasFrame.2
            static final /* synthetic */ boolean $assertionsDisabled;

            static {
                $assertionsDisabled = !GLCanvasFrame.class.desiredAssertionStatus();
            }

            public void init(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                gl.setSwapInterval(1);
                if (GLCanvasFrame.this.inverseGamma != 1.0d) {
                    Gamma.setDisplayGamma(drawable, (float) GLCanvasFrame.this.inverseGamma, 0.0f, 1.0f);
                }
                gl.glGenFramebuffers(1, GLCanvasFrame.this.params, 0);
                GLCanvasFrame.this.frameBuffer = GLCanvasFrame.this.params[0];
            }

            public void dispose(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                GLCanvasFrame.this.params[0] = GLCanvasFrame.this.frameBuffer;
                gl.glDeleteFramebuffers(1, GLCanvasFrame.this.params, 0);
                if (GLCanvasFrame.this.inverseGamma != 1.0d) {
                    Gamma.resetDisplayGamma(drawable);
                }
            }

            public void display(GLAutoDrawable drawable) {
                GL2 gl = drawable.getGL().getGL2();
                if (GLCanvasFrame.this.color == null) {
                    if (GLCanvasFrame.this.buffer == null) {
                        if (GLCanvasFrame.this.renderBuffer > 0) {
                            gl.glBindRenderbuffer(36161, GLCanvasFrame.this.renderBuffer);
                            gl.glGetRenderbufferParameteriv(36161, 36162, GLCanvasFrame.this.params, 0);
                            gl.glGetRenderbufferParameteriv(36161, 36163, GLCanvasFrame.this.params, 1);
                            if (GLCanvasFrame.this.isResizable() && GLCanvasFrame.this.needInitialResize) {
                                int w = (int) Math.round(((double) GLCanvasFrame.this.params[0]) * GLCanvasFrame.this.initialScale);
                                int h = (int) Math.round(((double) GLCanvasFrame.this.params[1]) * GLCanvasFrame.this.initialScale);
                                GLCanvasFrame.this.setCanvasSize(w, h);
                            }
                            gl.glBindFramebuffer(36008, GLCanvasFrame.this.frameBuffer);
                            gl.glFramebufferRenderbuffer(36008, 36064, 36161, GLCanvasFrame.this.renderBuffer);
                            if (!$assertionsDisabled && gl.glCheckFramebufferStatus(36008) != 36053) {
                                throw new AssertionError();
                            }
                            gl.glBlitFramebuffer(0, 0, GLCanvasFrame.this.params[0], GLCanvasFrame.this.params[1], 0, GLCanvasFrame.this.canvas.getHeight(), GLCanvasFrame.this.canvas.getWidth(), 0, 16384, 9729);
                            return;
                        }
                        return;
                    }
                    if (GLCanvasFrame.this.isResizable() && GLCanvasFrame.this.needInitialResize) {
                        int w2 = (int) Math.round(((double) GLCanvasFrame.this.width) * GLCanvasFrame.this.initialScale);
                        int h2 = (int) Math.round(((double) GLCanvasFrame.this.height) * GLCanvasFrame.this.initialScale);
                        GLCanvasFrame.this.setCanvasSize(w2, h2);
                    }
                    gl.glWindowPos2i(0, GLCanvasFrame.this.canvas.getHeight());
                    gl.glPixelZoom(GLCanvasFrame.this.canvas.getWidth() / GLCanvasFrame.this.width, (-GLCanvasFrame.this.canvas.getHeight()) / GLCanvasFrame.this.height);
                    gl.glDrawPixels(GLCanvasFrame.this.width, GLCanvasFrame.this.height, GLCanvasFrame.this.format, GLCanvasFrame.this.type, GLCanvasFrame.this.buffer);
                    return;
                }
                gl.glClearColor(GLCanvasFrame.this.color.getRed() / 255.0f, GLCanvasFrame.this.color.getGreen() / 255.0f, GLCanvasFrame.this.color.getBlue() / 255.0f, 1.0f);
                gl.glClear(16384);
            }

            public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {
            }
        };
        init(true, caps, shareWith);
    }

    private void init(final boolean fullScreen, final GLCapabilitiesImmutable caps, final GLContext shareWith) {
        Runnable r = new Runnable() { // from class: org.bytedeco.javacv.GLCanvasFrame.1
            @Override // java.lang.Runnable
            public void run() {
                String wasErase = System.setProperty("sun.awt.noerasebackground", "true");
                GLCanvasFrame.this.canvas = new GLCanvas(caps);
                if (shareWith != null) {
                    GLCanvasFrame.this.canvas.setSharedContext(shareWith);
                }
                GLCanvasFrame.this.canvas.addGLEventListener(GLCanvasFrame.this.eventListener);
                if (fullScreen) {
                    GLCanvasFrame.this.canvas.setSize(GLCanvasFrame.this.getSize());
                    GLCanvasFrame.this.needInitialResize = false;
                } else {
                    GLCanvasFrame.this.canvas.setSize(1, 1);
                    GLCanvasFrame.this.needInitialResize = true;
                }
                GLCanvasFrame.this.getContentPane().add(GLCanvasFrame.this.canvas);
                GLCanvasFrame.this.canvas.setVisible(true);
                if (wasErase != null) {
                    System.setProperty("sun.awt.noerasebackground", wasErase);
                } else {
                    System.clearProperty("sun.awt.noerasebackground");
                }
            }
        };
        if (EventQueue.isDispatchThread()) {
            r.run();
        } else {
            try {
                EventQueue.invokeAndWait(r);
            } catch (Exception e) {
            }
        }
    }

    @Override // org.bytedeco.javacv.CanvasFrame
    protected void initCanvas(boolean fullScreen, DisplayMode displayMode, double gamma) {
    }

    public GLCanvas getGLCanvas() {
        return this.canvas;
    }

    @Override // org.bytedeco.javacv.CanvasFrame
    public void showColor(Color color) {
        this.color = color;
        this.buffer = null;
        getGLCanvas().display();
    }

    @Override // org.bytedeco.javacv.CanvasFrame
    public void showImage(Frame frame) {
        showImage(frame, false);
    }

    @Override // org.bytedeco.javacv.CanvasFrame
    public void showImage(Frame frame, boolean flipChannels) {
        if (flipChannels) {
            throw new RuntimeException("GLCanvasFrame does not support channel flipping.");
        }
        if (frame == null) {
            return;
        }
        this.color = null;
        this.width = frame.imageWidth;
        this.height = frame.imageHeight;
        this.buffer = frame.image[0];
        switch (frame.imageDepth) {
            case Frame.DEPTH_INT /* -32 */:
                this.type = 5124;
                break;
            case -16:
                this.type = 5122;
                break;
            case -8:
                this.type = 5120;
                break;
            case 8:
                this.type = 5121;
                break;
            case 16:
                this.type = 5123;
                break;
            case 32:
                this.type = 5126;
                break;
            case 64:
                this.type = 5130;
                break;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                break;
        }
        switch (frame.imageChannels) {
            case 1:
                this.format = 6409;
                break;
            case 2:
                this.format = 33319;
                break;
            case 3:
                this.format = 6407;
                break;
            case 4:
                this.format = 6408;
                break;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                break;
        }
        getGLCanvas().display();
    }

    @Override // org.bytedeco.javacv.CanvasFrame
    public void showImage(Image image) {
        if (!(image instanceof BufferedImage)) {
            throw new RuntimeException("GLCanvasFrame does not support " + image + ", BufferedImage required.");
        }
        showImage((BufferedImage) image);
    }

    public void showImage(BufferedImage image) {
        if (image == null) {
            return;
        }
        this.color = null;
        this.width = image.getWidth();
        this.height = image.getHeight();
        DataBufferByte dataBuffer = image.getRaster().getDataBuffer();
        if (dataBuffer instanceof DataBufferByte) {
            this.buffer = ByteBuffer.wrap(dataBuffer.getData());
            this.type = 5121;
        } else if (dataBuffer instanceof DataBufferDouble) {
            this.buffer = DoubleBuffer.wrap(((DataBufferDouble) dataBuffer).getData());
            this.type = 5130;
        } else if (dataBuffer instanceof DataBufferFloat) {
            this.buffer = FloatBuffer.wrap(((DataBufferFloat) dataBuffer).getData());
            this.type = 5126;
        } else if (dataBuffer instanceof DataBufferInt) {
            this.buffer = IntBuffer.wrap(((DataBufferInt) dataBuffer).getData());
            this.type = 5124;
        } else if (dataBuffer instanceof DataBufferShort) {
            this.buffer = ShortBuffer.wrap(((DataBufferShort) dataBuffer).getData());
            this.type = 5122;
        } else if (dataBuffer instanceof DataBufferUShort) {
            this.buffer = ShortBuffer.wrap(((DataBufferUShort) dataBuffer).getData());
            this.type = 5123;
        } else if (!$assertionsDisabled) {
            throw new AssertionError();
        }
        switch (image.getSampleModel().getNumBands()) {
            case 1:
                this.format = 6409;
                break;
            case 2:
                this.format = 33319;
                break;
            case 3:
                this.format = 6407;
                break;
            case 4:
                this.format = 6408;
                break;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                break;
        }
        getGLCanvas().display();
    }

    public void showImage(int renderBuffer) {
        if (renderBuffer <= 0) {
            return;
        }
        this.color = null;
        this.buffer = null;
        this.renderBuffer = renderBuffer;
        getGLCanvas().display();
    }

    public static void main(String[] args) throws Exception {
        EventQueue.invokeAndWait(new Runnable() { // from class: org.bytedeco.javacv.GLCanvasFrame.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    GLCanvasFrame unused = GLCanvasFrame.canvasFrame = new GLCanvasFrame("Some Title");
                    GLCanvasFrame.canvasFrame.setDefaultCloseOperation(3);
                    GLCanvasFrame.canvasFrame.showColor(Color.BLUE);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        JavaCVCL context = new JavaCVCL(canvasFrame.getGLCanvas().getContext());
        IplImage image = opencv_imgcodecs.cvLoadImageBGRA("/usr/share/opencv/samples/c/lena.jpg");
        CLGLImage2d imageCLGL = context.createCLGLImageFrom(image, new CLMemory.Mem[0]);
        context.acquireGLObject(imageCLGL);
        context.writeImage(imageCLGL, image, true);
        context.releaseGLObject(imageCLGL);
        canvasFrame.setCanvasScale(0.5d);
        for (int i = 0; i < 1000; i++) {
            canvasFrame.showImage(imageCLGL.getGLObjectID());
            Thread.sleep(10L);
            canvasFrame.showColor(Color.RED);
            Thread.sleep(10L);
        }
        canvasFrame.waitKey();
        context.release();
        System.exit(0);
    }
}
