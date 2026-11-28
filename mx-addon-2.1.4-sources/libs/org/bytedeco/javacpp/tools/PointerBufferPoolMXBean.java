package org.bytedeco.javacpp.tools;

import java.lang.management.BufferPoolMXBean;
import java.lang.management.ManagementFactory;
import javax.management.InstanceAlreadyExistsException;
import javax.management.MBeanRegistrationException;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/PointerBufferPoolMXBean.class */
public class PointerBufferPoolMXBean implements BufferPoolMXBean {
    private static final Logger LOGGER = Logger.create(PointerBufferPoolMXBean.class);
    private static final String JAVACPP_MXBEAN_NAME = "javacpp";
    private static final ObjectName OBJECT_NAME;

    static {
        ObjectName objectName = null;
        try {
            objectName = new ObjectName("java.nio:type=BufferPool,name=javacpp");
        } catch (MalformedObjectNameException e) {
            LOGGER.warn("Could not create OBJECT_NAME for javacpp");
        }
        OBJECT_NAME = objectName;
    }

    public String getName() {
        return JAVACPP_MXBEAN_NAME;
    }

    public ObjectName getObjectName() {
        return OBJECT_NAME;
    }

    public long getCount() {
        return Pointer.totalCount();
    }

    public long getTotalCapacity() {
        return Pointer.maxPhysicalBytes();
    }

    public long getMemoryUsed() {
        return Pointer.totalBytes();
    }

    public static void register() {
        if (OBJECT_NAME != null) {
            try {
                ManagementFactory.getPlatformMBeanServer().registerMBean(new PointerBufferPoolMXBean(), OBJECT_NAME);
            } catch (InstanceAlreadyExistsException | MBeanRegistrationException | NotCompliantMBeanException e) {
                LOGGER.warn("Could not register javacpp BufferPoolMXBean");
            }
        }
    }
}
