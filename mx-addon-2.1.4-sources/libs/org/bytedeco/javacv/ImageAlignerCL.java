package org.bytedeco.javacv;

import com.jogamp.opencl.CLImage2d;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/ImageAlignerCL.class */
public interface ImageAlignerCL extends ImageAligner {
    CLImage2d getTemplateImageCL();

    void setTemplateImageCL(CLImage2d cLImage2d, double[] dArr);

    CLImage2d getTargetImageCL();

    void setTargetImageCL(CLImage2d cLImage2d);

    CLImage2d getTransformedImageCL();

    CLImage2d getResidualImageCL();

    CLImage2d getMaskImageCL();

    CLImage2d[] getImagesCL();
}
