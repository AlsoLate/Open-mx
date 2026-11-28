package org.bytedeco.javacv;

import com.jogamp.opencl.CLBuffer;
import com.jogamp.opencl.CLImage2d;
import com.jogamp.opencl.CLMemory;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ImageTransformerCL.class */
public interface ImageTransformerCL extends ImageTransformer {
    JavaCVCL getContext();

    void transform(CLImage2d cLImage2d, CLImage2d cLImage2d2, CLImage2d cLImage2d3, CLImage2d cLImage2d4, CLImage2d cLImage2d5, CLImage2d cLImage2d6, ImageTransformer.Parameters[] parametersArr, boolean[] zArr, InputData inputData, OutputData outputData);

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ImageTransformerCL$InputData.class */
    public static class InputData {
        public int pyramidLevel;
        public int roiX;
        public int roiY;
        public int roiWidth;
        public int roiHeight;
        public double zeroThreshold;
        public double outlierThreshold;
        CLBuffer<ByteBuffer> buffer;
        boolean autoWrite;

        public InputData() {
            this(true);
        }

        public InputData(boolean autoWrite) {
            this.pyramidLevel = 0;
            this.roiX = 0;
            this.roiY = 0;
            this.roiWidth = 0;
            this.roiHeight = 0;
            this.zeroThreshold = 0.0d;
            this.outlierThreshold = 0.0d;
            this.buffer = null;
            this.autoWrite = true;
            this.autoWrite = autoWrite;
        }

        CLBuffer<ByteBuffer> getBuffer(JavaCVCL context) {
            if (this.buffer == null || this.buffer.getCLSize() < 16) {
                if (this.buffer != null) {
                    this.buffer.release();
                }
                this.buffer = context.getCLContext().createByteBuffer(16, new CLMemory.Mem[]{CLMemory.Mem.READ_ONLY});
            }
            return this.buffer;
        }

        public CLBuffer<ByteBuffer> writeBuffer(JavaCVCL context) {
            getBuffer(context);
            ByteBuffer byteBuffer = (ByteBuffer) ((ByteBuffer) this.buffer.getBuffer()).rewind();
            byteBuffer.putInt(this.roiY).putInt(this.roiHeight).putFloat((float) this.zeroThreshold).putFloat((float) this.outlierThreshold).rewind();
            context.writeBuffer(this.buffer, false);
            return this.buffer;
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ImageTransformerCL$OutputData.class */
    public static class OutputData {
        public int dstCount;
        public int dstCountZero;
        public int dstCountOutlier;
        public FloatBuffer srcDstDot;
        public FloatBuffer dstDstDot;
        CLBuffer<ByteBuffer> buffer;
        boolean autoRead;

        public OutputData() {
            this(true);
        }

        public OutputData(boolean autoRead) {
            this.dstCount = 0;
            this.dstCountZero = 0;
            this.dstCountOutlier = 0;
            this.srcDstDot = null;
            this.dstDstDot = null;
            this.buffer = null;
            this.autoRead = true;
            this.autoRead = autoRead;
        }

        CLBuffer<ByteBuffer> getBuffer(JavaCVCL context, int dotSize, int reduceSize) {
            int structSize = 4 * (4 + dotSize + (dotSize * dotSize));
            if (this.buffer == null || this.buffer.getCLSize() < structSize * reduceSize) {
                if (this.buffer != null) {
                    this.buffer.release();
                }
                this.buffer = context.getCLContext().createByteBuffer(structSize * reduceSize, new CLMemory.Mem[0]);
                ByteBuffer byteBuffer = (ByteBuffer) this.buffer.getBuffer();
                byteBuffer.position(16);
                this.srcDstDot = byteBuffer.asFloatBuffer();
                byteBuffer.position(4 * (4 + dotSize));
                this.dstDstDot = byteBuffer.asFloatBuffer();
                byteBuffer.rewind();
            }
            return this.buffer;
        }

        public CLBuffer<ByteBuffer> readBuffer(JavaCVCL context) {
            context.readBuffer(this.buffer, true);
            ByteBuffer byteBuffer = (ByteBuffer) this.buffer.getBuffer();
            this.dstCount = byteBuffer.getInt(4);
            this.dstCountZero = byteBuffer.getInt(8);
            this.dstCountOutlier = byteBuffer.getInt(12);
            return this.buffer;
        }
    }
}
