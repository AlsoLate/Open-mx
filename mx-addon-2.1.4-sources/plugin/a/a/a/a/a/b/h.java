package a.a.a.a.a.b;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:a/a/a/a/a/b/h.class */
public class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f29a = new ConcurrentHashMap();
    private final Map b = new ConcurrentHashMap();
    private final Map c = new ConcurrentHashMap();
    private final List d = new ArrayList();

    @Override // a.a.a.a.a.b.j
    public void l(c listener) {
        n(listener, false);
    }

    private void n(c listener, boolean staticOnly) {
        List list = (List) this.f29a.get(listener.b());
        if (list != null) {
            if (!staticOnly) {
                list.remove(listener);
            } else if (listener.d()) {
                list.remove(listener);
            }
        }
    }

    private boolean q(Method method) {
        return method.isAnnotationPresent(b.class) && method.getReturnType() == Void.TYPE && method.getParameterCount() == 1 && !method.getParameters()[0].getType().isPrimitive();
    }

    private void i(List listeners, c listener) {
        int i = 0;
        while (i < listeners.size() && listener.c() <= ((c) listeners.get(i)).c()) {
            i++;
        }
        listeners.add(i, listener);
    }

    @Override // a.a.a.a.a.b.j
    public a c(a event) {
        List list = (List) this.f29a.get(event.getClass());
        if (list != null) {
            event.c(false);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a(event);
                if (event.b()) {
                    break;
                }
            }
        }
        return event;
    }

    @Override // a.a.a.a.a.b.j
    public void d(Object object) {
        g(o(object.getClass(), object), false);
    }

    private void g(List listeners, boolean onlyStatic) {
        Iterator it = listeners.iterator();
        while (it.hasNext()) {
            h((c) it.next(), onlyStatic);
        }
    }

    @Override // a.a.a.a.a.b.j
    public void a(d factory) {
        synchronized (this.d) {
            this.d.add(new e(factory));
        }
    }

    private void m(List listeners, boolean staticOnly) {
        Iterator it = listeners.iterator();
        while (it.hasNext()) {
            n((c) it.next(), staticOnly);
        }
    }

    private void h(c listener, boolean onlyStatic) {
        if (!onlyStatic) {
            i((List) this.f29a.computeIfAbsent(listener.b(), aClass -> {
                return new CopyOnWriteArrayList();
            }), listener);
        } else if (listener.d()) {
            i((List) this.f29a.computeIfAbsent(listener.b(), aClass2 -> {
                return new CopyOnWriteArrayList();
            }), listener);
        }
    }

    @Override // a.a.a.a.a.b.j
    public Object b(Object event) {
        List list = (List) this.f29a.get(event.getClass());
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a(event);
            }
        }
        return event;
    }

    private List o(Class klass, Object object) {
        Function function = o -> {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            p(copyOnWriteArrayList, klass, object);
            return copyOnWriteArrayList;
        };
        if (object == null) {
            return (List) this.c.computeIfAbsent(klass, k -> {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                p(copyOnWriteArrayList, klass, null);
                return copyOnWriteArrayList;
            });
        }
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            if (it.next() == object) {
                return (List) this.b.get(object);
            }
        }
        List list = (List) function.apply(object);
        this.b.put(object, list);
        return list;
    }

    private d r(Class klass) {
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            if (!it.hasNext()) {
                throw new i(klass);
            }
            return ((e) it.next()).w;
        }
    }

    @Override // a.a.a.a.a.b.j
    public void k(Class klass) {
        m(o(klass, null), true);
    }

    @Override // a.a.a.a.a.b.j
    public void f(c listener) {
        h(listener, false);
    }

    @Override // a.a.a.a.a.b.j
    public void j(Object object) {
        m(o(object.getClass(), object), false);
    }

    private void p(List listeners, Class klass, Object object) {
        for (Method method : klass.getDeclaredMethods()) {
            if (q(method)) {
                listeners.add(new f(r(klass), klass, object, method));
            }
        }
        if (klass.getSuperclass() != null) {
            p(listeners, klass.getSuperclass(), object);
        }
    }

    @Override // a.a.a.a.a.b.j
    public void e(Class klass) {
        g(o(klass, null), true);
    }
}
